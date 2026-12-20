# PR #1 self-review

PR: [#1 Add tested multiply and divide operations](https://github.com/aruuneg/lab15-sqat/pull/1)

The review began at 2026-12-20 23:31:38 (+08), 29 minutes 16 seconds after the PR opened at 23:02:22 (+08). The two inline comments were posted at 23:32:13 (+08), 29 minutes 51 seconds after opening. This is earlier than the handout's one-hour SOLO interval. The student chose to proceed early due to the assignment deadline and said they would inform the instructor; the interval requirement is not claimed as satisfied.

## Checklist

| Area | Review |
|---|---|
| Correctness | Multiplication returns the integer product. Division rejects a zero divisor with the specified `IllegalArgumentException` message and otherwise uses Java integer division, which truncates toward zero. |
| Tests | Existing tests assert exact values for positive, zero, negative, and divide-by-zero cases. The review found that negative operands were only tested on the left side; new tests now cover a negative second operand for multiplication and a negative divisor for division. |
| Readability | Method names are descriptive and camelCase; test names state the behavior, and the operations are short. |
| Security | The change adds no external input handling, secrets, or sensitive error details. |
| Design | Both operations belong in the existing `Calculator` class and introduce no dependencies. |
| Process | The PR description covers what, why, and testing. The PR contains the feature and evidence changes, and its required `build` check is green. |

## Inline comments and responses

| Comment | Response |
|---|---|
| `CalculatorTest.multiplyNegativeResult`: add a case with a negative right operand. | Added `multiplyNegativeSecondOperand`, asserting `multiply(3, -4) == -12`. |
| `CalculatorTest.divideNegativeTruncatesTowardZero`: add a case with a negative divisor. | Added `divideNegativeDivisorTruncatesTowardZero`, asserting `divide(10, -3) == -3`. |

Both comments were posted on changed lines in the PR and addressed by the follow-up test commit.
