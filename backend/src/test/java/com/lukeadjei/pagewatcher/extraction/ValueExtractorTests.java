package com.lukeadjei.pagewatcher.extraction;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Optional;

import org.junit.jupiter.api.Test;

class ValueExtractorTests {

	private static final String HTML = """
			<html><body>
				<h1>A Light in the Attic</h1>
				<p class="price_color">£51.77</p>
				<p class="price_color">£10.00</p>
			</body></html>
			""";

	private final ValueExtractor extractor = new ValueExtractor();

	@Test
	void returnsTextOfFirstMatch() {
		assertEquals(Optional.of("£51.77"), extractor.extract(HTML, "p.price_color"));
	}

	@Test
	void returnsEmptyWhenNothingMatches() {
		assertEquals(Optional.empty(), extractor.extract(HTML, ".missing"));
	}

}
