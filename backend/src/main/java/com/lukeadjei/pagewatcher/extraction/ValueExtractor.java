package com.lukeadjei.pagewatcher.extraction;

import java.util.Optional;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.springframework.stereotype.Service;

/**
 * Pulls one value out of a page's HTML.
 */
@Service
public class ValueExtractor {

	/**
	 * Returns the text of the first element that matches the CSS selector, or empty if none match.
	 *
	 * @param selector where to look, for example "p.price_color"
	 */
	public Optional<String> extract(String html, String selector) {
		Document page = Jsoup.parse(html);
		Element match = page.selectFirst(selector);
		return Optional.ofNullable(match).map(Element::text);
	}

}
