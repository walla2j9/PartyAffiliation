import java.util.Scanner;
class PartyAffiliation {
    void main() {
        Scanner in = new Scanner(System.in);
        String party = "";
        System.out.print("Please enter your party affiliation (D = Democrat, R = Republican, I = Independent): ");
        party = in.nextLine();
        if (party.equals("D")) {
            System.out.println("You get a Democratic Donkey.");
        } else if (party.equals("R")) {
            System.out.println("You get a Republican Elephant.");
        } else if (party.equals("I")) {
            System.out.println("You get an Independent Person.");
        } else {
            System.out.println("You get an Other Otter."); //hehe
        }
    }
}