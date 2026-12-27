package com.lukeadjei.pagewatcher.extraction;

import java.io.IOException;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ExtractionController {

	private static final String URL = "https://books.toscrape.com/catalogue/a-light-in-the-attic_1000/index.html";
	private static final String SELECTOR = "p.price_color";

	private final PageFetcher pageFetcher;
	private final ValueExtractor valueExtractor;

	public ExtractionController(PageFetcher pageFetcher, ValueExtractor valueExtractor) {
		this.pageFetcher = pageFetcher;
		this.valueExtractor = valueExtractor;
	}

	@GetMapping("/api/extract")
	public ExtractionResult extract() throws IOException {
		String html = pageFetcher.fetch(URL);
		String value = valueExtractor.extract(html, SELECTOR).orElse(null);
		return new ExtractionResult(URL, SELECTOR, value);
	}

}
