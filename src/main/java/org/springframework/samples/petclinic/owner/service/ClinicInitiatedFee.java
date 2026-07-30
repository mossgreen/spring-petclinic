package org.springframework.samples.petclinic.owner.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

@Component
public class ClinicInitiatedFee implements CancellationFeePolicy {

	@Override
	public BigDecimal feeFor(long hoursUntilVisit) {
		throw new UnsupportedOperationException(
				"DisC: variant impl pending for CancellationFeePolicy.feeFor on ClinicInitiatedFee");
	}

}
