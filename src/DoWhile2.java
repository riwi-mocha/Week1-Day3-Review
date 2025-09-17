import java.util.Scanner;

public class DoWhile2 {
    
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        int randomNumber = (int)(Math.random() * 100) + 1;
        boolean pass = false;
        String numberString;

        System.out.println("Intento adivinar el número entre 1 y 100.");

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

            if(numberCasted==randomNumber){
                System.out.println("¡Felicidades! ¡Has adivinado el número!");
                pass=true;
                continue;
            } 

            if(Math.abs(numberCasted-randomNumber)<=5){
                System.out.println("¡Muy cerca!");
            }

        }while(!pass);

    }

}
