package src;
import java.util.ArrayList;

public abstract class Participant {
    protected ArrayList<Card> hand; // Карти в руках

    public Participant() {
        this.hand = new ArrayList<>();
    }

    public void addCard(Card card) {
        this.hand.add(card);
    }
    
    // Метод для очищення руки перед новим раундом
    public void clearHand() {
        this.hand.clear();
    }
    
    // Метод, щоб отримати всі карти як текст (напр. "[Туз 🔥] [7 💧]")
    public String getHandAsString() {
        StringBuilder sb = new StringBuilder();
        for (Card card : this.hand) {
            sb.append(card.toString()).append(" ");
        }
        return sb.toString();
    }
    

    public int getHandValue() {
        int totalValue = 0;
        int aceCount = 0; 

        for (Card card : this.hand) {
            if (card.getRank().equals("Туз")) {
                aceCount++;
            }
            totalValue += card.getValue();
        }
        
        // ТУТ прописано що коли є Туз (11), робимо його Тузом (1)
        while (totalValue > 21 && aceCount > 0) {
            totalValue -= 10; 
            aceCount--;
        }
        
        return totalValue;
    }
}