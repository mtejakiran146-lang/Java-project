package com.klu.slts.service;
import com.klu.slts.exception.InvalidFixtureException;
import com.klu.slts.factory.SimulatorFactory;
import com.klu.slts.io.CsvReader;
import com.klu.slts.io.FileWriter;
import com.klu.slts.model.Match;
import com.klu.slts.model.Stats;
import com.klu.slts.model.Team;
import com.klu.slts.simulator.Simulator;
import java.io.IOException;
import java.util.*;

	public class LeagueService {

	private Map<String, Team> teams = new HashMap<>();
	private Map<String, Stats> table = new HashMap<>();
	private List<String[]> fixtures = new ArrayList<>();
	private List<Match> results = new ArrayList<>();
	
	public void loadTeams() throws IOException {
	    List<String[]> rows = CsvReader.read("teams.csv");
	    for (String[] r : rows) {
	        Team t = new Team(r[0], r[1]);
	        teams.put(r[0], t);
	        table.put(r[0], new Stats());
	    }
	    System.out.println("\n===== TEAMS LIST =====");
	    for (Team t : teams.values()) {
	        System.out.println(t.getTeamId() + " - " + t.getName());
	    }
	    System.out.println("Teams Loaded: " + teams.size());
	}
	
	public void loadFixtures() throws IOException {
	    fixtures = CsvReader.read("fixtures.csv");
	    System.out.println("Fixtures Loaded: " + fixtures.size());

	    System.out.println("\n===== FIXTURES LIST =====");
	    for (String[] f : fixtures) {
	        if (f.length >= 2) {
	            System.out.println(f[0].trim() + " vs " + f[1].trim());
	        }
	    }
	    System.out.println("Fixtures Loaded: " + fixtures.size());
	}
	
	public void simulateMatches() throws InvalidFixtureException {
	    Simulator sim = SimulatorFactory.getSimulator("random");
	
	    for (String[] f : fixtures) {
	
	        if (f.length < 2) {
	            System.out.println("Skipping bad fixture line: " + Arrays.toString(f));
	            continue;
	        }
	
	        String home = f[0];
	        String away = f[1];
	
	        if (!teams.containsKey(home) || !teams.containsKey(away)) {
	            throw new InvalidFixtureException("Invalid team in fixture");
	        }
	
	        Match m = sim.simulate(home, away);
	        results.add(m);
	
	        table.get(home).update(m.getHomeGoals(), m.getAwayGoals());
	        table.get(away).update(m.getAwayGoals(), m.getHomeGoals());
	    }
	
	    System.out.println("Matches simulated!");
	}
	
	public void computeStandings() {
	    System.out.println("\n===== LEAGUE TABLE =====");
	
	    List<String> ids = new ArrayList<>(table.keySet());
	
	    ids.sort((a, b) -> {
	        Stats s1 = table.get(a);
	        Stats s2 = table.get(b);
	
	        if (s2.getPoints() != s1.getPoints())
	            return s2.getPoints() - s1.getPoints();
	        if (s2.getGoalDifference() != s1.getGoalDifference())
	            return s2.getGoalDifference() - s1.getGoalDifference();
	        return s2.getGoalsFor() - s1.getGoalsFor();
	    });
	
	    for (String id : ids) {
	        Stats s = table.get(id);
	        System.out.printf("%s  P:%d W:%d D:%d L:%d GF:%d GA:%d GD:%d Pts:%d%n",
	                id, s.getPlayed(), s.getWon(), s.getDrawn(), s.getLost(),
	                s.getGoalsFor(), s.getGoalsAgainst(), s.getGoalDifference(),
	                s.getPoints());
	    }
	}
	

	
	public void exportStandings() throws IOException {
	    StringBuilder sb = new StringBuilder("teamId,played,won,drawn,lost,goalsFor,goalsAgainst,points\n");
	
	    for (String id : table.keySet()) {
	        Stats s = table.get(id);
	        sb.append(id).append(",")
	          .append(s.getPlayed()).append(",")
	          .append(s.getWon()).append(",")
	          .append(s.getDrawn()).append(",")
	          .append(s.getLost()).append(",")
	          .append(s.getGoalsFor()).append(",")
	          .append(s.getGoalsAgainst()).append(",")
	          .append(s.getPoints()).append("\n");
	    }
	
	    FileWriter.write("standings.csv", sb.toString());
	    System.out.println("Standings exported!");
	    }
	}

