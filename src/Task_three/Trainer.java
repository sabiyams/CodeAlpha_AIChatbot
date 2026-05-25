package Task_three;
import java.util.*;
public class Trainer {
	 // HashMap — question keyword → answer
    HashMap<String, String> faqs = new HashMap<>();
 
    // Constructor — all FAQs stored here
    public Trainer() {
 
        // ── Greetings ──────────────────────────────
        faqs.put("hello",           "Hi there! 👋 How can I help you?");
        faqs.put("hi",              "Hey! 😊 What can I do for you?");
        faqs.put("hey",             "Hello! How can I assist you today?");
        faqs.put("good morning",    "Good Morning! ☀️ Hope you have a great day!");
        faqs.put("good night",      "Good Night! 🌙 Sleep well!");
 
        // ── Bot Info ───────────────────────────────
        faqs.put("your name",       "I am JavaBot 🤖 — your Java assistant!");
        faqs.put("who are you",     "I am JavaBot, created to help you learn Java!");
        faqs.put("who made you",    "I was built by a Java developer! 💻");
        faqs.put("how are you",     "I am just a bot, but I am doing great! 😄");
 
        // ── Java Questions ─────────────────────────
        faqs.put("what is java",    "Java is an object-oriented programming language used to build apps, websites, and more!");
        faqs.put("what is oop",     "OOP stands for Object Oriented Programming — it uses classes and objects!");
        faqs.put("what is class",   "A class is a blueprint for creating objects in Java!");
        faqs.put("what is object",  "An object is an instance of a class!");
        faqs.put("what is method",  "A method is a block of code that performs a specific task!");
        faqs.put("what is array",   "An array is a collection of elements of the same type stored together!");
        faqs.put("what is loop",    "A loop repeats a block of code multiple times — for, while, do-while!");
        faqs.put("what is string",  "String is a sequence of characters in Java. Ex: \"Hello World\"");
        faqs.put("what is inheritance", "Inheritance allows a class to use properties of another class using extends!");
        faqs.put("what is polymorphism","Polymorphism means one method can behave differently based on the object!");
        faqs.put("what is encapsulation","Encapsulation hides data using private variables and public getters/setters!");
        faqs.put("what is abstraction","Abstraction hides complex logic and shows only what is necessary!");
 
        // ── General Questions ──────────────────────
        faqs.put("help",            "I can answer questions about Java, OOP, and programming! Just ask 😊");
        faqs.put("what can you do", "I can answer Java questions, greet you, and help you learn!");
        faqs.put("tell me a joke",  "Why do Java developers wear glasses? Because they don't C# 😂");
 
        // ── Goodbye ────────────────────────────────
        faqs.put("bye",             "Goodbye! 👋 Happy Coding!");
        faqs.put("goodbye",         "See you later! Keep coding! 💻");
        faqs.put("exit",            "Exiting chat... Bye! 😊");
    }
 
    // return all FAQs — Bot.java use చేస్తుంది
    public HashMap<String, String> getFaqs() {
        return faqs;
    }
}
