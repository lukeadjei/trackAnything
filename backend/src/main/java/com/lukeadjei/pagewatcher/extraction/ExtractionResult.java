package com.lukeadjei.pagewatcher.extraction;

import com.lukeadjei.pagewatcher.condition.Condition;

/**
 * The result of one check. Spring turns it into the JSON response.
 */
public record ExtractionResult(String url, String selector, String value, Condition condition, boolean conditionMet) {
}
