package com.ipl.test;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.ipl.dao.PlayerDaoImpl;
import com.ipl.pojo.Player;

public class Test {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PlayerDaoImpl pd = new PlayerDaoImpl();

        // Team squad
        List<Player> team = new ArrayList<>();

        while (true) {

            System.out.println("\n===== IPL Auction App =====");
            System.out.println("1. Add Player");
            System.out.println("2. View Players");
            System.out.println("3. Highest Bid Player");
            System.out.println("4. Form Team");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

            // ADD PLAYER
            case 1:

                System.out.print("Enter Id: ");
                int id = sc.nextInt();

                System.out.print("Enter Name: ");
                String name = sc.next();

                System.out.print("Enter Role: ");
                String role = sc.next();

                System.out.print("Enter Price: ");
                double price = sc.nextDouble();

                System.out.print("Enter Team: ");
                String playerTeam = sc.next();

                Player p = new Player(
                        id,
                        name,
                        role,
                        price,
                        playerTeam);

                if (pd.save(p))
                {
                    System.out.println(
                            "Player Added Successfully");
                }
                else
                {
                    System.out.println(
                            "Failed To Add Player");
                }

                break;

            // VIEW PLAYERS
            case 2:

                List<Player> players =
                        pd.getAllPlayers();

                if(players.isEmpty())
                {
                    System.out.println(
                            "No Players Found");
                }
                else
                {
                    System.out.println(
                            "\nID\tName\tRole\tPrice\tTeam");

                    for(Player pl : players)
                    {
                        System.out.println(
                                pl.getId()+"\t"+
                                pl.getName()+"\t"+
                                pl.getRole()+"\t"+
                                pl.getPrice()+"\t"+
                                pl.getTeam()
                                );
                    }
                }

                break;

            // HIGHEST BID PLAYER
            case 3:

                List<Player> list =
                        pd.getAllPlayers();

                if(list.isEmpty())
                {
                    System.out.println(
                            "No Players Found");
                    break;
                }

                Player maxPlayer =
                        list.stream()
                        .max((p1,p2)->
                        Double.compare(
                                p1.getPrice(),
                                p2.getPrice()))
                        .orElse(null);

                System.out.println(
                        "\nHighest Bid Player:");

                System.out.println(
                        maxPlayer);

                break;

            // FORM TEAM
            case 4:

                if(team.size()==11)
                {
                    System.out.println(
                            "Team already complete");
                    break;
                }

                System.out.print(
                        "Enter Player Id: ");

                int pid = sc.nextInt();

                Player selected = null;

                for(Player pl :
                    pd.getAllPlayers())
                {
                    if(pl.getId()==pid)
                    {
                        selected=pl;
                        break;
                    }
                }

                if(selected!=null)
                {
                    team.add(selected);

                    System.out.println(
                            selected.getName()
                            +" added to team");

                    System.out.println(
                            "Squad Size : "
                            +team.size()
                            +"/11");
                }

                else
                {
                    System.out.println(
                            "Player not found");
                }

                break;

            // EXIT
            case 5:

                System.out.println(
                        "Exiting Application");

                sc.close();

                System.exit(0);

            default:

                System.out.println(
                        "Invalid Choice");
            }
        }
    }
}