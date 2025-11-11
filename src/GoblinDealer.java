package src;

public class GoblinDealer extends Dealer {

    public GoblinDealer() {
        super("Сварливий Гоблін");
    }

    // Гоблін: якщо Нічия = програш
    @Override
    public int calculateResult(int playerValue, int dealerValue, int bet) {
        if (playerValue > dealerValue) {
            return bet * 2; // Виграш
        } else {
            // Програш, якщо в тебе менше АБО стільки ж очок (нічия = програш)
            return 0; 
        }
    }
}