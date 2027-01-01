package com.lukeadjei.pagewatcher.extraction;

import java.io.IOException;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lukeadjei.pagewatcher.condition.Condition;
import com.lukeadjei.pagewatcher.condition.ConditionChecker;
import com.lukeadjei.pagewatcher.condition.ConditionType;

/**
 * Runs one full check: fetch the page, pull out the value, test the condition.
 */
@RestController
public class ExtractionController {

	// Temporary fixed values. Saved watches will replace them once the database is added.
	private static final String URL = "https://books.toscrape.com/catalogue/a-light-in-the-attic_1000/index.html";
	private static final String SELECTOR = "p.price_color";
	private static final Condition CONDITION = new Condition(ConditionType.BELOW, "60");

	private final PageFetcher pageFetcher;
	private final ValueExtractor valueExtractor;
	private final ConditionChecker conditionChecker;

	// Spring creates these three services at startup and passes them in.
	public ExtractionController(PageFetcher pageFetcher, ValueExtractor valueExtractor,
			ConditionChecker conditionChecker) {
		this.pageFetcher = pageFetcher;
		this.valueExtractor = valueExtractor;
		this.conditionChecker = conditionChecker;
	}

	// GET /api/extract runs the check and returns the result as JSON.
	@GetMapping("/api/extract")
	public ExtractionResult extract() throws IOException {
		String html = pageFetcher.fetch(URL);
		// value is null when the selector matches nothing on the page.
		String value = valueExtractor.extract(html, SELECTOR).orElse(null);
		// The last argument is the previous value. Nothing is saved yet, so it is null.
		boolean conditionMet = value != null && conditionChecker.isMet(CONDITION, value, null);
		return new ExtractionResult(URL, SELECTOR, value, CONDITION, conditionMet);
	}

}
