package com.example;

import java.util.ArrayDeque;
import java.util.Deque;


public final class Scoreboard{
    private String homeName = "";
    private String awayName = "";
    private int homeScore, awayScore;
    private boolean team = true;
    private Deque<ScoreChange> history;     // for undo

    public Scoreboard(){
        homeName = "";
        awayName = "";
        homeScore = 0;
        awayScore = 0;
        history = new ArrayDeque<ScoreChange>();
    }

    public void sethome(){
        team = true;
    }
    public void setaway(){
        team = false;
    }
    public boolean getTeam(){
        return team;
    }

    public void setTeamNames(String home, String away){
        homeName = home;
        awayName = away;
    }

    public String getTeamsNames(){
        return homeName + " " + awayName;
    }

    public boolean checkteamsSet(){
        if (awayName == "" || homeName == ""){
            return false;
        }
        return true;
    }

    public void addPointsToHome(int pts){
        homeScore += pts;
        int ptsadded = 0;

        String action = "";
        if(pts == 6){
            action = homeName + " score a TOUCHDOWN!! (+" + pts + " points)";
            ptsadded = 6;
        }
        else if(pts == 3){
            action = homeName + " score a FIELD GOAL!! (+" + pts + " points)";
            ptsadded = 3;
        }
        else if(pts == 2){
            action = homeName + " score a SAFETY/2-PT CONVERSION!! (+" + pts + " points)";
            ptsadded = 2;
        }
        else if(pts == 1){
            action = homeName + " score an EXTRA POINT!! (+" + pts + " points)";
            ptsadded = 1;
        }
        ScoreChange newscore = new ScoreChange(homeScore, action, true, ptsadded);
        history.addLast(newscore);
    }

    public void addPointsToAway(int pts){
        awayScore += pts;
        int ptsadded = 0;

        String action = "";
        if(pts == 6){
            action = awayName + " score a TOUCHDOWN!! (+" + pts + " points)";
            ptsadded = 6;
        }
        else if(pts == 3){
            action = awayName + " score a FIELD GOAL!! (+" + pts + " points)";
            ptsadded = 3;
        }
        else if(pts == 2){
            action = awayName + " score a SAFETY/2-PT CONVERSION!! (+" + pts + " points)";
            ptsadded = 2;
        }
        else if(pts == 1){
            action = awayName + " score an EXTRA POINT!! (+" + pts + " points)";
            ptsadded = 1;
        }
        ScoreChange newscore = new ScoreChange(awayScore, action, false, ptsadded);
        history.addLast(newscore);
    }

    public void points(int pts){
        if (team == true){
            addPointsToHome(pts);
        }
        else{
            addPointsToAway(pts);
        }
    }

    public void undoLast(){
        if(history.isEmpty()){
            homeScore = 0;
            awayScore = 0;
            return;
        }
        ScoreChange undo = history.removeLast();
        int pts = undo.getAdded();
        if (undo.getTeam()){
            if(homeScore - pts >= 0){
                homeScore -= pts;
            }
            else{
                homeScore = 0;
            }
        }
        else{
            if(awayScore - pts >= 0){
                awayScore -= pts;
            }
            else{
                awayScore = 0;
            }
        }
    }

    public void clearGame(){
        history.clear();
        homeScore = 0;
        awayScore = 0;
    }

    public String getHomeName(){
        return homeName;
    }

    public String getAwayName(){
        return awayName;
    }

    public int getHomeScore(){
        return homeScore;
    }

    public int getAwayScore(){
        return awayScore;
    }

    public String getLastActionDescription(){
        if(homeName == "" || awayName == ""){
            return "";
        }
        if(history.isEmpty()){
            return "No play recorded";
        }
        ScoreChange last = history.getLast();
        return last.getLastAction();
    }

    public boolean isAggies(String teamName){
        if (teamName.equalsIgnoreCase("aggies")) return true;
        return false;
    }

    public boolean isLonghorns(String teamName){
        if (teamName.equalsIgnoreCase("longhorns")) return true;
        return false;
    }
}