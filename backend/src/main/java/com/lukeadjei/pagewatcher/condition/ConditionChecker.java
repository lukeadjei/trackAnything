package com.lukeadjei.pagewatcher.condition;

import java.util.Locale;

import org.springframework.stereotype.Service;

@Service
public class ConditionChecker {

	private final NumberParser numberParser;

	public ConditionChecker(NumberParser numberParser) {
		this.numberParser = numberParser;
	}

	public boolean isMet(Condition condition, String value, String previousValue) {
		return switch (condition.type()) {
			case BELOW -> compareNumbers(value, condition.target()) < 0;
			case ABOVE -> compareNumbers(value, condition.target()) > 0;
			case CONTAINS -> lowerCase(value).contains(lowerCase(condition.target()));
			case CHANGED -> previousValue != null && !value.equals(previousValue);
		};
	}

	private int compareNumbers(String value, String target) {
		return numberParser.parse(value).compareTo(numberParser.parse(target));
	}

	private String lowerCase(String text) {
		return text.toLowerCase(Locale.ROOT);
	}

}
