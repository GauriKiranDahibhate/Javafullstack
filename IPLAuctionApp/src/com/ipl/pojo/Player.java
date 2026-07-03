package com.ipl.pojo;

public class Player {

    // Variables to store player information
    private int id;
    private String name;
    private String role;
    private double price;
    private String team;

    // Constructor
    public Player(int id,
                  String name,
                  String role,
                  double price,
                  String team) {

        this.id = id;
        this.name = name;
        this.role = role;
        this.price = price;
        this.team = team;
    }

    // Getters

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public double getPrice() {
        return price;
    }

    public String getTeam() {
        return team;
    }

    // toString()

    @Override
    public String toString() {

        return id + " "
                + name + " "
                + role + " "
                + price + " "
                + team;
    }
}