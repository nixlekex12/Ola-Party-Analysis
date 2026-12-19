package com.yy.hiyo.game.framework.bean;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hiyo.grace.v1;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.abtest.ABConfig;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.framework.core.v;
import com.yy.hiyo.game.base.GameModel;
import com.yy.hiyo.game.base.IMGamePkAcceptNotifyBean;
import com.yy.hiyo.game.base.IMGamePkCancelNotifyBean;
import com.yy.hiyo.game.base.IMGamePkNotifyBean;
import com.yy.hiyo.game.base.PkGameResource;
import com.yy.hiyo.game.base.bean.CoinGradeInfo;
import com.yy.hiyo.game.base.bean.GameDef;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameMatchNotifyRes;
import com.yy.hiyo.game.base.bean.MatchPoolAnswerNotifyRes;
import com.yy.hiyo.game.base.bean.MatchPoolDownloadFinishReq;
import com.yy.hiyo.game.base.bean.MatchPoolInviteAnswerReq;
import com.yy.hiyo.game.base.bean.MatchPoolInviteNotifyRes;
import com.yy.hiyo.im.base.ImRecommendGameInfoManager;
import common.Header;
import ikxd.gameresult.PKWinStreakPush;
import ikxd.gameresult.PushProto;
import ikxd.gameresult.PushResultUri;
import ikxd.pkgame.AcceptMatchInviteNotify;
import ikxd.pkgame.AcceptMatchInviteReq;
import ikxd.pkgame.CancelMatchInviteNotify;
import ikxd.pkgame.GameDownloadFinishReq;
import ikxd.pkgame.IKXDPKGameUri;
import ikxd.pkgame.IKXDPkGameProto;
import ikxd.pkgame.MatchInviteNotify;
import ikxd.pkgame.PPkGameImPkAcceptNotify;
import ikxd.pkgame.PPkGameImPkCancelNotify;
import ikxd.pkgame.PPkGameImPkNotify;
import ikxd.pkgame.PPkGameUserMatchCancelReq;
import ikxd.pkgame.PPkGameUserMatchHeartbeatReq;
import ikxd.pkgame.PPkGameUserMatchNotify;
import ikxd.pkgame.PPkGameUserMatchReq;
import ikxd.pkgame.PPkGameUserMatchRes;
import ikxd.pkgame.PPkGameUserMatchType;
import ikxd.pkgame.RejectMatchInviteReq;
import ikxd.pkgame.TeammateInfo;
import ikxd.pkgame.User2V2MatchNotify;
import ikxd.pkgame.User2V2TeammateLeaveNotify;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.ihago.money.api.mpl.GetUserVitalityRupeeRes;
import net.ihago.money.api.mpl.GetVitalityRupeeReq;

/* JADX INFO: loaded from: classes8.dex */
public final enum GameDataModel extends Enum<GameDataModel> {
    private static final /* synthetic */ GameDataModel[] $VALUES = null;
    public static final Map<String, Integer> game_lose_count = null;
    public static final GameDataModel instance = null;
    public static final Map<String, GamePlayCountBean> mGamePlayedMap = null;
    public static final Map<String, com.yy.hiyo.game.framework.bean.h> mModePlayedMap = null;
    private final p gameProtoNotify;
    private final Runnable mBeatConsumeTimer;
    private volatile long mBeatTime;
    private final Runnable mBeatTimer;
    private volatile long mCurrentMatchSeqID;
    private final ConcurrentLinkedQueue<r> mGameMatchListener;
    private final com.yy.hiyo.proto.callback.f<PushProto> mGameResultNotify;
    private String mMatchGameId;
    private int mMatchState;
    private final ConcurrentLinkedQueue<com.yy.hiyo.game.service.callback.j> mPKGameListener;
    private PKWinStreakPush mWinStreakData;

    @Retention(RetentionPolicy.SOURCE)
    public @interface MatchState {
    }

    class a extends com.yy.hiyo.proto.callback.k<IKXDPkGameProto> {
        final /* synthetic */ GameDataModel g;

