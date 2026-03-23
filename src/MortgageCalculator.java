import java.text.NumberFormat;

public class MortgageCalculator {
    static void main(String[] args){
       final byte MONTHS_IN_YEAR = 12;
       final byte PERCENT = 100;

       int principal = Integer.parseInt(IO.readln("principal: "));

       float annualInterest = Float.parseFloat(IO.readln("Annual Interest Rate: "));

       float monthlyInterest = annualInterest / PERCENT / MONTHS_IN_YEAR;

       byte years = Byte.parseByte(IO.readln("Period (Years): "));
       int numberOfPayments = years * MONTHS_IN_YEAR;

       double mortgage = principal * (monthlyInterest * Math.pow(1 + monthlyInterest,numberOfPayments)) / (Math.pow(1 + monthlyInterest, numberOfPayments) -1);

       String mortgageFormatted = NumberFormat.getCurrencyInstance().format(mortgage);
       IO.println("Mortgage: " + mortgageFormatted);



    }
}

