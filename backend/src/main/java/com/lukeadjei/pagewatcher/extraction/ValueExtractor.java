package com.lukeadjei.pagewatcher.extraction;

import java.util.Optional;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.springframework.stereotype.Service;

@Service
public class ValueExtractor {

	public Optional<String> extract(String html, String selector) {
		Document page = Jsoup.parse(html);
		Element match = page.selectFirst(selector);
		return Optional.ofNullable(match).map(Element::text);
	}

}
