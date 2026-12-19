package com.yy.hiyo.game.base.bean;

import com.yy.appbase.data.GamePlayInfoDBBean;
import com.yy.base.utils.DontProguardClass;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class GamePlayInfo {
    private String gameId;
    private GameInfo gameInfo;
    private int gameModel;
    private List<GamePlayInfoDBBean> gamePlayList;
    private int playCount;
    private long totalPlayTime;

    public GamePlayInfo(String r2) {
        this.gamePlayList = new CopyOnWriteArrayList();
        this.gameId = r2;
    }

    public void appendPlayGameInfo(GamePlayInfoDBBean r5) {
        if (r5 == null) goto L5;
        this.gamePlayList.add(r5);
        setTotalPlayTime(r5.e() + this.totalPlayTime);
        setPlayCount(this.gamePlayList.size());
        return;
    }

    public String getGameId() {
        return this.gameId;
    }

    public GameInfo getGameInfo() {
        return this.gameInfo;
    }

    public int getGameModel() {
        return this.gameModel;
    }

    public List<GamePlayInfoDBBean> getGamePlayList() {
        return this.gamePlayList;
    }

    public long getLastTimePlayDuration() {
        if (this.gamePlayList.isEmpty() == true) goto L10;
        List<GamePlayInfoDBBean> r0 = this.gamePlayList;
        GamePlayInfoDBBean r1 = r0.get(r0.size() - 1);
        if (r1 != null) goto L8;
        return 0;
    L8:
        return r1.e();
    L10:
        return 0;
    }

    public long getLatestPlayTs() {
        if (this.gamePlayList.isEmpty() == false) goto L5;
        return 0;
    L5:
        List<GamePlayInfoDBBean> r0 = this.gamePlayList;
        GamePlayInfoDBBean r1 = r0.get(r0.size() - 1);
        if (r1 != null) goto L8;
        return 0;
    L8:
        return r1.g();
    }

    public int getPlayCount() {
        return this.playCount;
    }

    public long getTotalPlayTime() {
        return this.totalPlayTime;
    }

    public void initialTotal(List<GamePlayInfoDBBean> r6) {
        long r0 = 0;
        if (r6 == null) goto L11;
        this.gamePlayList.addAll(r6);
        Iterator<GamePlayInfoDBBean> r2 = r6.iterator();
    L6:
        if (r2.hasNext() == false) goto L10;
        GamePlayInfoDBBean r3 = r2.next();
        if (r3 == null) goto L6;
        r0 = r0 + r3.e();
        goto L6
    L10:
        int r7 = r6.size();
    L12:
        setTotalPlayTime(r0);
        setPlayCount(r7);
        return;
    L11:
        r7 = 0;
        goto L12
    }

    public void setGameInfo(GameInfo r1) {
        this.gameInfo = r1;
    }

    public void setGameModel(int r1) {
        this.gameModel = r1;
    }

    public void setPlayCount(int r2) {
        if (this.playCount == r2) goto L6;
        this.playCount = r2;
        return;
    }

    public void setTotalPlayTime(long r1) {
        this.totalPlayTime = r1;
    }

    public String toString() {
        return "GamePlayInfo{gameId='" + this.gameId + "', totalPlayTime=" + this.totalPlayTime + ", playCount=" + this.playCount + '}';
    }
}
