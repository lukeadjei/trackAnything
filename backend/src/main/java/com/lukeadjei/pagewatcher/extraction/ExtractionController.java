package com.lukeadjei.pagewatcher.extraction;

import java.io.IOException;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lukeadjei.pagewatcher.condition.Condition;
import com.lukeadjei.pagewatcher.condition.ConditionChecker;
import com.lukeadjei.pagewatcher.condition.ConditionType;

@RestController
public class ExtractionController {

	private static final String URL = "https://books.toscrape.com/catalogue/a-light-in-the-attic_1000/index.html";
	private static final String SELECTOR = "p.price_color";
	private static final Condition CONDITION = new Condition(ConditionType.BELOW, "60");

	private final PageFetcher pageFetcher;
	private final ValueExtractor valueExtractor;
	private final ConditionChecker conditionChecker;

	public ExtractionController(PageFetcher pageFetcher, ValueExtractor valueExtractor,
			ConditionChecker conditionChecker) {
		this.pageFetcher = pageFetcher;
		this.valueExtractor = valueExtractor;
		this.conditionChecker = conditionChecker;
	}

	@GetMapping("/api/extract")
	public ExtractionResult extract() throws IOException {
		String html = pageFetcher.fetch(URL);
		String value = valueExtractor.extract(html, SELECTOR).orElse(null);
		boolean conditionMet = value != null && conditionChecker.isMet(CONDITION, value, null);
		return new ExtractionResult(URL, SELECTOR, value, CONDITION, conditionMet);
	}

}
