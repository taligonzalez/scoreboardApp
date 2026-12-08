package com.example;

public final class ScoreboardTests {
   public static void main(String[] args) {
     Scoreboard sb = new Scoreboard();
     try{
        sb.setTeamNames("Aggies", "Gamecock");
        System.out.println("Home: " + sb.getHomeName());
        System.out.println("Away: " + sb.getAwayName());
        System.out.println();

        sb.addPointsToHome(6);
        System.out.println("Add 6 to Home: Home: " + sb.getHomeScore() + " Away: " + sb.getAwayScore());
        assert sb.getHomeScore() == 6 : "Home should be 6";
        System.out.println(sb.getLastActionDescription());

        sb.addPointsToAway(3);
        System.out.println("Add 3 to Away: Home: " + sb.getHomeScore() + " Away: " + sb.getAwayScore());
        assert sb.getAwayScore() == 3 : "Away should be 3";

        System.out.println(sb.getLastActionDescription());

        sb.undoLast();
        System.out.println("Undo: Home: " + sb.getHomeScore() + " Away: " + sb.getAwayScore());
        assert sb.getHomeScore() == 0 : "Undo should revert";

        sb.undoLast();
        System.out.println("Undo: Home: " + sb.getHomeScore() + " Away: " + sb.getAwayScore());
        assert sb.getHomeScore() == 0 : "Undo should revert";

        sb.undoLast();
        System.out.println("Undo: Home: " + sb.getHomeScore() + " Away: " + sb.getAwayScore());
        assert sb.getHomeScore() == 0 : "Undo should revert";

        sb.addPointsToHome(6);
        System.out.println("Add 6 to Home: Home: " + sb.getHomeScore() + " Away: " + sb.getAwayScore());
        assert sb.getHomeScore() == 12 : "Home should be 6";

        System.out.println(sb.getLastActionDescription());

        sb.clearGame();
        System.out.println("Cleared: Home: " + sb.getHomeScore() + " Away: " + sb.getAwayScore());
        assert sb.getHomeScore() == 0 : "Both should be 0";

        System.out.println(sb.getLastActionDescription());

        sb.addPointsToAway(1);
        System.out.println("Add 1 to Away: Home: " + sb.getHomeScore() + " Away: " + sb.getAwayScore());
        assert sb.getAwayScore() == 1 : "Away should be 1";

        System.out.println("All tests PASS");
    } 
    catch (Throwable t) {
       System.out.println("FAIL: " + t.getMessage());
    }
  }
}
