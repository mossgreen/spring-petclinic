---
target: CancellationFeePolicy.feeFor
package: org.springframework.samples.petclinic.owner
input:
  hoursUntilVisit: long
output: BigDecimal
boundaries:
  hoursUntilVisit: [48]
---

| hoursUntilVisit | expected |
|-----------------|----------|
| 120             | 0.00     |
| 48              | 0.00     |
| 47              | 20.00    |
| 2               | 20.00    |
