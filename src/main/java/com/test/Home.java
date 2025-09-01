package com.test;

public class Home {
    //properties, instance variables
    private int noOfRooms;//0
    private String address;//null
    private String owner; //null


    //overloaded constructors
    //without parameter
    public Home() {
        this.noOfRooms = 0;
        this.address = " ";
        this.owner = " ";
    }

    //with arguments
    public Home(int noOfRooms, String address, String owner) {
        this.noOfRooms = noOfRooms;  
        this.address = address;
        this.owner = owner;
    }

    public Home(int noOfRooms, String address) {
        this.noOfRooms = noOfRooms;
        this.address = address;
    }


//setXXX - setter , mutators
    public void setNoOfRooms(int noOfRooms) {
        this.noOfRooms = noOfRooms;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public int getNoOfRooms() {
        return noOfRooms;
    }

    //getXXX - getters or accessors
    public String getAddress() {
        return address;
    }

    public String getOwner() {
        return owner;
    }

    public void printHomeGreetingMessage(String homeName) {
        System.out.println("Welcome to our home " + homeName);
    }
     public static void display(){
         Home home = new Home();
         System.out.println(home);
         System.out.println("NoOfRooms:" + home.getNoOfRooms());
         System.out.println("Address:"+home.getAddress());
         System.out.println("Owner:" + home.getOwner());
         home.setOwner("Murali");
         System.out.println("Owner:" + home.getOwner());
         home.printHomeGreetingMessage("Home 1");
         Home home2 = new Home(10, "123 Main Street", "Divyasri");
         System.out.println(home2);
         System.out.println("NoOfRooms:" + home2.getNoOfRooms());
         System.out.println("Address:"+home2.getAddress());
         System.out.println("Owner:" + home2.getOwner());
         home2.printHomeGreetingMessage("Home 2");
         Home home3 = home2;
         System.out.println(home3);
     }



    public static void main(String[] args) {
       display();
    }
}
