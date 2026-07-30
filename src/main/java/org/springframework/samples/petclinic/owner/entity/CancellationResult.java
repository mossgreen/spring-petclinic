package org.springframework.samples.petclinic.owner.entity;

import java.math.BigDecimal;

public record CancellationResult(BigDecimal fee, String initiator) {
}
