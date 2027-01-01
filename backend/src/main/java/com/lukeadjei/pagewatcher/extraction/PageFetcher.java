package com.lukeadjei.pagewatcher.extraction;

import java.io.IOException;

import org.jsoup.Jsoup;
import org.springframework.stereotype.Service;

/**
 * Downloads web pages as plain HTML. It does not run the page's JavaScript.
 */
@Service
public class PageFetcher {

	// Give up after 10 seconds so a slow site can't hold up a check forever.
	private static final int TIMEOUT_MS = 10_000;

	/**
	 * Returns the page's HTML as text.
	 *
	 * @throws IOException if the page can't be reached or answers with an error
	 */
	public String fetch(String url) throws IOException {
		return Jsoup.connect(url).timeout(TIMEOUT_MS).get().outerHtml();
	}

}
