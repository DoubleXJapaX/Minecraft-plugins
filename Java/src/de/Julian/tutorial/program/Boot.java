package de.Julian.tutorial.program;

import com.sun.xml.internal.fastinfoset.util.StringArray;

public class Boot {

    public static void main(String[] args) {
        String[] stringArray = new String[] {"Hallo", "Welt"};
        System.out.println(stringArray[0]);
        System.out.println(stringArray[1]);
        stringArray[0] = "Fortnite";
        System.out.println(stringArray[0]);

        int[] integerArray = new int[5];
        integerArray[0] = 67;
        System.out.println(integerArray[0]);
    }
}