        a(GameDataModel r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            x((IKXDPkGameProto) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(@Nullable AndroidMessage r1) {
            x((IKXDPkGameProto) r1);
        }

        public void x(@Nullable IKXDPkGameProto r3) {
            com.yy.base.logger.m.l("GameDataModel", "gameMatchCancelReq 取消匹配成功", new Object[0]);
        }
    }

    class b implements com.yy.hiyo.proto.callback.f<PushProto> {
        final /* synthetic */ GameDataModel a;

        b(GameDataModel r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NonNull PushProto r6) {
        L11:
            e = move-exception;
            com.yy.base.logger.m.e("GameDataModel", e);
            return;
        L4:
            if (r6.uri != PushResultUri.kPKWinStreakPush) goto L16;
            GameDataModel.access$802(this.a, PKWinStreakPush.ADAPTER.decode(r6.data));     // Catch: Exception -> L11
            Object[] r1 = new Object[1];     // Catch: Exception -> L11
            if (GameDataModel.access$800(this.a) != null) goto L8;
            String r3 = "null";
        L9:
            r1[0] = r3;     // Catch: Exception -> L11
            com.yy.base.logger.m.l("GameDataModel", "receive WinStreakPush data %s", r1);     // Catch: Exception -> L11
            return;
        L8:
            r3 = "win streak count " + GameDataModel.access$800(this.a).win_streak_count;     // Catch: Exception -> L11
            goto L9
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public String h1() {
            return "ikxd_game";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
            a((PushProto) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    class c extends com.yy.hiyo.proto.callback.d<GetUserVitalityRupeeRes> {
        final /* synthetic */ com.yy.appbase.callback.b d;
        final /* synthetic */ GameDataModel f;

        class a implements Runnable {
            final /* synthetic */ c a;

            a(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.logger.m.d("GameDataModel", "getMplRewardLimit timeout", new Object[0]);
                this.a.d.W8(0, "timeout", new Object[0]);
            }
        }

        class b implements Runnable {
            final /* synthetic */ c a;

            b(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.logger.m.d("GameDataModel", "getMplRewardLimit timeout", new Object[0]);
                this.a.d.W8(0, "timeout", new Object[0]);
            }
        }

        c(GameDataModel r1, com.yy.appbase.callback.b r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new b(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            u.W(new a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull GetUserVitalityRupeeRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull GetUserVitalityRupeeRes r2, long r3, String r5) {
            com.yy.base.logger.m.l("GameDataModel", "getMplRewardLimit success", new Object[0]);
            this.d.O1(r2, new Object[0]);
        }
    }

    class d extends com.yy.hiyo.proto.callback.d<IKXDPkGameProto> {
        final /* synthetic */ MatchPoolInviteAnswerReq d;
        final /* synthetic */ GameDataModel f;

        d(GameDataModel r1, MatchPoolInviteAnswerReq r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((IKXDPkGameProto) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return true;
        }

        public void m(@Nullable IKXDPkGameProto r3) {
            if (this.d.getAccept() == false) goto L5;
            IKXDPKGameUri r0 = IKXDPKGameUri.kUriAcceptMatchInviteRes;
        L6:
            if (r3 != null) goto L8;
        L10:
            com.yy.base.logger.m.d("GameDataModel", "answerMatchPoolInvite accept: " + this.d.getAccept() + " response null", new Object[0]);
            return;
        L8:
            if (r3.uri != r0) goto L10;
            return;
        L5:
            r0 = IKXDPKGameUri.kUriRejectMatchInviteRes;
            goto L6
        }
    }

    class e extends com.yy.hiyo.proto.callback.d<IKXDPkGameProto> {
        final /* synthetic */ GameDataModel d;

        e(GameDataModel r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((IKXDPkGameProto) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return true;
        }

        public void m(@Nullable IKXDPkGameProto r3) {
            if (r3 != null) goto L4;
        L8:
            com.yy.base.logger.m.d("GameDataModel", "answerMatchPoolDownloadFinish response null", new Object[0]);
            return;
        L4:
            if (r3.uri != IKXDPKGameUri.kUriGameDownloadFinishRes) goto L8;
            if (r3.game_download_finish_res == null) goto L8;
        }
    }

    static /* synthetic */ class f {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[IKXDPKGameUri.values().length];
            a = r0;
            r0[IKXDPKGameUri.kUriMatchInviteNotify.ordinal()] = 1;     // Catch: NoSuchFieldError -> L13
        L24:
            a[IKXDPKGameUri.kUriAcceptMatchInviteNotify.ordinal()] = 2;     // Catch: NoSuchFieldError -> L14
        L28:
            a[IKXDPKGameUri.kUriCancelMatchInviteNotify.ordinal()] = 3;     // Catch: NoSuchFieldError -> L15
        L38:
            a[IKXDPKGameUri.kUriIKXDPkGameUserMatchNotify.ordinal()] = 4;     // Catch: NoSuchFieldError -> L16
        L26:
            a[IKXDPKGameUri.kUriUser2V2MatchNotify.ordinal()] = 5;     // Catch: NoSuchFieldError -> L17
        L30:
            a[IKXDPKGameUri.kUriIKXDPkGameImPkNotify.ordinal()] = 6;     // Catch: NoSuchFieldError -> L18
        L32:
            a[IKXDPKGameUri.kUriIKXDPKGameImPkAcceptNotify.ordinal()] = 7;     // Catch: NoSuchFieldError -> L19
        L34:
            a[IKXDPKGameUri.kUriIKXDPkGameImPkCancelNotify.ordinal()] = 8;     // Catch: NoSuchFieldError -> L20
        L22:
            a[IKXDPKGameUri.kUriUser2V2TeammateLeaveNotify.ordinal()] = 9;     // Catch: NoSuchFieldError -> L21
            return;
        }
    }

    class g implements INetRespCallback<Object> {
        final /* synthetic */ GameDataModel a;

        g(GameDataModel r1) {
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
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r1, BaseResponseBean<Object> r2, int r3) {
        }
    }

    class h implements INetRespCallback<Object> {
        final /* synthetic */ GameDataModel a;

        h(GameDataModel r1) {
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
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r1, BaseResponseBean<Object> r2, int r3) {
        }
    }

    class i implements INetRespCallback<Object> {
        final /* synthetic */ GameDataModel a;

        i(GameDataModel r1) {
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
            com.yy.base.logger.m.d("GameDataModel", "report game force exit fail", new Object[0]);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r1, BaseResponseBean<Object> r2, int r3) {
            com.yy.base.logger.m.l("GameDataModel", "report game force exit:%s", new Object[]{r1});
        }
    }

    class j implements INetRespCallback<Object> {
        final /* synthetic */ GameDataModel a;

        j(GameDataModel r1) {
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
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r1, BaseResponseBean<Object> r2, int r3) {
        }
    }

    class k implements INetRespCallback<Object> {
        final /* synthetic */ GameDataModel a;

        k(GameDataModel r1) {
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
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r1, BaseResponseBean<Object> r2, int r3) {
        }
    }

    class l implements INetRespCallback<Object> {
        final /* synthetic */ GameDataModel a;

        l(GameDataModel r1) {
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
            com.yy.base.logger.m.d("GameDataModel", "postGameResult error " + r2.toString(), new Object[0]);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r1, BaseResponseBean<Object> r2, int r3) {
        }
    }

    class m extends com.yy.hiyo.proto.callback.d<IKXDPkGameProto> {
        final /* synthetic */ GameDataModel d;

        m(GameDataModel r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((IKXDPkGameProto) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            com.yy.base.logger.m.l("GameDataModel", "gameMatchReq retryWhenError:", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.logger.m.l("GameDataModel", "gameMatchReq retryWhenTimeout:", new Object[0]);
            return false;
        }

        public void m(@Nullable IKXDPkGameProto r24) {
            com.yy.base.logger.m.l("GameDataModel", "1.1 请求匹配 gameMatchReq onResponse", new Object[0]);
            if (com.yy.hiyo.game.framework.report.metric.a.a <= 0) goto L5;
            long r2 = SystemClock.elapsedRealtime() - com.yy.hiyo.game.framework.report.metric.a.a;
        L6:
            com.yy.hiyo.game.framework.report.metric.a.a = 0;
            if (r24 != null) goto L10;
            com.yy.hiyo.game.framework.report.metric.b.a("pkGame/kUriIKXDPkGameUserMatchReq", r2, "10009");
            return;
        L10:
            this.d.stopGameMatchConsumeBeat();
            Header r7 = r24.header;
            com.yy.base.logger.m.l("GameDataModel", "gameMatchReq onResponse seqid=%s,code %s", new Object[]{r7.seqid, r7.code});
            if (r7.seqid.longValue() >= GameDataModel.access$000(this.d)) goto L14;
            com.yy.hiyo.game.framework.report.metric.b.a("pkGame/kUriIKXDPkGameUserMatchReq", r2, "10008");
            return;
        L14:
            GameDataModel.access$002(this.d, r7.seqid.longValue());
            long r8 = r7.code.longValue();
            if (r8 == 1001) goto L50;
            if (r8 == 1010) goto L50;
            if (r8 == 1011) goto L50;
            if (r8 == 1013) goto L50;
            if (r8 == 1014) goto L50;
            if (r8 == 1015) goto L50;
            if (r24.uri == IKXDPKGameUri.kUriIKXDPkGameUserMatchRes) goto L30;
        L47:
            com.yy.hiyo.game.framework.report.metric.b.a("pkGame/kUriIKXDPkGameUserMatchReq", r2, "99999");
            return;
        L30:
            if (r7.code.longValue() != 0) goto L47;
            PPkGameUserMatchRes r0 = r24.user_match_res;
            if (r0 == null) goto L47;
            GameDataModel.access$202(this.d, r0.heartbeat_interval_seconds.longValue());
            com.yy.base.logger.m.l("GameDataModel", "kUriIKXDPkGameUserMatchRes beatTime:" + GameDataModel.access$200(this.d), new Object[0]);
            if (GameDataModel.access$200(this.d) > 0) goto L36;
            GameDataModel.access$202(this.d, 3);
        L36:
            com.yy.hiyo.game.framework.report.metric.b.a("pkGame/kUriIKXDPkGameUserMatchReq", r2, "0");
            com.yy.hiyo.game.framework.report.metric.a.a = SystemClock.elapsedRealtime();
            monitor-enter(GameDataModel.class);
        L44:
            th = move-exception;
            throw th;
        L39:
            if (GameDataModel.access$300(this.d) != 0) goto L41;
            GameDataModel.access$302(this.d, 1);     // Catch: Throwable -> L44
        L41:
            monitor-exit(GameDataModel.class);     // Catch: Throwable -> L44
            GameDataModel.access$400(this.d);
            return;
        L50:
            if (GameDataModel.access$100(this.d) == null) goto L70;
            if (r8 != 1001) goto L54;
            int r1 = 4;
        L58:
            if (r8 != 1013) goto L61;
            r1 = 8;
        L66:
            com.yy.hiyo.game.framework.report.metric.b.a("pkGame/kUriIKXDPkGameUserMatchReq", r2, com.yy.hiyo.game.framework.report.metric.a.a(r1));
            Iterator r3 = GameDataModel.access$100(this.d).iterator();
        L68:
            if (r3.hasNext() == false) goto L74;
            ((r) r3.next()).Vl(r1);
            goto L68
        L74:
            return;
        L61:
            if (r8 != 1014) goto L64;
            r1 = 9;
            goto L66
        L64:
            if (r8 != 1015) goto L66;
            r1 = 10;
            goto L66
        L54:
            if (r8 != 1010) goto L56;
            r1 = 5;
            goto L58
        L56:
            r1 = 6;
            goto L58
        L70:
            return;
        L5:
            r2 = 0;
            goto L6
        }
    }

    class n implements Runnable {
        final /* synthetic */ GameDataModel a;

        n(GameDataModel r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(n r0) {
            r0.b();
        }

        private /* synthetic */ void b() {
            if (GameDataModel.access$100(this.a) == null) goto L8;
            Iterator r0 = GameDataModel.access$100(this.a).iterator();
        L6:
            if (r0.hasNext() == false) goto L10;
            ((r) r0.next()).h7();
            goto L6
        L10:
            return;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.logger.m.l("GameDataModel", "mBeatConsumeTimer run", new Object[0]);
            this.a.gameMatchCancelReq(3);
            this.a.stopGameMatchBeat();
            u.Z(GameDataModel.access$500(this.a));
            u.W(new com.yy.hiyo.game.framework.bean.e(this));
        }
    }

    class o extends com.yy.hiyo.proto.callback.k<IKXDPkGameProto> {
        final /* synthetic */ GameDataModel g;

        o(GameDataModel r1) {
            this.g = r1;
        }

        public static /* synthetic */ void x(o r0) {
            r0.y();
        }

        private /* synthetic */ void y() {
            if (GameDataModel.access$300(this.g) != 1) goto L8;
            com.yy.base.logger.m.d("GameDataModel", "gameMatchHeartBeatReq 匹配失败, call stopGameMatchBeat", new Object[0]);
            this.g.stopGameMatchBeat();
            Iterator r0 = GameDataModel.access$100(this.g).iterator();
        L6:
            if (r0.hasNext() == false) goto L11;
            ((r) r0.next()).Vl(7);
            goto L6
        L11:
            return;
        L8:
            com.yy.base.logger.m.d("GameDataModel", "gameMatchHeartBeatReq 匹配失败, 但是 mMatchState != MATCH_ING, 不处理", new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            z((IKXDPkGameProto) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(@Nullable AndroidMessage r1) {
            z((IKXDPkGameProto) r1);
        }

        public void z(@Nullable IKXDPkGameProto r6) {
            if (r6 != null) goto L4;
            return;
        L4:
            if (r6.uri == IKXDPKGameUri.kUriIKXDPkGameUserMatchHeartbeatRes) goto L6;
            return;
        L6:
            if (r6.user_match_heartbeat_res.exist_uid.longValue() != 2) goto L11;
            com.yy.base.logger.m.d("GameDataModel", "gameMatchHeartBeatReq 匹配失败, error: exist_uid %s, getMatchRetryTime %s s", new Object[]{r6.user_match_heartbeat_res.exist_uid, Long.valueOf(this.g.getMatchRetryTime())});
            u.V(2000, new com.yy.hiyo.game.framework.bean.f(this));
            return;
        }
    }

    class p implements com.yy.hiyo.proto.callback.f<IKXDPkGameProto> {
        final /* synthetic */ GameDataModel a;

        class a implements Runnable {
            final /* synthetic */ r a;
            final /* synthetic */ MatchPoolInviteNotifyRes b;
            final /* synthetic */ p c;

            a(p r1, r r2, MatchPoolInviteNotifyRes r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.zm(this.b);
            }
        }

        class b implements Runnable {
            final /* synthetic */ r a;
            final /* synthetic */ MatchPoolAnswerNotifyRes b;
            final /* synthetic */ p c;

            b(p r1, r r2, MatchPoolAnswerNotifyRes r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.ct(this.b);
            }
        }

        class c implements Runnable {
            final /* synthetic */ r a;
            final /* synthetic */ GameMatch2v2NotifyRes.b b;
            final /* synthetic */ p c;

            c(p r1, r r2, GameMatch2v2NotifyRes.b r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                r r0 = this.a;
                if ((r0 instanceof q) == false) goto L6;
                ((q) r0).pr(this.b.f());
                return;
            }
        }

        class d implements Runnable {
            final /* synthetic */ r a;
            final /* synthetic */ User2V2TeammateLeaveNotify b;
            final /* synthetic */ p c;

            d(p r1, r r2, User2V2TeammateLeaveNotify r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                r r0 = this.a;
                if ((r0 instanceof q) == false) goto L6;
                ((q) r0).oO(this.b.pk_id);
                return;
            }
        }

        p(GameDataModel r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(r r0, GameMatchNotifyRes.Builder r1) {
            j(r0, r1);
        }

        private void b(IKXDPkGameProto r8) {
            User2V2MatchNotify r9 = r8.user_2V2_match_notify;
            if (r9 != null) goto L7;
            com.yy.base.logger.m.d("GameDataModel", "kUriUser2V2MatchNotify matchNotify is null", new Object[0]);
            return;
        L7:
            if (p1.k(r9.game_id, GameDataModel.access$600(this.a)) == false) goto L9;
            com.yy.base.logger.m.l("GameDataModel", "收到2v2游戏匹配成功通知", new Object[0]);
            this.a.gameMatchCancelReq(1);
            this.a.stopGameMatchBeat();
            this.a.stopGameMatchConsumeBeat();
            PkGameResource.Builder r0 = PkGameResource.newBuilder();
            r0.roomid(r9.resource.roomId).token(r9.resource.roomId.getBytes()).url(r9.resource.url);
            GameMatch2v2NotifyRes.b r1 = GameMatch2v2NotifyRes.newBuilder();
            r1.g(r9.game_id).h(r9.matchTips).k(r0.build());
            LinkedHashMap<Long, UserInfoKS> r2 = new LinkedHashMap();
            LinkedHashMap<Long, UserInfoKS> r3 = new LinkedHashMap();
            g0 r4 = (g0) ServiceManagerProxy.getService(g0.class);
            Iterator<TeammateInfo> r5 = r9.blue.iterator();
        L16:
            if (r5.hasNext() == false) goto L18;
            TeammateInfo r6 = r5.next();
            r2.put(r6.uid, r4.uK(r6));
            goto L16
        L18:
            Iterator<TeammateInfo> r10 = r9.red.iterator();
        L20:
            if (r10.hasNext() == false) goto L23;
            TeammateInfo r7 = r10.next();
            r3.put(r7.uid, r4.uK(r7));
            goto L20
        L23:
            if (r2.containsKey(Long.valueOf(com.yy.appbase.account.b.n())) == false) goto L25;
            r1.i(r2);
            r1.j(r3);
        L26:
            Iterator r11 = GameDataModel.access$100(this.a).iterator();
        L28:
            if (r11.hasNext() == false) goto L30;
            u.W(new c(this, (r) r11.next(), r1));
            goto L28
        L30:
            return;
        L25:
            r1.j(r2);
            r1.i(r3);
            goto L26
        L9:
            if (com.yy.hiyo.game.framework.report.metric.a.a <= 0) goto L11;
            long r12 = SystemClock.elapsedRealtime() - com.yy.hiyo.game.framework.report.metric.a.a;
        L12:
            com.yy.hiyo.game.framework.report.metric.a.a = 0;
            com.yy.hiyo.game.framework.report.metric.b.a("pkGame/kUriIKXDPkGameUserMatchNotify", r12, "10005");
            return;
        L11:
            r12 = 0;
            goto L12
        }

        private void c(IKXDPkGameProto r4) {
            com.yy.base.logger.m.l("GameDataModel", "kUriIKXDPkGameImPkCancelNotify", new Object[0]);
            User2V2TeammateLeaveNotify r5 = r4.user_2V2_teammate_leave_notify;
            Iterator r0 = GameDataModel.access$100(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            u.W(new d(this, (r) r0.next(), r5));
            goto L4
        }

        private void d(IKXDPkGameProto r10) {
            PPkGameUserMatchNotify r11 = r10.user_match_notify;
            if (r11 != null) goto L7;
            com.yy.base.logger.m.w("GameDataModel", "kUriIKXDPkGameUserMatchNotify fail, notify is null", new Object[0]);
            return;
        L7:
            if (p1.k(r11.game_id, GameDataModel.access$600(this.a)) == true) goto L14;
            com.yy.base.logger.m.d("GameDataModel", "kUriIKXDPkGameUserMatchNotify fail, game not match: " + r11.game_id, new Object[0]);
            if (com.yy.hiyo.game.framework.report.metric.a.a <= 0) goto L11;
            long r0 = SystemClock.elapsedRealtime() - com.yy.hiyo.game.framework.report.metric.a.a;
        L12:
            com.yy.hiyo.game.framework.report.metric.a.a = 0;
            com.yy.hiyo.game.framework.report.metric.b.a("pkGame/kUriIKXDPkGameUserMatchNotify", r0, "10005");
            return;
        L11:
            r0 = 0;
            goto L12
        L14:
            com.yy.base.logger.m.l("GameDataModel", "收到匹配结果通知 kUriIKXDPkGameUserMatchNotify:othernickname %s %s %s", new Object[]{r11.nick, r11.uid, r11.gold_grade});
            this.a.gameMatchCancelReq(1);
            this.a.stopGameMatchBeat();
            this.a.stopGameMatchConsumeBeat();
            PkGameResource.Builder r1 = PkGameResource.newBuilder();
            r1.roomid(r11.resource.roomId).token(r11.resource.roomId.getBytes()).url(r11.resource.url);
            final GameMatchNotifyRes.Builder r3 = GameMatchNotifyRes.newBuilder();
            r3.ai(r11.ai.booleanValue()).avatar_url(r11.avatar_url).game_id(r11.game_id).nick(r11.nick).resource(r1.build()).sex(r11.sex.longValue()).tips(r11.tips).coinGrade(r11.gold_grade.intValue()).uid(r11.uid.longValue()).matchTips(r11.matchTips).matchRule(r11.match_rule.longValue()).isGoldGame(r11.is_gold.booleanValue()).pkEventLevel(r11.platform_segment.intValue());
            if (p1.E(r11.recom_reason) == true) goto L17;
            com.yy.base.logger.m.l("ImRecommendGameInfoManager", "RecomReason()=%s, ReasonType=%d, isGoldGame:%b", new Object[]{r11.recom_reason, r11.reason_type, r11.is_gold});
            ImRecommendGameInfoManager.INSTANCE.setMatchReason(r11.recom_reason);
        L17:
            Iterator r12 = GameDataModel.access$100(this.a).iterator();
        L19:
            if (r12.hasNext() == false) goto L21;
            final r r2 = (r) r12.next();
            u.W(new com.yy.hiyo.game.framework.bean.g(r2, r3));
            goto L19
        }

        private void e(IKXDPkGameProto r6) {
            Header r0 = r6.header;
            PPkGameImPkAcceptNotify r7 = r6.im_pk_accept_notify;
            IMGamePkAcceptNotifyBean r1 = IMGamePkAcceptNotifyBean.newBuilder().from_type(r7.from_type.longValue()).accept(r7.accept.booleanValue()).pk_id(r7.pk_id).accept_uid(r7.accept_uid.longValue()).gameid(r7.gameid).refuse_type(r7.refuse_type.intValue()).resource(PkGameResource.newBuilder().roomid(r7.resource.roomId).token(r7.resource.token.toByteArray()).url(r7.resource.url).payload(r7.resource.info_payload).build()).isGoldGame(r7.is_gold.booleanValue()).code(r0.code.longValue()).coinGradeType(r7.gold_grade.intValue()).build();
            com.yy.base.logger.m.l("GameDataModel", "kUriIKXDPKGameImPkAcceptNotify,isGoldGame:%b", new Object[]{r7.is_gold});
            Iterator r8 = GameDataModel.access$700(this.a).iterator();
        L4:
            if (r8.hasNext() == false) goto L6;
            ((com.yy.hiyo.game.service.callback.j) r8.next()).c(r1);
            goto L4
        }

        private void f(IKXDPkGameProto r5) {
            Header r0 = r5.header;
            com.yy.base.logger.m.l("GameDataModel", "kUriIKXDPkGameImPkCancelNotify", new Object[0]);
            PPkGameImPkCancelNotify r6 = r5.im_pk_cancel_notify;
            IMGamePkCancelNotifyBean r7 = IMGamePkCancelNotifyBean.newBuilder().pk_id(r6.pk_id).code(r0.code.longValue()).build();
            Iterator r1 = GameDataModel.access$700(this.a).iterator();
        L4:
            if (r1.hasNext() == false) goto L6;
            ((com.yy.hiyo.game.service.callback.j) r1.next()).a(r7);
            goto L4
        }

        private void g(IKXDPkGameProto r5) {
            Header r0 = r5.header;
            PPkGameImPkNotify r6 = r5.im_pk_notify;
            IMGamePkNotifyBean r7 = IMGamePkNotifyBean.newBuilder().from_type(r6.from_type.longValue()).game_id(r6.game_id).pk_id(r6.pk_id).source_uid(r6.source_uid.longValue()).code(r0.code.longValue()).build();
            Iterator r1 = GameDataModel.access$700(this.a).iterator();
        L4:
            if (r1.hasNext() == false) goto L6;
            ((com.yy.hiyo.game.service.callback.j) r1.next()).d(r7);
            goto L4
        }

        private void h(IKXDPkGameProto r6) {
            MatchPoolAnswerNotifyRes.Builder r0 = new MatchPoolAnswerNotifyRes.Builder();
            if (r6.uri != IKXDPKGameUri.kUriAcceptMatchInviteNotify) goto L9;
            AcceptMatchInviteNotify r7 = r6.accept_match_invite_notify;
            if (r7 != null) goto L8;
            com.yy.base.logger.m.d("GameDataModel", "IKXDPKGameUri.kUriAcceptMatchInviteNotify null", new Object[0]);
            return;
        L8:
            r0.setAccepted(true);
            r0.setInviteId(r7.invite_id);
            r0.setInviterUid(r7.inviter_uid.longValue());
            r0.setInviteeAvatar(r7.invitee_avatar);
            r0.setInviteeUid(r7.invitee_uid.longValue());
            r0.setInviteeNick(r7.invitee_nick);
            r0.setInviteeSex(r7.invitee_sex.longValue());
        L14:
            MatchPoolAnswerNotifyRes r8 = r0.build();
            Iterator r1 = GameDataModel.access$100(this.a).iterator();
        L16:
            if (r1.hasNext() == false) goto L18;
            u.W(new b(this, (r) r1.next(), r8));
            goto L16
        L18:
            return;
        L9:
            CancelMatchInviteNotify r9 = r6.cancel_match_invite_notify;
            if (r9 != null) goto L13;
            com.yy.base.logger.m.d("GameDataModel", "IKXDPKGameUri.kUriCancelMatchInviteNotify null", new Object[0]);
            return;
        L13:
            r0.setAccepted(false);
            r0.setInviteId(r9.invite_id);
            goto L14
        }

        private void i(IKXDPkGameProto r4) {
            MatchInviteNotify r5 = r4.match_invite_notify;
            if (r5 != null) goto L6;
            com.yy.base.logger.m.d("GameDataModel", "IKXDPKGameUri.kUriMatchInviteNotify null", new Object[0]);
            return;
        L6:
            this.a.stopGameMatchConsumeBeat();
            MatchPoolInviteNotifyRes.Builder r0 = new MatchPoolInviteNotifyRes.Builder();
            r0.setGameId(r5.game_id);
            r0.setGameVer(r5.game_ver.longValue());
            r0.setInviteId(r5.invite_id);
            r0.setInviteeUid(r5.invitee_uid.longValue());
            r0.setInviterUid(r5.inviter_uid.longValue());
            r0.setInviterNick(r5.inviter_nick);
            r0.setInviterSex(r5.inviter_sex.longValue());
            r0.setInviterAvatar(r5.inviter_avatar);
            MatchPoolInviteNotifyRes r6 = r0.build();
            Iterator r1 = GameDataModel.access$100(this.a).iterator();
        L8:
            if (r1.hasNext() == false) goto L10;
            u.W(new a(this, (r) r1.next(), r6));
            goto L8
        }

        private static /* synthetic */ void j(r r0, GameMatchNotifyRes.Builder r1) {
            r0.uh(r1.build());
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public String h1() {
            return "ikxd_pkgame_d";
        }

        public void k(@NonNull IKXDPkGameProto r4) {
            com.yy.base.logger.m.l("GameDataModel", "receive notify uri: " + r4.uri, new Object[0]);
            switch(f.a[r4.uri.ordinal()]) {
                case 1: goto L12;
                case 2: goto L11;
                case 3: goto L11;
                case 4: goto L10;
                case 5: goto L9;
                case 6: goto L8;
                case 7: goto L7;
                case 8: goto L6;
                case 9: goto L5;
                default: goto L21;
            };
        L5:
            c(r4);
            return;
        L6:
            f(r4);
            return;
        L7:
            e(r4);
            return;
        L8:
            g(r4);
            return;
        L9:
            b(r4);
            return;
        L10:
            d(r4);
            return;
        L11:
            h(r4);
            return;
        L12:
            i(r4);
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
            k((IKXDPkGameProto) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    static {
        GameDataModel r0 = new GameDataModel("instance", 0);
        instance = r0;
        $VALUES = new GameDataModel[]{r0};
        game_lose_count = new HashMap();
        mGamePlayedMap = new ConcurrentHashMap();
        mModePlayedMap = new ConcurrentHashMap();
    }

    private GameDataModel(String r1, int r2) {
        super(r1, r2);
        this.mBeatTime = 3;
        this.mMatchGameId = "";
        this.mGameMatchListener = new ConcurrentLinkedQueue();
        this.mPKGameListener = new ConcurrentLinkedQueue();
        this.mCurrentMatchSeqID = 0;
        this.mMatchState = 2;
        this.mBeatTimer = new com.yy.hiyo.game.framework.bean.d(this);
        this.mBeatConsumeTimer = new n(this);
        this.gameProtoNotify = new p(this);
        this.mGameResultNotify = new b(this);
    }

    public static /* synthetic */ void a(GameDataModel r0) {
        r0.lambda$new$0();
    }

    static /* synthetic */ long access$000(GameDataModel r2) {
        return r2.mCurrentMatchSeqID;
    }

    static /* synthetic */ long access$002(GameDataModel r0, long r1) {
        r0.mCurrentMatchSeqID = r1;
        return r1;
    }

    static /* synthetic */ ConcurrentLinkedQueue access$100(GameDataModel r0) {
        return r0.mGameMatchListener;
    }

    static /* synthetic */ long access$200(GameDataModel r2) {
        return r2.mBeatTime;
    }

    static /* synthetic */ long access$202(GameDataModel r0, long r1) {
        r0.mBeatTime = r1;
        return r1;
    }

    static /* synthetic */ int access$300(GameDataModel r0) {
        return r0.mMatchState;
    }

    static /* synthetic */ int access$302(GameDataModel r0, int r1) {
        r0.mMatchState = r1;
        return r1;
    }

    static /* synthetic */ void access$400(GameDataModel r0) {
        r0.startGameMatchBeat();
    }

    static /* synthetic */ Runnable access$500(GameDataModel r0) {
        return r0.mBeatConsumeTimer;
    }

    static /* synthetic */ String access$600(GameDataModel r0) {
        return r0.mMatchGameId;
    }

    static /* synthetic */ ConcurrentLinkedQueue access$700(GameDataModel r0) {
        return r0.mPKGameListener;
    }

    static /* synthetic */ PKWinStreakPush access$800(GameDataModel r0) {
        return r0.mWinStreakData;
    }

    static /* synthetic */ PKWinStreakPush access$802(GameDataModel r0, PKWinStreakPush r1) {
        r0.mWinStreakData = r1;
        return r1;
    }

    public static Map<String, Integer> getGame_lose_count() {
        return game_lose_count;
    }

    private /* synthetic */ void lambda$new$0() {
        monitor-enter(GameDataModel.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.mMatchState != 1) goto L7;
        startGameMatchBeat();     // Catch: Throwable -> L9
        gameMatchHeartBeatReq();     // Catch: Throwable -> L9
    L7:
        monitor-exit(GameDataModel.class);     // Catch: Throwable -> L9
    }

    private boolean needAiInvite30OldUser() {
        com.yy.appbase.abtest.newab.a r0 = com.yy.appbase.abtest.newab.a.f;
        ABConfig<com.yy.appbase.abtest.i> r1 = com.yy.appbase.abtest.newab.d.t;
        boolean r2 = r0.equals(r1.getTest());
        com.yy.base.logger.m.l("GameDataModel", "needAiInvite30OldUser needAiInvite: %s AB: %s", new Object[]{Boolean.valueOf(r2), r1.getTest()});
        if (r2 == true) goto L5;
        return false;
    L5:
        long r6 = com.yy.appbase.account.b.l();
        if (r6 > 0) goto L9;
        com.yy.base.logger.m.l("GameDataModel", "needAiInvite30OldUser registerTime <= 0", new Object[0]);
        return false;
    L9:
        long r7 = r6 / 86400000;
        long r10 = System.currentTimeMillis() / 86400000;
        if ((r10 - r7) >= 30) goto L13;
        com.yy.base.logger.m.l("GameDataModel", "needAiInvite30OldUser nowDay - registerDay < 30  %s  %s", new Object[]{Long.valueOf(r7), Long.valueOf(r10)});
        return false;
    L13:
        String r3 = "need_ai_invite_uid_" + com.yy.appbase.account.b.n();
        String r4 = com.yy.hiyo.game.framework.download.flag.a.d(r3);
        if (com.yy.base.utils.r.e(r4) == false) goto L17;
        String r5 = com.yy.base.utils.l.a(Calendar.getInstance().getTime(), "yyyy-MM-dd");
        com.yy.hiyo.game.framework.download.flag.a.f(r3, r5);
        com.yy.base.logger.m.l("GameDataModel", "needAiInvite30OldUser updateOld30MatchAI : %s", new Object[]{r5});
        return true;
    L17:
        String r8 = com.yy.base.utils.l.a(Calendar.getInstance().getTime(), "yyyy-MM-dd");
        com.yy.base.logger.m.l("GameDataModel", "needAiInvite30OldUser getDate: %s  dateStr: %s", new Object[]{r4, r8});
        return p1.n(r8, r4);
    }

    public static void putGame_lose_count(String r1, int r2) {
        game_lose_count.put(r1, Integer.valueOf(r2));
    }

    private void startGameMatchBeat() {
        com.yy.base.logger.m.l("GameDataModel", "startGameMatchBeat 延迟查询匹配状态 mBeatTime:" + this.mBeatTime + "s", new Object[0]);
        u.Z(this.mBeatTimer);
        u.r(this.mBeatTimer, (this.mBeatTime + 2) * 1000);
    }

    private void startGameMatchConsumeBeat() {
        com.yy.base.logger.m.l("GameDataModel", "startGameMatchConsumeBeat enable %s", new Object[]{Boolean.valueOf(isMatchRetry())});
        if (isMatchRetry() == false) goto L6;
        com.yy.base.logger.m.l("GameDataModel", "startGameMatchConsumeBeat delay %s s", new Object[]{Long.valueOf(getMatchRetryTime())});
        u.Z(this.mBeatConsumeTimer);
        u.r(this.mBeatConsumeTimer, getMatchRetryTime() * 1000);
        return;
    }

    public static GameDataModel valueOf(String r1) {
        return (GameDataModel) Enum.valueOf(GameDataModel.class, r1);
    }

    public static GameDataModel[] values() {
        return (GameDataModel[]) $VALUES.clone();
    }

    public void addGameMatchListener(r r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (this.mGameMatchListener.contains(r2) == true) goto L8;
        this.mGameMatchListener.add(r2);
        return;
    }

    public void addPKGameListener(com.yy.hiyo.game.service.callback.j r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (this.mPKGameListener.contains(r2) == true) goto L8;
        this.mPKGameListener.add(r2);
        return;
    }

    public void answerMatchPoolDownloadFinish(MatchPoolDownloadFinishReq r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        Header r0 = com.yy.hiyo.proto.r.o().l("ikxd_pkgame_d");
        GameDownloadFinishReq r6 = new GameDownloadFinishReq.Builder().invite_id(r5.getInviteId()).game_id(r5.getGameId()).game_ver(Long.valueOf(r5.getGameVer())).build();
        IKXDPkGameProto r7 = new IKXDPkGameProto.Builder().header(r0).uri(IKXDPKGameUri.kUriGameDownloadFinishReq).game_download_finish_req(r6).build();
        com.yy.hiyo.proto.r.o().G(r7, new e(this));
    }

    public void answerMatchPoolInvite(MatchPoolInviteAnswerReq r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        Header r0 = com.yy.hiyo.proto.r.o().l("ikxd_pkgame_d");
        if (r5.getAccept() == false) goto L7;
        AcceptMatchInviteReq r1 = new AcceptMatchInviteReq.Builder().invite_id(r5.getInviteId()).game_id(r5.getGameId()).game_ver(Long.valueOf(r5.getGameVer())).need_download(Boolean.valueOf(r5.getNeedDownload())).invitee_uid(Long.valueOf(r5.getInviteeUid())).invitee_sex(Long.valueOf(r5.getInviteeSex())).invitee_nick(r5.getInviteeNick()).invitee_avatar(r5.getInviteeAvatar()).build();
        IKXDPkGameProto.Builder r2 = new IKXDPkGameProto.Builder().header(r0).uri(IKXDPKGameUri.kUriAcceptMatchInviteReq).accept_match_invite_req(r1);
    L8:
        IKXDPkGameProto r3 = r2.build();
        com.yy.hiyo.proto.r.o().G(r3, new d(this, r5));
        return;
    L7:
        RejectMatchInviteReq r4 = new RejectMatchInviteReq.Builder().invite_id(r5.getInviteId()).build();
        r2 = new IKXDPkGameProto.Builder().header(r0).uri(IKXDPKGameUri.kUriRejectMatchInviteReq).reject_match_invite_req(r4);
        goto L8
    }

    public void gameMatchCancelReq(@GameDef.Trigger long r4) {
        com.yy.base.logger.m.l("GameDataModel", "gameMatchCancelReq 取消匹配", new Object[0]);
        com.yy.hiyo.proto.r.o().G(new IKXDPkGameProto.Builder().header(com.yy.hiyo.proto.r.o().l("ikxd_pkgame_d")).uri(IKXDPKGameUri.kUriIKXDPkGameCancelUserMatchReq).user_match_cancel_req(new PPkGameUserMatchCancelReq.Builder().type(Long.valueOf(PPkGameUserMatchType.k_pkgame_user_match_type_normal.getValue())).trigger_event(Long.valueOf(r4)).build()).build(), new a(this));
    }

    public void gameMatchHeartBeatReq() {
        com.yy.base.logger.m.l("GameDataModel", "gameMatchHeartBeatReq 查询匹配状态", new Object[0]);
        com.yy.hiyo.proto.r.o().G(new IKXDPkGameProto.Builder().header(com.yy.hiyo.proto.r.o().l("ikxd_pkgame_d")).uri(IKXDPKGameUri.kUriIKXDPkGameUserMatchHeartbeatReq).user_match_heartbeat_req(new PPkGameUserMatchHeartbeatReq.Builder().type(Long.valueOf(PPkGameUserMatchType.k_pkgame_user_match_type_normal.getValue())).build()).build(), new o(this));
    }

    public void gameMatchReq(UserInfoKS r7, GameInfo r8, int r9, com.yy.hiyo.game.service.bean.i r10) {
        gameMatchReq(r7, r8, r9, "", r10);
    }

    public void gameMatchReq(UserInfoKS r24, GameInfo r25, int r26, String r27, com.yy.hiyo.game.service.bean.i r28) {
        com.yy.base.logger.m.l("GameDataModel", "gameMatchReq call. userInfoKS:%s,gameInfo:%s,targetSex:%s", new Object[]{r24, r25, Integer.valueOf(r26)});
        if (r25 == null) goto L104;
        if (r24 == null) goto L104;
        if (p1.E(r24.avatar) == true) goto L104;
        if (p1.E(r24.nick) == true) goto L104;
        setMatchGameId(r25.gid);
        if (com.yy.location.d.f(true) == null) goto L13;
        com.yy.location.e r5 = com.yy.location.d.f(true);
        double r16 = r5.e();
        double r6 = r5.f();
        double r7 = r16;
    L14:
        String r17 = "";
        com.yy.hiyo.game.kvomodule.b r12 = (com.yy.hiyo.game.kvomodule.b) com.yy.appbase.kvomodule.e.i(com.yy.hiyo.game.kvomodule.b.class);
        if (r12 == null) goto L17;
        boolean r13 = !r12.B(r25.getGid());
    L18:
        if (r28 == null) goto L22;
        Boolean r14 = Boolean.FALSE;
        if (r28.getExtendValue("isMatchAi", r14) == null) goto L22;
        boolean r15 = ((Boolean) r28.getExtendValue("isMatchAi", r14)).booleanValue();
    L23:
        long r18 = 0;
        if (r28 != null) goto L26;
    L32:
        if (r28 != null) goto L34;
    L39:
        int r9 = r26;
    L40:
        if (r28 != null) goto L42;
    L44:
        String r10 = r17;
        if (r28 == null) goto L49;
        boolean r19 = r15;
        Object r11 = r28.getExtendValue("hasPlayGoldGame", Boolean.TRUE);
        if ((r11 instanceof Boolean) == false) goto L50;
        boolean r110 = ((Boolean) r11).booleanValue();
    L51:
        if (r110 == true) goto L53;
        com.yy.base.logger.m.l("GameDataModel", "never play gold game, match ai!", new Object[0]);
        boolean r111 = true;
    L54:
        long r112 = ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.d().U(com.yy.hiyo.coins.base.g.class)).CL().gameCoinCount;
        boolean r1 = needAiInvite30OldUser();
        double r113 = r6;
        double r21 = r7;
        com.yy.base.logger.m.l("GameDataModel", "need30OldMatchAi: %s", new Object[]{Boolean.valueOf(r1)});
        if (r1 == true) goto L57;
    L59:
        long r3 = ((com.yy.hiyo.game.kvomodule.b) com.yy.appbase.kvomodule.e.i(com.yy.hiyo.game.kvomodule.b.class)).c(r25.gid);
        PPkGameUserMatchReq.Builder r8 = new PPkGameUserMatchReq.Builder().game_id(r25.getGid()).avatar_url(r24.avatar);
        String r20 = r24.nick;
        if (r20 != null) goto L62;
        r20 = "";
    L62:
        PPkGameUserMatchReq.Builder r22 = r8.nick(r20).is_first_play(Boolean.valueOf(r13)).type(Long.valueOf(PPkGameUserMatchType.k_pkgame_user_match_type_normal.getValue())).age(Long.valueOf(com.yy.base.utils.m.e(r24.birthday))).sex(Long.valueOf(r24.sex));
        if (com.yy.appbase.account.b.u() == true) goto L67;
        if (r1 == true) goto L67;
        boolean r2 = false;
    L68:
        PPkGameUserMatchReq.Builder r4 = r22.is_new_user(Boolean.valueOf(r2)).match_ai(Boolean.valueOf(r111)).ai_uid(Long.valueOf(r18)).target_sex(Long.valueOf(r9)).game_ver(Long.valueOf(p1.P(r25.getModulerVer()))).is_gold(Boolean.valueOf(r25.isGoldMode())).gold_balance(Long.valueOf(r112)).gold_times(Long.valueOf(r3));
        String r0 = r24.birthday;
        if (r0 != null) goto L71;
        r0 = "";
    L71:
        PPkGameUserMatchReq.Builder r23 = r4.birthday(r0).client_random(Boolean.FALSE);
        if (r21 == 0.0d) goto L75;
        r23.latitude(Float.valueOf((float) r21));
    L75:
        if (r28 == null) goto L80;
        if ((r28.getExtendValue("coin_grade", null) instanceof CoinGradeInfo) == false) goto L80;
        CoinGradeInfo r29 = (CoinGradeInfo) r28.getExtendValue("coin_grade", null);
        r23.gold_grade(Integer.valueOf(r29.getGradType()));
        com.yy.base.logger.m.l("GameDataModel", "gameMatchReq, coin grade=%s", new Object[]{Integer.valueOf(r29.getGradType())});
    L80:
        if (r113 == 0.0d) goto L83;
        r23.longitude(Float.valueOf((float) r113));
    L83:
        if (p1.G(r27) == false) goto L85;
        r23.pk_id(r27);
    L85:
        String r30 = "";
        if (TextUtils.isEmpty(r10) == true) goto L89;
        com.yy.appbase.data.f r31 = com.yy.appbase.data.f.e();
        r31.f("src", "mlp").f("id", r10);
        r30 = r31.a();
    L91:
        r23.source(r30);
        Map<String, Integer> r32 = game_lose_count;
        if (r32.get(r25.getGid()) == null) goto L94;
        r23.game_defeat_count(Long.valueOf(r32.get(r25.getGid()).longValue()));
    L94:
        com.yy.base.logger.m.l("GameDataModel", "1. 请求匹配 start game match, gid %s, hasPlayCoinGame:%b,is new user:%b, uid:%d, isGoldGame:%b", new Object[]{r25.gid, Boolean.valueOf(r110), Boolean.valueOf(com.yy.appbase.account.b.u()), Long.valueOf(com.yy.appbase.account.b.n()), Boolean.valueOf(r25.isGoldMode())});
        PPkGameUserMatchReq r33 = r23.build();
        Header r34 = com.yy.hiyo.proto.r.o().l("ikxd_pkgame_d");
        com.yy.base.logger.m.l("GameDataModel", "gameMatchReq seqid=%s", new Object[]{r34.seqid});
        IKXDPkGameProto r35 = new IKXDPkGameProto.Builder().header(r34).uri(IKXDPKGameUri.kUriIKXDPkGameUserMatchReq).user_match_req(r33).build();
        startGameMatchConsumeBeat();
        monitor-enter(GameDataModel.class);
        this.mMatchState = 0;     // Catch: Throwable -> L101
        monitor-exit(GameDataModel.class);     // Catch: Throwable -> L101
        com.yy.hiyo.proto.r.o().G(r35, new m(this));
        return;
    L101:
        th = move-exception;
        throw th;
    L89:
        if (TextUtils.isEmpty("") == false) goto L91;
        r30 = r28.getExtendValue("js_paylod", "").toString();
    L67:
        r2 = true;
        goto L68
    L57:
        if (com.yy.base.g.f == false) goto L59;
        ToastUtils.q(com.yy.base.g.b, "need30OldMatchAi", 1);
        goto L59
    L53:
        r111 = r19;
    L50:
        r110 = true;
        goto L51
    L49:
        r19 = r15;
        goto L50
    L42:
        if (r28.getExtendValue("matchAiSex", 0) == null) goto L44;
        r17 = (String) r28.getExtendValue("mpl_id", "");
        goto L44
    L34:
        if (r28.getExtendValue("matchAiSex", 0) == null) goto L39;
        r9 = ((Integer) r28.getExtendValue("matchAiSex", 0)).intValue();
        if (r15 == false) goto L39;
        if (r9 <= 0) goto L39;
    L26:
        if (r28.getExtendValue("matchTargetUid", 0L) == null) goto L32;
        long r114 = ((Long) r28.getExtendValue("matchTargetUid", 0L)).longValue();
        if (r15 == false) goto L32;
        if (r114 <= 0) goto L32;
        r18 = r114;
    L22:
        r15 = false;
        goto L23
    L17:
        r13 = false;
        goto L18
    L13:
        r6 = 0.0d;
        r7 = 0.0d;
    L104:
        com.yy.base.logger.m.d("GameDataModel", "game match req error,gameinfo:%s,user:%s", new Object[]{r25, r24});
    }

    public long getMatchRetryTime() {
        return Math.max(5, d1.l("pkmatchgametime", 8));
    }

    public void getMplRewardLimit(String r4, com.yy.appbase.callback.b<GetUserVitalityRupeeRes> r5) {
        GetVitalityRupeeReq r6 = new GetVitalityRupeeReq.Builder().sequence(Long.valueOf(System.currentTimeMillis())).uid(Long.valueOf(com.yy.appbase.account.b.n())).game_id(r4).build();
        com.yy.hiyo.proto.r.o().M(r6, new c(this, r5));
    }

    public PKWinStreakPush getWinStreakData() {
        return this.mWinStreakData;
    }

    public boolean isMatchRetry() {
        return d1.g("pkmatchgameretry", true);
    }

    public void postGameForceExit(GameModel r7, int r8) {
        String r1 = r7.getRoomid();
        if (r7.getGameInfo() == null) goto L5;
        String r0 = r7.getGameInfo().getGid();
    L6:
        String r2 = r0;
        if (r7.getOtherInfo() == null) goto L9;
        long r3 = r7.getOtherInfo().uid;
    L10:
        postGameForceExit(r1, r2, r3, r8);
        return;
    L9:
        r3 = 0;
        goto L10
    L5:
        r0 = null;
        goto L6
    }

    public void postGameForceExit(String r3, String r4, long r5, int r7) {
        HashMap r0 = new HashMap();
        if (r3 == null) goto L6;
        r0.put("roomId", r3);
    L6:
        if (p1.G(r4) == false) goto L9;
        r0.put("gameId", r4);
    L9:
        if (r5 <= 0) goto L11;
        r0.put("oppositeUid", String.valueOf(r5));
    L11:
        r0.put("ent_id", String.valueOf(r7));
        HttpUtil.httpReq(UriProvider.t0, r0, 2, new i(this));
    }

    public void postGameJoin(GameModel r4, int r5) {
        HashMap r0 = new HashMap();
        if (r4.getRoomid() == null) goto L6;
        r0.put("roomId", r4.getRoomid());
    L6:
        if (r4.getGameInfo() == null) goto L13;
        r0.put("gameId", r4.getGameInfo().getGid());
        Object r1 = v.r().m(com.yy.hiyo.game.a.C1819a.a, r4);
        if ((r1 instanceof Boolean) == false) goto L13;
        if (((Boolean) r1).booleanValue() == false) goto L13;
        r0.put("isActivity", "true");
        r0.put("activityMethodUri", (String) v.r().m(com.yy.hiyo.game.a.C1819a.b, r4));
    L13:
        if (r4.getOtherInfo() == null) goto L15;
        r0.put("oppositeUid", String.valueOf(r4.getOtherInfo().uid));
    L15:
        r0.put("ent_id", String.valueOf(r5));
        HttpUtil.httpReq(UriProvider.r0, r0, 2, new g(this));
    }

    public void postGameLeave(GameModel r4, int r5) {
        HashMap r0 = new HashMap();
        if (r4.getRoomid() == null) goto L6;
        r0.put("roomId", r4.getRoomid());
    L6:
        if (r4.getGameInfo() == null) goto L9;
        r0.put("gameId", r4.getGameInfo().getGid());
    L9:
        if (r4.getOtherInfo() == null) goto L11;
        r0.put("oppositeUid", String.valueOf(r4.getOtherInfo().uid));
    L11:
        r0.put("ent_id", String.valueOf(r5));
        HttpUtil.httpReq(UriProvider.s0, r0, 2, new j(this));
    }

    public void postGameLeave(com.yy.hiyo.game.service.bean.j r4, int r5) {
        HashMap r0 = new HashMap();
        if (r4.getPlayerSessionId() == null) goto L6;
        r0.put("roomId", r4.getPlayerSessionId());
    L6:
        if (r4.getGameInfo() == null) goto L9;
        r0.put("gameId", r4.getGameInfo().getGid());
    L9:
        if (r4.getOtherUserInfo() == null) goto L11;
        r0.put("oppositeUid", String.valueOf(r4.getOtherUserInfo().uid));
    L11:
        r0.put("ent_id", String.valueOf(r5));
        HttpUtil.httpReq(UriProvider.s0, r0, 2, new k(this));
    }

    public void postGameMatch(GameModel r4) {
        HashMap r0 = new HashMap();
        if (r4.getRoomid() == null) goto L6;
        r0.put("roomId", r4.getRoomid());
    L6:
        if (r4.getGameInfo() == null) goto L9;
        r0.put("gameId", r4.getGameInfo().getGid());
    L9:
        if (r4.getOtherInfo() == null) goto L11;
        r0.put("oppositeUid", String.valueOf(r4.getOtherInfo().uid));
    L11:
        HttpUtil.httpReq(UriProvider.q0, r0, 2, new h(this));
    }

    public void postGameResult(GameModel r4, String r5) {
        HashMap r0 = new HashMap();
        if (r4 == null) goto L5;
        r0.put("roomId", r4.getRoomid());
    L5:
        if (r4 != null) goto L7;
    L13:
        r0.put("result", r5);
        HttpUtil.httpReq(UriProvider.p0, r0, 2, new l(this));
        return;
    L7:
        if (r4.getGameInfo() == null) goto L13;
        r0.put("gameId", r4.getGameInfo().getGid());
        Object r1 = v.r().m(com.yy.hiyo.game.a.C1819a.a, r4);
        if ((r1 instanceof Boolean) == false) goto L13;
        if (((Boolean) r1).booleanValue() == false) goto L13;
        r0.put("isActivity", "true");
        r0.put("activityMethodUri", (String) v.r().m(com.yy.hiyo.game.a.C1819a.b, r4));
        goto L13
    }

    public void registerGameNotify() {
        com.yy.hiyo.proto.r.o().B(this.gameProtoNotify);
    }

    public void registerGameResultNotify() {
        com.yy.hiyo.proto.r.o().B(this.mGameResultNotify);
    }

    public void removeGameMatchListener(r r2) {
        this.mGameMatchListener.remove(r2);
    }

    public void removePKGameListener(com.yy.hiyo.game.service.callback.j r2) {
        this.mPKGameListener.remove(r2);
    }

    public void setMatchGameId(String r4) {
        com.yy.base.logger.m.l("GameDataModel", "setMatchGameId %s", new Object[]{r4});
        this.mMatchGameId = r4;
    }

    public void setmWinStreakData(PKWinStreakPush r1) {
        this.mWinStreakData = r1;
    }

    public void stopGameMatchBeat() {
        com.yy.base.logger.m.l("GameDataModel", "stopGameMatchBeat", new Object[0]);
        monitor-enter(GameDataModel.class);
        this.mMatchState = 2;     // Catch: Throwable -> L9
        monitor-exit(GameDataModel.class);     // Catch: Throwable -> L9
        u.Z(this.mBeatTimer);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public void stopGameMatchConsumeBeat() {
        u.Z(this.mBeatConsumeTimer);
    }
}
