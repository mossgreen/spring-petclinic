package org.springframework.samples.petclinic.owner.service;

import org.springframework.samples.petclinic.owner.Owner;

public interface CancellationGuard {

	long check(Owner owner, Integer petId, Integer visitId);

}
