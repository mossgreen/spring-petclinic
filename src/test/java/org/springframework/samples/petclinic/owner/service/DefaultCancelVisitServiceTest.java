package org.springframework.samples.petclinic.owner.service;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.springframework.samples.petclinic.owner.Owner;
import org.springframework.samples.petclinic.owner.OwnerRepository;
import org.springframework.samples.petclinic.owner.entity.CancellationResult;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class DefaultCancelVisitServiceTest {

	@Mock
	private OwnerLoader ownerLoader;

	@Mock
	private CancellationGuard cancellationGuard;

	@Mock
	private CancellationFeePolicyResolver cancellationFeePolicyResolver;

	@Mock
	private OwnerRepository ownerRepository;

	@Mock
	private Owner owner;

	@Mock
	private CancellationFeePolicy strategy;

	private Integer ownerId;

	private Integer petId;

	private Integer visitId;

	private String initiator;

	private long hoursUntilVisit;

	private BigDecimal fee;

	private CancellationResult result;

	DefaultCancelVisitService defaultCancelVisitService;

	@BeforeEach
	void setUp() {
		ownerId = 1;
		petId = 2;
		visitId = 3;
		initiator = "owner";
		hoursUntilVisit = 72L;
		fee = new BigDecimal("0.00");
		defaultCancelVisitService = new DefaultCancelVisitService(ownerLoader, cancellationGuard,
				cancellationFeePolicyResolver, ownerRepository);
	}

	@Nested
	class WhenCancel {

		@BeforeEach
		void setUp() {
			when(ownerLoader.load(any())).thenReturn(owner);
			when(cancellationGuard.check(any(), any(), any())).thenReturn(hoursUntilVisit);
			when(cancellationFeePolicyResolver.resolve(any())).thenReturn(strategy);
			when(strategy.feeFor(anyLong())).thenReturn(fee);
			result = defaultCancelVisitService.cancel(ownerId, petId, visitId, initiator);
		}

		@Test
		void shouldLoadOwner() {
			verify(ownerLoader).load(ownerId);
		}

		@Test
		void shouldCheckCancellation() {
			verify(cancellationGuard).check(owner, petId, visitId);
		}

		@Test
		void shouldResolveFeePolicy() {
			verify(cancellationFeePolicyResolver).resolve(initiator);
		}

		@Test
		void shouldComputeFee() {
			verify(strategy).feeFor(hoursUntilVisit);
		}

		@Test
		void shouldRemoveVisit() {
			verify(owner).removeVisit(petId, visitId);
		}

		@Test
		void shouldSaveOwner() {
			verify(ownerRepository).save(owner);
		}

		@Test
		void shouldReturnCancellationResult() {
			assertThat(result).isEqualTo(new CancellationResult(fee, initiator));
		}

	}

}
