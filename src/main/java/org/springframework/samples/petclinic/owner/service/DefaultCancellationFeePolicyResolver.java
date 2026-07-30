package org.springframework.samples.petclinic.owner.service;

import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class DefaultCancellationFeePolicyResolver implements CancellationFeePolicyResolver {

	private final Map<String, CancellationFeePolicy> policies;

	public DefaultCancellationFeePolicyResolver(StandardCancellationFee standardCancellationFee,
			ClinicInitiatedFee clinicInitiatedFee) {
		this.policies = Map.of("owner", standardCancellationFee, "clinic", clinicInitiatedFee);
	}

	@Override
	public CancellationFeePolicy resolve(String initiator) {
		return policies.get(initiator);
	}

}
