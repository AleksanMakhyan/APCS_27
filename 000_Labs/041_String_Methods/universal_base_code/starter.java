import java.util.Scanner;

class starter {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your first and last name: ");
        String fullName = sc.nextLine().trim();

        int space = fullName.indexOf(" ");
        String lastName = fullName.substring(space + 1);

        System.out.println(lastName);
        sc.close();
    }
}