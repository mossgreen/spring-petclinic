package org.springframework.samples.petclinic.owner.service;

import org.springframework.samples.petclinic.owner.Owner;

public interface OwnerLoader {

	Owner load(Integer ownerId);

}
