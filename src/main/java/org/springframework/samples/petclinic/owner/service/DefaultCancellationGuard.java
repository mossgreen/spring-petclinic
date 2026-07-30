package org.springframework.samples.petclinic.owner.service;

import org.springframework.samples.petclinic.owner.Owner;
import org.springframework.stereotype.Service;

@Service
public class DefaultCancellationGuard implements CancellationGuard {

	@Override
	public long check(Owner owner, Integer petId, Integer visitId) {
		// TODO: Human — implement guard logic (hours from now until the visit's
		// scheduled date). Add a decision table at
		// design/CancellationGuard.decision.md to pin expected outputs.
		throw new UnsupportedOperationException("TODO: implement DefaultCancellationGuard.check");
	}

}
