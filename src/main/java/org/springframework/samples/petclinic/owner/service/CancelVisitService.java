package org.springframework.samples.petclinic.owner.service;

import org.springframework.samples.petclinic.owner.entity.CancellationResult;

public interface CancelVisitService {

	CancellationResult cancel(Integer ownerId, Integer petId, Integer visitId, String initiator);

}
