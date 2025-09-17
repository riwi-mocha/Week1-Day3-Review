import java.util.Scanner;

public class While {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        boolean pass = false;
        boolean palindromeNumber = true;
        String reversedNumber = "";
        String stringNumber;
        do {

            System.out.print("Ingrese un numero entero positivo: ");
            stringNumber = scanner.nextLine();

            // verifing that the string is a number
            int numberInt;
            try {
                numberInt = Integer.parseInt(stringNumber);
            } catch (NumberFormatException e) {
                System.out.println("Error, numero entero positivo no valido");
                pass = false;
                continue;
            }

            if (numberInt < 0) {
                System.out.println("Error, tiene que ser un numero entero positivo");
                ;
                continue;
            }

            int reversedIndex = stringNumber.length() - 1;
            reversedNumber = "";
            for (int i = 0; i < stringNumber.length(); i++) {
                reversedNumber += stringNumber.charAt(reversedIndex);
                if (palindromeNumber) {
                    if (stringNumber.charAt(i) != stringNumber.charAt(reversedIndex)) {
                        palindromeNumber = false;
                        pass = true;
                    }
                }

                reversedIndex--;
            }
            pass = true;

        } while (!pass);

        System.out.println("Numero normal: " + stringNumber);
        System.out.println("Numero invertido: " + reversedNumber);
        if (palindromeNumber) {
            System.out.println("Son capicúa");
        } else {
            System.out.println("No son capicúa");
        }

        scanner.close();

    }
}
