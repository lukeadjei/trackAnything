package com.lukeadjei.pagewatcher;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * A simple endpoint for checking that the app is running.
 */
@RestController
public class PingController {

	// GET /api/ping replies with the plain text "pong".
	@GetMapping("/api/ping")
	public String ping() {
		return "pong";
	}

}
