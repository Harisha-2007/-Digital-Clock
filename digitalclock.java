import java.text.SimpleDateFormat;
import java.util.Date;

public class digitalclock extends Thread {

    public void run() {
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");

        while (true) {
            Date date = new Date();
            System.out.print("\rCurrent Time: " + sdf.format(date));

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted.");
            }
        }
    }

    public static void main(String[] args) {
        digitalclock clock = new digitalclock();
        clock.start();
    }
}