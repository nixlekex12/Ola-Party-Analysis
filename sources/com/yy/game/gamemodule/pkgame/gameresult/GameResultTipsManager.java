package com.yy.game.gamemodule.pkgame.gameresult;

import com.hiyo.grace.v1;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespCallback;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.d1;
import com.yy.hiyo.game.base.bean.GameDef;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final enum GameResultTipsManager extends Enum<GameResultTipsManager> {
    private static final /* synthetic */ GameResultTipsManager[] $VALUES = null;
    public static final GameResultTipsManager Instance = null;
    private List<String> mCoGameList;
    private List<String> mCoPlayAgainList;
    private List<String> mDoublePkGameLoseList;
    private List<String> mDoublePkGamePlayAgainLoseList;
    private List<String> mDoublePkGamePlayAgainTieList;
    private List<String> mDoublePkGamePlayAgainWinList;
    private List<String> mDoublePkGameTieList;
    private List<String> mDoublePkGameWinList;
    private int mGameMode;
    private GameDef.GameResult mGameResult;
    private boolean mIsExitFromGame;
    private boolean mIsLikeShow;
    private int mJoinFrom;
    private List<String> mSinglePkGameLoseList;
    private List<String> mSinglePkGamePlayAgainLoseList;
    private List<String> mSinglePkGamePlayAgainTieList;
    private List<String> mSinglePkGamePlayAgainWinList;
    private List<String> mSinglePkGameTieList;
    private List<String> mSinglePkGameWinList;
    private long mTargetUid;

    class a implements INetRespCallback<JSONObject> {
        final /* synthetic */ GameResultTipsManager a;

        a(GameResultTipsManager r1) {
            this.a = r1;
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
        public void onError(com.hiyo.grace.g r1, Exception r2, int r3) {
            com.yy.base.logger.m.l("GameResultTipsManager", "getBubbleConfig出错:%s", new Object[]{r2.toString()});
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r12, BaseResponseBean<JSONObject> r13, int r14) {
            if (r13.isSuccess() == true) goto L65;
            com.yy.base.logger.m.l("GameResultTipsManager", "请求失败:%s", new Object[]{r13});
            return;
        L65:
            com.yy.base.logger.m.l("GameResultTipsManager", "getResultTipsConfig:%s", new Object[]{r12});     // Catch: Exception -> L61
            JSONObject r15 = com.yy.base.utils.json.a.f(r12).optJSONObject(RemoteMessageConst.DATA);     // Catch: Exception -> L61
            if (r15 != null) goto L10;
            com.yy.base.logger.m.l("GameResultTipsManager", "getResultTipsConfig拿到的dataJson为空", new Object[0]);     // Catch: Exception -> L61
            return;
        L10:
            if (r15.has("pk1v1") == false) goto L20;
            JSONObject r16 = r15.optJSONObject("pk1v1");     // Catch: Exception -> L61
            if (r16 == null) goto L20;
            if (r16.has("bubble_text") == false) goto L17;
            JSONObject r0 = r16.optJSONObject("bubble_text");     // Catch: Exception -> L61
            GameResultTipsManager r7 = this.a;     // Catch: Exception -> L61
            GameResultTipsManager.access$300(r7, r0, GameResultTipsManager.access$000(r7), GameResultTipsManager.access$100(this.a), GameResultTipsManager.access$200(this.a));     // Catch: Exception -> L61
        L17:
            if (r16.has("button_text") == false) goto L20;
            JSONObject r17 = r16.optJSONObject("button_text");     // Catch: Exception -> L61
            GameResultTipsManager r1 = this.a;     // Catch: Exception -> L61
            GameResultTipsManager.access$300(r1, r17, GameResultTipsManager.access$400(r1), GameResultTipsManager.access$500(this.a), GameResultTipsManager.access$600(this.a));     // Catch: Exception -> L61
        L20:
            if (r15.has("pk2v2") == false) goto L30;
            JSONObject r18 = r15.optJSONObject("pk2v2");     // Catch: Exception -> L61
            if (r18 == null) goto L30;
            if (r18.has("bubble_text") == false) goto L27;
            JSONObject r19 = r18.optJSONObject("bubble_text");     // Catch: Exception -> L61
            GameResultTipsManager r2 = this.a;     // Catch: Exception -> L61
            GameResultTipsManager.access$300(r2, r19, GameResultTipsManager.access$700(r2), GameResultTipsManager.access$800(this.a), GameResultTipsManager.access$900(this.a));     // Catch: Exception -> L61
        L27:
            if (r18.has("button_text") == false) goto L30;
            JSONObject r110 = r18.optJSONObject("button_text");     // Catch: Exception -> L61
            GameResultTipsManager r111 = this.a;     // Catch: Exception -> L61
            GameResultTipsManager.access$300(r111, r110, GameResultTipsManager.access$1000(r111), GameResultTipsManager.access$1100(this.a), GameResultTipsManager.access$1200(this.a));     // Catch: Exception -> L61
        L30:
            if (r15.has("co_game") == false) goto L72;
            JSONObject r112 = r15.optJSONObject("co_game");     // Catch: Exception -> L61
            if (r112 != null) goto L34;
            return;
        L34:
            if (r112.has("bubble_text") == false) goto L48;
            JSONObject r113 = r112.optJSONObject("bubble_text");     // Catch: Exception -> L61
            if (r113 == null) goto L48;
            if (r113.has("co_game") == false) goto L48;
            JSONArray r114 = r113.optJSONArray("co_game");     // Catch: Exception -> L61
            if (r114 == null) goto L48;
            int r115 = r114.length();     // Catch: Exception -> L61
            int r3 = 0;
        L42:
            if (r3 >= r115) goto L48;
            if (GameResultTipsManager.access$1300(this.a) == null) goto L46;
            GameResultTipsManager.access$1300(this.a).add(r114.getString(r3));     // Catch: Exception -> L61
        L46:
            r3 = r3 + 1;     // Catch: Exception -> L61
        L48:
            if (r112.has("button_text") == false) goto L74;
            JSONObject r116 = r112.optJSONObject("button_text");     // Catch: Exception -> L61
            if (r116 != null) goto L52;
            return;
        L52:
            if (r116.has("co_game") == false) goto L76;
            JSONArray r117 = r116.optJSONArray("co_game");     // Catch: Exception -> L61
            if (r117 == null) goto L77;
            int r118 = r117.length();     // Catch: Exception -> L61
            int r119 = 0;
        L56:
            if (r119 >= r118) goto L79;
            if (GameResultTipsManager.access$1400(this.a) == null) goto L60;
            GameResultTipsManager.access$1400(this.a).add(r117.getString(r119));     // Catch: Exception -> L61
        L60:
            r119 = r119 + 1;
            goto L56
        L79:
            return;
        L77:
            return;
        L76:
            return;
        L74:
            return;
        L72:
            return;
        L61:
            e = move-exception;
            com.yy.base.logger.m.d("GameResultTipsManager", "getBubbleConfig出错:%s", new Object[]{e.toString()});
        }
    }

    static {
        GameResultTipsManager r0 = new GameResultTipsManager("Instance", 0);
        Instance = r0;
        $VALUES = new GameResultTipsManager[]{r0};
    }

    private GameResultTipsManager(String r1, int r2) {
        super(r1, r2);
        this.mSinglePkGameWinList = new ArrayList();
        this.mSinglePkGameLoseList = new ArrayList();
        this.mSinglePkGameTieList = new ArrayList();
        this.mDoublePkGameWinList = new ArrayList();
        this.mDoublePkGameLoseList = new ArrayList();
        this.mDoublePkGameTieList = new ArrayList();
        this.mCoGameList = new ArrayList();
        this.mSinglePkGamePlayAgainWinList = new ArrayList();
        this.mSinglePkGamePlayAgainLoseList = new ArrayList();
        this.mSinglePkGamePlayAgainTieList = new ArrayList();
        this.mDoublePkGamePlayAgainWinList = new ArrayList();
        this.mDoublePkGamePlayAgainLoseList = new ArrayList();
        this.mDoublePkGamePlayAgainTieList = new ArrayList();
        this.mCoPlayAgainList = new ArrayList();
        this.mIsLikeShow = true;
    }

    static /* synthetic */ List access$000(GameResultTipsManager r0) {
        return r0.mSinglePkGameWinList;
    }

    static /* synthetic */ List access$100(GameResultTipsManager r0) {
        return r0.mSinglePkGameLoseList;
    }

    static /* synthetic */ List access$1000(GameResultTipsManager r0) {
        return r0.mDoublePkGamePlayAgainWinList;
    }

    static /* synthetic */ List access$1100(GameResultTipsManager r0) {
        return r0.mDoublePkGamePlayAgainLoseList;
    }

    static /* synthetic */ List access$1200(GameResultTipsManager r0) {
        return r0.mDoublePkGamePlayAgainTieList;
    }

    static /* synthetic */ List access$1300(GameResultTipsManager r0) {
        return r0.mCoGameList;
    }

    static /* synthetic */ List access$1400(GameResultTipsManager r0) {
        return r0.mCoPlayAgainList;
    }

    static /* synthetic */ List access$200(GameResultTipsManager r0) {
        return r0.mSinglePkGameTieList;
    }

    static /* synthetic */ void access$300(GameResultTipsManager r0, JSONObject r1, List r2, List r3, List r4) {
        r0.pickUpPkData(r1, r2, r3, r4);
    }

    static /* synthetic */ List access$400(GameResultTipsManager r0) {
        return r0.mSinglePkGamePlayAgainWinList;
    }

    static /* synthetic */ List access$500(GameResultTipsManager r0) {
        return r0.mSinglePkGamePlayAgainLoseList;
    }

    static /* synthetic */ List access$600(GameResultTipsManager r0) {
        return r0.mSinglePkGamePlayAgainTieList;
    }

    static /* synthetic */ List access$700(GameResultTipsManager r0) {
        return r0.mDoublePkGameWinList;
    }

    static /* synthetic */ List access$800(GameResultTipsManager r0) {
        return r0.mDoublePkGameLoseList;
    }

    static /* synthetic */ List access$900(GameResultTipsManager r0) {
        return r0.mDoublePkGameTieList;
    }

    private String getPKGameTips(List<String> r3, List<String> r4, List<String> r5) {
        GameDef.GameResult r0 = GameDef.GameResult.GAME_DRAW;
        GameDef.GameResult r1 = this.mGameResult;
        if (r0 != r1) goto L10;
        if (r5.size() <= 0) goto L19;
        String r6 = r5.get(getRandomIndex(r5.size()));
    L8:
        return r6;
    L19:
        return "";
    L10:
        if (GameDef.GameResult.GAME_LOSE != r1) goto L15;
        if (r3.size() <= 0) goto L21;
        r6 = r3.get(getRandomIndex(r3.size()));
        goto L8
    L21:
        return "";
    L15:
        if (GameDef.GameResult.GAME_WIN == r1) goto L17;
        return "";
    L17:
        if (r4.size() <= 0) goto L23;
        r6 = r4.get(getRandomIndex(r4.size()));
        goto L8
    L23:
        return "";
    }

    private int getRandomIndex(int r3) {
        Random r0 = new Random();
        if (r3 > 1) goto L5;
        return 0;
    L5:
        return r0.nextInt(r3 - 1);
    }

    private boolean isInviteTipsShow() {
        int r0 = new Random().nextInt(2);
        com.yy.base.logger.m.l("GameResultTipsManager", "Uid:%s, 对比数:%s, 随机数:%s", new Object[]{Long.valueOf(this.mTargetUid), 2, Integer.valueOf(r0)});
        Object[] r2 = new Object[2];
        r2[0] = Boolean.valueOf(SystemUtils.r(this.mTargetUid));
        int r6 = this.mJoinFrom;
        GameContextDef$JoinFrom r7 = GameContextDef$JoinFrom.FROM_MATCH;
        if (r6 != r7.getId()) goto L5;
        boolean r8 = true;
    L6:
        r2[1] = Boolean.valueOf(r8);
        com.yy.base.logger.m.l("GameResultTipsManager", "isAi:%s, isFromMatch:%s", r2);
        com.yy.base.logger.m.l("GameResultTipsManager", "自己是否逃跑:%s, 是否需要出现点赞引导气泡:%s", new Object[]{Boolean.valueOf(this.mIsExitFromGame), Boolean.valueOf(this.mIsLikeShow)});
        if (SystemUtils.r(this.mTargetUid) == false) goto L9;
        return false;
    L9:
        if (this.mIsExitFromGame == false) goto L11;
        return false;
    L11:
        if (this.mJoinFrom != r7.getId()) goto L19;
        if (r0 == 1) goto L14;
        return false;
    L14:
        if (this.mIsLikeShow == true) goto L21;
        return true;
    L21:
        return false;
    L19:
        return false;
    L5:
        r8 = false;
        goto L6
    }

    private void pickUpPkData(JSONObject r8, List<String> r9, List<String> r10, List<String> r11) {
        if (r8 != null) goto L36;
        return;
    L36:
    L33:
        e = move-exception;
        com.yy.base.logger.m.l("GameResultTipsManager", "pickUpPkData出错:%s", new Object[]{e});
        return;
    L7:
        if (r8.has("pk_game_win") == false) goto L16;
        JSONArray r2 = r8.optJSONArray("pk_game_win");     // Catch: Exception -> L33
        if (r2 == null) goto L16;
        int r4 = r2.length();     // Catch: Exception -> L33
        int r5 = 0;
    L11:
        if (r5 >= r4) goto L16;
        if (r9 == null) goto L14;
        r9.add(r2.getString(r5));     // Catch: Exception -> L33
    L14:
        r5 = r5 + 1;     // Catch: Exception -> L33
    L16:
        if (r8.has("pk_game_lose") == false) goto L25;
        JSONArray r12 = r8.optJSONArray("pk_game_lose");     // Catch: Exception -> L33
        if (r12 == null) goto L25;
        int r1 = r12.length();     // Catch: Exception -> L33
        int r3 = 0;
    L20:
        if (r3 >= r1) goto L25;
        if (r10 == null) goto L23;
        r10.add(r12.getString(r3));     // Catch: Exception -> L33
    L23:
        r3 = r3 + 1;     // Catch: Exception -> L33
    L25:
        if (r8.has("pk_game_tie") == false) goto L47;
        JSONArray r13 = r8.optJSONArray("pk_game_tie");     // Catch: Exception -> L33
        if (r13 == null) goto L48;
        int r14 = r13.length();     // Catch: Exception -> L33
        int r15 = 0;
    L29:
        if (r15 >= r14) goto L49;
        if (r11 == null) goto L32;
        r11.add(r13.getString(r15));     // Catch: Exception -> L33
    L32:
        r15 = r15 + 1;
        goto L29
    L49:
        return;
    L48:
        return;
    }

    private boolean randomValue() {
        if (new Random().nextInt(2) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static GameResultTipsManager valueOf(String r1) {
        return (GameResultTipsManager) Enum.valueOf(GameResultTipsManager.class, r1);
    }

    public static GameResultTipsManager[] values() {
        return (GameResultTipsManager[]) $VALUES.clone();
    }

    public String getGameInviteTips() {
        if (isInviteTipsShow() == false) goto L18;
        int r0 = this.mGameMode;
        if (r0 != 1) goto L9;
        return getPKGameTips(this.mSinglePkGameWinList, this.mSinglePkGameLoseList, this.mSinglePkGameTieList);
    L9:
        if (r0 != 5) goto L15;
        if (this.mCoGameList.size() <= 0) goto L18;
        List<String> r1 = this.mCoGameList;
        return r1.get(getRandomIndex(r1.size()));
    L15:
        if (r0 != 7) goto L18;
        return getPKGameTips(this.mDoublePkGameWinList, this.mDoublePkGameLoseList, this.mDoublePkGameTieList);
    L18:
        return "";
    }

    public String getPlayAgainTips() {
        int r0 = this.mGameMode;
        if (r0 != 1) goto L7;
        return getPKGameTips(this.mSinglePkGamePlayAgainWinList, this.mSinglePkGamePlayAgainLoseList, this.mSinglePkGamePlayAgainTieList);
    L7:
        if (r0 != 5) goto L13;
        if (this.mCoPlayAgainList.size() <= 0) goto L16;
        List<String> r1 = this.mCoPlayAgainList;
        return r1.get(getRandomIndex(r1.size()));
    L16:
        return "";
    L13:
        if (r0 == 7) goto L15;
        return "";
    L15:
        return getPKGameTips(this.mDoublePkGamePlayAgainWinList, this.mDoublePkGamePlayAgainLoseList, this.mDoublePkGamePlayAgainTieList);
    }

    public void initCondition(int r1, long r2, boolean r4, int r5) {
        this.mJoinFrom = r1;
        this.mTargetUid = r2;
        this.mIsExitFromGame = r4;
        this.mGameMode = r5;
        if (d1.e("game_result_like_show" + com.yy.appbase.account.b.n()) == false) goto L5;
        this.mIsLikeShow = d1.g("game_result_like_show" + com.yy.appbase.account.b.n(), true);
        return;
    L5:
        this.mIsLikeShow = true;
    }

    public void initConfig() {
        if (this.mSinglePkGameWinList.size() <= 0) goto L5;
        return;
    L5:
        HttpUtil.httpReq(UriProvider.Q0(), null, 1, new a(this));
    }

    public void setGameResult(GameDef.GameResult r3) {
        this.mGameResult = r3;
        com.yy.base.logger.m.l("GameResultTipsManager", "拿到的游戏结果:%s", new Object[]{r3});
    }
}
