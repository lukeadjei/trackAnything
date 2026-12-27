# Decisions

## 2026-12-27: Fetching and extracting are separate classes
- **Choice:** `PageFetcher` turns a URL into HTML text. `ValueExtractor` turns HTML text and a selector into a value.
- **Alternative:** one class that does both, which would parse the page only once.
- **Why:** a headless browser fetcher can be added later without touching extraction, the AI step needs the HTML text too, and extraction can be tested without the internet.
- **Cost:** each check parses the page twice. Not measured yet; look at it in Step 11 (measure).
