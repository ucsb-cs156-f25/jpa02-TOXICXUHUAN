package edu.ucsb.cs156.spring.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TeamTest {

    Team team;

    @BeforeEach
    public void setup() {
        team = new Team("test-team");    
    }

    @Test
    public void getName_returns_correct_name() {
       assert(team.getName().equals("test-team"));
    }

   
    // TODO: Add additional tests as needed to get to 100% jacoco line coverage, and
    // 100% mutation coverage (all mutants timed out or killed)
    @Test
    public void toString_returns_correct_string() {
        assertEquals("Team(name=test-team, members=[])", team.toString());
    }

    @Test
    public void equals_and_hashcode_returns_correct_values() {
        assert(team.equals(team));

        Team team2 = new Team("test-team");
        assert(team.equals(team2));
        assert(team.hashCode() == team2.hashCode());

        team2.addMember("Alice");
        assert(!team.equals(team2));
        assert(team.hashCode() != team2.hashCode());

        String notATeam = "Not a team";
        assert(!team.equals(notATeam));

        Team team3 = new Team("different-team");
        assert(!team.equals(team3));

        Team team4 = new Team("test-team");
        team4.addMember("Alice");
        assert(team2.equals(team4));
        assertEquals(team2.hashCode(), team4.hashCode());

        Team t = new Team();
        int result = t.hashCode();
        assertEquals(1, result);
    }
}
