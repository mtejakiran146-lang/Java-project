package com.klu.slts.simulator;
import com.klu.slts.model.Match;
import java.util.Random;

	public class RandomSimulator implements Simulator {

	    private Random random = new Random();

	   
	    public Match simulate(String home, String away) {
	        int homeGoals = random.nextInt(6);
	        int awayGoals = random.nextInt(6);
	        return new Match(home, away, homeGoals, awayGoals);
	    }
	}
	