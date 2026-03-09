
/*
This is a simple free soundboard application for anyone to use!!!
This project is a new thing for me so all feedback are welcome! 
Try your best not to pop your eyes!
Thanks and have fun!
*/
import java.util.Scanner;
import java.io.File;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello to Vonnabe's Soundboard!");
        PlaySound playsound = new PlaySound();
        Scanner scanner = new Scanner(System.in);
        String input = "";

        System.out.println("---Soundboard Console---");
        displayAvailableSounds();

        while (!input.equalsIgnoreCase("exit")) {
            System.out.print("\nEnter file name or 'exit' to quit: ");
            input = scanner.nextLine();

            if (!input.equalsIgnoreCase("exit")) {
                playsound.play(input);
            }
        }

        System.out.println("Closing soundboard...");
        scanner.close();

    }

    private static void displayAvailableSounds() {
        File folder = new File("sounds/");
        File[] fileList = folder.listFiles();
        System.out.println("Sounds you can play right now:");
        if (fileList != null) {
            for (File file : fileList) {
                if (file.isFile())
                    System.out.println("- " + file.getName().replace(".wav", ""));
            }
        }
    }
}
