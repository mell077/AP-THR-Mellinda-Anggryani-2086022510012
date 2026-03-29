package Question2;

import java.util.*;

public class Main2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Name Character:");
        System.out.println("1. Josuke (Expose nama berawalan K)");
        System.out.println("2. Jotaro (Expose nama dengan panjang <= 3)");
        System.out.println("3. Okuyasu (Expose nama dengan huruf double berurutan)");
        System.out.println("4. Koichi (Expose nama dengan >= 3 vokal)");
        System.out.println("5. Rohan (Expose nama yang palindrome)");

        System.out.print("Masukkan nama karakter: ");
        String characterName = sc.nextLine();

        System.out.print("Masukkan nama tersangka (pisah spasi): ");
        String[] input = sc.nextLine().split(" ");

        List<String> result = new ArrayList<>();

        for (String name : input) {

            if (characterName.equals("Jotaro")) {
                if (name.length() <= 3) result.add(name);
            }

            else if (characterName.equals("Okuyasu")) {
                for (int i = 0; i < name.length() - 1; i++) {
                    if (name.charAt(i) == name.charAt(i + 1)) {
                        result.add(name);
                        break;
                    }
                }
            }

            else if (characterName.equals("Koichi")) {
                int count = 0;
                for (char c : name.toLowerCase().toCharArray()) {
                    if ("aeiou".indexOf(c) >= 0) count++;
                }
                if (count >= 3) result.add(name);
            }

            else if (characterName.equals("Rohan")) {
                String rev = new StringBuilder(name.toLowerCase()).reverse().toString();
                if (rev.equals(name.toLowerCase())) result.add(name);
            }

            else if (characterName.equals("Josuke")) {
                if (name.toLowerCase().startsWith("k")) result.add(name);
            }
        }

        if (result.isEmpty()) {
            System.out.println(characterName + " exposed no one.");
            System.out.println("Arrested: []");
        } else {
            System.out.println(characterName + " exposed someone!");
            System.out.println("Arrested: " + result);
        }

        sc.close();
    }
}