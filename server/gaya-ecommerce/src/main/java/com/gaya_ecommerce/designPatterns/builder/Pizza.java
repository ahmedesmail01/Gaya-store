package com.gaya_ecommerce.designPatterns.builder;

public class Pizza {

    private final int size;
    private final String crust ;
    private final boolean cheese ;
    private final boolean sauce ;
    private final boolean mashroom ;
    private final int spicy ;

//    private constructor only the builder can create pizza
    private Pizza(Builder b){
        this.size = b.size;
        this.crust = b.crust;
        this.cheese = b.cheese;
        this.sauce = b.sauce;
        this.mashroom = b.mashroom;
        this.spicy = b.spicy;
    }

//    class builder
    public static class Builder{
        private int size;
        private String crust;
        private boolean cheese;
        private boolean sauce;
        private boolean mashroom;
        private int spicy;

        public Builder(int size, String crust){
            this.size = size; // required
            this.crust = crust; // required
        }

    public Builder cheese(boolean value) { this.cheese = value; return this;};
    public Builder sauce(boolean value) { this.sauce = value; return this;};
    public Builder mashroom(boolean value) { this.mashroom = value; return this;};
    public Builder spicy(int value) { this.spicy = value; return this;};

    public Pizza build(){
        if(this.spicy > 3 || this.spicy < 0){
            throw new IllegalStateException("spicy out of range");
        };

        return new Pizza(this);
    }
}


//    toString
    @Override
    public String toString(){
        return "pizza size : " + this.size + " crust : " + this.crust + " cheese : " + this.cheese + " sauce : " + this.sauce + " mashroom : " + this.mashroom + " spicy : " + this.spicy ;
    }
}
