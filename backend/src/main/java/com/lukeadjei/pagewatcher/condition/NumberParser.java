package com.lukeadjei.pagewatcher.condition;

import java.math.BigDecimal;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.stereotype.Service;

/**
 * Turns text from a web page into a number, for example "£1,299.00" into 1299.00.
 * Only used for BELOW and ABOVE checks.
 */
@Service
public class NumberParser {

	// Finds the first number written in the 1,299.00 style. The parts, in order:
	//   (?<![\d.,])         don't start in the middle of a number
	//   -?                  optional minus sign
	//   \d{1,3}(?:,\d{3})+  digits with comma groups, like 1,299
	//   |\d+                or plain digits, like 51
	//   (?:\.\d+)?          optional decimal part, like .77
	//   (?!\d|[.,]\d)       don't stop in the middle of a number, so 51,77 is rejected
	private static final Pattern NUMBER = Pattern.compile(
			"(?<![\\d.,])-?(?:\\d{1,3}(?:,\\d{3})+|\\d+)(?:\\.\\d+)?(?!\\d|[.,]\\d)");

	public BigDecimal parse(String text) {
		Matcher matcher = NUMBER.matcher(text);
		// Fail loudly instead of guessing, so a broken watch doesn't go unnoticed.
		if (!matcher.find()) {
			throw new IllegalArgumentException("No readable number in: " + text);
		}
		// Commas are only for readability, so remove them. BigDecimal keeps decimals exact.
		return new BigDecimal(matcher.group().replace(",", ""));
	}

}
