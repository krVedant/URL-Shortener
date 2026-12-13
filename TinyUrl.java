import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class TinyUrl {

	Map<String, String> shortUrlKeyMap = new HashMap();
	Map<String, String> longUrlKeyMap = new HashMap(); // Step 2

	static final String chars = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

	public String encode(String longUrl) {

		// Step 2 // What if longUrl exists?

		if (longUrlKeyMap.containsKey(longUrl)) {
			return longUrlKeyMap.get(longUrl); // O(1)
		}

		// Step 1 // What if longUrl exists?

//		if(shortUrlKeyMap.containsValue(longUrl)) {
//			return shortUrlKeyMap.get(longUrl); // O(n)
//		}

		// Step 0
		String shortUrl = getShortUrl();
		while (shortUrlKeyMap.containsKey(shortUrl)) {
			shortUrl = getShortUrl();
		}
		shortUrlKeyMap.put(shortUrl, longUrl);

		longUrlKeyMap.put(longUrl, shortUrl); // Step 2

		return shortUrl;
	}

	public String decode(String shortUrl) {
		return shortUrlKeyMap.get(shortUrl); // O(1)
	}

	private String getShortUrl() {
		char[] code = new char[6];
		for (int i = 0; i < 7; i++) {
			code[i] = chars.charAt(new Random().nextInt(62));
		}
		return "http://tinyurl.com" + String.valueOf(code);
	}

}
