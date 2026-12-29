package com.lukeadjei.pagewatcher.condition;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class ConditionCheckerTests {

	private final ConditionChecker checker = new ConditionChecker(new NumberParser());

	@ParameterizedTest
	@CsvSource(delimiter = '|', value = {
			"BELOW    | 60       | £51.77            | true",
			"BELOW    | 60       | £60.00            | false",
			"BELOW    | 60       | £1,299.00         | false",
			"ABOVE    | 60       | £60.01            | true",
			"ABOVE    | 60       | £60.00            | false",
			"CONTAINS | in stock | In stock (22 left) | true",
			"CONTAINS | in stock | Sold out          | false"
	})
	void checksValueAgainstTarget(ConditionType type, String target, String value, boolean expected) {
		assertEquals(expected, checker.isMet(new Condition(type, target), value, null));
	}

	@ParameterizedTest
	@CsvSource(delimiter = '|', value = {
			"£50 | £51 | true",
			"£50 | £50 | false",
			"£50 |     | false"
	})
	void changedComparesWithPreviousValue(String value, String previousValue, boolean expected) {
		assertEquals(expected, checker.isMet(new Condition(ConditionType.CHANGED, null), value, previousValue));
	}

	@Test
	void failsWhenNumberConditionGetsText() {
		assertThrows(IllegalArgumentException.class,
				() -> checker.isMet(new Condition(ConditionType.BELOW, "60"), "Sold out", null));
	}

}
