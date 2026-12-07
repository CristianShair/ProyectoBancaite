package com.proyecto.models;

import java.security.SecureRandom;
import java.util.Random;

public class Account {
    private int id;
    private String name;
    private String surname;
    private int age;
    private String email;
    private String password;
    private String phoneNumber;
    private String accNumber;
    private int balance;


    public Account(String name, String surname, int age, String email, String password, String phoneNumber){
        Random rand = new SecureRandom();
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.email = email;
        this.password = password;
        this.phoneNumber = phoneNumber;

        this.accNumber = String.format("%d%d%d", (int) this.name.charAt(0), (int) this.surname.charAt(0), rand.nextInt(1000000));
    }

    public Account(int id, String name, String surname, int age, String email, String password){
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.email = email;
        this.password = password;
    }

    public Account(int id, String name, String surname, int age, String email, String password, String phoneNumber, String AccountNumber, int balance){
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

    public void reset(Account acc){
        this.id = acc.getId();
        this.name = acc.getName();
        this.surname = acc.getSurname();
        this.age = acc.getAge();
        this.email = acc.getEmail();
        this.password = acc.getPassword();
        this.phoneNumber = acc.getPNumber();
        this.accNumber = acc.getAccNumber();
        this.balance = acc.getBalance();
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

    public String getAccNumber(){
        return this.accNumber;
    }

    public int getBalance(){
        return this.balance;
    }

    public void setBalance(int newValue){
        this.balance = newValue;
    }

    public int getId(){
        return this.id;
    }

    @Override
    public String toString(){
        return getName() + " " + getSurname() + " $" + getBalance(); 
    }

    public String getData(){
        return String.format("%s %s\nEdad: %d\nNumero de telefono: %s\nCorreo Electrónico: %s\nNumero de cuenta: %s\nContraseña: %s", this.name, this.surname, this.age, this.phoneNumber, this.email, this.accNumber, this.password);
    }
}
