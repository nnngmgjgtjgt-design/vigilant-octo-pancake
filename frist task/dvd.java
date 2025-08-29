import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;

public class TextProcessingWithExecutor {
    public static void main(String[] args) {
        String text = "Hello I am A. Contact me at abc123@mail.com or call 555-123-4567. "
                    + "My friend B has another email: test@gmail.com and his phone is (111) 222-3333.";

        ExecutorService executor = Executors.newFixedThreadPool(3);

        
        Callable<List<String>> shortNamesTask = () -> {
            List<String> shortNames = new ArrayList<>();
            for (String word : text.split("\\s+")) {
                if (word.matches("[A-Z][a-zA-Z]*") && word.length() < 2) {
                    shortNames.add(word);
                }
            }
            return shortNames;
        };

        Callable<String> emailTask = () -> {
            Pattern emailPattern = Pattern.compile("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-z]{2,}");
            Matcher matcher = emailPattern.matcher(text);
            return matcher.replaceAll("[EMAIL_HIDDEN]");
        };

        Callable<List<String>> phoneTask = () -> {
            List<String> phones = new ArrayList<>();
            Pattern phonePattern = Pattern.compile("\\b(?:\\(\\d{3}\\)\\s?|\\d{3}-)\\d{3}-\\d{4}\\b");
            Matcher matcher = phonePattern.matcher(text);
            while (matcher.find()) {
                phones.add(matcher.group());
            }
            return phones;
        };

        try {
            Future<List<String>> shortNamesFuture = executor.submit(shortNamesTask);
            Future<String> processedTextFuture = executor.submit(emailTask);
            Future<List<String>> phonesFuture = executor.submit(phoneTask);

            List<String> shortNames = shortNamesFuture.get();
            String processedText = processedTextFuture.get();
            List<String> phones = phonesFuture.get();

            System.out.println("Processed Text: " + processedText);
            System.out.println("Short Names (<2 chars): " + shortNames);
            System.out.println("Phone Numbers: " + phones);

        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        } finally {
            executor.shutdown();
        }
    }
}
