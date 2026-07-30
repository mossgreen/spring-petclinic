package org.springframework.samples.petclinic.owner.service;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class StandardCancellationFeeTest {

	private CancellationFeePolicy cancellationFeePolicy = new StandardCancellationFee();

	@Test
	void shouldReturnZeroFeeWhen120HoursBeforeVisit() {
		assertThat(cancellationFeePolicy.feeFor(120L)).isEqualByComparingTo(new BigDecimal("0.00"));
	}

	@Test
	void shouldReturnZeroFeeAtBoundary48Hours() {
		assertThat(cancellationFeePolicy.feeFor(48L)).isEqualByComparingTo(new BigDecimal("0.00"));
	}

	@Test
	void shouldReturnLateFeeJustBelowBoundaryAt47Hours() {
		assertThat(cancellationFeePolicy.feeFor(47L)).isEqualByComparingTo(new BigDecimal("20.00"));
	}

	@Test
	void shouldReturnLateFeeWhen2HoursBeforeVisit() {
		assertThat(cancellationFeePolicy.feeFor(2L)).isEqualByComparingTo(new BigDecimal("20.00"));
	}

}
