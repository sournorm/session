package src;

public class Card {

    private String element; // види : 🔥, 💧, 🌍, 💨
    private String rank;
    private int value;     // це очки

    public Card(String element, String rank, int value) {
        this.element = element;
        this.rank = rank;
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }

    public String getRank() {
        return this.rank;
    }

    @Override
    public String toString() {
        return String.format("[%s %s]", this.rank, this.element);
    }
}