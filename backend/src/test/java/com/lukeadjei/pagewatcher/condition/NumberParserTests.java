package com.lukeadjei.pagewatcher.condition;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Shows which number styles can be read and which are rejected.
 */
class NumberParserTests {

	private final NumberParser parser = new NumberParser();

	@ParameterizedTest
	// Each row is one test: text from the page | number expected.
	@CsvSource(delimiter = '|', value = {
			"£51.77 | 51.77",
			"$1,299.00 | 1299.00",
			"1,234,567 | 1234567",
			"Price: 60 USD. | 60",
			"-5.5 | -5.5"
	})
	void readsNumberFromText(String text, String expected) {
		assertEquals(new BigDecimal(expected), parser.parse(text));
	}

	@ParameterizedTest
	// No number at all, or a European style we don't support yet.
	@ValueSource(strings = { "Sold out", "", "51,77 €", "1.299,00 €" })
	void rejectsTextWithoutReadableNumber(String text) {
		assertThrows(IllegalArgumentException.class, () -> parser.parse(text));
	}

}
