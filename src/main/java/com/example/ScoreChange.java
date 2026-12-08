package com.example;

public final class ScoreChange{
    private int score;
    private int added;
    private String lastaction;
    private boolean team;

    public ScoreChange(int score, String lastaction, boolean team, int added){
        this.score = score;
        this.lastaction = lastaction;
        this.team = team;
        this.added = added;
    }

    public int getAdded(){
        return added;
    }

    public int getScore(){
        return score;
    }

    public String getLastAction(){
        return lastaction;
    }

    public boolean getTeam(){
        return team;
    }

    public void undoScore(int pts){
        score -= pts;
    }
}
