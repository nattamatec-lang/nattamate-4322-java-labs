package chaibanjongwat.nattamate.lab2;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class SavingsCalculator{

    public static void main(String[] args) {
        if(args.length == 3){
            String money = args[0];
            String rate = args[1];
            String year = args[2];
            Double m = Double.parseDouble(money);
            Double r = Double.parseDouble(rate);
            int y = Integer.parseInt(year);
            Double x = (1+r/100);
            Double z = Math.pow(x,y);
            Double a = (m*z);
            BigDecimal p = new BigDecimal(Double.toString(m));
            BigDecimal s = new BigDecimal(Double.toString(a));
            p = p.setScale(2, RoundingMode.HALF_UP);
            s = s.setScale(2, RoundingMode.HALF_UP);
            if(r >= 0 && y >= 0){
                System.out.println("Principal: " + p + " Bath");
                System.out.println("Amount after 3 years: " + s + " Bath");
            }
            else{System.err.println("Error: The principal, rate, and years must not be negative");}
        }
        else{System.err.println("Error: Invalid number of arguments. Please provide exactly three arguments");
            System.exit(1);}
    }
}