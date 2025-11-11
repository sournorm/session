package src;

public class MageDealer extends Dealer {

    public MageDealer() {
        super("Маг"); // Імя
    }

    // якщо Нічия = повернення ставки
    @Override
    public int calculateResult(int playerValue, int dealerValue, int bet) {
        if (playerValue > dealerValue) {
            return bet * 2; // Виграш
        } else if (playerValue == dealerValue) {
            return bet; // Нічия
        } else {
            return 0; // Програш
        }
    }
}
