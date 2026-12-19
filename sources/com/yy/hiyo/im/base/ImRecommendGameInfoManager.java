package com.yy.hiyo.im.base;

import com.hiyo.grace.v1;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.im.base.data.RecommendGameBean;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final enum ImRecommendGameInfoManager extends Enum<ImRecommendGameInfoManager> {
    private static final /* synthetic */ ImRecommendGameInfoManager[] $VALUES = null;
    public static final ImRecommendGameInfoManager INSTANCE = null;
    private boolean mCurrentIsRecommend;
    private String mCurrentRecommendGameId;
    com.yy.hiyo.game.service.protocol.c mGameLifeWrapper;
    private List<String> mImGameIdList;
    private Map<Long, RecommendGameBean> mImTargetUidRecommendGameMap;
    private String mMatchReason;
    private int mMatchReasonType;
    private long mTargetUid;
    private List<GameInfo> newGameList;

    class a implements com.yy.base.callback.a<com.yy.hiyo.game.service.f> {
        final /* synthetic */ ImRecommendGameInfoManager a;

        a(ImRecommendGameInfoManager r1) {
            this.a = r1;
        }

        public void a(com.yy.hiyo.game.service.f r2) {
            r2.registerGameLifecycle(this.a.mGameLifeWrapper);
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(com.yy.hiyo.game.service.f r1) {
            a(r1);
        }
    }

    class b implements Runnable {
        final /* synthetic */ ImRecommendGameInfoManager a;

        b(ImRecommendGameInfoManager r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ServiceManagerProxy.d() == null) goto L6;
            ((com.yy.hiyo.game.service.f) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.f.class)).registerGameLifecycle(this.a.mGameLifeWrapper);
            return;
        }
    }

    class c implements INetRespCallback<RecommendGameBean> {
        final /* synthetic */ int a;
        final /* synthetic */ ImRecommendGameInfoManager b;

        c(ImRecommendGameInfoManager r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(com.hiyo.grace.g r2, Exception r3, int r4) {
            com.yy.base.logger.m.l("ImRecommendGameInfoManager", "onError id=%d, Exception = %s", new Object[]{Integer.valueOf(r4), r3});
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r1, BaseResponseBean<RecommendGameBean> r2, int r3) {
            if (r2 != null) goto L4;
            return;
        L4:
            if (r2.isSuccess() == false) goto L15;
            RecommendGameBean r4 = r2.data;
            if (r4 == null) goto L16;
            RecommendGameBean r5 = r4;
            if (ImRecommendGameInfoManager.access$000(this.b) != null) goto L10;
            ImRecommendGameInfoManager.access$002(this.b, new ArrayList());
        L10:
            List<GameInfo> r6 = this.b.parseGameInfoList(r5);
            if (r6 == null) goto L17;
            ImRecommendGameInfoManager.access$000(this.b).clear();
            ImRecommendGameInfoManager.access$000(this.b).addAll(r6);
            return;
        L17:
            return;
        L16:
            return;
        }
    }

    class d extends com.yy.hiyo.game.service.protocol.a {
        final /* synthetic */ ImRecommendGameInfoManager a;

        d(ImRecommendGameInfoManager r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onPlayGameStart(com.yy.hiyo.game.service.bean.j r4) {
            if (r4 != null) goto L4;
            return;
        L4:
            if (r4.getGameInfo() != null) goto L6;
            return;
        L6:
            if (r4.getGameInfo().getGameMode() != 1) goto L13;
            UserInfoKS r5 = r4.getOtherUserInfo();
            if (r5 == null) goto L14;
            long r0 = r5.uid;
            ImRecommendGameInfoManager r6 = this.a;
            ImRecommendGameInfoManager.access$100(r6, r0, r6.getIMDrawerGameIdList());
            return;
        L14:
            return;
        }
    }

    static {
        ImRecommendGameInfoManager r0 = new ImRecommendGameInfoManager("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new ImRecommendGameInfoManager[]{r0};
    }

    private ImRecommendGameInfoManager(String r1, int r2) {
        super(r1, r2);
        this.mImTargetUidRecommendGameMap = new HashMap();
        this.mCurrentIsRecommend = false;
        this.mGameLifeWrapper = new d(this);
    }

    static /* synthetic */ List access$000(ImRecommendGameInfoManager r0) {
        return r0.newGameList;
    }

    static /* synthetic */ List access$002(ImRecommendGameInfoManager r0, List r1) {
        r0.newGameList = r1;
        return r1;
    }

    static /* synthetic */ void access$100(ImRecommendGameInfoManager r0, long r1, List r3) {
        r0.requestIMRecommendGameInfoList(r1, r3);
    }

    private void requestIMRecommendGameInfoList(long r6, List<String> r8) {
        int r0 = 1;
        com.yy.base.logger.m.l("ImRecommendGameInfoManager", "requestIMRecommendGameInfoList uid=%d", new Object[]{Long.valueOf(r6)});
        if (r8 != null) goto L5;
        return;
    L5:
        if (r8.size() == 0) goto L23;
        JSONArray r1 = new JSONArray();
        r1.put(r6);
        new JSONArray(r8);
        JSONObject r7 = com.yy.base.utils.json.a.e();
        r7.put("uids", r1);     // Catch: JSONException -> L13
        r7.put("recType", 1);     // Catch: JSONException -> L11
    L16:
        HttpUtil.httpReqPostForJson(UriProvider.O0(), r7.toString(), null, new c(this, r0));
        return;
    L11:
        e = e;
        int r9 = 1;
    L15:
        com.yy.base.logger.m.l("ImRecommendGameInfoManager", "getIMRecommendGameInfoList e=%s", new Object[]{e});
        r0 = r9;
    L13:
        e = e;
        r9 = 0;
        goto L15
    }

    public static ImRecommendGameInfoManager valueOf(String r1) {
        return (ImRecommendGameInfoManager) Enum.valueOf(ImRecommendGameInfoManager.class, r1);
    }

    public static ImRecommendGameInfoManager[] values() {
        return (ImRecommendGameInfoManager[]) $VALUES.clone();
    }

    public void clearImTargetUidRecommendGameData() {
        this.mImTargetUidRecommendGameMap.clear();
    }

    public RecommendGameBean.GameReason getCurrentImRecommendReason() {
    L23:
        e = move-exception;
        com.yy.base.logger.m.l("ImRecommendGameInfoManager", "getCurrentImRecommendReason Exception=%s", new Object[]{e});
        return null;
    L4:
        if (this.mImTargetUidRecommendGameMap.containsKey(Long.valueOf(this.mTargetUid)) == false) goto L29;
        RecommendGameBean r3 = this.mImTargetUidRecommendGameMap.get(Long.valueOf(this.mTargetUid));     // Catch: Exception -> L23
        if (r3 == null) goto L30;
        List<RecommendGameBean.GameReasonListBean> r4 = r3.mUserGames;     // Catch: Exception -> L23
        if (r4 != null) goto L10;
        return null;
    L10:
        if (r4.size() <= 0) goto L32;
        RecommendGameBean.GameReasonListBean r5 = r4.get(0);     // Catch: Exception -> L23
        if (r5 != null) goto L14;
        return null;
    L14:
        if (r5.uid != this.mTargetUid) goto L34;
        List<RecommendGameBean.GameReason> r6 = r5.games;     // Catch: Exception -> L23
        if (r6 != null) goto L18;
        return null;
    L18:
        if (r6.size() <= 0) goto L36;
        RecommendGameBean.GameReason r7 = r5.games.get(0);     // Catch: Exception -> L23
        if (p1.E(r7.gameid) == true) goto L37;
        com.yy.base.logger.m.l("ImRecommendGameInfoManager", "gameReason.gameid=%s, gameReason.reason=%s", new Object[]{r7.gameid, r7.reason});     // Catch: Exception -> L23
        return r7;
    L37:
        return null;
    L36:
        return null;
    L34:
        return null;
    L32:
        return null;
    L30:
        return null;
    L29:
        return null;
    }

    public List<String> getIMDrawerGameIdList() {
        List<String> r0 = this.mImGameIdList;
        if (r0 == null) goto L5;
        return r0;
    L5:
        this.mImGameIdList = new CopyOnWriteArrayList();
        List<GameInfo> r1 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getIMGameInfoList();
        if (r1 == null) goto L16;
        if (r1.size() <= 0) goto L16;
        Iterator<GameInfo> r2 = r1.iterator();
    L11:
        if (r2.hasNext() == false) goto L16;
        GameInfo r3 = r2.next();
        if (r3 == null) goto L11;
        this.mImGameIdList.add(r3.gid);
    L16:
        return this.mImGameIdList;
    }

    public List<GameInfo> getImRecommendGameInfoList(long r1) {
        return getImRecommendGameInfoListNew();
    }

    public List<GameInfo> getImRecommendGameInfoListNew() {
        return this.newGameList;
    }

    public List<GameInfo> getImRecommendGameInfoListOld(long r3) {
        if (this.mImTargetUidRecommendGameMap.containsKey(Long.valueOf(r3)) == true) goto L5;
        return null;
    L5:
        return parseGameInfoList(this.mImTargetUidRecommendGameMap.get(Long.valueOf(r3)));
    }

    public String getMatchReason() {
        com.yy.base.logger.m.l("ImRecommendGameInfoManager", "getMatchReason=%s", new Object[]{this.mMatchReason});
        return this.mMatchReason;
    }

    public int getMatchReasonType() {
        return this.mMatchReasonType;
    }

    public String getToken(long r3) {
        if (this.mImTargetUidRecommendGameMap.containsKey(Long.valueOf(r3)) == false) goto L8;
        RecommendGameBean r4 = this.mImTargetUidRecommendGameMap.get(Long.valueOf(r3));
        if (r4 != null) goto L7;
        return null;
    L7:
        return r4.token;
    L8:
        return null;
    }

    public void init() {
        if (ServiceManagerProxy.d() == null) goto L5;
        ServiceManagerProxy.d().d(com.yy.hiyo.game.service.f.class, new a(this));
        return;
    L5:
        u.X(new b(this), 2000);
    }

    public boolean isCurrentIsRecommend() {
        return this.mCurrentIsRecommend;
    }

    public List<GameInfo> parseGameInfoList(RecommendGameBean r6) {
        if (r6 != null) goto L26;
        return null;
    L26:
        List<RecommendGameBean.GameReasonListBean> r7 = r6.mUserGames;     // Catch: Exception -> L22
        if (r7 != null) goto L7;
        return null;
    L7:
        if (r7.size() <= 0) goto L37;
        RecommendGameBean.GameReasonListBean r8 = r7.get(0);     // Catch: Exception -> L22
        if (r8 != null) goto L11;
        return null;
    L11:
        if (r8.games == null) goto L39;
        ArrayList r1 = new ArrayList();     // Catch: Exception -> L22
        Iterator<RecommendGameBean.GameReason> r9 = r8.games.iterator();     // Catch: Exception -> L22
    L14:
        if (r9.hasNext() == false) goto L21;
        RecommendGameBean.GameReason r2 = r9.next();     // Catch: Exception -> L22
        if (p1.E(r2.gameid) == true) goto L14;
        GameInfo r3 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r2.gameid);     // Catch: Exception -> L22
        if (r3 == null) goto L14;
        r1.add(r3);     // Catch: Exception -> L22
        goto L14
    L21:
        return r1;
    L39:
        return null;
    L37:
        return null;
    L22:
        e = move-exception;
        com.yy.base.logger.m.l("ImRecommendGameInfoManager", "parseGameInfoList Exception=%s", new Object[]{e});
        return null;
    }

    public void requestIMRecommendGameInfoList(long r2) {
        requestIMRecommendGameInfoList(r2, getIMDrawerGameIdList());
    }

    public void setCurrentImRecommend(boolean r1, String r2, long r3) {
        this.mCurrentIsRecommend = r1;
        this.mCurrentRecommendGameId = r2;
        this.mTargetUid = r3;
    }

    public void setMatchReason(String r4) {
        com.yy.base.logger.m.l("ImRecommendGameInfoManager", "setMatchReason=%s", new Object[]{r4});
        this.mMatchReason = r4;
    }

    public void setMatchReasonType(int r1) {
        this.mMatchReasonType = r1;
    }
}
