# Decisions

## 2026-12-27: Fetching and extracting are separate classes
- **Choice:** `PageFetcher` turns a URL into HTML text. `ValueExtractor` turns HTML text and a selector into a value.
- **Alternative:** one class that does both, which would parse the page only once.
- **Why:** a headless browser fetcher can be added later without touching extraction, the AI step needs the HTML text too, and extraction can be tested without the internet.
- **Cost:** each check parses the page twice. Not measured yet; look at it in Step 11 (measure).

## 2026-12-28: Unreadable numbers are errors
- **Choice:** a below or above check fails with an error when it can't read a number. Numbers are read in the `1,299.00` style, and clearly different styles such as `51,77` or `1.299,00` are rejected.
- **Alternative:** treat an unreadable value as "condition not met", or guess the number format.
- **Why:** a silent "not met" would hide a broken tracker, and a wrong guess could send a false alert. The error can later be saved in `check_history`.
- **Limit:** `1.299` is read as 1.299, even on sites where it means 1299. Text with several numbers uses the first readable one.
