package com.klu.slts.model;

public class Match {
	
	    private String homeTeam;
	    private String awayTeam;
	    private int homeGoals;
	    private int awayGoals;

	    public Match() {}					
	    public Match(String homeTeam, String awayTeam, int homeGoals, int awayGoals) {
	        this.homeTeam = homeTeam;
	        this.awayTeam = awayTeam;
	        this.homeGoals = homeGoals;
	        this.awayGoals = awayGoals;
	    }

	    public String getHomeTeam() { return homeTeam; }
	    public String getAwayTeam() { return awayTeam; }
	    public int getHomeGoals() { return homeGoals; }
	    public int getAwayGoals() { return awayGoals; }

	 
	    public String toString() {
	        return homeTeam + " " + homeGoals + " - " + awayGoals + "" + awayTeam;
	    }
	}