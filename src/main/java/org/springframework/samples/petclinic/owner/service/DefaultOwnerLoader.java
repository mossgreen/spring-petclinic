package org.springframework.samples.petclinic.owner.service;

import org.springframework.samples.petclinic.owner.Owner;
import org.springframework.samples.petclinic.owner.OwnerRepository;
import org.springframework.stereotype.Service;

@Service
public class DefaultOwnerLoader implements OwnerLoader {

	private final OwnerRepository ownerRepository;

	public DefaultOwnerLoader(OwnerRepository ownerRepository) {
		this.ownerRepository = ownerRepository;
	}

	@Override
	public Owner load(Integer ownerId) {
		return ownerRepository.findById(ownerId)
			.orElseThrow(() -> new IllegalArgumentException("Owner not found: " + ownerId));
	}

}
