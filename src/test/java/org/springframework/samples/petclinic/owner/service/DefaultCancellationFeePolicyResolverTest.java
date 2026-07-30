package org.springframework.samples.petclinic.owner.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class DefaultCancellationFeePolicyResolverTest {

	@Mock
	private StandardCancellationFee standardCancellationFee;

	@Mock
	private ClinicInitiatedFee clinicInitiatedFee;

	private CancellationFeePolicyResolver cancellationFeePolicyResolver;

	@BeforeEach
	void setUp() {
		cancellationFeePolicyResolver = new DefaultCancellationFeePolicyResolver(standardCancellationFee,
				clinicInitiatedFee);
	}

	@Test
	void shouldResolveStandardCancellationFeeForOwner() {
		assertThat(cancellationFeePolicyResolver.resolve("owner")).isEqualTo(standardCancellationFee);
	}

	@Test
	void shouldResolveClinicInitiatedFeeForClinic() {
		assertThat(cancellationFeePolicyResolver.resolve("clinic")).isEqualTo(clinicInitiatedFee);
	}

}
