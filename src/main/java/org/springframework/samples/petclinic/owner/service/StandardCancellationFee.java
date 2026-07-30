package org.springframework.samples.petclinic.owner.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

@Service
public class StandardCancellationFee implements CancellationFeePolicy {

	private static final BigDecimal NO_FEE = new BigDecimal("0.00");

	private static final BigDecimal LATE_FEE = new BigDecimal("20.00");

	private static final long FREE_CANCELLATION_HOURS = 48L;

	@Override
	public BigDecimal feeFor(long hoursUntilVisit) {
		if (hoursUntilVisit >= FREE_CANCELLATION_HOURS) {
			return NO_FEE;
		}
		return LATE_FEE;
	}

}
