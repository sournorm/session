package src;

public abstract class Dealer extends Participant {
    
    private String name;
    public Dealer(String name) {
        super(); // Створюємо руку
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    // Це спільне правило для ВСІХ дилерів: брати до 17
    public void playTurn(Deck deck) {
        while (this.getHandValue() < 17) {
            System.out.println(this.name + " бере карту...");
            this.addCard(deck.dealCard());
        }
    }
    public abstract int calculateResult(int playerValue, int dealerValue, int bet);
}