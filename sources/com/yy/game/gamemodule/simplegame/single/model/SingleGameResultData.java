package com.yy.game.gamemodule.simplegame.single.model;

import com.yy.base.utils.DontProguardClass;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class SingleGameResultData {
    public boolean advances;
    public int bestDay;
    public boolean bestDayScore;
    public int bestHistory;
    public boolean bestHistoryScore;
    public int bestWeek;
    public boolean bestWeekScore;
    public String gameId;
    public int globalRank;
    public int overPeople;
    public List<SingleGameResultRankItem> ranks;
    public int score;
    public int willInRank;

    public SingleGameResultData() {
    }

    public String toString() {
        return "SingleGameResultData{gameId='" + this.gameId + "', score=" + this.score + ", bestWeek=" + this.bestWeek + ", bestDay=" + this.bestDay + ", bestHistory=" + this.bestHistory + ", globalRank=" + this.globalRank + ", bestWeekScore=" + this.bestWeekScore + ", bestDayScore=" + this.bestDayScore + ", bestHistoryScore=" + this.bestHistoryScore + ", advances=" + this.advances + ", overPeople=" + this.overPeople + ", willInRank=" + this.willInRank + ", ranks=" + this.ranks + '}';
    }
}
