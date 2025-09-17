import java.util.Scanner;

public class DoWhile1 {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        boolean pass = false;
        String numberString;
        do{

            System.out.print("Ingrese un numero: ");
            numberString = scanner.nextLine();

            int numberCasted;

            try {
                numberCasted = Integer.parseInt(numberString);
            } catch (NumberFormatException e){
                System.out.println("Error, numero no valido");
                continue;
            }

            if(numberCasted==0){
                pass=true;
            }

        }while(!pass);

        System.out.println("Saliendo...");
    }
}
