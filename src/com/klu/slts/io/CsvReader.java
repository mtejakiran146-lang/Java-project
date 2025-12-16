package com.klu.slts.io;
import java.io.*;
import java.util.*;
public class CsvReader {
	
	

    public static List<String[]> read(String file) throws IOException {
       List<String[]> list = new ArrayList<String[]>();
       
       BufferedReader br = new BufferedReader(new FileReader(file));

        String line;
        br.readLine();

        while ((line = br.readLine()) != null) {
            list.add(line.split(","));
        }
        br.close();
        return list;
	    }
	}

	  	

