package com.mmcoe.auction;

import java.util.List;

public class Team {

    private String teamName;
    private double purse;
    private List<Player> squad;

    public Team(String teamName, double purse, List<Player> squad) {
        this.teamName = teamName;
        this.purse = purse;
        this.squad = squad;
    }

    public boolean buyPlayer(Player player, double bid) {

        if (bid <= purse) {
            purse -= bid;
            squad.add(player);

            System.out.println(player.getName() + 
                    " bought by " + teamName);

            return true;
        }

        return false;
    }

    @Override
    public String toString() {
        return "Team [teamName=" + teamName +
                ", purse=" + purse +
                ", squad=" + squad + "]";
    }
}