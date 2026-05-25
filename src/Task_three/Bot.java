package Task_three;
import java.util.*;
public class Bot {
	 HashMap<String, String> faqs;
	 
	    public Bot() {
	        Trainer trainer = new Trainer();
	        faqs = trainer.getFaqs();
	    }
	 
	    // Main method 
	    public String getResponse(String userInput) {
	 
	        // ── NLP Step 1: lowercase + trim ──────────
	        String cleaned = userInput.toLowerCase().trim();
	 
	        // ── NLP Step 2: empty check ────────────────
	        if (cleaned.isEmpty()) {
	            return "Please type something! 😊";
	        }
	 
	        // ── NLP Step 3: exact match first ─────────
	        if (faqs.containsKey(cleaned)) {
	            return faqs.get(cleaned);
	        }
	 
	        // ── NLP Step 4: keyword search ────────────
	        for (String keyword : faqs.keySet()) {
	            if (cleaned.contains(keyword)) {
	                return faqs.get(keyword);
	            }
	        }
	 
	        // ── NLP Step 5: no match found ─────────────
	        return "Sorry, I did not understand that 🤔 Type 'help' to see what I can do!";
	    }
}
