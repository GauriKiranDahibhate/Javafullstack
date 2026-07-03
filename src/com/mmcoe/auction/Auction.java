package com.mmcoe.auction;

import java.util.ArrayList;

public class Auction {

    private ArrayList<Player> players;
    private ArrayList<Team> teams;

    public Auction() {

        players = new ArrayList<>();
        teams = new ArrayList<>();

        // Players
        players.add(new Player("Virat Kohli", "Batsman"));
        players.add(new Player("Jasprit Bumrah", "Bowler"));
        players.add(new Player("Rohit Sharma", "Batsman"));
        players.add(new Player("Hardik Pandya", "All-Rounder"));

        // Teams
        teams.add(new Team("CSK",20,new ArrayList<Player>()));
        teams.add(new Team("MI",20,new ArrayList<Player>()));
        teams.add(new Team("RCB",20,new ArrayList<Player>()));
    }

    public void startAuction() {

        for(Player p : players) {
            System.out.println(p);
        }

        System.out.println("\nTeams:");

        for(Team t : teams) {
            System.out.println(t);
        }
    }

    public static void main(String[] args) {

        Auction a = new Auction();
        a.startAuction();
    }
}