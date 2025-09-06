package com.QuoteApi.Service;

import java.util.List;
import java.util.Random;

import org.springframework.stereotype.Service;

@Service
public class QuoteService {
	private static final List<String> QUOTES = List.of(
	        "The only way to do great work is to love what you do. - Steve Jobs",
	        "Whether you think you can or you think you can’t, you’re right. - Henry Ford",
	        "Success is not final, failure is not fatal: it is the courage to continue that counts. - Winston Churchill",
	        "It always seems impossible until it’s done. - Nelson Mandela",
	        "Do what you can, with what you have, where you are. - Theodore Roosevelt",
	        "Success is not final, failure is not fatal: It is the courage to continue that counts. – Winston Churchill ",
	        "Believe you can and you are halfway there. - Theodore Roosevelt "
	    );

	    private final Random rnd = new Random();

	    public String getRandomQuote() {
	        return QUOTES.get(rnd.nextInt(QUOTES.size()));
	    }

}
