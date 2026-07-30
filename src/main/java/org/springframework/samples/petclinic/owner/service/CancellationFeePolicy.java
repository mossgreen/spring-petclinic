package org.springframework.samples.petclinic.owner.service;

import java.math.BigDecimal;

public interface CancellationFeePolicy {

	BigDecimal feeFor(long hoursUntilVisit);

}
