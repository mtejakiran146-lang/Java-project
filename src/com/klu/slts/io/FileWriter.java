package com.klu.slts.io;
import java.io.IOException;

public class FileWriter {
	
	
 public static void write(String file, String content) throws IOException {
	   
	     java.io.FileWriter fw = new java.io.FileWriter(file);
	     fw.write(content);
         fw.close();
         
         
	    }
	}


	   

