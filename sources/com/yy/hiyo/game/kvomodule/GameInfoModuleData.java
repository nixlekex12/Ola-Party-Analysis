package com.yy.hiyo.game.kvomodule;

import com.yy.appbase.data.GamePlayInfoDBBean;
import com.yy.appbase.kvomodule.BaseModuleData;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GamePlayInfo;
import com.yy.hiyo.game.base.bean.GameRunningDataContainer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes8.dex */
public class GameInfoModuleData extends BaseModuleData {
    private List<GameEmoji> gameEmojis;
    public c gameRunningContext;
    private Map<String, GamePlayInfo> mGameCacheInfo;
    private Map<String, GameInfo> mGameInfos;
    private GameRunningDataContainer mRunningGameData;
    private Map<String, d> mSingleGameBestScore;

    @KvoFieldAnnotation(name = "playInfoChange")
    private Object playInfoChange;
    private List<GamePlayInfoDBBean> playInfoDBBeans;
    private GamePlayInfoDBBean playingGame;

    public interface a {
        void a(List<GamePlayInfo> r1);
    }

    public interface b {
        boolean a(GamePlayInfoDBBean r1);
    }

    public GameInfoModuleData() {
        this.mRunningGameData = new GameRunningDataContainer();
        this.mGameCacheInfo = new ConcurrentHashMap();
        this.mGameInfos = new ConcurrentHashMap();
        this.mSingleGameBestScore = new ConcurrentHashMap();
        this.gameEmojis = new ArrayList();
        this.playInfoDBBeans = new ArrayList();
        this.gameRunningContext = new c();
    }

    private synchronized GamePlayInfo getOrCreateGamePlayInfo(String r3) {
        monitor-enter(this);
    L18:
        th = move-exception;
        throw th;
    L4:
        if (p1.E(r3) == true) goto L6;
        GamePlayInfo r0 = this.mGameCacheInfo.get(r3);     // Catch: Throwable -> L18
        if (r0 != null) goto L16;
        r0 = new GamePlayInfo(r3);     // Catch: Throwable -> L18
        this.mGameCacheInfo.put(r3, r0);     // Catch: Throwable -> L18
    L16:
        monitor-exit(this);
        return r0;
    L6:
        if (g.f == true) goto L12;
        m.l("GameInfoModuleData", "getOrCreateGameInfo err:gid is empty", new Object[0]);     // Catch: Throwable -> L18
        monitor-exit(this);
        return null;
    L12:
        throw new RuntimeException("getOrCreateGameInfo err:gid is empty");     // Catch: Throwable -> L18
    }

    public void appendPlayGame(GamePlayInfoDBBean r4) {
        if (r4 == null) goto L11;
        if (p1.E(r4.c()) == true) goto L11;
        this.playInfoDBBeans.add(r4);
        GamePlayInfo r0 = getOrCreateGamePlayInfo(r4.c());
        if (r0 == null) goto L16;
        r0.appendPlayGameInfo(r4);
        return;
    L16:
        return;
    L11:
        if (g.f == true) goto L15;
        m.l("GameInfoModuleData", "appendPlayGame err:%s", new Object[]{r4});
        return;
    L15:
        throw new RuntimeException(p1.p("appendPlayGame err:gameInfo:%s", new Object[]{r4}));
    }

    public Map<String, GamePlayInfo> getGameCacheInfo() {
        return this.mGameCacheInfo;
    }

    public List<GameEmoji> getGameEmojis() {
        return this.gameEmojis;
    }

    public void getMatchPlayInfoBean(b r7, a r8) {
        if (r7 != null) goto L6;
        if (r8 == null) goto L29;
        r8.a(new ArrayList());
        return;
    L29:
        return;
    L6:
        ArrayList r0 = new ArrayList(this.playInfoDBBeans);
        HashMap r1 = new HashMap();
        Iterator r2 = r0.iterator();
    L8:
        if (r2.hasNext() == false) goto L18;
        GamePlayInfoDBBean r3 = (GamePlayInfoDBBean) r2.next();
        if (r3 == null) goto L8;
        if (r7.a(r3) == false) goto L8;
        GamePlayInfo r4 = (GamePlayInfo) r1.get(r3.c());
        if (r4 != null) goto L17;
        r4 = new GamePlayInfo(r3.c());
        r4.setGameModel(r3.d());
        r4.setGameInfo(this.mGameInfos.get(r3.c()));
        r1.put(r3.c(), r4);
    L17:
        r4.appendPlayGameInfo(r3);
        goto L8
    L18:
        ArrayList r9 = new ArrayList(r1.values());
        if (r8 == null) goto L30;
        r8.a(r9);
        return;
    }

