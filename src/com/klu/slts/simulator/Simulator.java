package com.klu.slts.simulator;
	
	import com.klu.slts.model.Match;

	public interface Simulator {
	    Match simulate(String home, String away);
	}