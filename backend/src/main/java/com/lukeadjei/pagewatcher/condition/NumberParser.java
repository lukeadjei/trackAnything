package com.lukeadjei.pagewatcher.condition;

import java.math.BigDecimal;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.stereotype.Service;

@Service
public class NumberParser {

	private static final Pattern NUMBER = Pattern.compile(
			"(?<![\\d.,])-?(?:\\d{1,3}(?:,\\d{3})+|\\d+)(?:\\.\\d+)?(?!\\d|[.,]\\d)");

	public BigDecimal parse(String text) {
		Matcher matcher = NUMBER.matcher(text);
		if (!matcher.find()) {
			throw new IllegalArgumentException("No readable number in: " + text);
		}
		return new BigDecimal(matcher.group().replace(",", ""));
	}

}
