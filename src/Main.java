import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CurrencyConverter converter = new CurrencyConverter();

        while (true) {
            System.out.println("Entrer la devise à convertir (USD, EUR,JPY, FCA) ecrire exit pour quiter");
            String fromCurrency = scanner.nextLine().toUpperCase();
            if (fromCurrency.equals("EXIT")) {
                System.out.println("Au Revoir");
                break;
            }
            System.out.println("Entrer la devise de conversion (USD, EUR,JPY, FCA)");
            String toCurrency = scanner.nextLine().toUpperCase();
            System.out.println("Enter the amount");
            String amountStr = scanner.nextLine();

            //exe
            try{
                Double amount = Double.parseDouble(amountStr);
                Double result = converter.convert(fromCurrency, toCurrency, amount);
                System.out.println("Resultat : "+ result + " "+ toCurrency);
            }catch (NumberFormatException e){
                System.out.println("invalid entry, please enter a valid number");
            }catch (UnknownExchangeRateException e){
                System.out.println(e.getMessage());
            }
        }
        scanner.close();
    }
}