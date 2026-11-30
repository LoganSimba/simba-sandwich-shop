package com.pluralsight.models;

public abstract class Topping {
    //attributes for the topping class
    private String name;
    private boolean extra;
    //constructor for topping
    public Topping(String name, boolean extra) {
        this.name = name;
        this.extra = extra;
    }
    //gettors and settors
    public String getName() {
        return name;
    }

    public boolean isExtra() {
        return extra;
    }

    public void setExtra(boolean extra) {
        this.extra = extra;
    }

    //each subclass gets the base price depending on the inch of the bread
    public abstract double getBasePrice();
    //tostring method for readability
    @Override
    public String toString() {
        if (extra) {//if they want extra return the message to let them know they chose extra
            return name + " (extra)";
        } else {//if no extra just return the name
            return name;
        }
    }

}
