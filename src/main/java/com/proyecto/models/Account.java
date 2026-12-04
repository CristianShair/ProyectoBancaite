package com.proyecto.models;

public class Account {
    private int id;
    private String name;
    private String surname;
    private int age;
    private String email;
    private String password;
    private String phoneNumber;
    private int accNumber;
    private int balance;


    public Account(String name, String surname, int age, String email, String password, String phoneNumber){
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.email = email;
        this.password = password;
        this.phoneNumber = phoneNumber;

        this.accNumber = Integer.parseInt(String.format("%d%d%d%d%d", ((int) name.charAt(0)), ((int) name.charAt(1)), ((int) surname.charAt(0)), ((int) surname.charAt(1)), Integer.parseInt(phoneNumber.substring(5, 9))));
    }

    public Account(int id, String name, String surname, int age, String email, String password, String phoneNumber, int AccountNumber, int balance){
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.email = email;
        this.password = password;
        this.phoneNumber = phoneNumber;
        this.accNumber = AccountNumber;
        this.balance = balance;
    }

    public String getName(){
        return this.name;
    }

    public void setName(String s){
        this.name = s;
    }

    public String getSurname(){
        return this.surname;
    }

    public void setSurname(String s){
        this.surname = s;
    }

    public int getAge(){
        return this.age;
    }

    public void setAge(int i){
        this.age = i;
    }

    public String getEmail(){
        return this.email;
    }

    public void setEmail(String s){
        this.email = s;
    }

    public String getPassword(){
        return this.password;
    }

    public void setPassword(String s){
        this.password = s;
    }

    public String getPNumber(){
        return this.phoneNumber;
    }

    public void setPNumber(String s){
        this.phoneNumber = s;
    }

    public int getAccNumber(){
        return this.accNumber;
    }
}
