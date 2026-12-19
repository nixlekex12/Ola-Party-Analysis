package com.yy.game.gamemodule.pkgame.gameresult;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.duowan.hiyo.soloshow.base.SoloShowEntrance;
import com.duowan.hiyo.soloshow.base.SoloShowType;
import com.hiyo.grace.v1;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.appbase.data.GameResultDBBean;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.im.GameMessageModel;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.like.bean.GameResultLikeBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.model.RoomUserMicStatus;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.appbase.unifyconfig.config.GameResultCfgData;
import com.yy.appbase.unifyconfig.config.u4;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.game.gamemodule.pkgame.ad.PkGameAdHelper;
import com.yy.game.gamemodule.pkgame.gameresult.ad.BannerAdHandler;
import com.yy.game.gamemodule.pkgame.gameresult.ui.GameResultWindow;
import com.yy.game.gamemodule.pkgame.gameresult.ui.rec.RecUserModel;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import com.yy.hiyo.game.base.BarrageInfo;
import com.yy.hiyo.game.base.BaseGameReqBean;
import com.yy.hiyo.game.base.GameModel;
import com.yy.hiyo.game.base.GameNotificationDef;
import com.yy.hiyo.game.base.GameResultBean;
import com.yy.hiyo.game.base.GameWinDBQueryResult;
import com.yy.hiyo.game.base.IGameMsgListener;
import com.yy.hiyo.game.base.IMGamePkAcceptNotifyBean;
import com.yy.hiyo.game.base.IMGamePkCancelNotifyBean;
import com.yy.hiyo.game.base.IMGamePkNotifyBean;
import com.yy.hiyo.game.base.IMGameReqBean;
import com.yy.hiyo.game.base.IMGameResBean;
import com.yy.hiyo.game.base.IMPKAcceptReqBean;
import com.yy.hiyo.game.base.IMPKAcceptResBean;
import com.yy.hiyo.game.base.SimpleGameResultBean;
import com.yy.hiyo.game.base.bean.CheckGoinConifg;
import com.yy.hiyo.game.base.bean.CoinGradeInfo;
import com.yy.hiyo.game.base.bean.GameDef;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInviteData;
import com.yy.hiyo.game.base.teamgame.TeamInviteResCodeHelper;
import com.yy.hiyo.game.framework.bean.EmojiBean;
import com.yy.hiyo.game.framework.bean.GameCooperationRank;
import com.yy.hiyo.game.framework.bean.GameDataModel;
import com.yy.hiyo.game.framework.bean.GameResultMsgBean;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.im.base.ImRecommendGameInfoManager;
import com.yy.hiyo.voice.base.roomvoice.AbsVoiceRoom;
import ikxd.pkgame.EPkGameIMPkFromType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import javax.annotation.Nonnull;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.ihago.act.api.goldcoingame.GameResultState;
import net.ihago.base.api.accessrecords.EPage;
import net.ihago.channel.srv.teamBattle.TeamNotify;
import net.ihago.channel.srv.teamBattle.Uri;
import net.ihago.money.api.mpl.GetUserVitalityRupeeRes;
import net.ihago.room.api.relationchainrrec.GroupInfo;

/* JADX INFO: loaded from: classes5.dex */
public class i extends com.yy.framework.core.k implements com.yy.game.gamemodule.pkgame.gameresult.l, IGameMsgListener, com.yy.hiyo.voice.base.roomvoice.a, com.yy.appbase.service.callback.g {
    private UserInfoKS A;
    private UserInfoKS B;
    private UserInfoKS C;
    private UserInfoKS D;
    private boolean E;
    private int F;
    private boolean G;
    private boolean H;
    private boolean I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private com.yy.hiyo.game.service.bean.j f894J;
    private com.yy.game.gamemodule.pkgame.gameresult.c K;
    private long L;
    private RecUserModel M;
    private boolean N;
    private PkGameAdHelper O;
    private com.yy.hiyo.mvp.base.j.a P;
    private com.yy.appbase.growth.m Q;
    private Runnable R;
    private int S;
    private Runnable T;
    private com.yy.hiyo.game.service.callback.h U;
    private Runnable V;
    com.yy.hiyo.game.service.callback.k W;
    private com.yy.hiyo.game.service.callback.j X;
    private Runnable Y;
    com.yy.hiyo.game.service.protocol.a Z;
    private GameResultWindow a;
    com.yy.hiyo.game.service.protocol.d a0;
    private com.yy.game.module.gameroom.expressionbar.b b;
    com.yy.appbase.ui.dialog.m0 b0;
    private com.yy.game.module.gameroom.topbar.k c;
    private final com.yy.base.taskexecutor.u.i c0;
    private com.yy.game.module.gameroom.barrageview.e d;
    private com.yy.appbase.callback.b<com.yy.hiyo.game.coins.a> d0;
    private final BannerAdHandler f;
    private int g;
    private int h;
    private GameDef.GameResult i;
    private String j;
    private String k;
    private volatile String l;
    private LinkedList<GameResultMsgBean> m;
    private LinkedList<GameResultMsgBean> n;
    private int o;
    private String p;
    private long q;
    private com.yy.hiyo.game.framework.bean.c r;
    private com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> s;
    private com.yy.hiyo.voice.base.roomvoice.b t;
    private int u;
    private boolean v;
    private volatile int w;
    private boolean x;
    private boolean y;
    private volatile int z;

    class a implements INetRespCallback<GameCooperationRank> {
        final /* synthetic */ i a;

        a(i r1) {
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
            com.yy.base.logger.m.l("GameResultWindowController", "getCooperationRank:" + r2.toString(), new Object[0]);
            com.yy.base.taskexecutor.u.Z(i.CO(this.a));
            com.yy.base.taskexecutor.u.r(i.CO(this.a), 10000);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r1, BaseResponseBean<GameCooperationRank> r2, int r3) {
            if (r2.isSuccess() == true) goto L5;
            return;
        L5:
            if (i.gP(this.a) == null) goto L14;
            GameCooperationRank r4 = r2.data;
            if (r4.gid != null) goto L9;
        L11:
            com.yy.base.logger.m.l("GameResultWindowController", "获取到的服务端的gid:" + r2.data.gid + ", 实际上的gid:" + i.DO(this.a).a().getGameInfo().getGid(), new Object[0]);
            return;
        L9:
            if (r4.gid.equals(i.DO(this.a).a().getGameInfo().getGid()) == false) goto L11;
            i.gP(this.a).Fd(r2.data);
            return;
        }
    }

    class a0 extends com.yy.base.taskexecutor.u.i {
        final /* synthetic */ i a;

        class a implements Runnable {
            final /* synthetic */ a0 a;

            a(a0 r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                i.sP(this.a.a);
            }
        }

        a0(i r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.taskexecutor.u.W(new a(this));
        }
    }

    class b implements Runnable {
        final /* synthetic */ i a;

        class a implements INetRespCallback<GameCooperationRank> {
            final /* synthetic */ b a;

            a(b r1) {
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
                com.yy.base.logger.m.l("GameResultWindowController", "getCooperationRank:再次重试失败" + r2.toString(), new Object[0]);
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public void onResponse(String r1, BaseResponseBean<GameCooperationRank> r2, int r3) {
                if (r2.isSuccess() == true) goto L5;
                return;
            L5:
                if (i.gP(this.a.a) == null) goto L14;
                GameCooperationRank r4 = r2.data;
                if (r4.gid != null) goto L9;
            L11:
                com.yy.base.logger.m.l("GameResultWindowController", "获取到的服务端的gid:" + r2.data.gid + ", 实际上的gid:" + i.DO(this.a.a).a().getGameInfo().getGid(), new Object[0]);
                return;
            L9:
                if (r4.gid.equals(i.DO(this.a.a).a().getGameInfo().getGid()) == false) goto L11;
                i.gP(this.a.a).Fd(r2.data);
                return;
            }
        }

        b(i r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            HashMap r0 = new HashMap();
            r0.put("otherUid", i.DO(this.a).a().getOtherInfo().uid + "");
            r0.put("gid", i.DO(this.a).a().getGameInfo().getGid());
            r0.put("score", i.EO(this.a) + "");
            HttpUtil.httpReq(UriProvider.F(), r0, 1, new a(this));
        }
    }

    class b0 implements INetRespCallback<GameResultLikeBean> {
        final /* synthetic */ i a;

        b0(i r1) {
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
            com.yy.base.logger.m.d("GameResultWindowController", "gameResultLike onError:%s", new Object[]{r2.toString()});
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r2, BaseResponseBean<GameResultLikeBean> r3, int r4) {
            com.yy.base.logger.m.l("GameResultWindowController", "gameResultLike onResponse:%s,res.code=%s", new Object[]{r2, Integer.valueOf(r3.code)});
        }
    }

    class c implements com.yy.hiyo.game.service.callback.h {
        final /* synthetic */ i a;

        c(i r1) {
            this.a = r1;
        }
    }

    class c0 extends com.yy.hiyo.game.service.protocol.a {
        final /* synthetic */ i a;

        c0(i r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onLoadGameFinish(com.yy.hiyo.game.service.bean.j r1, int r2, DefaultWindow r3) {
            if (r1 != null) goto L4;
            return;
        L4:
            if (r1.getPkMatchContext() != null) goto L6;
            return;
        L6:
            if (i.gP(this.a) == null) goto L11;
            GameResultWindow r4 = i.gP(this.a);
            i.iP(this.a, null);
            i.tP(this.a).p(true, r4);
            return;
        }
    }

    class d implements com.yy.game.module.gameroom.expressionbar.d {
        final /* synthetic */ i a;

        class a implements Runnable {
            final /* synthetic */ EmojiBean a;
            final /* synthetic */ d b;

            a(d r1, EmojiBean r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (i.DO(this.b.a).a().getGameInfo().getGameMode() != 7) goto L6;
                ((com.yy.hiyo.game.service.n) this.b.a.getServiceManager().U(com.yy.hiyo.game.service.n.class)).r8(com.yy.base.utils.json.a.o(this.a), i.DO(this.b.a).a().getRoomid(), 1);
            L9:
                if (i.IO(this.b.a) == true) goto L12;
                ((com.yy.appbase.service.t) this.b.a.getServiceManager().U(com.yy.appbase.service.t.class)).Oo();
                i.JO(this.b.a, true);
                return;
            L12:
                return;
            L6:
                if (i.DO(this.b.a).a().getOtherInfo() == null) goto L9;
                ((com.yy.hiyo.game.service.n) this.b.a.getServiceManager().U(com.yy.hiyo.game.service.n.class)).O8(new com.google.gson.e().v(this.a, EmojiBean.class), i.DO(this.b.a).a().getOtherInfo().uid, 1);
                i r0 = this.b.a;
                i.HO(r0, i.yO(r0).getOtherUserInfo().uid, this.a.getId());
                goto L9
            }
        }

        d(i r1) {
            this.a = r1;
        }

        @Override // com.yy.game.module.gameroom.expressionbar.d
        public void a(EmojiBean r3) {
            this.a.i2("emoji_click");
            if (i.gP(this.a) == null) goto L5;
            i.gP(this.a).bd(r3, 0);
        L5:
            com.yy.base.taskexecutor.u.q(new a(this, r3));
        }
    }

    class d0 implements Runnable {
        final /* synthetic */ i a;

        d0(i r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (i.rP(this.a) == null) goto L6;
            com.yy.game.growth.k r0 = new com.yy.game.growth.k();
            r0.h(i.zO(this.a));
            r0.e(i.rP(this.a));
            r0.f(i.xP(this.a));
            r0.g(i.yP(this.a));
            com.yy.appbase.growth.f r1 = new com.yy.appbase.growth.f(r0, i.zP(this.a));
            com.yy.framework.core.v.r().e(com.yy.appbase.growth.l.j, r1);
            return;
        }
    }

    class e implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ i a;

        e(i r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NonNull String[] r1) {
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NonNull String[] r2) {
            if (i.KO(this.a) != null) goto L5;
            return;
        L5:
            if (i.KO(this.a).a == 0) goto L9;
            i.KO(this.a).a.changeMicStatus(!i.KO(this.a).a.mMyStatus.isMicOpen());
            return;
        }
    }

    class e0 implements com.yy.hiyo.game.service.protocol.d {
        final /* synthetic */ i a;

        e0(i r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.d
        public void e(GameInfo r1, @Nonnull com.yy.hiyo.game.service.bean.i r2, int r3) {
        }

        @Override // com.yy.hiyo.game.service.protocol.d
        public void f(GameInfo r2, @Nonnull com.yy.hiyo.game.service.bean.i r3) {
            this.a.Pc(5, Collections.emptyMap());
        }
    }

    class f implements com.yy.game.gamemodule.pkgame.gameresult.coin.e {
        final /* synthetic */ i a;

        class a implements Function1<Boolean, Unit> {
            final /* synthetic */ f a;

            a(f r1) {
                this.a = r1;
            }

            public Unit a(Boolean r1) {
                i.NO(this.a.a);
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean r1) {
                return a(r1);
            }
        }

        f(i r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.pkgame.gameresult.coin.e
        public void a() {
            if (i.DO(this.a) != null) goto L5;
        L7:
            String r0 = "";
        L9:
            if (p1.E(r0) == false) goto L11;
            r0 = i.LO(this.a);
        L11:
            com.yy.hiyo.game.framework.module.growth.a.a.c(r0, false, new a(this), true);
            return;
        L5:
            if (i.DO(this.a).b() == null) goto L7;
            r0 = i.DO(this.a).b().getGameID();
            goto L9
        }
    }

    class f0 implements DialogInterface.OnDismissListener {
        final /* synthetic */ i a;

        f0(i r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface r2) {
            this.a.b0 = null;
        }
    }

    class g implements com.yy.appbase.service.callback.t {
        final /* synthetic */ UserInfoKS a;
        final /* synthetic */ com.yy.appbase.service.g0 b;
        final /* synthetic */ i c;

        g(i r1, UserInfoKS r2, com.yy.appbase.service.g0 r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(List<UserInfoKS> r8) {
            if (r8 != null) goto L4;
            return;
        L4:
            Iterator<UserInfoKS> r9 = r8.iterator();
        L6:
            if (r9.hasNext() == false) goto L14;
            UserInfoKS r0 = r9.next();
            long r1 = r0.uid;
            UserInfoKS r3 = this.a;
            if (r1 != r3.shadowUid) goto L6;
            this.b.tr(r0, r3);
            return;
        }
    }

    class g0 implements Runnable {
        final /* synthetic */ i a;

        g0(i r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            i r0 = this.a;
            if (r0.b0 != null) goto L5;
            return;
        L5:
            if (i.uP(r0) == null) goto L9;
            i.vP(this.a).a();
            return;
        }
    }

    class h implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ i b;

        h(i r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (i.OO(this.b) != 1) goto L7;
            i.QO(this.b, true);
            i.RO(this.b, this.a);
            i r0 = this.b;
            String r1 = "play_again";
        L5:
            r0.i2(r1);
            return;
        L7:
            if (i.OO(this.b) != 3) goto L9;
            i r2 = this.b;
            r2.xO(i.FO(r2));
            r0 = this.b;
            r1 = "join_click";
            goto L5
        L9:
            com.yy.base.logger.m.d("GameResultWindowController", "error state!!!,state:%d, pkId:%s, receiveId:%s", new Object[]{Integer.valueOf(i.OO(this.b)), i.SO(this.b), i.UO(this.b)});
        }
    }

    class h0 extends com.yy.base.taskexecutor.u.i {
        final /* synthetic */ i a;

