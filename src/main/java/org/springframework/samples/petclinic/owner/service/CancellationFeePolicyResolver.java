package org.springframework.samples.petclinic.owner.service;

public interface CancellationFeePolicyResolver {

	CancellationFeePolicy resolve(String initiator);

}
