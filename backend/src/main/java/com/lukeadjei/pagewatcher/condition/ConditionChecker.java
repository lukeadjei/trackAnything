package com.lukeadjei.pagewatcher.condition;

import java.util.Locale;

import org.springframework.stereotype.Service;

/**
 * Decides whether a value from a page meets the user's condition.
 */
@Service
public class ConditionChecker {

	private final NumberParser numberParser;

	// Spring passes in the NumberParser when it creates this class.
	public ConditionChecker(NumberParser numberParser) {
		this.numberParser = numberParser;
	}

	/**
	 * Returns true when the user should be alerted.
	 *
	 * @param value the text just read from the page
	 * @param previousValue the text from the last check, or null on the first check (only CHANGED uses it)
	 */
	public boolean isMet(Condition condition, String value, String previousValue) {
		// Only the line that matches the condition's type runs.
		return switch (condition.type()) {
			case BELOW -> compareNumbers(value, condition.target()) < 0;
			case ABOVE -> compareNumbers(value, condition.target()) > 0;
			case CONTAINS -> lowerCase(value).contains(lowerCase(condition.target()));
			// On the first check there is nothing to compare with, so it never counts as a change.
			case CHANGED -> previousValue != null && !value.equals(previousValue);
		};
	}

	// Returns a negative number if value is lower than target, 0 if equal, positive if higher.
	private int compareNumbers(String value, String target) {
		return numberParser.parse(value).compareTo(numberParser.parse(target));
	}

	// Locale.ROOT makes this behave the same whatever language the computer is set to.
	private String lowerCase(String text) {
		return text.toLowerCase(Locale.ROOT);
	}

}
