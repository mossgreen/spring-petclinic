package org.springframework.samples.petclinic.owner.service;

import java.math.BigDecimal;

import org.springframework.samples.petclinic.owner.Owner;
import org.springframework.samples.petclinic.owner.OwnerRepository;
import org.springframework.samples.petclinic.owner.entity.CancellationResult;
import org.springframework.stereotype.Service;

@Service
public class DefaultCancelVisitService implements CancelVisitService {

	private final OwnerLoader ownerLoader;

	private final CancellationGuard cancellationGuard;

	private final CancellationFeePolicy cancellationFeePolicy;

	private final OwnerRepository ownerRepository;

	public DefaultCancelVisitService(OwnerLoader ownerLoader, CancellationGuard cancellationGuard,
			CancellationFeePolicy cancellationFeePolicy, OwnerRepository ownerRepository) {
		this.ownerLoader = ownerLoader;
		this.cancellationGuard = cancellationGuard;
		this.cancellationFeePolicy = cancellationFeePolicy;
		this.ownerRepository = ownerRepository;
	}

	@Override
	public CancellationResult cancel(Integer ownerId, Integer petId, Integer visitId, String initiator) {
		Owner owner = ownerLoader.load(ownerId);
		long hoursUntilVisit = cancellationGuard.check(owner, petId, visitId);
		BigDecimal fee = cancellationFeePolicy.feeFor(hoursUntilVisit);
		owner.removeVisit(petId, visitId);
		ownerRepository.save(owner);
		return new CancellationResult(fee, initiator);
	}

}