        h0(i r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if ((getArg() instanceof Boolean) == true) goto L5;
            return;
        L5:
            if (((Boolean) getArg()).booleanValue() == false) goto L9;
            i.wP(this.a);
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.gameresult.i$i, reason: collision with other inner class name */
    class C0890i implements com.yy.hiyo.mvp.base.j.a<TeamNotify> {
        final /* synthetic */ i a;

        C0890i(i r1) {
            this.a = r1;
        }

        public void a(TeamNotify r5) {
            if (r5.uri == Uri.UriExitResultPageNotify) goto L5;
            return;
        L5:
            if (i.yO(this.a) != null) goto L7;
            return;
        L7:
            if (p1.k(r5.exitPage.roomId, i.yO(this.a).getPlayerSessionId()) == true) goto L9;
            return;
        L9:
            if (i.zO(this.a) == r5.exitPage.exitUid.longValue()) goto L11;
            return;
        L11:
            if (i.GO(this.a) == false) goto L20;
            i.WO(this.a, true);
            if (i.gP(this.a) == null) goto L21;
            i.gP(this.a).Oc(true);
            return;
        L21:
            return;
        }

        @Override // com.yy.hiyo.mvp.base.j.a
        public /* bridge */ /* synthetic */ void h0(TeamNotify r1) {
            a(r1);
        }
    }

    class i0 implements com.yy.appbase.callback.b<com.yy.hiyo.game.coins.a> {
        final /* synthetic */ i a;

        i0(i r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.game.coins.a r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
        }

        public void a(com.yy.hiyo.game.coins.a r3, Object... r4) {
            if (i.gP(this.a) == null) goto L10;
            GameResultWindow r5 = i.gP(this.a);
            if (r3.f() != GameResultState.kStateReachLimit.getValue()) goto L7;
            int r0 = R.string.tips_up_to_limit;
        L8:
            r5.ad(x0.k(r0), r3);
            return;
        L7:
            r0 = R.string.tips_my_coins;
            goto L8
        }
    }

    class j implements com.yy.appbase.callback.b<CheckGoinConifg> {
        final /* synthetic */ long a;
        final /* synthetic */ Runnable b;
        final /* synthetic */ GameInfo c;
        final /* synthetic */ i d;

        class a implements com.yy.appbase.callback.b<CheckGoinConifg> {
            final /* synthetic */ j a;

            a(j r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(CheckGoinConifg r1, Object[] r2) {
                a(r1, r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r1, String r2, Object... r3) {
                if (i.OO(this.a.d) != 1) goto L6;
                i.PO(this.a.d, 0);
                return;
            }

            public void a(CheckGoinConifg r5, Object... r6) {
                if (r5 == null) goto L11;
                com.yy.base.logger.m.l("GameResultWindowController", "check opponent user coins back,status:%d", new Object[]{Integer.valueOf(r5.status)});
                if (r5.status != 1) goto L7;
                this.a.b.run();
                return;
            L7:
                i.XO(this.a.d);
                if (i.OO(this.a.d) != 1) goto L15;
            L12:
                i.PO(this.a.d, 0);
                return;
            L15:
                return;
            L11:
                if (i.OO(this.a.d) == 1) goto L12;
            }
        }

        j(i r1, long r2, Runnable r4, GameInfo r5) {
            this.d = r1;
            this.a = r2;
            this.b = r4;
            this.c = r5;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(CheckGoinConifg r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r3, String r4, Object... r5) {
            com.yy.base.logger.m.l("GameResultWindowController", "check self coins back fail!!!,code:%d, msg:%s", new Object[]{Integer.valueOf(r3), r4});
            if (i.OO(this.d) != 1) goto L6;
            i.PO(this.d, 0);
            return;
        }

        public void a(CheckGoinConifg r9, Object... r10) {
            if (r9 == null) goto L18;
            int r1 = r9.status;
            if (r1 != 1) goto L12;
            com.yy.base.logger.m.l("GameResultWindowController", "self enough ,check opposite", new Object[0]);
            if (this.a != 0) goto L10;
            com.yy.base.logger.m.l("GameResultWindowController", "uid = 0，retrurn ！！！", new Object[0]);
            return;
        L10:
            ArrayList r2 = new ArrayList();
            r2.add(Long.valueOf(this.a));
            this.d.sendMessage(com.yy.hiyo.game.framework.msg.a.v, -1, -1, new CheckGoinConifg(new a(this), this.c, r2));
        L16:
            com.yy.base.logger.m.l("GameResultWindowController", "check self coins back,status:%d", new Object[]{Integer.valueOf(r9.status)});
            return;
        L12:
            if (r1 != 2) goto L16;
            if (i.OO(this.d) != 1) goto L16;
            i.PO(this.d, 0);
            goto L16
        L18:
            if (i.OO(this.d) != 1) goto L22;
            i.PO(this.d, 0);
            return;
        }
    }

    class j0 implements Runnable {
        final /* synthetic */ i a;

        j0(i r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            i.AP(this.a);
        }
    }

    class k implements com.yy.appbase.callback.b<CheckGoinConifg> {
        final /* synthetic */ GameInfo a;
        final /* synthetic */ CoinGradeInfo b;
        final /* synthetic */ Runnable c;
        final /* synthetic */ i d;

        class a implements com.yy.hiyo.coins.base.callback.a {
            final /* synthetic */ k a;

            a(k r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.coins.base.callback.a
            public void a() {
                if (i.OO(this.a.d) != 1) goto L6;
                i.PO(this.a.d, 0);
                return;
            }

            @Override // com.yy.hiyo.coins.base.callback.a
            public void b() {
                Runnable r0 = this.a.c;
                if (r0 == null) goto L6;
                r0.run();
                return;
            }
        }

        k(i r1, GameInfo r2, CoinGradeInfo r3, Runnable r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(CheckGoinConifg r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
            if (i.OO(this.d) != 1) goto L6;
            i.PO(this.d, 0);
            return;
        }

        public void a(CheckGoinConifg r5, Object... r6) {
            if (r5 == null) goto L11;
            com.yy.base.logger.m.l("GameResultWindowController", "check opponent user coins ,status:%d", new Object[]{Integer.valueOf(r5.status)});
            if (r5.status != 1) goto L7;
            ((com.yy.hiyo.coins.base.g) this.d.getServiceManager().U(com.yy.hiyo.coins.base.g.class)).EN(this.a, this.b, new a(this));
            return;
        L7:
            i.XO(this.d);
            if (i.OO(this.d) != 1) goto L15;
        L12:
            i.PO(this.d, 0);
            return;
        L15:
            return;
        L11:
            if (i.OO(this.d) == 1) goto L12;
        }
    }

    class k0 implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ i b;

        k0(i r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // java.lang.Runnable
        public void run() {
            i r0 = this.b;
            int r1 = com.yy.hiyo.game.framework.msg.a.u;
            boolean r2 = this.a;
            com.yy.appbase.callback.b r4 = i.AO(r0);
            r0.sendMessage(r1, r2 ? 1 : 0, 0, r4);
        }
    }

    class l implements Runnable {
        final /* synthetic */ i a;

        l(i r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.yy.base.g.f == false) goto L6;
            this.a.PH(true);
            return;
        }
    }

    class l0 implements com.yy.hiyo.game.framework.callback.a {
        final /* synthetic */ i a;

        l0(i r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.framework.callback.a
        @NonNull
        public ViewGroup getContainer() {
            if (i.gP(this.a) != null) goto L5;
            return null;
        L5:
            return i.gP(this.a).getExtLayer();
        }
    }

    class m implements com.yy.appbase.service.callback.k {
        final /* synthetic */ i a;

        m(i r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.k
        public void o(List<String> r1, long r2) {
            i.YO(this.a, r1);
        }

        @Override // com.yy.appbase.service.callback.b0
        public void onError(@Nullable com.hiyo.grace.g r1, @Nullable Exception r2, int r3) {
        }
    }

    class m0 implements com.yy.appbase.service.j0 {
        final /* synthetic */ i a;

        m0(i r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.j0
        public void n(List<Integer> r3) {
            if (r3 != null) goto L4;
            return;
        L4:
            if (r3.isEmpty() == false) goto L6;
            return;
        L6:
            if (i.gP(this.a) == null) goto L12;
            i.gP(this.a).wd(r3.get(0).intValue());
            return;
        }
    }

    class n implements com.yy.appbase.callback.b<Integer> {
        final /* synthetic */ i a;

        n(i r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Integer r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
        }

        public void a(Integer r1, Object... r2) {
            if (i.gP(this.a) == null) goto L6;
            i.gP(this.a).y0(r1.intValue());
            return;
        }
    }

    class n0 implements Runnable {
        final /* synthetic */ i a;

        n0(i r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.wQ();
            i.BO(this.a);
        }
    }

    class o implements com.yy.appbase.callback.b<Integer> {
        final /* synthetic */ i a;

        o(i r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Integer r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
        }

        public void a(Integer r1, Object... r2) {
            if (i.gP(this.a) == null) goto L6;
            i.gP(this.a).R0(r1.intValue());
            return;
        }
    }

    class o0 implements Runnable {
        final /* synthetic */ i a;

        o0(i r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.wQ();
            i.BO(this.a);
        }
    }

    class p implements com.yy.appbase.callback.b<List<GroupInfo>> {
        final /* synthetic */ String a;
        final /* synthetic */ i b;

        p(i r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<GroupInfo> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
        }

        public void a(List<GroupInfo> r3, Object... r4) {
            if (r3.size() > 0) goto L5;
            return;
        L5:
            if (i.gP(this.b) == null) goto L9;
            i.gP(this.b).yd(i.ZO(this.b), this.a, r3);
            return;
        }
    }

    class q implements com.yy.hiyo.game.service.callback.k {
        final /* synthetic */ i a;

        q(i r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.callback.k
        public void a(String r1, String r2, boolean r3, int r4) {
            if (p1.k(r2, i.UO(this.a)) == true) goto L6;
            com.yy.base.logger.m.l("GameResultWindowController", "接受邀请返回teamId != 收到邀请teamId", new Object[0]);
            return;
        L6:
            i.aP(this.a, r2, r1, r4);
            ((com.yy.hiyo.game.service.j) this.a.getServiceManager().U(com.yy.hiyo.game.service.j.class)).KD(r2);
            i.bP(this.a);
        }

        @Override // com.yy.hiyo.game.service.callback.k
        public void b(String r1, long r2) {
        }

        @Override // com.yy.hiyo.game.service.callback.k
        public void c(long r1, String r3) {
        }

        @Override // com.yy.hiyo.game.service.callback.k
        public void d(String r2, String r3, boolean r4, long r5) {
            com.yy.base.logger.m.l("GameResultWindowController", "onTeamGameImInviteAcceptFailRes gameId=%s, code=%d", new Object[]{r2, Long.valueOf(r5)});
            GameInfo r6 = ((com.yy.hiyo.game.service.i) this.a.getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r2);
            if (r6 != null) goto L5;
            return;
        L5:
            TeamInviteResCodeHelper.handleResCode(r5, i.cP(this.a), r6);
        }

        @Override // com.yy.hiyo.game.service.callback.k
        public void e(String r1, String r2, int r3, boolean r4) {
        }

        @Override // com.yy.hiyo.game.service.callback.k
        public void f(String r1, String r2, int r3) {
        }

        @Override // com.yy.hiyo.game.service.callback.k
        public void g(long r1) {
        }
    }

    class r implements com.yy.hiyo.game.service.callback.j {
        final /* synthetic */ i a;

        class a implements Runnable {
            final /* synthetic */ IMGamePkAcceptNotifyBean a;
            final /* synthetic */ String b;
            final /* synthetic */ r c;

            a(r r1, IMGamePkAcceptNotifyBean r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.c.a.HP();
                if (this.a.isAccept() == false) goto L5;
                i.eP(this.c.a, this.a.getPkId(), this.b, this.a.getResource().getUrl(), this.a.getCoinGradeType(), this.a.getResource().getRoomid(), true, this.a.isGoldGame());
                return;
            L5:
                i.fP(this.c.a, this.a.getPkId());
            }
        }

        class b implements com.yy.appbase.service.callback.t {
            final /* synthetic */ UserInfoKS a;
            final /* synthetic */ com.yy.appbase.service.g0 b;
            final /* synthetic */ r c;

            b(r r1, UserInfoKS r2, com.yy.appbase.service.g0 r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // com.yy.appbase.service.callback.t
            public void a(String r1, long r2) {
            }

            @Override // com.yy.appbase.service.callback.t
            public void b(List<UserInfoKS> r8) {
                if (r8 != null) goto L4;
                return;
            L4:
                Iterator<UserInfoKS> r9 = r8.iterator();
            L6:
                if (r9.hasNext() == false) goto L14;
                UserInfoKS r0 = r9.next();
                long r1 = r0.uid;
                UserInfoKS r3 = this.a;
                if (r1 != r3.shadowUid) goto L6;
                this.b.tr(r0, r3);
                return;
            }
        }

        r(i r1) {
            this.a = r1;
        }

        public static /* synthetic */ void i(r r0, GameMessageModel r1) {
            r0.j(r1);
        }

        private /* synthetic */ void j(GameMessageModel r3) {
            com.yy.hiyo.im.base.m r4 = com.yy.hiyo.im.n.a.A(r3);
            if (r4 == null) goto L6;
            ((com.yy.hiyo.im.r) this.a.getServiceManager().U(com.yy.hiyo.im.r.class)).wx().a(r4, null);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public void a(IMGamePkCancelNotifyBean r1) {
            com.yy.base.logger.m.o();
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public void b(IMPKAcceptResBean r9) {
            i.eP(this.a, r9.getPkId(), r9.getGameId(), r9.getResource().getUrl(), r9.getCoinGradeType(), r9.getResource().getRoomid(), false, r9.isGoldGame());
            i.bP(this.a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v30 */
        /* JADX WARN: Type inference failed for: r2v31, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r2v42 */
        @Override // com.yy.hiyo.game.service.callback.j
        public void c(IMGamePkAcceptNotifyBean r11) {
            String r0 = r11.getGameId();
            if (p1.k(r11.getPkId(), i.SO(this.a)) == false) goto L6;
            com.yy.base.taskexecutor.u.W(new a(this, r11, r0));
            return;
        L6:
            if (i.gP(this.a) != null) goto L8;
            return;
        L8:
            if (i.gP(this.a).Jc(r11.getPkId()) == false) goto L50;
            String r1 = r11.getPkId();
            GameInfo r2 = ((com.yy.hiyo.game.service.i) this.a.getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r0);
            if (r2 == null) goto L51;
            com.yy.hiyo.game.service.j r3 = (com.yy.hiyo.game.service.j) this.a.getServiceManager().U(com.yy.hiyo.game.service.j.class);
            if (r3 != null) goto L14;
        L16:
            GameModel.Builder r4 = GameModel.newBuilder(i.DO(this.a).a());
            r4.game_url(r11.getResource().getUrl()).roomid(r11.getResource().getRoomid()).gameInfo(r2);
            i.DO(this.a).d(r4.build());
            GameContextDef$JoinFrom r5 = GameContextDef$JoinFrom.FROM_IM;
            com.yy.hiyo.game.service.bean.pkgame.a r6 = new com.yy.hiyo.game.service.bean.pkgame.a(r5);
            r6.setGameUrl(i.DO(this.a).a().getGameUrl());
            r6.setGameInfo(i.DO(this.a).a().getGameInfo());
            r6.setPlayerSessionId(i.DO(this.a).a().getRoomid());
            r6.addExtendValue("coin_grade", i.hP(this.a));
            int r7 = 1;
            if (r11.getAcceptUid() == com.yy.appbase.account.b.n()) goto L19;
            ?? r8 = 1;
        L20:
            com.yy.base.logger.m.l("GameResultWindowController", "onPKGameAccptNotify isSendByMe: " + r8, new Object[0]);
            r6.addExtendValue("first_ent_type", 17);
            if (r8 != 0) goto L24;
            r7 = 2;
        L24:
            r6.addExtendValue("second_ent_type", Integer.valueOf(r7));
            r6.addExtendValue("third_ent_type", Integer.valueOf(r8));
            int r9 = i.jP(this.a);
            GameContextDef$JoinFrom r10 = GameContextDef$JoinFrom.FROM_HAGO_GROUP;
            if (r9 != r10.getId()) goto L27;
            r5 = r10;
        L27:
            r6.mFrom = r5;
            Object r12 = i.yO(this.a).getExtendValue("extend_channel_id", null);
            if (r12 == null) goto L30;
            r6.addExtendValue("extend_channel_id", r12);
        L30:
            com.yy.appbase.service.g0 r13 = (com.yy.appbase.service.g0) this.a.getServiceManager().U(com.yy.appbase.service.g0.class);
            if (r13 == null) goto L42;
            r6.updateUserInfo(com.yy.appbase.account.b.n(), r13.u3(com.yy.appbase.account.b.n()));
            UserInfoKS r14 = r13.u3(r11.getAcceptUid());
            long r15 = r14.shadowUid;
            if (r15 == 0) goto L39;
            UserInfoKS r16 = r13.u3(r15);
            if (r16.ver <= 0) goto L37;
            r13.tr(r16, r14);
        L41:
            r6.updateUserInfo(r14.uid, r14);
            goto L42
        L37:
            r13.EB(r14.shadowUid, new b(this, r14, r13));
            goto L41
        L39:
            if (r14.ver > 0) goto L41;
            r13.EB(r14.uid, null);
        L42:
            r6.addExtendValue("isGoldGame", Boolean.valueOf(i.kP(this.a)));
            if (((com.yy.hiyo.game.service.f) this.a.getServiceManager().U(com.yy.hiyo.game.service.f.class)).Yx(i.DO(this.a).a().getGameInfo(), r6) == 0) goto L45;
            return;
        L45:
            if (i.gP(this.a) == null) goto L53;
            i.lP(this.a).p(false, i.gP(this.a));
            return;
        L53:
            return;
        L19:
            r8 = 0;
            goto L20
        L14:
            if (r3.Ei(r1) == false) goto L16;
            r3.KD(r1);
            goto L16
        L51:
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public void d(IMGamePkNotifyBean r1) {
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public /* synthetic */ void e(IMGameResBean r1, boolean r2, Map r3) {
            com.yy.hiyo.game.service.callback.i.h(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public void f() {
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public void g(BaseGameReqBean r1) {
            this.a.HP();
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public void h(IMGameResBean r17) {
            this.a.HP();
            if (i.gP(this.a) == null) goto L32;
            i.gP(this.a).sd(GameDef.PKGameInviteStatus.WAIT_OPPOENT);
            i.PO(this.a, 2);
            i.TO(this.a, r17.getPkId());
            GameInfo r1 = ((com.yy.hiyo.game.service.i) this.a.getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r17.getGameId());
            if (r1 != null) goto L8;
            return;
        L8:
            if (r17.getCode() != 1011) goto L16;
            i.TO(this.a, "");
            com.yy.appbase.ui.toast.h.c(x0.k(R.string.tips_game_full), 1);
            if (i.gP(this.a) == null) goto L12;
            i.gP(this.a).sd(GameDef.PKGameInviteStatus.PLAY_AGAIN);
            i.PO(this.a, 0);
        L12:
            com.yy.framework.core.z r2 = com.yy.framework.core.z.i();
            int r3 = GameNotificationDef.GAME_FULL;
        L13:
            r2.l(com.yy.framework.core.y.a(r3));
            return;
        L16:
            if (r17.getCode() != 1010) goto L22;
            i.TO(this.a, "");
            com.yy.appbase.ui.toast.h.c(x0.k(R.string.game_maintening), 1);
            if (i.gP(this.a) == null) goto L20;
            i.gP(this.a).sd(GameDef.PKGameInviteStatus.PLAY_AGAIN);
            i.PO(this.a, 0);
        L20:
            r2 = com.yy.framework.core.z.i();
            r3 = GameNotificationDef.GAME_MAINTAINING;
            goto L13
        L22:
            if (i.GO(this.a) == true) goto L24;
            int r15 = 0;
            ((com.yy.hiyo.game.service.j) this.a.getServiceManager().U(com.yy.hiyo.game.service.j.class)).ZF(r1, com.yy.appbase.account.b.n(), r17.getTargetUid(), i.SO(this.a), 1, System.currentTimeMillis(), 0, r17.isGoldGame());
        L25:
            com.yy.base.logger.m.l("GameResultWindowController", "开始发送邀请", new Object[r15]);
            final GameMessageModel r4 = new GameMessageModel();
            r4.setPkId(i.SO(this.a));
            r4.setType(r15);
            r4.setToUserId(r17.getTargetUid());
            r4.setGameId(r17.getGameId());
            r4.setGameName(r1.getGname());
            r4.setGameVersion(p1.V(r1.getModulerVer()));
            r4.setInviteType(1);
            r4.setGoldGame(r17.isGoldGame());
            r4.setCoinGradeType(r17.getCoinGradeType());
            r4.setFrom(i.GO(this.a) ? 1 : 0);
            if (i.DO(this.a).a().getMyUserInfo() == null) goto L28;
            r4.setFromUserName(i.DO(this.a).a().getMyUserInfo().nick);
            r4.setFromUserAvatar(i.DO(this.a).a().getMyUserInfo().avatar);
            r4.setFromUserSex(i.DO(this.a).a().getMyUserInfo().sex);
        L28:
            com.yy.base.taskexecutor.u.q(new com.yy.game.gamemodule.pkgame.gameresult.j(this, r4));
            com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent(ThirdTrackEvent.d));
            if (p1.E(i.SO(this.a)) == true) goto L33;
            i.dP(this.a);
            return;
        L33:
            return;
        L24:
            r15 = 0;
            goto L25
        }
    }

    class s implements com.yy.game.module.gameroom.topbar.i {
        final /* synthetic */ i a;

        s(i r1) {
            this.a = r1;
        }

        @Override // com.yy.game.module.gameroom.topbar.i
        public void X1(long r1) {
        }

        @Override // com.yy.game.module.gameroom.topbar.i
        public void d() {
            this.a.d();
        }

        @Override // com.yy.game.module.gameroom.topbar.i
        public void t2() {
            this.a.t2();
        }
    }

    class t implements com.yy.appbase.growth.m {
        final /* synthetic */ i a;

        t(i r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.growth.m
        public void u(Object r3) {
            if ((r3 instanceof com.yy.game.growth.o) == false) goto L15;
            com.yy.game.growth.o r4 = (com.yy.game.growth.o) r3;
            if (r4.b() == false) goto L10;
            if (i.gP(this.a) == null) goto L10;
            i.gP(this.a).id();
        L10:
            if (r4.a() != null) goto L12;
            return;
        L12:
            if (i.gP(this.a) == null) goto L17;
            i.gP(this.a).bd(r4.a(), r4.c());
            return;
        L17:
            return;
        }
    }

    class u implements Runnable {
        final /* synthetic */ i a;

        u(i r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r0 = GameResultTipsManager.Instance.getGameInviteTips();
            com.yy.base.logger.m.l("GameResultWindowController", "获取到的邀请文案:%s", new Object[]{r0});
            if (TextUtils.isEmpty(r0) == true) goto L8;
            this.a.i2("play_again_pop");
            i.mP(this.a, GameResultMsgBean.e().f(r0).e());
            if (i.gP(this.a) == null) goto L9;
            i.gP(this.a).hd();
            return;
        L9:
            return;
        }
    }

    class v implements Runnable {
        final /* synthetic */ i a;

        v(i r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((com.yy.appbase.service.t) this.a.getServiceManager().U(com.yy.appbase.service.t.class)).Ke();
        }
    }

    class w implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ String b;
        final /* synthetic */ i c;

        class a implements Runnable {
            final /* synthetic */ EmojiBean a;
            final /* synthetic */ w b;

            a(w r1, EmojiBean r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (i.gP(this.b.c) == null) goto L6;
                i.gP(this.b.c).bd(this.a, 1);
                return;
            }
        }

        w(i r1, long r2, String r4) {
            this.c = r1;
            this.a = r2;
            this.b = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (i.DO(this.c) != null) goto L5;
            return;
        L5:
            if (i.DO(this.c).a() != null) goto L7;
            return;
        L7:
            if (i.DO(this.c).a().getOtherInfo() != null) goto L9;
            return;
        L9:
            if (this.a != i.DO(this.c).a().getOtherInfo().uid) goto L15;
            com.yy.base.taskexecutor.u.W(new a(this, (EmojiBean) com.yy.base.utils.json.a.j(this.b, EmojiBean.class)));
            return;
        }
    }

    class x implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ long b;
        final /* synthetic */ i c;

        class a implements Runnable {
            final /* synthetic */ EmojiBean a;
            final /* synthetic */ x b;

            a(x r1, EmojiBean r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (i.gP(this.b.c) != null) goto L5;
                return;
            L5:
                if (i.nP(this.b.c) == null) goto L11;
                long r0 = i.nP(this.b.c).uid;
                x r2 = this.b;
                if (r0 != r2.b) goto L11;
                GameResultWindow r1 = i.gP(r2.c);
                EmojiBean r3 = this.a;
                int r4 = 0;
            L9:
                r1.bd(r3, r4);
                return;
            L11:
                if (i.oP(this.b.c) == null) goto L16;
                long r5 = i.oP(this.b.c).uid;
                x r6 = this.b;
                if (r5 != r6.b) goto L16;
                r1 = i.gP(r6.c);
                r3 = this.a;
                r4 = 1;
            L16:
                if (i.pP(this.b.c) == null) goto L21;
                long r7 = i.pP(this.b.c).uid;
                x r8 = this.b;
                if (r7 != r8.b) goto L21;
                r1 = i.gP(r8.c);
                r3 = this.a;
                r4 = 2;
            L21:
                if (i.qP(this.b.c) == null) goto L27;
                long r9 = i.qP(this.b.c).uid;
                x r10 = this.b;
                if (r9 != r10.b) goto L28;
                r1 = i.gP(r10.c);
                r3 = this.a;
                r4 = 3;
                goto L9
            L28:
                return;
            }
        }

        x(i r1, String r2, long r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.taskexecutor.u.W(new a(this, (EmojiBean) com.yy.base.utils.json.a.j(this.a, EmojiBean.class)));
        }
    }

    class y implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ String b;
        final /* synthetic */ BarrageInfo c;
        final /* synthetic */ i d;

        class a implements Runnable {
            final /* synthetic */ y a;

            a(y r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (i.gP(this.a.d) == null) goto L6;
                i.gP(this.a.d).Yc(this.a.c);
                return;
            }
        }

        y(i r1, int r2, String r3, BarrageInfo r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            int r0 = this.a;
            if (r0 == 1) goto L5;
            if (r0 == 0) goto L13;
        L19:
            com.yy.base.taskexecutor.u.W(new a(this));
            return;
        L13:
            if (TextUtils.isEmpty(this.b) == true) goto L19;
            if (i.DO(this.d).a().getOtherInfo() == null) goto L19;
            if (this.b.equals(String.valueOf(i.DO(this.d).a().getOtherInfo().uid)) == true) goto L19;
            return;
        L5:
            if (TextUtils.isEmpty(this.b) == true) goto L19;
            if (TextUtils.isEmpty(i.DO(this.d).a().getRoomid()) == true) goto L19;
            if (this.b.equals(i.DO(this.d).a().getRoomid()) == true) goto L19;
        }
    }

    class z implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ int b;
        final /* synthetic */ String c;
        final /* synthetic */ i d;

        z(i r1, String r2, int r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (i.gP(this.d) != null) goto L6;
            return;
        L6:
            if (p1.G(i.yO(this.d).getExtendValue("mpl_id", "").toString()) == false) goto L9;
            return;
        L9:
            if (p1.E(this.a) == false) goto L12;
            return;
        L12:
            if (this.b != 0) goto L39;
            i.VO(this.d, this.a);
            i.MO(this.d, this.c);
            if (i.gP(this.d) != null) goto L16;
            return;
        L16:
            if (i.DO(this.d).a().getGameInfo() != null) goto L18;
            return;
        L18:
            if (this.c.equals(i.DO(this.d).a().getGameInfo().getGid()) == true) goto L20;
            GameInfo r0 = ((com.yy.hiyo.game.service.i) this.d.getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(this.c);
            if (i.gP(this.d) == null) goto L31;
            if (r0 == null) goto L31;
            GameResultWindow r2 = i.gP(this.d);
            GameDef.PKGameInviteStatus r4 = GameDef.PKGameInviteStatus.JOIN_OTHER_GAME;
            r2.sd(r4);
            i.PO(this.d, 3);
            if (i.gP(this.d) == null) goto L33;
            i.gP(this.d).kd();
            i.mP(this.d, GameResultMsgBean.e().f(i.gP(this.d).Bc(r4, r0.getGname())).g(r0.getImIconUrl()).h(this.c).i(1).e());
        L33:
            if (p1.E(i.UO(this.d)) == true) goto L36;
            i.dP(this.d);
        L36:
            if (SystemUtils.r(i.zO(this.d)) == false) goto L42;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024017").p("function_id", "receive_ai_invite").p("scence", "2"));
            return;
        L42:
            return;
        L31:
            i.VO(this.d, "");
            com.yy.appbase.ui.toast.h.c(x0.k(R.string.game_info_error), 0);
            com.yy.base.logger.m.d("GameResultWindowController", "onPkMsgReceived ==>gameInfo = null", new Object[0]);
            goto L33
        L20:
            if (i.gP(this.d) == null) goto L33;
            this.d.i2("game_invite");
            GameResultWindow r1 = i.gP(this.d);
            GameDef.PKGameInviteStatus r5 = GameDef.PKGameInviteStatus.JOIN_GAME;
            r1.sd(r5);
            i.PO(this.d, 3);
            if (i.gP(this.d) == null) goto L24;
            i.gP(this.d).kd();
            i.mP(this.d, GameResultMsgBean.e().f(i.gP(this.d).Bc(r5, "")).h(this.c).i(1).e());
        L24:
            com.yy.base.logger.m.o();
            goto L33
        }
    }

    public i(com.yy.framework.core.m r3) {
        super(r3);
        this.f = new BannerAdHandler(this.mContext);
        this.j = "";
        this.k = "";
        this.l = "";
        this.m = new LinkedList();
        this.n = new LinkedList();
        this.o = 0;
        this.p = "";
        this.u = IGameService.GAME_FROM.FROM_IM.value();
        this.w = 1;
        this.z = 0;
        this.E = false;
        this.F = 0;
        this.G = false;
        this.I = false;
        this.L = 0;
        this.P = new C0890i(this);
        this.Q = new t(this);
        this.R = new d0(this);
        this.S = -1;
        this.T = new b(this);
        this.U = new c(this);
        this.V = new l(this);
        this.W = new q(this);
        this.X = new r(this);
        this.Y = new a0(this);
        this.Z = new c0(this);
        this.a0 = new e0(this);
        this.c0 = new h0(this);
        this.d0 = new i0(this);
        this.t = (com.yy.hiyo.voice.base.roomvoice.b) getServiceManager().U(com.yy.hiyo.voice.base.roomvoice.b.class);
        com.yy.game.gamemodule.pkgame.gameresult.c r4 = new com.yy.game.gamemodule.pkgame.gameresult.c();
        this.K = r4;
        r4.a(this.P);
        registerMessage(com.yy.framework.core.d.MSG_IF_RECEIVE_GAME_INVITE);
        pQ();
    }

    static /* synthetic */ com.yy.appbase.callback.b AO(i r0) {
        return r0.d0;
    }

    static /* synthetic */ void AP(i r0) {
        r0.BP();
    }

    private void AQ() {
        com.yy.base.taskexecutor.u.Z(this.Y);
        com.yy.base.taskexecutor.u.r(this.Y, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
    }

    static /* synthetic */ void BO(i r0) {
        r0.yQ();
    }

    private void BP() {
        if (com.yy.base.g.f == false) goto L13;
        if (d1.g("gameautofirstpage", false) == false) goto L13;
        if (this.a == null) goto L13;
        if (this.r.a().getGameInfo() == null) goto L18;
        this.mWindowMgr.p(true, this.a);
        Message r0 = new Message();
        r0.what = com.yy.framework.core.d.MSG_GAME_FIRST_PAGE_AUTO_TEST;
        r0.obj = this.r.a().getGameInfo().getGid();
        sendMessage(r0);
        return;
    L18:
        return;
    L13:
        if (com.yy.base.g.f == true) goto L15;
        return;
    L15:
        if (d1.g("gameautoopen", false) == false) goto L20;
        com.yy.base.taskexecutor.u.X(this.V, d1.k("gameautotime"));
        return;
    }

    private void BQ() {
        com.yy.base.taskexecutor.u.Z(this.Y);
    }

    private com.yy.game.module.gameroom.expressionbar.b CC() {
        if (this.b != null) goto L6;
        this.b = new com.yy.game.module.gameroom.expressionbar.b(new d(this), getEnvironment());
    L6:
        return this.b;
    }

    static /* synthetic */ Runnable CO(i r0) {
        return r0.T;
    }

    private void CP(com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.a != 0) goto L6;
        return;
    L6:
        if (com.yy.base.g.f == false) goto L8;
        com.yy.base.logger.m.o();
    L8:
        T r3 = r2.a;
        if (r3 == 0) goto L14;
        com.yy.base.event.kvo.a.c(r3.mMyStatus, this);
        return;
    }

    private void CQ(com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.a == 0) goto L12;
        com.yy.base.logger.m.l("GameResultWindowController", "unBindingRoomData", new Object[0]);
        T r5 = r4.a;
        if (r5 != 0) goto L8;
        return;
    L8:
        if ((r5 instanceof AbsVoiceRoom) == false) goto L14;
        com.yy.base.event.kvo.a.e(r5.mMyStatus, this);
        return;
    L14:
        return;
    }

    static /* synthetic */ com.yy.hiyo.game.framework.bean.c DO(i r0) {
        return r0.r;
    }

    private void DP() {
        if (getServiceManager().U(com.yy.hiyo.game.service.j.class) == null) goto L6;
        ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).Ct(this.q);
        return;
    }

    private void DQ() {
        this.H = false;
        com.yy.hiyo.proto.r.o().S(this.K);
    }

    static /* synthetic */ int EO(i r0) {
        return r0.o;
    }

    private void EP() {
        if (this.r.a() != null) goto L5;
        return;
    L5:
        if (this.a != null) goto L8;
        return;
    L8:
        if (this.r.a().getGameInfo() != null) goto L11;
        return;
    L11:
        if (this.r.a().getGameInfo().getScreenDire() != 2) goto L14;
        com.yy.base.logger.m.l("GameResultWindowController", "切换成横屏", new Object[0]);
        this.a.setScreenOrientationType(0);
    L16:
        com.yy.base.taskexecutor.u.X(new v(this), 500);
        return;
    L14:
        if (this.r.a().getGameInfo().getScreenDire() != 1) goto L16;
        com.yy.base.logger.m.l("GameResultWindowController", "切换成竖屏", new Object[0]);
        this.a.setScreenOrientationType(3);
        goto L16
    }

    static /* synthetic */ int FO(i r0) {
        return r0.w;
    }

    private void FP() {
        if (this.q != 0) goto L6;
        return;
    L6:
        if (getServiceManager() != null) goto L8;
        return;
    L8:
        if (getServiceManager().U(com.yy.hiyo.game.service.j.class) == null) goto L27;
        List<GameInviteData> r0 = ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).yw(com.yy.appbase.account.b.n(), this.q);
        if (r0 != null) goto L12;
        return;
    L12:
        if (r0.size() == 0) goto L31;
        GameInviteData r1 = r0.get(r0.size() - 1);
        if (r1 != null) goto L18;
        return;
    L18:
        if (r1.mState == 2) goto L21;
        return;
    L21:
        if (this.a == null) goto L29;
        GameInfo r2 = r1.mGameInfo;
        if (r2 == null) goto L30;
        lQ(r1.mPkId, r2.getGid(), 0);
        return;
    L30:
        return;
    L29:
        return;
    L31:
        return;
    }

    private void FQ(@Nullable List<String> r3) {
        if (this.a != null) goto L5;
        return;
    L5:
        if (com.yy.base.utils.r.f(r3) == false) goto L7;
        return;
    L7:
        if (this.r.a().getOtherInfo() == null) goto L12;
        this.r.a().getOtherInfo().setValue("album", r3);
        this.a.xd(this.r.a().getOtherInfo());
        return;
    }

    static /* synthetic */ boolean GO(i r0) {
        return r0.y;
    }

    private void GP(boolean r2) {
        if (r2 == false) goto L4;
        LinkedList<GameResultMsgBean> r0 = this.n;
    L5:
        r0.clear();
        GameResultWindow r1 = this.a;
        if (r1 == null) goto L9;
        r1.Ac(r2);
        return;
    L9:
        return;
    L4:
        r0 = this.m;
        goto L5
    }

    private void GQ() {
        long r0 = d1.m("play_game_time");
        if (r0 > 0) goto L7;
        com.yy.base.logger.m.l("GameResultWindowController", "KEY_PLAY_GAME lastTime <= 0", new Object[0]);
    L5:
        d1.r("play_game_count");
        return;
    L7:
        if ((System.currentTimeMillis() - r0) <= 86400000) goto L10;
        com.yy.base.logger.m.l("GameResultWindowController", "KEY_PLAY_GAME >", new Object[0]);
        goto L5
    }

    static /* synthetic */ void HO(i r0, long r1, int r3) {
        r0.rQ(r1, r3);
    }

    private void HQ() {
        if (this.f894J.isSupportRank == true) goto L5;
        return;
    L5:
        if (this.r.a().getGameInfo() == null) goto L9;
        String r0 = this.r.a().getGameInfo().gid;
        ((com.yy.hiyo.game.service.q) ServiceManagerProxy.getService(com.yy.hiyo.game.service.q.class)).wG(r0, new p(this, r0));
        return;
    }

    static /* synthetic */ boolean IO(i r0) {
        return r0.x;
    }

    private void IP() {
        if (this.mDialogLinkManager != null) goto L5;
        return;
    L5:
        if (this.b0 == null) goto L10;
        com.yy.base.taskexecutor.u.W(new g0(this));
        return;
    }

    private void IQ() {
        MP().a(this.r.a().getGameInfo(), new com.yy.game.gamemodule.pkgame.gameresult.f(this));
    }

    static /* synthetic */ boolean JO(i r0, boolean r1) {
        r0.x = r1;
        return r1;
    }

    private CoinGradeInfo JP() {
        if ((this.f894J.getExtendValue("coin_grade", null) instanceof CoinGradeInfo) == true) goto L5;
        return null;
    L5:
        return (CoinGradeInfo) this.f894J.getExtendValue("coin_grade", null);
    }

    private void JQ(com.yy.game.msg.a r5) {
        if (this.r.a().getMyUserInfo() != null) goto L5;
    L9:
        if (r5 != null) goto L11;
    L13:
        GameResultWindow r6 = this.a;
        if (r6 == null) goto L17;
        r6.Cd(this.u);
        return;
    L17:
        return;
    L11:
        if (this.a == null) goto L13;
        this.A = r5.b();
        this.B = r5.a();
        this.C = r5.c();
        UserInfoKS r7 = r5.d();
        this.D = r7;
        this.a.od(this.A, this.B, this.C, r7);
        goto L13
    L5:
        if (this.r.a().getOtherInfo() == null) goto L9;
        GameResultWindow r0 = this.a;
        if (r0 == null) goto L9;
        r0.Gd(this.r.a().getMyUserInfo(), this.r.a().getOtherInfo());
        goto L9
    }

    static /* synthetic */ com.yy.hiyo.voice.base.roomvoice.e KO(i r0) {
        return r0.s;
    }

    private void KP() {
        HashMap r0 = new HashMap();
        r0.put("otherUid", this.r.a().getOtherInfo().uid + "");
        r0.put("gid", this.r.a().getGameInfo().getGid());
        r0.put("score", this.o + "");
        HttpUtil.httpReq(UriProvider.F(), r0, 1, new a(this));
    }

    private void KQ() {
        if (this.f894J.isSupportRank == true) goto L5;
        return;
    L5:
        if (this.r.a().getOtherInfo() != null) goto L7;
        return;
    L7:
        if (this.r.a().getGameInfo() == null) goto L12;
        long r1 = this.r.a().getOtherInfo().uid;
        String r3 = this.r.a().getGameInfo().gid;
        ((com.yy.hiyo.game.service.q) ServiceManagerProxy.getService(com.yy.hiyo.game.service.q.class)).ob(com.yy.appbase.account.b.n(), r3, new n(this));
        ((com.yy.hiyo.game.service.q) ServiceManagerProxy.getService(com.yy.hiyo.game.service.q.class)).ob(r1, r3, new o(this));
        return;
    }

    static /* synthetic */ String LO(i r0) {
        return r0.l;
    }

    private void LP() {
        if (this.r.a().getGameInfo().getGameMode() == 1) goto L5;
        return;
    L5:
        if (this.a == null) goto L9;
        ((com.yy.appbase.service.t) getServiceManager().U(com.yy.appbase.service.t.class)).at(this.q, new m0(this));
        return;
    }

    static /* synthetic */ String MO(i r0, String r1) {
        r0.l = r1;
        return r1;
    }

    private RecUserModel MP() {
        if (this.M != null) goto L6;
        this.M = new RecUserModel();
    L6:
        return this.M;
    }

    static /* synthetic */ void NO(i r0) {
        r0.UP();
    }

    private com.yy.game.module.gameroom.topbar.k NP() {
        if (this.c != null) goto L6;
        this.c = new com.yy.game.module.gameroom.topbar.k(new s(this), getEnvironment());
    L6:
        return this.c;
    }

    static /* synthetic */ int OO(i r0) {
        return r0.F;
    }

    private String OP(int r2) {
        if (r2 != 1) goto L5;
        int r3 = R.string.he;
    L7:
        return x0.k(r3);
    L5:
        r3 = R.string.she;
        goto L7
    }

    static /* synthetic */ int PO(i r0, int r1) {
        r0.F = r1;
        return r1;
    }

    private void PP() {
        GameResultWindow r0 = this.a;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(false, r0);
    L5:
        String r1 = (String) this.f894J.getExtendValue("extend_channel_id", "");
        if (TextUtils.isEmpty(r1) == true) goto L8;
        Message r2 = Message.obtain();
        r2.what = com.yy.appbase.a.d.f;
        EnterParam r3 = EnterParam.obtain(r1, 29);
        Object r4 = this.f894J.getExtendValue("KEY_CHANNEL_INVITE_TOKEN", "");
        if ((r4 instanceof String) == false) goto L15;
        r3.pwdToken = (String) r4;
    L15:
        r3.entryInfo = new EntryInfo(FirstEntType.GAME, "-1", "-1");
        r3.subPage = this.y ? 1 : 0;
        r2.obj = r3;
        sendMessage(r2);
        return;
    L8:
        if (com.yy.base.utils.g.e() == true) goto L11;
        return;
    L11:
        throw new RuntimeException("channelId can't be empty");
    }

    static /* synthetic */ void QO(i r0, boolean r1) {
        r0.GP(r1);
    }

    private void QP(boolean r10) {
        GameContextDef$JoinFrom r1 = GameContextDef$JoinFrom.FROM_IM;
        com.yy.hiyo.game.service.bean.pkgame.a r0 = new com.yy.hiyo.game.service.bean.pkgame.a(r1);
        r0.setGameUrl(this.r.a().getGameUrl());
        r0.setGameInfo(this.r.a().getGameInfo());
        r0.setPlayerSessionId(this.r.a().getRoomid());
        r0.addExtendValue("coin_grade", JP());
        r0.addExtendValue("first_ent_type", 17);
        if (r10 == false) goto L5;
        int r3 = 1;
    L6:
        r0.addExtendValue("second_ent_type", Integer.valueOf(r3));
        r0.addExtendValue("third_ent_type", Integer.valueOf(r10 ? 1 : 0));
        int r11 = this.u;
        GameContextDef$JoinFrom r4 = GameContextDef$JoinFrom.FROM_HAGO_GROUP;
        if (r11 != r4.getId()) goto L9;
        r1 = r4;
    L9:
        r0.mFrom = r1;
        Object r12 = this.f894J.getExtendValue("extend_channel_id", null);
        if (r12 == null) goto L12;
        r0.addExtendValue("extend_channel_id", r12);
    L12:
        com.yy.appbase.service.g0 r13 = (com.yy.appbase.service.g0) getServiceManager().U(com.yy.appbase.service.g0.class);
        if (r13 == null) goto L24;
        r0.updateUserInfo(com.yy.appbase.account.b.n(), r13.u3(com.yy.appbase.account.b.n()));
        UserInfoKS r2 = this.r.a().getOtherInfo();
        long r5 = r2.shadowUid;
        if (r5 == 0) goto L21;
        UserInfoKS r6 = r13.u3(r5);
        if (r6.ver <= 0) goto L19;
        r13.tr(r6, r2);
    L23:
        r0.updateUserInfo(r2.uid, r2);
        goto L24
    L19:
        r13.EB(r2.shadowUid, new g(this, r2, r13));
        goto L23
    L21:
        if (r2.ver > 0) goto L23;
        r13.EB(r2.uid, null);
    L24:
        r0.addExtendValue("isGoldGame", Boolean.valueOf(this.E));
        if (((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).Yx(this.r.a().getGameInfo(), r0) != 0) goto L29;
        GameResultWindow r14 = this.a;
        if (r14 == null) goto L31;
        this.mWindowMgr.p(false, r14);
        return;
    L31:
        return;
    L29:
        Pc(1, Collections.emptyMap());
        return;
    L5:
        r3 = 2;
        goto L6
    }

    static /* synthetic */ void RO(i r0, boolean r1) {
        r0.cQ(r1);
    }

    private void RP() {
        ((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class)).m5(null, null);
    }

    static /* synthetic */ String SO(i r0) {
        return r0.j;
    }

    private void SP(boolean r12, boolean r13) {
        i2("enter_im");
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        Bundle r1 = new Bundle();
        UserInfoKS r2 = this.r.a().getOtherInfo();
        if (r2 == null) goto L8;
        com.yy.base.logger.m.l("GameResultWindowController", "gotoIM otherUserId: " + r2.uid + ", otherShadowUid: " + r2.shadowUid, new Object[0]);
        long r6 = r2.shadowUid;
        if (r6 == 0) goto L7;
        Bundle r8 = new Bundle();
        r8.putLong("shadow_uid", r6);
        r8.putLong("ai_uid", r2.uid);
        Message r3 = new Message();
        r3.what = com.yy.appbase.growth.l.d0;
        r3.setData(r8);
        com.yy.framework.core.v.r().v(r3);
        r1.putLong("target_uid", r6);
        boolean r4 = true;
    L10:
        if (r4 == false) goto L12;
    L27:
        boolean r5 = this.v;
        if (r5 == false) goto L31;
        if (r12 == false) goto L31;
        r1.putBoolean("bundle_ai_guide_invation_game", r5);
    L31:
        r1.putBoolean("im_room_invation", r12);
        r1.putInt("bundle_im_from", 4);
        r1.putInt("im_page_source", 7);
        r1.putInt("im_page_scene", 1);
        if (r13 == false) goto L34;
        r1.putInt("im_panel_type", 1);
    L34:
        r0.setData(r1);
        sendMessageSync(r0);
        GameResultWindow r14 = this.a;
        if (r14 == null) goto L38;
        this.mWindowMgr.p(false, r14);
        return;
    L38:
        return;
    L12:
        if (this.r.a().getGameInfo() == null) goto L18;
        r1.putString("im_game_id", this.r.a().getGameInfo().getGid());
        if (this.r.a().getGameInfo().getGameMode() != 1) goto L16;
        boolean r7 = true;
    L17:
        r1.putBoolean("is_pk_game_mode", r7);
        goto L18
    L16:
        r7 = false;
    L18:
        r1.putBoolean("from_pk_game_result_page", true);
        if (this.i != GameDef.GameResult.GAME_WIN) goto L21;
        boolean r9 = true;
    L22:
        r1.putBoolean("is_game_win", r9);
        GameDef.GameResult r10 = this.i;
        if (r10 != null) goto L25;
        int r11 = -1;
    L26:
        r1.putInt("my_game_result", r11);
        r1.putInt("my_win_count", this.g);
        r1.putInt("opponent_win_count", this.h);
        goto L27
    L25:
        r11 = r10.ordinal();
        goto L26
    L21:
        r9 = false;
        goto L22
    L7:
        r1.putLong("target_uid", r2.uid);
    L9:
        r4 = false;
        goto L10
    L8:
        com.yy.base.logger.m.l("GameResultWindowController", "gotoIM other UserInfo is null", new Object[0]);
        goto L9
    }

    static /* synthetic */ String TO(i r0, String r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ String UO(i r0) {
        return r0.k;
    }

    private void UP() {
        GameResultWindow r0 = this.a;
        if (r0 == null) goto L8;
        if (r0.Fc() == false) goto L8;
        return;
    L8:
        if (this.v == false) goto L15;
        if (this.u != IGameService.GAME_FROM.FROM_IM.value()) goto L12;
        Pc(1, Collections.emptyMap());
        return;
    L12:
        Pc(5, Collections.emptyMap());
        return;
    L15:
        if (this.u != GameContextDef$JoinFrom.FROM_HAGO_GROUP.getId()) goto L18;
        Pc(14, Collections.emptyMap());
    L22:
        if (this.H == false) goto L24;
        return;
    L24:
        if (this.f894J != null) goto L26;
        return;
    L26:
        if (this.y == false) goto L32;
        com.yy.game.gamemodule.pkgame.gameresult.o.a.a(com.yy.appbase.account.b.n(), this.q, this.f894J.getPlayerSessionId());
        return;
    L32:
        return;
    L18:
        if (p1.G(this.f894J.getExtendValue("mpl_id", "").toString()) == false) goto L20;
        Pc(5, Collections.emptyMap());
        goto L22
    L20:
        Pc(1, Collections.emptyMap());
        goto L22
    }

    static /* synthetic */ String VO(i r0, String r1) {
        r0.k = r1;
        return r1;
    }

    private void VP(ImMessageDBBean r6) {
        UserInfoKS r0 = this.r.a().getOtherInfo();
        if (r0 != null) goto L6;
        return;
    L6:
        if (r6.getMsgType() != 13) goto L8;
        return;
    L8:
        if (r6.getMsgType() == 101) goto L27;
        GameResultWindow r1 = this.a;
        if (r1 == null) goto L14;
        r1.kd();
    L14:
        if (r6.getMsgType() != 5) goto L18;
        GameResultMsgBean.b r7 = GameResultMsgBean.e().f(r6.getContent());
    L16:
        mQ(r7.e());
        return;
    L18:
        if (r6.getContentType() != 2) goto L22;
        GameResultMsgBean.b r8 = GameResultMsgBean.e().f(x0.l(R.string.gameresult_photo_im, new Object[]{OP(r0.sex)}));
    L20:
        r7 = r8.i(0);
        goto L16
    L22:
        if (r6.getContentType() != 1) goto L26;
        r8 = GameResultMsgBean.e().f(r6.getContent());
        goto L20
    L26:
        return;
    }

    static /* synthetic */ boolean WO(i r0, boolean r1) {
        r0.H = r1;
        return r1;
    }

    private void WP() {
        if (this.I == false) goto L8;
        GameResultWindow r0 = this.a;
        if (r0 == null) goto L9;
        r0.cd();
        return;
    L9:
        return;
    }

    static /* synthetic */ void XO(i r0) {
        r0.uQ();
    }

    private void XP() {
        com.yy.game.gamemodule.pkgame.gameresult.coin.a r0 = com.yy.game.gamemodule.pkgame.gameresult.coin.a.a;
        if (this.G == true) goto L5;
    L7:
        boolean r1 = false;
    L8:
        r0.b(r1, this.mDialogLinkManager, new f(this));
        return;
    L5:
        if (this.i != GameDef.GameResult.GAME_WIN) goto L7;
        r1 = true;
        goto L8
    }

    static /* synthetic */ void YO(i r0, List r1) {
        r0.FQ(r1);
    }

    static /* synthetic */ boolean ZO(i r0) {
        return r0.G;
    }

    private void ZP() {
        com.yy.base.logger.m.l("GameResultWindowController", "ifNotDownloadGotoIM mReceivePkId=%s, mGameId=%s", new Object[]{this.k, this.l});
        i2("enter_im");
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        Bundle r4 = new Bundle();
        UserInfoKS r5 = this.r.a().getOtherInfo();
        if (r5 == null) goto L8;
        com.yy.base.logger.m.l("GameResultWindowController", "ifNotDownloadGotoIM otherUserId: " + r5.uid + ", otherShadowUid: " + r5.shadowUid, new Object[0]);
        long r6 = r5.shadowUid;
        if (r6 == 0) goto L7;
        Bundle r8 = new Bundle();
        r8.putLong("shadow_uid", r6);
        r8.putLong("ai_uid", r5.uid);
        Message r7 = new Message();
        r7.what = com.yy.appbase.growth.l.d0;
        r7.setData(r8);
        com.yy.framework.core.v.r().v(r7);
        r4.putLong("target_uid", r6);
        boolean r1 = true;
    L10:
        r4.putInt("bundle_im_from", 4);
        r4.putInt("im_page_source", 7);
        r4.putInt("im_page_scene", 1);
        if (r1 == false) goto L13;
    L16:
        r4.putInt("im_panel_type", 1);
        r0.setData(r4);
        sendMessageSync(r0);
        GameResultWindow r2 = this.a;
        if (r2 == null) goto L20;
        this.mWindowMgr.p(false, r2);
        return;
    L20:
        return;
    L13:
        if (this.r.a().getGameInfo() == null) goto L15;
        r4.putString("im_game_id", this.l);
    L15:
        GameMessageModel r3 = new GameMessageModel();
        r3.setPkId(this.k);
        r3.setGameId(this.l);
        r4.putSerializable("bundle_im_join_game", r3);
        goto L16
    L7:
        r4.putLong("target_uid", r5.uid);
    L9:
        r1 = false;
        goto L10
    L8:
        com.yy.base.logger.m.l("GameResultWindowController", "ifNotDownloadGotoIM other UserInfo is null", new Object[0]);
        goto L9
    }

    static /* synthetic */ void aP(i r0, String r1, String r2, int r3) {
        r0.hQ(r1, r2, r3);
    }

    private void aQ() {
        if (this.u != GameContextDef$JoinFrom.FROM_HAGO_GROUP.getId()) goto L5;
    L6:
        GameResultWindow r0 = this.a;
        if (r0 == null) goto L11;
        r0.Cc();
        return;
    L11:
        return;
    L5:
        if (p1.G(this.f894J.getExtendValue("mpl_id", "").toString()) == true) goto L6;
    }

    static /* synthetic */ void bP(i r0) {
        r0.DP();
    }

    static /* synthetic */ Context cP(i r0) {
        return r0.mContext;
    }

    private void cQ(boolean r6) {
        com.yy.hiyo.game.framework.bean.c r0 = this.r;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.a().getGameInfo() != null) goto L7;
        return;
    L7:
        if (this.r.a().getOtherInfo() != null) goto L9;
        return;
    L9:
        if (this.a == null) goto L26;
        GameInfo r1 = this.r.a().getGameInfo();
        IGameService r2 = (IGameService) getServiceManager().U(IGameService.class);
        if (r2 != null) goto L14;
        return;
    L14:
        if (r2.ry(r1) == true) goto L17;
        ZP();
        r1.downloadInfo.setFrom(GameDownloadInfo.DownloadFrom.im);
        r2.Jk(r1);
        return;
    L17:
        UserInfoKS r3 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        IMGameReqBean.Builder r4 = IMGameReqBean.newBuilder().gameId(r1.getGid()).myNick(r3.nick).myPicUrl(r3.avatar).mySex(r3.sex).targetUid(this.r.a().getOtherInfo().uid).gameVerion(r1.getModulerVer());
        if (JP() != null) goto L20;
        int r5 = 0;
    L21:
        IMGameReqBean r7 = r4.coinGradeType(r5).isGoldGame(r6).fromType(EPkGameIMPkFromType.EPkGameIMPkFromTypeResult.getValue()).build();
        zQ();
        nQ(GameResultMsgBean.e().f(this.a.Bc(GameDef.PKGameInviteStatus.WAIT_OPPOENT, "")).e());
        ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).yn().rj(r7, this.X);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042069").p("function_id", "start_game_invite_click").p("gid", r1.gid).p("invite_source", "2").p("invite_type", "1"));
        return;
    L20:
        r5 = JP().getGradType();
        goto L21
    }

    static /* synthetic */ void dP(i r0) {
        r0.AQ();
    }

    private static /* synthetic */ void dQ(long r7, Long r9) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "space_ride_click");
        String r3 = "1";
        if (r9.longValue() != 0) goto L5;
        String r1 = "0";
    L6:
        com.yy.yylite.commonbase.hiido.a r2 = r0.p("if_soloshow", r1).p("soloshow_page_source", "4").p("other_uid", r7 + "");
        if (r7 == com.yy.appbase.account.b.n()) goto L10;
        r3 = "2";
    L10:
        com.yy.yylite.commonbase.hiido.i.O(r2.p("subject_object", r3).p("soloshow_id", r9.toString()));
        return;
    L5:
        r1 = "1";
        goto L6
    }

    static /* synthetic */ void eP(i r0, String r1, String r2, String r3, int r4, String r5, boolean r6, boolean r7) {
        r0.iQ(r1, r2, r3, r4, r5, r6, r7);
    }

    private /* synthetic */ Unit eQ() {
        XP();
        return null;
    }

    static /* synthetic */ void fP(i r0, String r1) {
        r0.jQ(r1);
    }

    private /* synthetic */ void fQ(long r2, int r4) {
        Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> r3 = com.yy.hiyo.im.n.a.h(r2, r4);
        ((com.yy.hiyo.im.r) getServiceManager().U(com.yy.hiyo.im.r.class)).wx().c((com.yy.hiyo.im.base.m) r3.first, (ImMessageDBBean) r3.second, null);
    }

    static /* synthetic */ GameResultWindow gP(i r0) {
        return r0.a;
    }

    private /* synthetic */ Unit gQ(List r6) {
        if (com.yy.base.utils.r.f(r6) == true) goto L13;
        if (this.r.a().getGameInfo() == null) goto L13;
        GameResultWindow r0 = this.a;
        if (r0 == null) goto L13;
        r0.zd(this.r.a().getGameInfo(), r6);
        if (s1.r(d1.n("key_last_pk_recommend_show", 0), System.currentTimeMillis()) == true) goto L11;
        d1.w("key_pk_recommend_show_times", 0);
    L11:
        d1.x("key_last_pk_recommend_show", System.currentTimeMillis());
        d1.w("key_pk_recommend_show_times", d1.l("key_pk_recommend_show_times", 0) + 1);
    L13:
        return Unit.a;
    }

    static /* synthetic */ CoinGradeInfo hP(i r0) {
        return r0.JP();
    }

    private void hQ(String r5, String r6, int r7) {
        GameInfo r0 = ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r6);
        if (r0 != null) goto L6;
        com.yy.appbase.ui.toast.h.g(x0.k(R.string.game_info_error), 0);
        com.yy.base.logger.m.l("GameResultWindowController", "onJoinTeamAccept gameinfo==null gameid=%s", new Object[]{r6});
        return;
    L6:
        com.yy.hiyo.game.service.bean.l r8 = new com.yy.hiyo.game.service.bean.l(GameContextDef$JoinFrom.FROM_IM);
        r8.setGameInfo(r0);
        r8.x(r7);
        r8.A(r5);
        r8.w(this.q);
        r8.addExtendValue("first_ent_type", 17);
        r8.addExtendValue("second_ent_type", 2);
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).jf(r0, r8);
        GameResultWindow r9 = this.a;
        if (r9 == null) goto L10;
        this.a = null;
        this.mWindowMgr.p(true, r9);
        return;
    }

    static /* synthetic */ GameResultWindow iP(i r0, GameResultWindow r1) {
        r0.a = r1;
        return r1;
    }

    private void iQ(String r16, String r17, String r18, int r19, String r20, boolean r21, boolean r22) {
        com.yy.base.logger.m.l("GameResultWindowController", "onPkAccept isSendByMe: " + r21, new Object[0]);
        this.E = r22;
        com.yy.hiyo.game.service.j r5 = (com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class);
        if (r5 != null) goto L5;
    L7:
        CoinGradeInfo r6 = ((com.yy.hiyo.coins.base.g) getServiceManager().U(com.yy.hiyo.coins.base.g.class)).EF(r19);
        com.yy.hiyo.game.service.bean.j r7 = this.f894J;
        int r9 = 2;
        if (r7 == null) goto L14;
        r7.addExtendValue("coin_grade", r6);
        this.f894J.addExtendValue("first_ent_type", 17);
        com.yy.hiyo.game.service.bean.j r8 = this.f894J;
        if (r21 == false) goto L12;
        int r10 = 1;
    L13:
        r8.addExtendValue("second_ent_type", Integer.valueOf(r10));
        this.f894J.addExtendValue("third_ent_type", Integer.valueOf(r21 ? 1 : 0));
        goto L14
    L12:
        r10 = 2;
    L14:
        HP();
        if (this.r.a().getGameInfo() != null) goto L17;
    L51:
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.game_info_error), 0);
        return;
    L17:
        if (((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r17) == null) goto L51;
        GameInfo r2 = ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r17);
        if (r2 != null) goto L22;
    L33:
        com.yy.base.logger.m.o();
        if (r2 != null) goto L36;
        return;
    L36:
        if (r2.getGameMode() != 7) goto L46;
        com.yy.hiyo.game.service.bean.d r4 = new com.yy.hiyo.game.service.bean.d(GameContextDef$JoinFrom.FROM_IM);
        if (r2.getExt() == null) goto L40;
        r4.addAllKV(r2.getExt());
    L40:
        r4.w(r16);
        r4.t(this.B);
        r4.addExtendValue("first_ent_type", 17);
        if (r21 == false) goto L43;
        r9 = 1;
    L43:
        r4.addExtendValue("second_ent_type", Integer.valueOf(r9));
        r4.addExtendValue("third_ent_type", Integer.valueOf(r21 ? 1 : 0));
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).R6(r2, r4, null);
        GameResultWindow r1 = this.a;
        if (r1 == null) goto L47;
        this.mWindowMgr.p(false, r1);
    L47:
        if (r21 == false) goto L49;
        this.j = "";
        return;
    L49:
        this.k = "";
        return;
    L46:
        GameModel.Builder r3 = GameModel.newBuilder(this.r.a());
        r3.game_url(r18).roomid(r20).gameInfo(r2);
        this.r.d(r3.build());
        Pc(3, com.yy.base.utils.o0.a(new Pair[]{new Pair("isSendByMe", String.valueOf(r21))}));
        goto L47
    L22:
        if (r2.getGameMode() == 7) goto L33;
        if (p1.E(r18) == false) goto L33;
        ToastUtils.q(this.mContext, x0.k(R.string.out_data), 0);
        com.yy.base.logger.m.o();
        if (r21 == false) goto L28;
        this.j = "";
    L29:
        GameResultWindow r11 = this.a;
        if (r11 == null) goto L53;
        r11.sd(GameDef.PKGameInviteStatus.PLAY_AGAIN);
        this.F = 0;
        return;
    L53:
        return;
    L28:
        this.k = "";
        goto L29
    L5:
        if (r5.Ei(r16) == false) goto L7;
        r5.KD(r16);
        goto L7
    }

    static /* synthetic */ int jP(i r0) {
        return r0.u;
    }

    private void jQ(String r3) {
        if (p1.k(r3, this.j) == false) goto L12;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.invitation_declined), 0);
        this.j = "";
        if (this.a != null) goto L7;
        return;
    L7:
        if (TextUtils.isEmpty(this.k) == true) goto L9;
        this.a.sd(GameDef.PKGameInviteStatus.JOIN_OTHER_GAME);
        this.F = 3;
    L10:
        GP(true);
        return;
    L9:
        BQ();
        this.a.sd(GameDef.PKGameInviteStatus.PLAY_AGAIN);
        this.F = 0;
        goto L10
    }

    static /* synthetic */ boolean kP(i r0) {
        return r0.E;
    }

    private void kQ() {
        if (this.a != null) goto L5;
        return;
    L5:
        BQ();
        HP();
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.invitation_expried), 0);
        com.yy.base.logger.m.l("GameResultWindowController", "onPkInviteOverTime", new Object[0]);
        GameResultWindow r0 = this.a;
        if (r0 == null) goto L8;
        r0.sd(GameDef.PKGameInviteStatus.PLAY_AGAIN);
        this.a.Sc();
        this.F = 0;
    L8:
        resetData();
    }

    static /* synthetic */ com.yy.framework.core.ui.f lP(i r0) {
        return r0.mWindowMgr;
    }

    private void lQ(String r2, String r3, int r4) {
        com.yy.base.taskexecutor.u.W(new z(this, r2, r4, r3));
    }

    static /* synthetic */ void mP(i r0, GameResultMsgBean r1) {
        r0.mQ(r1);
    }

    private void mQ(GameResultMsgBean r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.m.add(r2);
    L6:
        if (this.m.size() <= 2) goto L8;
        this.m.poll();
        goto L6
    L8:
        GameResultWindow r3 = this.a;
        if (r3 == null) goto L13;
        r3.Mc(this.m);
        return;
    }

    static /* synthetic */ UserInfoKS nP(i r0) {
        return r0.A;
    }

    private void nQ(GameResultMsgBean r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.n.add(r2);
    L6:
        if (this.n.size() <= 2) goto L8;
        this.n.poll();
        goto L6
    L8:
        GameResultWindow r3 = this.a;
        if (r3 == null) goto L13;
        r3.Nc(this.n);
        return;
    }

    static /* synthetic */ UserInfoKS oP(i r0) {
        return r0.B;
    }

    private void oQ(long r2) {
        GameResultWindow r0 = this.a;
        if (r0 == null) goto L6;
        r0.Tc(r2);
        return;
    }

    static /* synthetic */ UserInfoKS pP(i r0) {
        return r0.C;
    }

    private void pQ() {
        EmojiManager.INSTANCE.init();
    }

    static /* synthetic */ UserInfoKS qP(i r0) {
        return r0.D;
    }

    private void qQ() {
        com.yy.hiyo.proto.r.o().B(this.K);
    }

    static /* synthetic */ GameDef.GameResult rP(i r0) {
        return r0.i;
    }

    private void rQ(final long r2, final int r4) {
        com.yy.base.taskexecutor.u.q(new com.yy.game.gamemodule.pkgame.gameresult.g(this, r2, r4));
    }

    private void resetData() {
        this.j = "";
        this.k = "";
        this.l = "";
        this.F = 0;
        GP(false);
        GP(true);
    }

    static /* synthetic */ void sP(i r0) {
        r0.kQ();
    }

    private void sQ() {
        com.yy.base.taskexecutor.u.X(new u(this), 2000);
    }

    public static /* synthetic */ void tO(i r0, long r1, int r3) {
        r0.fQ(r1, r3);
    }

    static /* synthetic */ com.yy.framework.core.ui.f tP(i r0) {
        return r0.mWindowMgr;
    }

    public static /* synthetic */ void uO(long r0, Long r2) {
        dQ(r0, r2);
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h uP(i r0) {
        return r0.mDialogLinkManager;
    }

    private void uQ() {
        ToastUtils.q(this.mContext, x0.k(R.string.tips_opponent_coin_not_enought), 0);
    }

    public static /* synthetic */ Unit vO(i r0) {
        return r0.eQ();
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h vP(i r0) {
        return r0.mDialogLinkManager;
    }

    private void vQ() {
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.IM_FAST_INPUT_SHOW_FROM_MORE_GAME;
        sendMessageSync(r0);
    }

    public static /* synthetic */ Unit wO(i r0, List r1) {
        return r0.gQ(r1);
    }

    static /* synthetic */ void wP(i r0) {
        r0.xQ();
    }

    static /* synthetic */ int xP(i r0) {
        return r0.g;
    }

    private void xQ() {
        if (this.mDialogLinkManager != null) goto L6;
        return;
    L6:
        if (this.b0 != null) goto L8;
        this.b0 = new com.yy.appbase.ui.dialog.m0("", false, false, new f0(this));
    L8:
        this.mDialogLinkManager.x(this.b0);
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j yO(i r0) {
        return r0.f894J;
    }

    static /* synthetic */ int yP(i r0) {
        return r0.h;
    }

    private void yQ() {
        if (this.a != null) goto L6;
        return;
    L6:
        if (d1.g("game_result_like_show" + com.yy.appbase.account.b.n(), true) == true) goto L11;
        ImRecommendGameInfoManager r0 = ImRecommendGameInfoManager.INSTANCE;
        if (p1.E(r0.getMatchReason()) == true) goto L12;
        com.yy.base.logger.m.l("ImRecommendGameInfoManager", "showRecommendReason=%s", new Object[]{r0.getMatchReason()});
        mQ(GameResultMsgBean.e().f(r0.getMatchReason()).e());
        i2("reason_show");
        return;
    L12:
        return;
    }

    static /* synthetic */ long zO(i r2) {
        return r2.q;
    }

    static /* synthetic */ com.yy.appbase.growth.m zP(i r0) {
        return r0.Q;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.l
    public String A(int r3) {
        return ((com.yy.appbase.service.t) getServiceManager().U(com.yy.appbase.service.t.class)).JD(r3);
    }

    @Override // com.yy.hiyo.voice.base.roomvoice.a
    public void Am(com.yy.hiyo.voice.base.roomvoice.e r1, int r2) {
    }

    @Override // com.yy.hiyo.voice.base.roomvoice.a
    public void At(com.yy.hiyo.voice.base.roomvoice.e r1, int r2) {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.l
    public void BK() {
        Pc(1, Collections.emptyMap());
        vQ();
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.l
    public void C0() {
        if (this.r.a().getOtherInfo() != null) goto L5;
    L19:
        com.yy.base.logger.m.d("GameResultWindowController", "otherinfo=null", new Object[0]);
        return;
    L5:
        if (this.r.a().getGameInfo() == null) goto L19;
        if (com.yy.appbase.util.v.b("result_like_click") == true) goto L11;
        return;
    L11:
        if (com.yy.base.utils.network.g.N(this.mContext) == true) goto L14;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
        return;
    L14:
        i2("like");
        com.yy.base.logger.m.l("GameResultWindowController", "gameResultLike start", new Object[0]);
        ((com.yy.appbase.service.v) getServiceManager().U(com.yy.appbase.service.v.class)).mr(GameResultLikeBean.newBuilder().h(this.r.a().getRoomid()).i(this.r.a().getGameInfo().getGameMode()).j(this.r.a().getOtherInfo().uid).g(), new b0(this));
        GameResultWindow r0 = this.a;
        if (r0 == null) goto L17;
        r0.vd(false);
    L17:
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(GameNotificationDef.GAME_RESULT_LIKE, Long.valueOf(this.r.a().getOtherInfo().uid)));
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.l
    public View DD() {
        return CC().vO();
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.l
    public boolean E8() {
        return this.v;
    }

    public void EQ(GameResultBean r12) {
        boolean r3 = true;
        if (r12 != null) goto L5;
    L98:
        Pc(1, Collections.emptyMap());
        return;
    L5:
        if (p1.E(r12.getGameID()) == true) goto L98;
        if (this.r.a().getGameInfo() != null) goto L10;
        return;
    L10:
        if (this.r.a().getMyUserInfo() != null) goto L12;
        return;
    L12:
        if (this.r.a().getOtherInfo() != null) goto L15;
        return;
    L15:
        if (this.a == null) goto L20;
        if (this.r.b() == null) goto L20;
        this.a.gd(this.r.b().getExitReason());
    L20:
        if (this.r.a().getGameInfo().getGameMode() != 5) goto L44;
        List<String> r0 = r12.getScore();
        if (r0 == null) goto L29;
        if (r0.size() <= 1) goto L29;
        if (this.a == null) goto L35;
        int r13 = Integer.parseInt(r0.get(0));
        this.o = r13;
        com.yy.base.logger.m.l("GameResultWindowController", "updateGameResult:notify:%s", new Object[]{Integer.valueOf(r13)});
        this.a.rd(this.o);
    L35:
        GameResultWindow r14 = this.a;
        if (r14 == null) goto L39;
        r14.Uc();
    L39:
        if (this.o != 0) goto L42;
        com.yy.base.logger.m.l("GameResultWindowController", "双人合作游戏:gameId:" + this.r.a().getGameInfo().getGid() + "，分数为0", new Object[0]);
        return;
    L42:
        KP();
        return;
    L29:
        if (this.a == null) goto L35;
        if (r12.isExitFromGame() == false) goto L33;
        GameResultWindow r15 = this.a;
        int r1 = -2;
    L34:
        r15.ed(r1);
        goto L35
    L33:
        r15 = this.a;
        r1 = -1;
        goto L34
    L44:
        int r4 = ((Integer) sendMessageSync(com.yy.hiyo.game.framework.msg.a.r)).intValue();
        boolean r5 = ((Boolean) sendMessageSync(com.yy.hiyo.game.framework.msg.a.q)).booleanValue();
        if (r12.isDraw() == false) goto L54;
        GameDef.GameResult r7 = GameDef.GameResult.GAME_DRAW;
        this.i = r7;
        com.yy.base.logger.m.o();
        GameDataModel.putGame_lose_count(this.r.a().getGameInfo().getGid(), 0);
        GameResultWindow r8 = this.a;
        if (r8 == null) goto L49;
        r8.Bd(r7, r5, r4);
    L49:
        GameResultTipsManager.Instance.setGameResult(r7);
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(GameNotificationDef.GAME_RESULT, new SimpleGameResultBean(r7, r12.getGameID(), this.f894J.mFrom)));
        List<String> r6 = Collections.singletonList(String.valueOf(this.r.a().getMyUserInfo().uid));
        List<String> r9 = Collections.singletonList(String.valueOf(this.r.a().getOtherInfo().uid));
        GameResultBean.Builder r10 = GameResultBean.newBuilder();
        r10.users(r12.getUsers());
        r10.winners(r6);
        com.yy.appbase.data.j r11 = ((com.yy.appbase.service.o) getServiceManager().U(com.yy.appbase.service.o.class)).Pk(GameResultDBBean.class);
        if (r11 != null) goto L52;
        return;
    L52:
        com.yy.hiyo.game.framework.bean.p.f().m(r10.build(), r11);
        r10.winners(r9);
        com.yy.hiyo.game.framework.bean.p.f().m(r10.build(), r11);
        com.yy.hiyo.wallet.base.h r2 = (com.yy.hiyo.wallet.base.h) getServiceManager().U(com.yy.hiyo.wallet.base.h.class);
        int r16 = a2();
    L53:
        r2.yp(r16);
    L72:
        if (r12.getWinners() == null) goto L77;
        GameResultBean.Builder r17 = GameResultBean.newBuilder(r12);
        r17.winners(r12.getLosers());
        GameResultBean r18 = r17.build();
        com.yy.appbase.data.j r19 = ((com.yy.appbase.service.o) getServiceManager().U(com.yy.appbase.service.o.class)).Pk(GameResultDBBean.class);
        if (r19 != null) goto L76;
        return;
    L76:
        com.yy.hiyo.game.framework.bean.p.f().m(r12, r19);
        com.yy.hiyo.game.framework.bean.p.f().m(r18, r19);
    L77:
        GameResultWindow r110 = this.a;
        if (r110 == null) goto L81;
        r110.Uc();
    L81:
        if (p1.G(this.f894J.getExtendValue("mpl_id", "").toString()) == false) goto L91;
        GameDef.GameResult r111 = this.i;
        if (r111 != GameDef.GameResult.GAME_WIN) goto L86;
        int r112 = 0;
    L89:
        this.a.Ec(r112);
        goto L91
    L86:
        if (r111 != GameDef.GameResult.GAME_LOSE) goto L88;
        r112 = 2;
        goto L89
    L88:
        r112 = 1;
    L91:
        if (this.I == false) goto L93;
    L95:
        r3 = false;
    L96:
        this.I = r3;
        com.yy.game.gamemodule.pkgame.gameresult.coin.a.a.c();
        return;
    L93:
        if (this.i == GameDef.GameResult.GAME_WIN) goto L95;
    L54:
        boolean r20 = r12.getWinners().contains(String.valueOf(com.yy.appbase.account.b.n()));
        com.yy.base.logger.m.o();
        if (r20 == false) goto L63;
        GameDef.GameResult r21 = GameDef.GameResult.GAME_WIN;
        this.i = r21;
        GameResultWindow r22 = this.a;
        if (r22 == null) goto L59;
        r22.Bd(r21, r5, r4);
    L59:
        GameResultTipsManager.Instance.setGameResult(r21);
        if (r5 == false) goto L62;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20027939").p("function_id", "get_crow").p("crow_num", String.valueOf(r4 + 1)));
    L62:
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(GameNotificationDef.GAME_RESULT, new SimpleGameResultBean(r21, r12.getGameID(), this.f894J.mFrom)));
        GameDataModel.putGame_lose_count(this.r.a().getGameInfo().getGid(), 0);
        sendMessageSync(com.yy.hiyo.game.framework.msg.a.s);
        r2 = (com.yy.hiyo.wallet.base.h) getServiceManager().U(com.yy.hiyo.wallet.base.h.class);
        r16 = a2() + 1;
        goto L53
    L63:
        GameDef.GameResult r23 = GameDef.GameResult.GAME_LOSE;
        this.i = r23;
        if (GameDataModel.getGame_lose_count().get(this.r.a().getGameInfo().getGid()) == null) goto L66;
        GameDataModel.putGame_lose_count(this.r.a().getGameInfo().getGid(), GameDataModel.getGame_lose_count().get(this.r.a().getGameInfo().getGid()).intValue() + 1);
    L67:
        GameResultWindow r24 = this.a;
        if (r24 == null) goto L70;
        r24.Bd(r23, r5, r4);
    L70:
        GameResultTipsManager.Instance.setGameResult(r23);
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(GameNotificationDef.GAME_RESULT, new SimpleGameResultBean(r23, r12.getGameID(), this.f894J.mFrom)));
        ((com.yy.hiyo.wallet.base.h) getServiceManager().U(com.yy.hiyo.wallet.base.h.class)).yp(0);
        goto L72
    L66:
        GameDataModel.putGame_lose_count(this.r.a().getGameInfo().getGid(), 1);
        goto L67
    }

    public void HP() {
        this.c0.setArg(Boolean.FALSE);
        IP();
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.l
    public void I1(final long r5) {
        com.duowan.hiyo.soloshow.base.g r1 = new com.duowan.hiyo.soloshow.base.g(SoloShowType.OpenFashionShow, r5, "GameResultWindow");
        r1.s(SoloShowEntrance.GameResult);
        ((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).Rm(r1);
        ((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).UN(r5, new com.yy.game.gamemodule.pkgame.gameresult.h(r5));
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.l
    public void Jp(String r6, Map<String, String> r7) {
        if (xa().getGameInfo() != null) goto L5;
        return;
    L5:
        com.yy.yylite.commonbase.hiido.a r8 = com.yy.yylite.commonbase.hiido.a.o().d("20023779").p("function_id", r6).p("roomid", xa().getRoomid()).q(com.yy.hiyo.game.service.bean.b.a(this.f894J)).p("gid", xa().getGameInfo().getGid());
        int r2 = 2;
        if (this.u != IGameService.GAME_FROM.FROM_MATCH.value()) goto L8;
        String r0 = String.valueOf(1);
    L9:
        r8.p("soure_id", r0);
        if (xa().getGameInfo().getGameMode() != 5) goto L13;
        r2 = 3;
    L16:
        boolean r1 = this.f894J.isSupportRank;
        if (r1 == true) goto L19;
    L21:
        if (r1 == false) goto L23;
        String r3 = "2";
    L24:
        r8.p("result_page_type", String.valueOf(r2));
        r8.p("wins_rank_page_type", r3);
        ImRecommendGameInfoManager r4 = ImRecommendGameInfoManager.INSTANCE;
        if (p1.E(r4.getMatchReason()) == true) goto L27;
        r8.p("reason_type", String.valueOf(r4.getMatchReasonType()));
    L27:
        r8.q(r7);
        com.yy.yylite.commonbase.hiido.i.O(r8);
        return;
    L23:
        r3 = "0";
        goto L24
    L19:
        if (this.G == false) goto L21;
        r3 = "1";
        goto L24
    L13:
        if (xa().getGameInfo().getGameMode() == 1) goto L16;
        r2 = 1;
        goto L16
    L8:
        r0 = String.valueOf(2);
        goto L9
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.l
    public com.yy.hiyo.game.service.bean.j K2() {
        return this.f894J;
    }

    @Override // com.yy.hiyo.voice.base.roomvoice.a
    public void Mc(com.yy.hiyo.voice.base.roomvoice.e r1, int r2) {
    }

    @Override // com.yy.appbase.service.callback.g
    public void Oj() {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.l
    public void PH(boolean r16) {
        com.yy.base.logger.m.l("GameResultWindowController", "onPlayGameClicked isFromMe: " + r16, new Object[0]);
        if (com.yy.hiyo.proto.r.o().v() == true) goto L7;
        com.yy.base.logger.m.l("GameResultWindowController", "onPlayGameClicked web socket disconnect", new Object[0]);
        ToastUtils.q(this.mContext, x0.k(R.string.check_network_and_retry), 0);
        return;
    L7:
        if (com.yy.appbase.util.v.c("gameresult_playAgain", 500) == true) goto L10;
        com.yy.base.logger.m.l("GameResultWindowController", "onPlayGameClicked click too fast", new Object[0]);
        return;
    L10:
        int r8 = 2;
        if (p1.G(this.f894J.getExtendValue("mpl_id", "").toString()) == false) goto L18;
        com.yy.hiyo.game.service.bean.i r2 = new com.yy.hiyo.game.service.bean.i(GameContextDef$JoinFrom.FROM_PLAY_AGAIN);
        r2.addAllExtendValue(this.f894J.getExtendData());
        r2.addExtendValue("first_ent_type", 17);
        if (r16 == false) goto L15;
        r8 = 1;
    L15:
        r2.addExtendValue("second_ent_type", Integer.valueOf(r8));
        r2.addExtendValue("third_ent_type", Integer.valueOf(r16 ? 1 : 0));
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).R6(this.r.a().getGameInfo(), r2, null);
        return;
    L18:
        if (this.v == false) goto L24;
        this.mWindowMgr.p(true, this.a);
        com.yy.hiyo.game.service.bean.i r3 = new com.yy.hiyo.game.service.bean.i(GameContextDef$JoinFrom.FROM_PLAY_AGAIN);
        r3.addExtendValue("coin_grade", JP());
        r3.addExtendValue("first_ent_type", 17);
        if (r16 == false) goto L22;
        r8 = 1;
    L22:
        r3.addExtendValue("second_ent_type", Integer.valueOf(r8));
        r3.addExtendValue("third_ent_type", Integer.valueOf(r16 ? 1 : 0));
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).R6(this.r.a().getGameInfo(), r3, null);
        i2("play_with_real_click");
        return;
    L24:
        com.yy.base.logger.m.o();
        if (this.F != 1) goto L29;
        com.yy.base.logger.m.d("GameResultWindowController", "has sending invite!!!", new Object[0]);
        return;
    L29:
        if (p1.E(this.j) == true) goto L31;
    L37:
        boolean r0 = this.N;
        GameInfo r1 = ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(this.l);
    L38:
        GameInfo r7 = r1;
        h r4 = new h(this, r0);
        CoinGradeInfo r5 = JP();
        com.yy.hiyo.game.framework.bean.c r6 = this.r;
        if (r6 != null) goto L41;
    L45:
        long r10 = 0;
    L47:
        if (r7 == null) goto L51;
        if (r0 == false) goto L51;
        if (r5 != null) goto L51;
        sendMessage(com.yy.framework.core.d.MSG_CHECK_SELF_COIN_ENOUGH, -1, -1, new CheckGoinConifg(new j(this, r10, r4, r7), r7, 1));
        return;
    L51:
        if (r7 == null) goto L59;
        if (r0 == false) goto L59;
        if (r5 == null) goto L59;
        if (r10 > 0) goto L58;
        com.yy.base.logger.m.l("GameResultWindowController", "otherUid is invalid", new Object[0]);
        return;
    L58:
        ArrayList r9 = new ArrayList(1);
        r9.add(Long.valueOf(r10));
        sendMessage(com.yy.hiyo.game.framework.msg.a.v, -1, -1, new CheckGoinConifg(new k(this, r7, r5, r4), r7, r9));
        return;
    L59:
        r4.run();
        return;
    L41:
        if (r6.a() == null) goto L45;
        if (this.r.a().getOtherInfo() == null) goto L45;
        r10 = this.r.a().getOtherInfo().uid;
        goto L47
    L31:
        if (p1.E(this.k) == false) goto L37;
        Object r11 = sendMessageSync(com.yy.hiyo.game.framework.msg.a.t);
        if ((r11 instanceof Boolean) == false) goto L35;
        r0 = ((Boolean) r11).booleanValue();
    L36:
        r1 = this.r.a().getGameInfo();
        this.F = 1;
        goto L38
    L35:
        r0 = false;
        goto L36
    }

    @Override // com.yy.game.b
    public void Pc(int r6, Map<String, String> r7) {
        HP();
        String r0 = this.f894J.getExtendValue("exitgameAction", "").toString();
        String r1 = this.f894J.getExtendValue("sourceGame", "").toString();
        if (r6 != 1) goto L13;
        if ("back_to_game".equals(r0) == true) goto L7;
    L11:
        SP(false, true);
        return;
    L7:
        if (p1.G(r1) == false) goto L11;
        if (p1.k(r1, this.f894J.getGameInfo().gid) == true) goto L11;
    L10:
        TP(r1);
        return;
    L13:
        if (r6 != 4) goto L16;
        SP(false, Boolean.parseBoolean(r7.get("show_game_panel")));
        return;
    L16:
        if (r6 != 3) goto L21;
        if (r7 != null) goto L19;
        QP(false);
        return;
    L19:
        boolean r8 = p1.S(r7.get("isSendByMe"));
        com.yy.base.logger.m.l("GameResultWindowController", "exitRoom isSendByMe: " + r8, new Object[0]);
        QP(r8);
        return;
    L21:
        if (r6 != 14) goto L24;
        PP();
        return;
    L24:
        if (r6 != 15) goto L27;
        RP();
        return;
    L27:
        if (r6 != 5) goto L46;
        DP();
        if ("back_to_game".equals(r0) == true) goto L31;
    L35:
        GameResultWindow r9 = this.a;
        if (r9 == null) goto L47;
        this.mWindowMgr.p(false, r9);
        return;
    L47:
        return;
    L31:
        if (p1.G(r1) == false) goto L35;
        if (p1.k(r1, this.f894J.getGameInfo().gid) == true) goto L35;
    }

    void TP(String r3) {
        ((com.yy.appbase.service.i0) ServiceManagerProxy.getService(com.yy.appbase.service.i0.class)).nO("hago://game/jumpGame?autoMatch=true&gameId=" + r3 + "&openGameSource=7");
        GameResultWindow r4 = this.a;
        if (r4 == null) goto L6;
        this.mWindowMgr.p(false, r4);
        return;
    }

    @Override // com.yy.appbase.service.callback.g
    public void U3() {
    }

    void YP(int r2) {
        if (r2 <= 0) goto L5;
        this.f.e(r2);
        return;
    }

    @Override // com.yy.hiyo.voice.base.roomvoice.a
    public void ZJ(com.yy.hiyo.voice.base.roomvoice.e r1, int r2, Object... r3) {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.l
    public int a2() {
        GameDataModel r0 = GameDataModel.instance;
        if (r0.getWinStreakData() != null) goto L5;
        return 0;
    L5:
        return r0.getWinStreakData().win_streak_count.intValue();
    }

    public void bQ(com.yy.game.msg.a r9, boolean r10) {
        this.H = false;
        if (r9 == null) goto L10;
        if (r9.e() == null) goto L10;
        com.yy.hiyo.game.service.bean.j r1 = r9.e().c();
        this.f894J = r1;
        if (r1 == null) goto L10;
        this.G = ((Boolean) r1.getExtendValue("isGoldGame", Boolean.FALSE)).booleanValue();
    L10:
        if (getCurrentWindow() != this.a) goto L12;
        return;
    L12:
        if (r9 != null) goto L14;
        return;
    L14:
        if (r9.e() == null) goto L60;
        this.x = r10;
        this.g = 0;
        this.h = 0;
        this.r = r9.e();
        if (r9.f() < 0) goto L19;
        this.u = r9.f();
    L19:
        this.a = new GameResultWindow(this.mContext, this, AbstractWindow.WindowLayerType.USE_ALL_LAYER, this.G);
        if (this.r.a().getOtherInfo() == null) goto L23;
        this.p = com.yy.hiyo.game.framework.utils.d.c(com.yy.appbase.account.b.n(), this.r.a().getOtherInfo().uid);
        this.q = this.r.a().getOtherInfo().uid;
    L23:
        if (this.r.a().getGameInfo() == null) goto L25;
        this.mWindowMgr.r(this.a, false);
    L25:
        this.v = false;
        if (this.r.a().getOtherInfo().uid != 900000000) goto L28;
        this.a.pd();
        this.v = true;
    L28:
        com.yy.hiyo.game.service.bean.j r2 = this.f894J;
        if (r2 == null) goto L31;
        boolean r3 = ((Boolean) r2.getExtendValue("from_game_hall", Boolean.FALSE)).booleanValue();
        this.y = r3;
        this.a.qd(r3);
    L31:
        EQ(this.r.b());
        JQ(r9);
        KQ();
        HQ();
        IQ();
        LP();
        aQ();
        if (com.yy.appbase.account.b.r() == false) goto L34;
        GQ();
    L34:
        com.yy.base.taskexecutor.u.X(new j0(this), 5000);
        ((com.yy.appbase.service.t) getServiceManager().U(com.yy.appbase.service.t.class)).da();
        if (this.r.b() == null) goto L46;
        GameResultTipsManager.Instance.initCondition(this.u, this.q, this.r.b().isExitFromGame(), this.r.a().getGameInfo().getGameMode());
        if (this.r.b().isExitFromGame() == false) goto L46;
        List<String> r11 = this.r.b().getUsers();
        if (r11 == null) goto L46;
        Iterator<String> r12 = r11.iterator();
    L42:
        if (r12.hasNext() == false) goto L46;
        if (SystemUtils.r(p1.X(r12.next())) == false) goto L42;
        com.yy.base.logger.m.l("GameResultWindowController", "is force quit game with ai!!!", new Object[0]);
        boolean r13 = true;
    L47:
        com.yy.base.logger.m.l("GameResultWindowController", "isQuitFromAiGame = %s", new Object[]{Boolean.valueOf(r13)});
        if (r13 == false) goto L50;
        long r0 = 0;
    L51:
        com.yy.base.taskexecutor.u.X(new k0(this, r13), r0);
        String r4 = this.f894J.getExtendValue("mpl_id", "").toString();
        if (p1.G(r4) == false) goto L54;
        com.yy.game.gamemodule.activity.mpl.k.a.b(this.f894J.getGameInfo().gid, r4, 1, 0, 0);
    L54:
        WP();
        com.yy.framework.core.v.r().a(com.yy.hiyo.game.a.g);
        this.f.h(new l0(this));
        tQ();
        return;
    L50:
        r0 = 1000;
    L46:
        r13 = false;
        goto L47
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.l
    public void bu(com.yy.appbase.callback.b<GetUserVitalityRupeeRes> r3) {
        GameDataModel.instance.getMplRewardLimit(this.f894J.getGameInfo().gid, r3);
    }

    public void d() {
        i2("back_click");
        if (this.O != null) goto L5;
        this.O = new PkGameAdHelper();
    L5:
        this.O.c(new com.yy.game.gamemodule.pkgame.gameresult.e(this));
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.l
    public void d0() {
        this.mDialogLinkManager.x(new com.yy.game.gamemodule.pkgame.gameresult.ui.rank.h());
        i2("rule_click");
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.l
    public View gc() {
        return NP().uO();
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.l
    public GameResultBean getResult() {
        return this.r.b();
    }

    @Override // com.yy.framework.core.b
    public Object handleMessageSync(Message r3) {
        if (r3.what != com.yy.framework.core.d.MSG_IF_RECEIVE_GAME_INVITE) goto L7;
        return Boolean.valueOf(!this.y);
    L7:
        return super.handleMessageSync(r3);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.l
    public void i2(String r2) {
        Jp(r2, null);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.l
    public void l0(long r10) {
        i2("photo_click");
        if (this.r.a().getGameInfo().getScreenDire() != 2) goto L5;
        int r3 = 0;
    L6:
        ((com.yy.appbase.service.g0) getServiceManager().U(com.yy.appbase.service.g0.class)).eG(this.mContext, r3, r10, this, true, 2);
        com.yy.hiyo.user.base.c.a.d(EPage.kEPageGame, r10);
        return;
    L5:
        r3 = 1;
        goto L6
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.l
    public void l4(long r3) {
        ((com.yy.appbase.service.g0) getServiceManager().U(com.yy.appbase.service.g0.class)).requestAlbum(r3, new m(this));
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r7) {
        super.notify(r7);
        int r0 = r7.a;
        if (r0 != GameNotificationDef.GAME_WIN_COUNT) goto L21;
        Object r8 = r7.b;
        if (r8 != null) goto L7;
        return;
    L7:
        GameWinDBQueryResult r9 = (GameWinDBQueryResult) r8;
        if (r9.getGameResultBean() != null) goto L10;
    L16:
        int r10 = r9.getGameCount();
        this.h = r10;
        GameResultWindow r1 = this.a;
        if (r1 == null) goto L19;
        r1.Dd(this.g, r10);
    L19:
        com.yy.base.taskexecutor.u.Y(this.R);
        com.yy.base.taskexecutor.u.X(this.R, 250);
        return;
    L10:
        if (r9.getGameResultBean().getWinners() == null) goto L16;
        if (r9.getGameResultBean().getWinners().contains(String.valueOf(com.yy.appbase.account.b.n())) == false) goto L16;
        int r11 = r9.getGameCount();
        this.g = r11;
        GameResultWindow r2 = this.a;
        if (r2 == null) goto L19;
        r2.Dd(r11, this.h);
        goto L19
    L21:
        if (r0 != com.yy.hiyo.im.q.n) goto L26;
        Object r12 = r7.b;
        if ((r12 instanceof Long) == false) goto L76;
        oQ(((Long) r12).longValue());
        return;
    L76:
        return;
    L26:
        if (r0 != com.yy.hiyo.im.q.a) goto L47;
        GameResultWindow r3 = this.a;
        if (r3 != null) goto L30;
        return;
    L30:
        if (r3.isShown() == false) goto L79;
        Object r13 = r7.b;
        if ((r13 instanceof ImMessageDBBean) == false) goto L37;
        ImMessageDBBean r14 = (ImMessageDBBean) r13;
        if (r14.getUid() != this.L) goto L80;
        VP(r14);
        return;
    L80:
        return;
    L37:
        if ((r13 instanceof List) == false) goto L82;
        List r15 = (List) r13;
        if (r15.isEmpty() == true) goto L83;
        Iterator r16 = r15.iterator();
    L42:
        if (r16.hasNext() == false) goto L91;
        ImMessageDBBean r4 = (ImMessageDBBean) r16.next();
        if (r4.getUid() != this.L) goto L42;
        VP(r4);
        goto L42
    L91:
        return;
    L83:
        return;
    L82:
        return;
    L79:
        return;
    L47:
        if (r0 != com.yy.framework.core.e.r) goto L52;
        GameResultWindow r17 = this.a;
        if (r17 == null) goto L84;
        this.mWindowMgr.p(false, r17);
        return;
    L84:
        return;
    L52:
        if (r0 != GameNotificationDef.GAME_RESULT_INSEAT_SUCCESS) goto L62;
        Object r18 = r7.b;
        if ((r18 instanceof GameResultBean) == false) goto L86;
        GameResultBean r19 = (GameResultBean) r18;
        if (r19.getWinners() == null) goto L87;
        GameResultBean.Builder r5 = GameResultBean.newBuilder(r19);
        r5.winners(r19.getLosers());
        GameResultBean r6 = r5.build();
        com.yy.appbase.data.j r20 = ((com.yy.appbase.service.o) getServiceManager().U(com.yy.appbase.service.o.class)).Pk(GameResultDBBean.class);
        if (r20 != null) goto L60;
        return;
    L60:
        com.yy.hiyo.game.framework.bean.p.f().m(r19, r20);
        com.yy.hiyo.game.framework.bean.p.f().m(r6, r20);
        return;
    L87:
        return;
    L86:
        return;
    L62:
        if (r0 != GameNotificationDef.GAME_RESUTL_LIKE_RECIVED) goto L89;
        Object r21 = r7.b;
        if ((r21 instanceof com.yy.appbase.like.bean.a) == false) goto L90;
        com.yy.appbase.like.bean.a r22 = (com.yy.appbase.like.bean.a) r21;
        GameResultWindow r23 = this.a;
        if (r23 == null) goto L68;
        r23.id();
    L68:
        com.yy.appbase.ui.toast.h.g(r22.a(), 0);
        i2("liked");
        return;
    L90:
        return;
    }

    @Override // com.yy.hiyo.game.base.IGameMsgListener
    public void onBarrageNotify(BarrageInfo r2, String r3, int r4) {
        com.yy.base.taskexecutor.u.q(new y(this, r4, r3, r2));     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.logger.m.e("GameResultWindowController", e);
    }

    @Override // com.yy.hiyo.game.base.IGameMsgListener
    public void onExpressBrocstNotify(String r1, long r2, String r4) {
        com.yy.base.taskexecutor.u.q(new x(this, r4, r2));     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.logger.m.e("GameResultWindowController", e);
    }

    @Override // com.yy.hiyo.game.base.IGameMsgListener
    public void onExpressNotify(long r2, String r4) {
        com.yy.base.taskexecutor.u.q(new w(this, r2, r4));     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.logger.m.e("GameResultWindowController", e);
    }

    @Override // com.yy.hiyo.game.base.IGameMsgListener
    public void onJoinRoomFail(long r1) {
    }

    @Override // com.yy.hiyo.game.base.IGameMsgListener
    public void onJoinRoomSuccess() {
    }

    @KvoMethodAnnotation(name = "micOpen", sourceClass = RoomUserMicStatus.class, thread = 1)
    public void onMyMicStatusChange(com.yy.base.event.kvo.b r2) {
        RoomUserMicStatus r3 = (RoomUserMicStatus) r2.t();
        if (r3 == null) goto L6;
        NP().BO(r3.isMicOpen());
        return;
    }

    @Override // com.yy.hiyo.game.base.IGameMsgListener
    public void onSendMsgRes() {
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(AbstractWindow r6) {
        super.onWindowAttach(r6);
        com.yy.framework.core.z.i().p(GameNotificationDef.GAME_WIN_COUNT, this);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.q.a, this);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.q.n, this);
        com.yy.framework.core.z.i().p(GameNotificationDef.GAME_RESULT_INSEAT_SUCCESS, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.r, this);
        com.yy.framework.core.z.i().p(GameNotificationDef.GAME_RESUTL_LIKE_RECIVED, this);
        ((com.yy.hiyo.game.service.n) getServiceManager().U(com.yy.hiyo.game.service.n.class)).Im(this);
        ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).yn().XA(this.X);
        ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).ck(this.U);
        com.yy.hiyo.game.framework.bean.c r7 = this.r;
        if (r7 != null) goto L5;
    L9:
        com.yy.hiyo.voice.base.roomvoice.e r8 = this.t.Ia(this.p, 2, this);
        this.s = r8;
        CP(r8);
        com.yy.base.taskexecutor.u.X(new n0(this), 500);
        com.yy.base.taskexecutor.u.X(new o0(this), 500);
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).registerGameLifecycle(this.Z);
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).sx(this.a0);
        com.yy.hiyo.game.framework.bean.c r9 = this.r;
        if (r9 != null) goto L12;
    L18:
        qQ();
        return;
    L12:
        if (r9.a() == null) goto L18;
        if (this.r.a().getGameInfo() == null) goto L18;
        if (this.r.a().getGameInfo().getGameMode() != 7) goto L18;
        ((com.yy.hiyo.game.service.n) getServiceManager().U(com.yy.hiyo.game.service.n.class)).Ew(this.r.a().getRoomid());
        goto L18
    L5:
        if (r7.a() == null) goto L9;
        if (this.r.a().getOtherInfo() == null) goto L9;
        this.L = this.r.a().getOtherInfo().uid;
        goto L9
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r6) {
        super.onWindowDetach(r6);
        this.m.clear();
        BQ();
        HP();
        this.mDialogLinkManager.a();
        com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r7 = this.s;
        if (r7 == null) goto L5;
        CQ(r7);
        this.t.m6(this.s, 6);
    L5:
        this.a = null;
        this.c = null;
        this.b = null;
        this.d = null;
        DQ();
        com.yy.framework.core.z.i().t(GameNotificationDef.GAME_WIN_COUNT, this);
        com.yy.framework.core.z.i().t(com.yy.hiyo.im.q.a, this);
        com.yy.framework.core.z.i().t(GameNotificationDef.GAME_RESULT_INSEAT_SUCCESS, this);
        com.yy.framework.core.z.i().t(com.yy.framework.core.e.r, this);
        com.yy.framework.core.z.i().t(GameNotificationDef.GAME_RESUTL_LIKE_RECIVED, this);
        unregisterFromMsgDispatcher();
        ((com.yy.hiyo.game.service.n) getServiceManager().U(com.yy.hiyo.game.service.n.class)).kH(this);
        ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).yn().EL(this.X);
        GameDataModel.instance.setmWinStreakData(null);
        this.L = 0;
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).unRegisterGameLifecycle(this.Z);
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).rm(this.a0);
        ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).tz(this.U);
        resetData();
        GameResultWindow r8 = this.a;
        if (r8 == null) goto L8;
        r8.kd();
    L8:
        com.yy.hiyo.game.framework.bean.c r9 = this.r;
        if (r9 != null) goto L11;
    L17:
        ImRecommendGameInfoManager.INSTANCE.setMatchReason("");
        YP(this.S);
        return;
    L11:
        if (r9.a() == null) goto L17;
        if (this.r.a().getGameInfo() == null) goto L17;
        if (this.r.a().getGameInfo().getGameMode() != 7) goto L17;
        ((com.yy.hiyo.game.service.n) getServiceManager().U(com.yy.hiyo.game.service.n.class)).aO(this.r.a().getRoomid());
        goto L17
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public boolean onWindowKeyEvent(int r2, KeyEvent r3) {
        if (r2 == 4) goto L5;
        return false;
    L5:
        if (r3.getAction() != 1) goto L10;
        d();
        return true;
    L10:
        return false;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(AbstractWindow r4) {
        super.onWindowShown(r4);
        com.yy.base.logger.m.l("GameResultWindowController", "onWindowShown", new Object[0]);
        EP();
        i2("show");
        FP();
        sQ();
        ((com.yy.hiyo.wallet.base.h) getServiceManager().U(com.yy.hiyo.wallet.base.h.class)).YC(300, null);
        if (getServiceManager().U(com.yy.hiyo.relation.base.symbol.c.class) == null) goto L6;
        ((com.yy.hiyo.relation.base.symbol.c) getServiceManager().U(com.yy.hiyo.relation.base.symbol.c.class)).Ll();
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.l
    public View sm() {
        return CC().tO();
    }

    public void t2() {
        GameResultWindow r0 = this.a;
        if (r0 != null) goto L5;
    L7:
        com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r1 = this.s;
        if (r1 == null) goto L20;
        T r2 = r1.a;
        if (r2 != 0) goto L12;
        return;
    L12:
        if (r2.mMyStatus.isMicOpen() == true) goto L14;
        com.yy.appbase.permission.helper.e.J(getActivity(), new e(this));
        return;
    L14:
        com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r3 = this.s;
        if (r3 == null) goto L23;
        T r4 = r3.a;
        if (r4 == 0) goto L24;
        r4.changeMicStatus(!r4.mMyStatus.isMicOpen());
        return;
    L24:
        return;
    L23:
        return;
    L20:
        return;
    L5:
        if (r0.Ic() == false) goto L7;
    }

    void tQ() {
        GameResultCfgData.ResultBannerBean r0 = u4.c.a(this.f894J.getGameInfo().gid);
        int r1 = 1;
        Object[] r2 = new Object[1];
        if (r0 != null) goto L5;
        Object r3 = "";
    L6:
        r2[0] = r3;
        com.yy.base.logger.m.b("GameResultWindowController", "getGameResultAdData:%s ", r2);
        if (r0 != null) goto L9;
        return;
    L9:
        if (r0.getBannerId() <= 0) goto L26;
        ArrayList r4 = new ArrayList();
        com.yy.hiyo.game.framework.bean.c r5 = this.r;
        if (r5 != null) goto L13;
    L19:
        this.S = r0.getBannerId();
        boolean r6 = ((com.yy.hiyo.game.service.v) getServiceManager().U(com.yy.hiyo.game.service.v.class)).gf(this.f894J.getPkMatchContext());
        com.yy.base.logger.m.l("GameResultWindowController", "showBannerAd isPkEvent:%s", new Object[]{Boolean.valueOf(r6)});
        BannerAdHandler r7 = this.f;
        com.yy.hiyo.game.service.bean.j r8 = this.f894J;
        int r9 = r0.getBannerId();
        if (r6 == true) goto L23;
        r1 = r0.getBannerPos();
    L23:
        r7.i(r8, r9, r1, r4);
        return;
    L13:
        if (r5.a() == null) goto L19;
        if (this.r.a().getOtherInfo() == null) goto L19;
        if (this.r.a().getOtherInfo().avatar.isEmpty() == true) goto L19;
        r4.add(this.r.a().getOtherInfo().avatar);
        goto L19
    L26:
        return;
    L5:
        r3 = r0;
        goto L6
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.l
    public void tq() {
        ((com.yy.hiyo.im.r) getServiceManager().U(com.yy.hiyo.im.r.class)).wx().a(com.yy.hiyo.im.n.a.e(this.q), null);
        Pc(4, Collections.emptyMap());
    }

    @Override // com.yy.hiyo.voice.base.roomvoice.a
    public void uC(com.yy.hiyo.voice.base.roomvoice.e r1, int r2) {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.l
    public void vB() {
        com.yy.hiyo.game.framework.k.h("pkGame", "clickChangeOpponent", new Object[0]);
        DP();
        com.yy.hiyo.game.service.bean.i r0 = new com.yy.hiyo.game.service.bean.i(GameContextDef$JoinFrom.FROM_PK_GAME_RESULT_PAGE);
        r0.addExtendValue("coin_grade", JP());
        r0.addExtendValue("first_ent_type", 17);
        r0.addExtendValue("second_ent_type", 1);
        r0.addExtendValue("third_ent_type", 1);
        GameInfo r1 = this.r.a().getGameInfo();
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).R6(r1, r0, null);
        if (this.G == false) goto L5;
        String r2 = "change_match_but_click";
    L6:
        i2(r2);
        return;
    L5:
        r2 = "change_match_click";
        goto L6
    }

    public void wQ() {
        if (this.a != null) goto L6;
        return;
    L6:
        if (d1.g("game_result_like_show" + com.yy.appbase.account.b.n(), true) == false) goto L17;
        LinkedList<GameResultMsgBean> r0 = this.m;
        if (r0 != null) goto L10;
    L12:
        GameResultWindow r1 = this.a;
        if (r1 == null) goto L15;
        r1.dd();
    L15:
        d1.u("game_result_like_show" + com.yy.appbase.account.b.n(), false);
        return;
    L10:
        if (r0.size() <= 0) goto L12;
        return;
    }

    public void xO(int r9) {
        int r4 = 0;
        com.yy.base.logger.m.l("GameResultWindowController", "acceptGameInvite==>mReceivePkId=%s", new Object[]{this.k});
        if (this.r.a().getMyUserInfo() != null) goto L6;
        com.yy.base.logger.m.l("GameResultWindowController", "acceptGameInvite==>getMyUserInfo=null", new Object[0]);
        return;
    L6:
        IGameService r2 = (IGameService) getServiceManager().U(IGameService.class);
        if (r2 != null) goto L9;
        return;
    L9:
        GameInfo r5 = ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(this.l);
        if (r5 != null) goto L14;
        com.yy.base.logger.m.l("GameResultWindowController", "acceptGameInvite,gameinfo = null", new Object[0]);
        ToastUtils.q(this.mContext, x0.k(R.string.game_info_error), 0);
        return;
    L14:
        if (r2.ry(r5) == true) goto L18;
        ZP();
        r5.downloadInfo.setFrom(GameDownloadInfo.DownloadFrom.im);
        r2.Jk(r5);
        return;
    L18:
        if (p1.E(this.k) == true) goto L20;
        if (r9 == 2) goto L26;
        IMPKAcceptReqBean.Builder r10 = IMPKAcceptReqBean.newBuilder().my_nick(this.r.a().getMyUserInfo().nick).my_pic_url(this.r.a().getMyUserInfo().avatar).my_sex(this.r.a().getMyUserInfo().sex).pk_id(this.k).gameVersion(r5.getModulerVer()).accept(true);
        if (JP() == null) goto L34;
        r4 = JP().getGradType();
    L34:
        IMPKAcceptReqBean r11 = r10.coinGradeType(r4).build();
        zQ();
        GameResultWindow r1 = this.a;
        if (r1 == null) goto L37;
        r1.Vc();
    L37:
        ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).yn().mO(r11, this.X);
        return;
    L26:
        if (this.r.a().getOtherInfo() != null) goto L29;
        com.yy.base.logger.m.l("GameResultWindowController", "acceptGameInvite,getOtherInfo = null", new Object[0]);
        ToastUtils.q(this.mContext, x0.k(R.string.user_info_get_error), 0);
        return;
    L29:
        ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).I0().y6(this.l, this.z, this.k, true, this.r.a().getOtherInfo().uid, this.W);
        return;
    L20:
        if (TextUtils.isEmpty(this.j) == true) goto L22;
        this.a.sd(GameDef.PKGameInviteStatus.WAIT_OPPOENT);
        this.F = 2;
        return;
    L22:
        this.a.sd(GameDef.PKGameInviteStatus.PLAY_AGAIN);
        this.F = 0;
    }

    @Override // com.yy.game.b
    public GameModel xa() {
        return this.r.a();
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.l
    public void xh() {
        SP(true, true);
        i2("prac_again_click");
    }

    public void zQ() {
        this.c0.setArg(Boolean.TRUE);
        com.yy.base.taskexecutor.u.X(this.c0, 500);
    }
}
