package com.klu.slts.model;

public class Team {
	
    private String teamId;
    private String name;
    
    public Team() {}
    public Team(String teamId, String name) {
        this.teamId = teamId;
        this.name = name;
    }

    public String getTeamId() {return teamId;}
    public String getName() {return name;}
    public String toString() {return teamId + " -- " + name;}
	
}