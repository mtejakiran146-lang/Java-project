package com.klu.slts;
import com.klu.slts.exception.InvalidFixtureException;
import com.klu.slts.service.LeagueService;
import java.io.IOException;
import java.util.Scanner;

public class MainApp {

public static void main(String[] args) {

    LeagueService ls = new LeagueService();
    Scanner sc = new Scanner(System.in);

    while (true) {
        System.out.println("\n---> SPORTS LEAGUE TABLE SIMULATOR <---");
    System.out.println("1. Load Teams");
    System.out.println("2. Load Fixtures");
    System.out.println("3. Simulate Matches");
    System.out.println("4. Show Standings");
    System.out.println("5. Export Standings");
    System.out.println("6. Exit");
    System.out.print("Enter your choice: ");

    int ch = sc.nextInt();

    try {
    	switch (ch) {
    	case 1:
            ls.loadTeams();
            break;

        case 2:
            ls.loadFixtures();
            break;

        case 3:
            ls.simulateMatches();
            break;

        case 4:
            ls.computeStandings();
            break;

        case 5:
            ls.exportStandings();
            break;

        case 6:
            System.exit(0);
            break;

        default:
            System.out.println("Invalid choice");
    }

        }catch (IOException ex) {
        System.out.println("IO Error Occured: " + ex.getMessage());
    }
    catch (InvalidFixtureException ex) {
        System.out.println("Invalid Fixture Error, Enter the teams correctly: " + ex.getMessage());
	        }

	            }
	        }
	    }