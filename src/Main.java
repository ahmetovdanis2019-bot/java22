public class Main {
    public static void main(String[] args) {

        double initialbalance = 100;
        double replenishment = 1500;
        double bonus = 0;


        if (replenishment > 1100) {
            bonus = replenishment / 100;
        }
        double finalbalance = initialbalance + replenishment + bonus;

        System.out.println("Поздравляю! За ваш билет начислено: " + bonus + "бонусных миль");
    }
}