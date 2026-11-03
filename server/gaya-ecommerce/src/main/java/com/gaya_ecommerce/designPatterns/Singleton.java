package com.gaya_ecommerce.designPatterns;


//lazy initialization for the instance
public final class Singleton {


//    instance
    private static Singleton instance;

//    private constructor
    private Singleton(){
        System.out.println("Singleton object created");
    };
//    initialization method static public
    public static Singleton getInstance(){
        if(instance == null){
            instance = new Singleton();
        };
        return instance;
    }

//    normal do thing method

    public String getMessage(String message){
        return message;
    }
}
