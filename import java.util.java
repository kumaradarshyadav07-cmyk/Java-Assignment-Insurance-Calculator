import java.util.Scanner;

public class InsurancePremiumCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input
        String buildingType = sc.nextLine(); 
        double amount = sc.nextDouble();    
        int claims = sc.nextInt();           

        double rate = 0;
        double processingCharge = 0;
        double discountRate = 0;

       
        if (buildingType.equalsIgnoreCase("Domestic")) {

          
            if (amount < 100000) {
                rate = 0.003;      
            } else {
                rate = 0.0025; 
            }

            processingCharge = 50;

            
            if (claims == 0) {
                discountRate = 0.10;
            }
        }

        
        else if (buildingType.equalsIgnoreCase("Commercial")) {

            if (amount < 250000) {
                rate = 0.005;   
            } else {
                rate = 0.0075;     
            }

            processingCharge = 80;

      
            if (claims == 0) {
                discountRate = 0.15;   
            }
        }

        
        double basePremium = amount * rate;
        double totalBeforeDiscount = basePremium + processingCharge;
        double finalPremium = totalBeforeDiscount
                - (totalBeforeDiscount * discountRate);

        
        System.out.printf("%.2f", finalPremium);

        sc.close();
    }
}