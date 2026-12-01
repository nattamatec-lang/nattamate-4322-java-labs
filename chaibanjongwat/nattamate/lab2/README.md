# Lab 2 – Variables and Operations

- **Name:** Nattamate Chaibanjongwat
- **Student ID:** 693040432-2
- **Section:** 2

## Questions

1. Why must DurationCalculator call Integer.parseInt on each argument before computing with them?
Ans: Because since the input data from `public static void main(String[] args)` is in the form of a String, it must be converted to an Integer type before it can be used for calculations.

2. Why must the duration in minutes be computed with floating-point division rather than integer division?
Ans: Since the start and end times include seconds, representing the time in minutes with precision requires a decimal point to indicate the value of the seconds.


3. Why do new BigDecimal(amount) and BigDecimal.valueOf(amount) round 1071.225 to different values?
Ans: This is because `BigDecimal.valueOf(amount)` converts the number into a `String` representation, ensuring it aligns with the base-10 value. In contrast, `BigDecimal(amount)` uses the binary (base-2) representation directly—which may contain inaccuracies—leading to different results once rounding is applied.