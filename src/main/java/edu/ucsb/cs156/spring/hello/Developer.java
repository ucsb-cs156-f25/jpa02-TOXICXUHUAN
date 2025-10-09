package edu.ucsb.cs156.spring.hello;

/**
 * A class with static methods to provide information about the developer.
 */

public class Developer {

    // This class is not meant to be instantiated
    // so we make the constructor private

    private Developer() {}
    
    /**
     * Get the name of the developer
     */

    public static String getName() {
        return "Dylan C.";
    }

    /**
     * Get the github id of the developer
     * @return github id of the developer
     */

    public static String getGithubId() {
        return "TOXICXUHUAN";
    }

    /**
     * Get the developers team
     * @return developers team as a Java object
     */
    
    public static Team getTeam() {
        Team team = new Team("f25-03");
        team.addMember("Terry Z.");
        team.addMember("Chengchang W.");
        team.addMember("Dylan C.");
        team.addMember("Joshua C.");
        team.addMember("Tarang S.");
        team.addMember("Adam Yitao W.");
        return team;
    }
}
