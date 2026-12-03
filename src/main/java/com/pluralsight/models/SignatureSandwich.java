package com.pluralsight.models;

//a premade sandwich their default toppings.
public abstract class SignatureSandwich extends Sandwich {
    private String signatureName;
    //constructor for the signature sandwich
    public SignatureSandwich(String signatureName, int size, String bread) {
        super(size, bread);
        this.signatureName = signatureName;
    }

    public String getSignatureName() {
        return signatureName;
    }

    //Show the signature name above the normal sandwich description
    @Override
    public String getDescription() {
        return signatureName + ": " + super.getDescription();
    }
}