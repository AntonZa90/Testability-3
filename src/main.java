public class main {
    public static void main(String[] args) {
        CreditPaymentService service = new CreditPaymentService();
        double paymentInRuble1 = service.calculate(1000000, 12, 9.99);
        System.out.println("Ежемесячный платеж за 1 год: " + (int) paymentInRuble1 + "руб.");

        double paymentInRuble2 = service.calculate(1000000, 24, 9.99);
        System.out.println("Ежемесячный платеж за 2 год: " + (int) paymentInRuble2 + "руб.");

        double paymentInRuble3 = service.calculate(1000000, 36, 9.99);
        System.out.println("Ежемесячный платеж за 3 год: " + (int) paymentInRuble3 + "руб.");
    }
}
