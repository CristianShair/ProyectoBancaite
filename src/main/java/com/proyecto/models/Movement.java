package com.proyecto.models;

public class Movement {
    private int id_M;
    private int id;
    private int id2;
    private String accNumber;
    private String concept;
    private int ammount;
    private String date;

    public Movement(int ammount, String concept, String date){
        this.ammount = ammount;
        this.concept = concept;
        this.date = date;
    }

    public Movement(String accNumber, int ammount, String date){
        this.accNumber = accNumber;
        this.ammount = ammount;
        this.date = date;
    }

    public Movement(int id, int id2, String accNumber, int ammount, String date){
        this.id = id;
        this.id2 = id2;
        this.accNumber = accNumber;
        this.ammount = ammount;
        this.date = date;
    }

    public Movement(int id_M, int id, int id2, String accNumber, String concept, int ammount, String date){
        this.id_M = id_M;
        this.id = id;
        this.id2 = id2;
        this.accNumber = accNumber;
        this.concept = concept;
        this.ammount = ammount;
        this.date = date;
    }

    public int getId(){
        return this.id;
    }

    public int getSecondId(){
        return this.id2;
    }

    public String getAccNumber(){
        return this.accNumber;
    }

    public String getConcept(){
        return this.concept;
    }

    public String getDate(){
        return this.date;
    }

    public int getAmmount(){
        return this.ammount;
    }
}
