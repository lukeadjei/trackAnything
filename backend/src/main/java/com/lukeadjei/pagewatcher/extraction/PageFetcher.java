package com.lukeadjei.pagewatcher.extraction;

import java.io.IOException;

import org.jsoup.Jsoup;
import org.springframework.stereotype.Service;

@Service
public class PageFetcher {

	private static final int TIMEOUT_MS = 10_000;

	public String fetch(String url) throws IOException {
		return Jsoup.connect(url).timeout(TIMEOUT_MS).get().outerHtml();
	}

}
