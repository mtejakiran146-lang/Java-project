package com.klu.slts.factory;
import com.klu.slts.simulator.*;
public class SimulatorFactory {
	
		public static Simulator getSimulator(String type) {
	      if (type.equalsIgnoreCase("random")) {
	            return new RandomSimulator();
	        }
	        return null;
	    }
	}



