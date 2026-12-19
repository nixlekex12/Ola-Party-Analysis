package com.yy.hiyo.coins.base;

import androidx.annotation.Nullable;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.w;
import com.yy.hiyo.game.base.bean.CoinGradeInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class GameCoinStateData extends com.yy.base.event.kvo.e {
    public List<CoinGradeInfo> coinGradeList;

    @Nullable
    @KvoFieldAnnotation(name = "coinWorth")
    public a coinWorth;

    @KvoFieldAnnotation(name = "gameCoinAcquire")
    public long gameCoinAcquire;

    @KvoFieldAnnotation(name = "gameCoinCount")
    public long gameCoinCount;

    @KvoFieldAnnotation(name = "hasCoinActivities")
    public boolean hasCoinActivities;

    @KvoFieldAnnotation(name = "isGoldCountry")
    public boolean isGoldCountry;

    @KvoFieldAnnotation(name = "isGotLoginAward")
    public boolean isGotLoginAward;

    @KvoFieldAnnotation(name = "isInit")
    public boolean isInit;

    @KvoFieldAnnotation(name = "lastReportUserLoginTime")
    public long lastReportUserLoginTime;
    public List<CoinActivityInfo> mCoinActivityInfos;

    @KvoFieldAnnotation(name = "playGameCoinsNeedGet")
    public long playGameCoinsNeedGet;

    public GameCoinStateData() {
        this.coinGradeList = new ArrayList();
        this.mCoinActivityInfos = new ArrayList(10);
    }

    public void initFromLocalSp() {
        setValue("gameCoinCount", Long.valueOf(d1.n("gameCoinCount" + com.yy.appbase.account.b.n(), 0)));
        setValue("lastReportUserLoginTime", Long.valueOf(d1.n("lastReportUserLoginTime" + com.yy.appbase.account.b.n(), 0)));
        setValue("isGoldCountry", Boolean.valueOf(d1.g("isGoldCountry" + com.yy.appbase.account.b.n(), false)));
        setValue("isInit", Boolean.valueOf(d1.g("isInit" + com.yy.appbase.account.b.n(), true)));
        setValue("playGameCoinsNeedGet", Long.valueOf(d1.n("playGameCoinsNeedGet" + com.yy.appbase.account.b.n(), 0)));
        this.mCoinActivityInfos.clear();
        setValue("hasCoinActivities", Boolean.valueOf(d1.g("hasCoinActivities" + com.yy.appbase.account.b.n(), false)));
        StringBuilder r0 = new StringBuilder();
        r0.append("初始化：");
        if (com.yy.appbase.account.b.s() == false) goto L5;
        String r1 = "新用户---";
    L6:
        r0.append(r1);
        r0.append("uid为：");
        r0.append(com.yy.appbase.account.b.n());
        r0.append("---");
        r0.append("金币数量：");
        r0.append(this.gameCoinCount);
        r0.append("---");
        r0.append("是否是金币国家---");
        r0.append(this.isGoldCountry);
        m.l("GameCoinStateData", r0.toString(), new Object[0]);
        return;
    L5:
        r1 = "老用户---";
        goto L6
    }

    public void saveCoinWorth(a r3) {
        setValue("coinWorth", r3);
        m.l("GameCoinStateData", "saveCoinWorth : %s", new Object[]{r3});
    }

    public void saveGameCoinAcquire(long r1) {
        setValue("gameCoinAcquire", Long.valueOf(r1));
    }

    public void saveGameCoinCount(long r7) {
        if (com.yy.appbase.account.a.a().getBoolean("key_coin_has_changed", false) == true) goto L9;
        w r0 = com.yy.appbase.account.a.a();
        if (r7 == this.gameCoinCount) goto L7;
        boolean r3 = true;
    L8:
        r0.putBoolean("key_coin_has_changed", r3);
        goto L9
    L7:
        r3 = false;
    L9:
        setValue("gameCoinCount", Long.valueOf(r7));
        d1.x("gameCoinCount" + com.yy.appbase.account.b.n(), r7);
        StringBuilder r1 = new StringBuilder();
        r1.append("saveGameCoinCount 金币数量变化：");
        if (com.yy.appbase.account.b.s() == false) goto L12;
        String r2 = "新用户---";
    L13:
        r1.append(r2);
        r1.append("uid为：");
        r1.append(com.yy.appbase.account.b.n());
        r1.append("---");
        r1.append("金币数量：");
        r1.append(r7);
        r1.append("---");
        r1.append("是否是金币国家---");
        r1.append(this.isGoldCountry);
        m.l("GameCoinStateData", r1.toString(), new Object[0]);
        return;
    L12:
        r2 = "老用户---";
        goto L13
    }

    public void setCoinActivityInfos(List<CoinActivityInfo> r3) {
        this.mCoinActivityInfos.clear();
        this.mCoinActivityInfos.addAll(r3);
        setValue("hasCoinActivities", Boolean.TRUE);
        m.l("GameCoinStateData", "setCoinActivityInfos : %s", new Object[]{r3});
    }

    public void setIsGoldCountry(boolean r5) {
        setValue("isGoldCountry", Boolean.valueOf(r5));
        d1.u("isGoldCountry" + com.yy.appbase.account.b.n(), r5);
        StringBuilder r0 = new StringBuilder();
        r0.append("setIsGoldCountry 设置金币国家：");
        if (com.yy.appbase.account.b.s() == false) goto L5;
        String r1 = "新用户---";
    L6:
        r0.append(r1);
        r0.append("uid为：");
        r0.append(com.yy.appbase.account.b.n());
        r0.append("---");
        r0.append("金币数量：");
        r0.append(this.gameCoinCount);
        r0.append("---");
        r0.append("是否是金币国家---");
        r0.append(r5);
        m.l("GameCoinStateData", r0.toString(), new Object[0]);
        return;
    L5:
        r1 = "老用户---";
        goto L6
    }

    public void setIsGotLoginAward(boolean r4) {
        setValue("isGotLoginAward", Boolean.valueOf(r4));
        d1.u("isGotLoginAward" + com.yy.appbase.account.b.n(), r4);
        m.l("GameCoinStateData", "setIsGotLoginAward : %s", new Object[]{Boolean.valueOf(r4)});
    }

    public void setIsInit(boolean r4) {
        setValue("isInit", Boolean.valueOf(r4));
        d1.u("isInit" + com.yy.appbase.account.b.n(), r4);
        m.l("GameCoinStateData", "setIsInit : %s", new Object[]{Boolean.valueOf(r4)});
    }

    public void setLastReportTime() {
        long r0 = System.currentTimeMillis();
        setValue("lastReportUserLoginTime", Long.valueOf(d1.n("lastReportUserLoginTime" + com.yy.appbase.account.b.n(), r0)));
        d1.x("lastReportUserLoginTime" + com.yy.appbase.account.b.n(), r0);
        StringBuilder r1 = new StringBuilder();
        r1.append("最近一次上报UserLogin：");
        if (com.yy.appbase.account.b.s() == false) goto L5;
        String r2 = "新用户---";
    L6:
        r1.append(r2);
        r1.append("uid为：");
        r1.append(com.yy.appbase.account.b.n());
        r1.append("---");
        r1.append("金币数量：");
        r1.append(this.gameCoinCount);
        r1.append("---");
        r1.append("是否是金币国家---");
        r1.append(this.isGoldCountry);
        m.l("GameCoinStateData", r1.toString(), new Object[0]);
        return;
    L5:
        r2 = "老用户---";
        goto L6
    }

    public void setPlayGameCoinsNeedGet(long r4) {
        setValue("playGameCoinsNeedGet", Long.valueOf(r4));
        d1.x("playGameCoinsNeedGet" + com.yy.appbase.account.b.n(), r4);
        m.l("GameCoinStateData", "setPlayGameCoinsNeedGet : %s", new Object[]{Long.valueOf(r4)});
    }
}
