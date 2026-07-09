package com.example.csc325mod8;

public class Driver {

    public static void main(String[] args) {

        testFactory("Professional Outfit", new ProfessionalFactory());
        testFactory("Casual Outfit", new CasualFactory());
        testFactory("Party Outfit", new PartyFactory());
    }

    // Driver method that tests each concrete factory.
    // Each factory creates a matching set of top, pants, and shoes.
    public static void testFactory(String outfitName, GarmentFactory factory) {

        System.out.println(outfitName);

        Top top = factory.createTop();
        Pants pants = factory.createPants();
        Shoes shoes = factory.createShoes();

        top.wear();
        pants.wear();
        shoes.wear();

        System.out.println();
    }
}
