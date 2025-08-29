import java.util.LinkedList;
import java.util.Queue;

public class PrinterQueueDemo {


    private static final Queue<String> queue = new LinkedList<>();
    private static boolean finished = false;


    static class Printer extends Thread {
        private final int id;

        public Printer(int id) {
            this.id = id;
        }

        @Override
        public void run() {
            while (true) {
                String message;

                synchronized (queue) {
                    while (queue.isEmpty() && !finished) {
                        try {
                            queue.wait(); 
                        } catch (InterruptedException e) {
                            return;
                        }
                    }

                    if (queue.isEmpty() && finished) {
                        break; 
                    }

                    message = queue.poll();
                }

                if (message != null && !message.isEmpty()) {
                    String formatted = message.substring(0, 1).toUpperCase() + message.substring(1);
                    System.out.println("Printer " + id + ": " + formatted + " (length: " + message.length() + ")");
                }
            }
        }
    }

    
    static class Sender extends Thread {
        private final String[] messages;

        public Sender(String[] messages) {
            this.messages = messages;
        }

        @Override
        public void run() {
            for (String msg : messages) {
                synchronized (queue) {
                    queue.add(msg);
                    queue.notifyAll();
                }
                try {
                    Thread.sleep(300); 
                } catch (InterruptedException ignored) {}
            }

            synchronized (queue) {
                finished = true;
                queue.notifyAll(); 
            }
        }
    }

    public static void main(String[] args) {
        String[] messages = {
            "hello everyone!",
            "java multithreading",
            "printer queue test",
            "goodbye"
        };

        Printer p1 = new Printer(1);
        Printer p2 = new Printer(2);
        Sender sender = new Sender(messages);

        p1.start();
        p2.start();
        sender.start();

        try {
            sender.join();
            p1.join();
            p2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("All messages printed. Program finished.");
    }
}
