package com.lukeadjei.pagewatcher.extraction;

import com.lukeadjei.pagewatcher.condition.Condition;

public record ExtractionResult(String url, String selector, String value, Condition condition, boolean conditionMet) {
}
