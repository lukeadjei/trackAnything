package com.lukeadjei.pagewatcher.condition;

/**
 * What the user wants to be alerted about, for example BELOW "60" or CONTAINS "in stock".
 * The target is text because it can be a number or words. It is null for CHANGED.
 */
public record Condition(ConditionType type, String target) {
}
