package com.yy.hiyo.game.base;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes8.dex */
public class SingleGameRecord {

    @SerializedName("bestHistory")
    private int bestHistory;

    @SerializedName("bestHistoryScore")
    private boolean bestHistoryScore;

    @SerializedName("bestWeek")
    private int bestWeek;

    @SerializedName("bestWeekScore")
    private boolean bestWeekScore;
    private String gameId;

    @SerializedName("globalRank")
    private int globalRank;

    @SerializedName("score")
    private int score;

    public SingleGameRecord() {
    }

    public int getBestHistory() {
        return this.bestHistory;
    }

    public int getBestWeek() {
        return this.bestWeek;
    }

    public String getGameId() {
        return this.gameId;
    }

    public int getGlobalRank() {
        return this.globalRank;
    }

    public int getScore() {
        return this.score;
    }

    public boolean isBestHistoryScore() {
        return this.bestHistoryScore;
    }

    public boolean isBestWeekScore() {
        return this.bestWeekScore;
    }

    public void setGameId(String r1) {
        this.gameId = r1;
    }
}
