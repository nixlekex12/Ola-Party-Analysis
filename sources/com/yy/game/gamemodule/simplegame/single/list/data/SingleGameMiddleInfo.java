package com.yy.game.gamemodule.simplegame.single.list.data;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.text.TextUtils;
import com.google.gson.annotations.Expose;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.game.base.GameDataBean;
import com.yy.hiyo.game.base.SingleGameExtInfo;
import com.yy.hiyo.game.base.bean.SingleGameListItem;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class SingleGameMiddleInfo {
    public int bgColor;
    public String bgUrl;
    public int biggerRank;
    public int bottomBarColor;
    public String circleIconUrl;
    public String describeText;
    public String encouragementText;
    public SingleGameExtInfo extInfo;
    public boolean fixing;
    public String gameIcon;
    public String gameId;
    public String gameName;
    public boolean havePlayed;
    public int historyBest;
    public boolean isBetaTest;
    public boolean isDisconnect;
    public boolean isFull;
    public boolean isWaitingOffline;
    public int overPeople;
    public int rank;
    public int ranklimit;
    public String recentPlayDate;
    public int recentScore;
    public String scoreType;

    @Expose(deserialize = false, serialize = false)
    public String tempBgUrl;

    @Expose(deserialize = false, serialize = false)
    public Bitmap tempBitmap;
    public int todayBest;
    public boolean todayPlayed;
    public int totalRankCount;

    class a implements Runnable {
        final /* synthetic */ SingleGameMiddleInfo a;

        a(SingleGameMiddleInfo r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            SingleGameMiddleInfo r0 = this.a;
            r0.tempBgUrl = null;
            r0.tempBitmap = null;
        }
    }

    public SingleGameMiddleInfo() {
    }

    public static SingleGameMiddleInfo create(SingleGameListItem r6) {
        SingleGameMiddleInfo r1 = new SingleGameMiddleInfo();
        if (r6 == null) goto L23;
        GameDataBean r2 = r6.dataItem;
        if (r2 == null) goto L23;
        r1.gameId = r2.getId();
        r1.gameName = r6.dataItem.getTitle();
        r1.describeText = r6.dataItem.getDesc();
        r1.circleIconUrl = r6.dataItem.getIconUrl();
        r1.scoreType = r6.dataItem.getScoreType();
        GameDataBean r3 = r6.dataItem;
        SingleGameExtInfo r4 = r3.singleGameExt;
        if (r4 == null) goto L9;
        r1.bgUrl = r4.tmpBackGroundUrl;
    L9:
        r1.fixing = r3.isFixing();
        r1.isFull = r6.dataItem.isFull();
        r1.isBetaTest = r6.dataItem.isBetaTest();
        r1.isWaitingOffline = r6.dataItem.isWaitingOffline();
    L14:
        e = move-exception;
        m.c("SingleGameMiddleInfo", "[create] bgColor %d", e, new Object[]{Integer.valueOf(r1.bgColor)});
    L24:
    L20:
        e = move-exception;
        m.c("SingleGameMiddleInfo", "[create] bottomBarColor", e, new Object[0]);
    L22:
        r1.extInfo = r6.dataItem.singleGameExt;
        goto L23
    L17:
        if (TextUtils.isEmpty(r6.dataItem.singleGameExt.viewColor) == true) goto L22;
        r1.bottomBarColor = Color.parseColor(r6.dataItem.singleGameExt.viewColor);     // Catch: Exception -> L20
        goto L22
    L11:
        if (TextUtils.isEmpty(r6.dataItem.getBannerImgColor()) == true) goto L24;
        r1.bgColor = r6.dataItem.getBannerColor();     // Catch: Exception -> L14
    L23:
        return r1;
    }

    public void recycleTempBitmap() {
        u.X(new a(this), 10000);
    }

    public String toString() {
        return "SingleGameMiddleInfo{gameId='" + this.gameId + "', gameName='" + this.gameName + "', gameIcon='" + this.gameIcon + "', havePlayed=" + this.havePlayed + ", todayPlayed=" + this.todayPlayed + ", recentScore=" + this.recentScore + ", rank=" + this.rank + ", overPeople=" + this.overPeople + ", historyBest=" + this.historyBest + ", todayBest=" + this.todayBest + ", totalRankCount=" + this.totalRankCount + ", recentPlayDate='" + this.recentPlayDate + "', encouragementText='" + this.encouragementText + "'}";
    }

    public void updateMiddleInfo(SingleGameMiddleInfo r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (TextUtils.equals(this.gameId, r3.gameId) == false) goto L8;
        this.havePlayed = r3.havePlayed;
        this.todayPlayed = r3.todayPlayed;
        this.recentScore = r3.recentScore;
        this.recentPlayDate = r3.recentPlayDate;
        this.rank = r3.rank;
        this.overPeople = r3.overPeople;
        this.historyBest = r3.historyBest;
        this.todayBest = r3.todayBest;
        this.totalRankCount = r3.totalRankCount;
        this.encouragementText = r3.encouragementText;
        this.biggerRank = r3.biggerRank;
        this.ranklimit = r3.ranklimit;
        return;
    }
}
