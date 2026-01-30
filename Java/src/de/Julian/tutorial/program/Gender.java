package de.Julian.tutorial.program;

public enum Gender {

    MALE("Männlich"),
    FEMALE("Weiblich");

     private Gender(String translation) {
         this.translation = translation;
    }

    private String translation;

    public String getTranslation() {
        return translation;
    }
}
