package src;

import java.util.ArrayList;
import java.util.Collections;

public class Deck {

    private ArrayList<Card> cards;

    public Deck() {
        this.cards = new ArrayList<>();
        String[] elements = {"🔥", "💧", "🌍", "💨"};
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10",
            "Валет", "Дама", "Король", "Туз"};

        for (String element : elements) {
            for (String rank : ranks) {
                int value;
                if (rank.equals("Валет") || rank.equals("Дама") || rank.equals("Король")) {
                    value = 10;
                } else if (rank.equals("Туз")) {
                    value = 11; // Тут прописав що туз на початку 11
                } else {
                    value = Integer.parseInt(rank);
                }
                this.cards.add(new Card(element, rank, value));
            }
        }
    }

    public void shuffle() {
        Collections.shuffle(this.cards);
    }

    public Card dealCard() {
        return this.cards.remove(0);
    }
}