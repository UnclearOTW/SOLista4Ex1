package view;

public class ThreadID extends Thread {

    @Override
    public void run() {
        
        long id = getId();
        System.out.println("Thread ID: " + id);
    }

    public static void main(String[] args) {
       
        for (int i = 0; i < 5; i++) {
        	ThreadID t = new ThreadID();
            t.start();
        }
    }
}
