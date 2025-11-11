package src;

public class Player extends Participant { // Participant = Гравець це все від Учасника
    private int balance;

    public Player(int initialBalance) {
        super(); // Створюємо руку
        this.balance = initialBalance;
    }

    public int getBalance() {
        return this.balance;
    }

    public void makeBet(int amount) {
        this.balance -= amount;
    }
    
    public void winBet(int amount) {
        this.balance += amount;
    }
}