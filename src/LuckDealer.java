package src;

public class LuckDealer extends Dealer {

    public LuckDealer() {
        super("Пані Удача");
    }

    // Пані Удача: якщо Нічия = виграш
    @Override
    public int calculateResult(int playerValue, int dealerValue, int bet) {
        if (playerValue >= dealerValue) {
            // Виграш, якщо в тебе більше АБО стільки ж очок (нічия = виграш)
            return bet * 2; 
        } else {
            return 0; // Програш
        }
    }
}