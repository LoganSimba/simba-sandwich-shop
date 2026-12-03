package com.pluralsight.models;

// A pre-made sandwich template. Subclasses add their default toppings.
public abstract class SignatureSandwich extends Sandwich {
    private String signatureName;

    public SignatureSandwich(String signatureName, int size, String bread) {
        super(size, bread);
        this.signatureName = signatureName;
    }

    public String getSignatureName() {
        return signatureName;
    }

    // Show the signature name above the normal sandwich description
    @Override
    public String getDescription() {
        return signatureName + ": " + super.getDescription();
    }
}