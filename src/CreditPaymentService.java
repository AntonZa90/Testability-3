public class CreditPaymentService {
    public double calculate(double sumInRuble, int termInMonth, double interestRateInPercent) {
        double x = interestRateInPercent / 100 / 12; //месячная процентная ставка//
        double paymentInRuble = sumInRuble * x * Math.pow(1 + x, termInMonth) / (Math.pow(1 + x, termInMonth) - 1);
        return paymentInRuble;
    }
}
