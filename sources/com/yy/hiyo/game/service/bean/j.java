package com.yy.hiyo.game.service.bean;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.utils.s1;
import com.yy.hiyo.game.base.GameModel;
import com.yy.hiyo.game.base.GameResultBean;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class j extends a {
    private static final AtomicLong GAME_ENTER_IDENTIFY_START = null;
    public String cid;
    protected boolean exceptionFinish;
    public boolean gameHasDownload;
    protected GameInfo gameInfo;
    protected String gameLang;
    protected GameModel gameModel;
    public String gamePath;
    protected String gameResult;
    protected GameResultBean gameResultBean;
    protected String gameUrl;
    protected h inviteContext;
    public boolean isSupportRank;
    protected i pkMatchContext;
    protected String playerSessionId;
    protected Map<Long, UserInfoKS> userInfoKSMap;

    static {
        GAME_ENTER_IDENTIFY_START = new AtomicLong(s1.l());
    }

    public j(GameContextDef$JoinFrom r5) {
        super(r5);
        this.userInfoKSMap = new LinkedHashMap();
        this.exceptionFinish = false;
        this.gamePath = "";
        this.isSupportRank = false;
        this.gameHasDownload = false;
        this.cid = "";
        long r0 = GAME_ENTER_IDENTIFY_START.addAndGet(1);
        addExtendValue("session_id", Long.valueOf(r0));
        com.yy.base.logger.m.l("GamePlayContext", "GamePlayContext seq: " + r0, new Object[0]);
    }

    public GameModel buildGameModel() {
        UserInfoKS r0 = getMyUserInfo();
        UserInfoKS r1 = getOtherUserInfos();
        HashMap r3 = new HashMap(this.mExtendData.size());
        Iterator<Map.Entry<String, Object>> r2 = this.mExtendData.entrySet().iterator();
    L4:
        if (r2.hasNext() == false) goto L10;
        Map.Entry<String, Object> r4 = r2.next();
        if (r4 == null) goto L4;
        if ((r4.getValue() instanceof String) == false) goto L4;
        r3.put(r4.getKey(), (String) r4.getValue());
        goto L4
    L10:
        GameModel r5 = GameModel.newBuilder().game_url(this.gameUrl).gameInfo(this.gameInfo).gameResult(this.gameResult).laugh(this.gameLang).multiMode(this.gameInfo.getGameMode()).roomid(this.playerSessionId).myUserInfo(r0).otherInfo(r1).ext(r3).build();
        this.gameModel = r5;
        return r5;
    }

    public Collection<UserInfoKS> getAllUsers() {
        return this.userInfoKSMap.values();
    }

    public GameInfo getGameInfo() {
        return this.gameInfo;
    }

    public String getGameResult() {
        return this.gameResult;
    }

    public GameResultBean getGameResultBean() {
        return this.gameResultBean;
    }

    public String getGameUrl() {
        return this.gameUrl;
    }

    protected UserInfoKS getMyUserInfo() {
        Iterator<UserInfoKS> r0 = this.userInfoKSMap.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        UserInfoKS r1 = r0.next();
        if (r1.uid != com.yy.appbase.account.b.n()) goto L4;
        return r1;
    L8:
        return null;
    }

    public UserInfoKS getOtherUserInfo() {
        Iterator<UserInfoKS> r0 = this.userInfoKSMap.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        UserInfoKS r1 = r0.next();
        if (r1 == null) goto L4;
        if (r1.uid == com.yy.appbase.account.b.n()) goto L4;
        return r1;
    L10:
        return null;
    }

    protected UserInfoKS getOtherUserInfos() {
        Iterator<UserInfoKS> r0 = this.userInfoKSMap.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        UserInfoKS r1 = r0.next();
        if (r1.uid == com.yy.appbase.account.b.n()) goto L4;
        return r1;
    L8:
        return null;
    }

    public i getPkMatchContext() {
        return this.pkMatchContext;
    }

    @Nullable
    public UserInfoKS getPkOtherUInfo() {
        if (this.userInfoKSMap == null) goto L10;
        long r0 = com.yy.appbase.account.b.n();
        Iterator<Map.Entry<Long, UserInfoKS>> r2 = this.userInfoKSMap.entrySet().iterator();
    L6:
        if (r2.hasNext() == false) goto L15;
        Map.Entry<Long, UserInfoKS> r3 = r2.next();
        Long r4 = r3.getKey();
        UserInfoKS r5 = r3.getValue();
        if (r4.longValue() == r0) goto L6;
        return r5;
    L15:
        return null;
    L10:
        return null;
    }

    public String getPlayerSessionId() {
        return this.playerSessionId;
    }

    public UserInfoKS getUserInfo(long r2) {
        return this.userInfoKSMap.get(Long.valueOf(r2));
    }

    public void setExceptionFinish(boolean r1) {
        this.exceptionFinish = r1;
    }

    public void setGameInfo(GameInfo r1) {
        this.gameInfo = r1;
    }

    public void setGameResult(String r1) {
        this.gameResult = r1;
    }

    public void setGameResultBean(GameResultBean r1) {
        this.gameResultBean = r1;
    }

    public void setGameUrl(String r1) {
        this.gameUrl = r1;
    }

    public void setPkMatchContext(i r1) {
        this.pkMatchContext = r1;
    }

    public void setPlayerSessionId(String r1) {
        this.playerSessionId = r1;
    }

    public void updateUserInfo(long r4, UserInfoKS r6) {
        com.yy.base.logger.m.l("NewUserPathController", "updateUserInfo uid: %s, info uid: %s, info nick: %s, info avatar: %s info shadowUid: %s", new Object[]{Long.valueOf(r4), Long.valueOf(r6.uid), r6.nick, r6.avatar, Long.valueOf(r6.shadowUid)});
        Map<Long, UserInfoKS> r0 = this.userInfoKSMap;
        if (r0 == null) goto L6;
        r0.put(Long.valueOf(r4), r6);
        return;
    }
}
