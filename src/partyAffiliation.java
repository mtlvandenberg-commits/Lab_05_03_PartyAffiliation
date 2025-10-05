import java.util.Scanner;

void main() {
    Scanner in = new Scanner(System.in);
    String choice = "";
    String trash = "";

    System.out.println("Please choose your party affiliation:");
    System.out.println("D - Democrat");
    System.out.println("R - Republican");
    System.out.println("I - Independent");
    System.out.print("Enter your choice (D/R/I): ");
    if  (in.hasNextLine()) {
        choice = in.nextLine();
        if (choice.equals("D")) {
            System.out.println("You get a Democratic Donkey.");
        } else if (choice.equals("R")) {
            System.out.println("You get a Republican Elephant.");
        } else if (choice.equals("I")) {
            System.out.println("You get an Independent Person.");
        } else {
            System.out.println("You get an Other symbol.");
        }
    }else {
        trash = in.nextLine();
        System.out.println("You entered an incorrect month value " + trash);
        System.out.println("Run the program again and enter a valid month (1 - 12)");
        in.close();
    }
}