    public List<GamePlayInfoDBBean> getPlayInfoDBBeans() {
        return this.playInfoDBBeans;
    }

    public GamePlayInfoDBBean getPlayingGame() {
        return this.playingGame;
    }

    public GameRunningDataContainer getRunningGameData() {
        return this.mRunningGameData;
    }

    public d getSingleGameBestScore(String r2) {
        if (p1.E(r2) == false) goto L5;
        return null;
    L5:
        return this.mSingleGameBestScore.get(r2);
    }

    public void initialTotal(List<GamePlayInfoDBBean> r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.isEmpty() == true) goto L44;
        this.playInfoDBBeans.addAll(r6);
        HashMap r0 = new HashMap();
        Iterator<GamePlayInfoDBBean> r7 = r6.iterator();
    L7:
        if (r7.hasNext() == false) goto L23;
        GamePlayInfoDBBean r1 = r7.next();
        if (r1 == null) goto L18;
        if (p1.E(r1.c()) == true) goto L18;
        List r2 = (List) r0.get(r1.c());
        if (r2 != null) goto L16;
        r2 = new ArrayList();
        r0.put(r1.c(), r2);
    L16:
        r2.add(r1);
    L18:
        if (g.f == true) goto L21;
        m.l("GameInfoModuleData", "initialTotal err:%s", new Object[]{r1});
        goto L7
    L21:
        throw new RuntimeException(p1.p("appendPlayGame err:gameInfo:%s", new Object[]{r1}));
    L23:
        if (r0.isEmpty() == true) goto L45;
        Iterator r8 = r0.keySet().iterator();
    L26:
        if (r8.hasNext() == false) goto L46;
        String r3 = (String) r8.next();
        GamePlayInfo r4 = getOrCreateGamePlayInfo(r3);
        if (r4 == null) goto L26;
        r4.initialTotal((List) r0.get(r3));
        goto L26
    L46:
        return;
    L45:
        return;
    }

    @Override // com.yy.appbase.kvomodule.BaseModuleData
    public void resetData() {
        super.resetData();
        this.playingGame = null;
        GameRunningDataContainer r0 = this.mRunningGameData;
        if (r0 == null) goto L5;
        r0.reset();
    L5:
        this.mGameCacheInfo.clear();
        this.mSingleGameBestScore.clear();
        this.gameEmojis.clear();
        this.playInfoDBBeans.clear();
    }

    @Override // com.yy.appbase.kvomodule.BaseModuleData
    public void resetWhenLogout() {
        super.resetWhenLogout();
        this.playInfoDBBeans.clear();
    }

    public void setGameEmojis(List<GameEmoji> r1) {
        this.gameEmojis = r1;
    }

    public void setPlayInfoChange(Object r2) {
        setValue("playInfoChange", r2);
    }

    public void setPlayingGame(GamePlayInfoDBBean r1) {
        this.playingGame = r1;
    }

    public void updateGameInfo(GameInfo r3) {
        if (r3 != null) goto L4;
    L8:
        if (r3 == null) goto L11;
        this.mGameInfos.put(r3.getGid(), r3);
        return;
    L11:
        return;
    L4:
        if (p1.E(r3.getGid()) == true) goto L8;
        GamePlayInfo r0 = getOrCreateGamePlayInfo(r3.getGid());
        if (r0 == null) goto L8;
        r0.setGameInfo(r3);
        goto L8
    }

    public void updateSingleGameBestScore(d r3) {
        if (r3 == null) goto L5;
        this.mSingleGameBestScore.put(r3.a, r3);
        return;
    }
}
