package de.Julian.tutorial.program;

public class Thief extends Human{

    private int robbedPeople;

    public Thief(String name, int age, String hobby, int robbedPeople, Gender gender) {
        super(name, age, "Dieb", hobby, gender);
        this.robbedPeople = robbedPeople;
    }

    @Override
    public void printInformation() {
        System.out.println(getName() + " ist ein Dieb.");
        System.out.println("Er hat bereits " + robbedPeople + " ausgeraubt");
    }

    public int getRobbedPeople() {
        return robbedPeople;
    }
}
