package fan;

import java.util.ArrayList;
import java.util.Scanner;

public class FanDemo {
    public static void main(String[] args) {
        boolean outerRunning = true;

        ArrayList<Fan> fanArrayList = new ArrayList<>();

        // Create 180 fans and add to list
        for (int i = 1; i <= 180; i++) {
            fanArrayList.add(new Fan());
        }
        //task - report
        // 1.how many fan are switched on and who are they as well
        // 2.how many fan are switched off and who are they as well ;)


        System.out.println("Fan list Size: " + fanArrayList.size());
        Scanner sc = new Scanner(System.in); // Scanner should be declared once

        while (outerRunning) {
            System.out.println("\nSelect Fan number to operate (1 to 180):");
            int fanNumber = sc.nextInt();

            // Validation
            if (fanNumber < 1 || fanNumber > 180) {
                System.out.println("Invalid fan number. Try again.");
                continue;
            }

            int index = fanNumber - 1;
            Fan cFan = fanArrayList.get(index);

            // Reset for each fan
            boolean running = true;

            while (running) {
                System.out.println("\n**--- CONGRATULATIONS! Now Fan Number: " + fanNumber + " can be operated :) ---**\n");
                System.out.println("Please select any one option either 1/2/3/4/5:");
                System.out.println("1. Switch On the Fan");
                System.out.println("2. Switch Off the Fan");
                System.out.println("3. Increase the Fan Speed");
                System.out.println("4. Decrease the Fan Speed");
                System.out.println("5. Exit Fan Operation");
                System.out.println("6. number of fans switched on");
                System.out.println("7. number of fans switched off");
                System.out.print("Please select your option: ");
                int choice = sc.nextInt();
                int countOn=0;
                int countOff=0;


                switch (choice) {
                    case 1 -> {
                        countOn++;
                        cFan.switchOnFan();


                    }
                    case 2 -> {
                        countOff++;
                        cFan.switchOffFan();

                    }
                    case 3 -> {

                        cFan.increase();
                        System.out.println("Fan is now ON and increased speed to: " + cFan.speeds);

                    }
                    case 4 -> {
                        cFan.decrease();
                        System.out.println("Fan is now ON and decreased speed to: " + cFan.speeds);
                    }
                    case 5 -> {
                        running = false;
                        System.out.println("Fan number " + fanNumber + " operation completed.");
                    }
                    case 6 ->{
                        System.out.println("the number of fans Switched on "+countOn);
                    }
                    case 7 -> {
                        System.out.println("the number of fans Switched off"+countOff);
                    }
                    default -> System.out.println("Invalid option. Try again.");
                }
            }

            // Ask if the user wants to operate another fan
            System.out.print("\nDo you want to operate another fan? (yes/no): ");
            sc.nextLine(); // consume leftover newline
            String again = sc.nextLine();
            if (!again.equalsIgnoreCase("yes")) {
                outerRunning = false;
                System.out.println("Thank you for using Fan Control System!");
            }
        }

        sc.close(); // Always good to close scanner
    }
}
