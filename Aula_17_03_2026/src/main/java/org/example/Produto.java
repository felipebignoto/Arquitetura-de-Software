package org.example;

public class Produto {

    private Produto(){};
    private static Produto instance = new Produto();
    public static Produto getInstance(){return instance;};

    private  String name;
    public static int idade;

    public String getName()
    {
        return name;    }

    public int getIdade()
    {
        return 4;
    }
}

