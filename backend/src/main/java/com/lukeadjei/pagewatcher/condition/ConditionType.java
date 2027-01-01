package com.lukeadjei.pagewatcher.condition;

/**
 * The kinds of check a watch can use. ConditionChecker decides what each one does.
 */
public enum ConditionType {
	// The value is a number lower than the target.
	BELOW,
	// The value is a number higher than the target.
	ABOVE,
	// The value includes the target text, ignoring upper and lower case.
	CONTAINS,
	// The value is different from the last one we saw. The target is not used.
	CHANGED
}
