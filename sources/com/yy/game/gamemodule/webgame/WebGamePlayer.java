package com.yy.game.gamemodule.webgame;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.widget.RelativeLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.dowload.DownloadBussinessGroup;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.appbase.service.model.RoomUserMicStatus;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.base.utils.y1;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.helper.GameReportV1;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.framework.bean.GameResultExtBean;
import com.yy.hiyo.game.framework.bean.GameResultWebBean;
import com.yy.hiyo.game.framework.bean.GameUserInfo;
import com.yy.hiyo.game.framework.container.window.AbsGameWindow;
import com.yy.hiyo.game.framework.core.player.d0;
import com.yy.hiyo.game.framework.loader.BaseGameLoader;
import com.yy.hiyo.game.framework.report.GameStateDef$GAME_FINISH_REASON;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.b0;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.game.service.p;
import com.yy.hiyo.game.service.z;
import com.yy.hiyo.voice.base.bean.GameUserSpeakStatus;
import com.yy.hiyo.voice.base.bean.MicStatusBean;
import com.yy.hiyo.voice.base.bean.UserSpeakStatus;
import com.yy.hiyo.voice.base.roomvoice.AbsVoiceRoom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.base.api.subaccount.GetMySubAccountInfoResp;
import net.ihago.base.api.subaccount.PopWindowMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes5.dex */
public final class WebGamePlayer extends d0 implements z {

    @NotNull
    public static final a j0 = null;

    @Nullable
    private com.yy.hiyo.voice.base.roomvoice.e<?> U;

    @Nullable
    private YYFrameLayout V;
    private long W;

    @Nullable
    private o X;
    private boolean Y;

    @Nullable
    private Runnable Z;
    private boolean a0;

    @NotNull
    private final Map<Long, Integer> b0;
    private boolean c0;

    @NotNull
    private final List<com.yy.framework.core.ui.dialog.popmenu.a> d0;
    private boolean e0;

    @NotNull
    private final com.yy.hiyo.game.service.m f0;

    @NotNull
    private final Runnable g0;

    @NotNull
    private final com.yy.base.event.kvo.helper.a h0;

    @NotNull
    private final Runnable i0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements a0 {
        final /* synthetic */ WebGamePlayer a;
        final /* synthetic */ List<GameUserInfo> b;
        final /* synthetic */ int c;

        b(WebGamePlayer r1, List<GameUserInfo> r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public static /* synthetic */ void c(WebGamePlayer r0, List r1, String r2, int r3) {
            e(r0, r1, r2, r3);
        }

        public static /* synthetic */ void d(List r0, WebGamePlayer r1, List r2, int r3) {
            f(r0, r1, r2, r3);
        }

        private static final void e(WebGamePlayer r1, List r2, String r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$gameUserInfos");
            Intrinsics.checkNotNullParameter(r3, "$msg");
            WebGamePlayer.BR(r1, r2, r3, 1, r4);
        }

        private static final void f(List r7, WebGamePlayer r8, List r9, int r10) {
            Intrinsics.checkNotNullParameter(r7, "$userInfoKSList");
            Intrinsics.checkNotNullParameter(r8, "this$0");
            Intrinsics.checkNotNullParameter(r9, "$gameUserInfos");
            com.yy.base.logger.m.l("WebGamePlayer", "getUserInfoFromApp onSuccess,userInfoKSList =%s ", new Object[]{r7});
            if (r7.isEmpty() == false) goto L6;
            WebGamePlayer.BR(r8, r9, "", 0, r10);
            return;
        L6:
            Iterator r11 = r7.iterator();
        L8:
            if (r11.hasNext() == false) goto L10;
            UserInfoKS r0 = (UserInfoKS) r11.next();
            GameUserInfo r3 = new GameUserInfo();
            r3.avatar = r0.avatar;
            String r4 = r0.birthday;
            r3.birthday = r4;
            r3.nick = r0.nick;
            r3.city = r0.lastLoginLocation;
            r3.sex = r0.sex;
            r3.uid = r0.uid;
            r3.zodiac = y1.a(r4);
            r3.locationTude = r0.locationTude;
            r3.hideLocation = r0.hideLocation;
            r3.lastLoginTime = r0.lastLastLoginTime;
            r3.firstLoginTime = r0.firstLoginTime;
            r3.avatar3d = r0.avatar3d;
            r3.avatarScene = r0.shot3d;
            r9.add(r3);
            goto L8
        L10:
            WebGamePlayer.BR(r8, r9, "", 0, r10);
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r3, @NotNull final String r4, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
            Intrinsics.checkNotNullParameter(r5, "response");
            com.yy.base.logger.m.l("WebGamePlayer", "getUserInfoFromApp:id = %s,msg = %s,response=%s ", new Object[]{Integer.valueOf(r3), r4, r5});
            final WebGamePlayer r6 = this.a;
            final List<GameUserInfo> r7 = this.b;
            final int r0 = this.c;
            u.q(new n(r6, r7, r4, r0));
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r4, @NotNull final List<? extends UserInfoKS> r5) {
            Intrinsics.checkNotNullParameter(r5, "userInfoKSList");
            final WebGamePlayer r6 = this.a;
            final List<GameUserInfo> r0 = this.b;
            final int r1 = this.c;
            u.q(new m(r5, r6, r0, r1));
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    public static final class c extends u.i {
        final /* synthetic */ WebGamePlayer a;

        c(WebGamePlayer r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            WebGamePlayer.CR(this.a);     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            com.yy.base.logger.m.e("WebGamePlayer", e);
            this.a.cP(1);
        }
    }

    public static final class d implements com.yy.hiyo.game.service.m {
        final /* synthetic */ WebGamePlayer a;

        d(WebGamePlayer r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.m
        @NotNull
        public String[] a() {
            return new String[]{"hg.updateCloseView", "hg.channel.join", "hg.channel.exit", "hg.channel.operateMic", "hg.channel.micState.callback", "hg.channel.speakState.callback", "hg.channel.operateMic.callback", "hg.getUserInfoByUids", "hg.getUserInfoByUids.callback", "hg.gameLoad"};
        }

        @Override // com.yy.hiyo.game.service.m
        public void b(@NotNull String r2, @NotNull Map<String, ? extends Object> r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "type");
            Intrinsics.checkNotNullParameter(r3, "msgObj");
            if (p1.E(r2) == false) goto L7;
            com.yy.base.logger.m.d("WebGamePlayer", "type message empty !!!", new Object[0]);
            return;
        L7:
            if (Intrinsics.c("hg.updateCloseView", r2) == false) goto L10;
            WebGamePlayer.MR(this.a, r2, r3, r4);
            return;
        L10:
            if (Intrinsics.c("hg.channel.join", r2) == false) goto L13;
            WebGamePlayer.NR(this.a, r3);
            return;
        L13:
            if (Intrinsics.c("hg.channel.exit", r2) == false) goto L16;
            WebGamePlayer.OR(this.a, r2, r3, r4);
            return;
        L16:
            if (Intrinsics.c("hg.channel.operateMic", r2) == false) goto L19;
            WebGamePlayer.PR(this.a, r2, r3, r4);
            return;
        L19:
            if (Intrinsics.c("hg.getUserInfoByUids", r2) == false) goto L22;
            WebGamePlayer.JR(this.a, r3, r4);
            return;
        L22:
            if (Intrinsics.c("hg.gameLoad", r2) == false) goto L30;
            WebGamePlayer.LR(this.a, r2, r3, r4);
            return;
        }

        @Override // com.yy.hiyo.game.service.m
        public /* synthetic */ int c(String r1) {
            return com.yy.hiyo.game.service.l.a(this, r1);
        }

        @Override // com.yy.hiyo.game.service.m
        public /* synthetic */ void d(String r1, String r2, int r3, Long r4) {
            com.yy.hiyo.game.service.l.c(this, r1, r2, r3, r4);
        }
    }

    public static final class e implements com.yy.hiyo.voice.base.roomvoice.a {
        final /* synthetic */ WebGamePlayer a;

        e(WebGamePlayer r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.voice.base.roomvoice.a
        public void Am(@Nullable com.yy.hiyo.voice.base.roomvoice.e<?> r2, int r3) {
            if (r2 == null) goto L7;
            T r4 = r2.a;
            if (r4 == 0) goto L7;
            String r5 = r4.mSessionId;
        L8:
            com.yy.hiyo.voice.base.roomvoice.e r0 = WebGamePlayer.GR(this.a);
            if (r0 == null) goto L13;
            T r1 = r0.a;
            if (r1 == 0) goto L13;
            String r6 = r1.mSessionId;
        L15:
            if (p1.k(r5, r6) == false) goto L18;
            WebGamePlayer.RR(this.a, null);
            return;
        L18:
            return;
        L13:
            r6 = null;
        L7:
            r5 = null;
            goto L8
        }

        @Override // com.yy.hiyo.voice.base.roomvoice.a
        public void At(@Nullable com.yy.hiyo.voice.base.roomvoice.e<?> r1, int r2) {
        }

        @Override // com.yy.hiyo.voice.base.roomvoice.a
        public void Mc(@Nullable com.yy.hiyo.voice.base.roomvoice.e<?> r1, int r2) {
        }

        @Override // com.yy.hiyo.voice.base.roomvoice.a
        public void ZJ(@Nullable com.yy.hiyo.voice.base.roomvoice.e<?> r1, int r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "e");
        }

        @Override // com.yy.hiyo.voice.base.roomvoice.a
        public void uC(@Nullable com.yy.hiyo.voice.base.roomvoice.e<?> r1, int r2) {
        }
    }

    public static final class f extends u.i {
        final /* synthetic */ WebGamePlayer a;

        f(WebGamePlayer r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.dP(1002, 2);
            com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20029429").p("function_id", "protection_begin");
            com.yy.hiyo.game.service.bean.j r1 = WebGamePlayer.DR(this.a);
            if (r1 == null) goto L7;
            GameInfo r2 = r1.getGameInfo();
            if (r2 == null) goto L7;
            String r3 = r2.gid;
        L8:
            com.yy.yylite.commonbase.hiido.i.O(r0.p("gid", r3));
            return;
        L7:
            r3 = null;
            goto L8
        }
    }

    public static final class g implements b0 {
        final /* synthetic */ WebGamePlayer a;

        g(WebGamePlayer r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.b0
        public void onFailed(int r3, @Nullable String r4) {
            com.yy.base.logger.m.d("WebGamePlayer", "unSubscribe failed code: %d, msg: %s", new Object[]{Integer.valueOf(r3), r4});
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20037895").p("function_id", "official_but_click").p("gid", this.a.Xj().getGameInfo().gid).p("status_type", "2").p("result_type", "2"));
        }

        @Override // com.yy.hiyo.game.service.b0
        public void onSuccess() {
            ToastUtils.l(com.yy.base.g.b, R.string.tips_unsubscr_success);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20037895").p("function_id", "official_but_click").p("gid", this.a.Xj().getGameInfo().gid).p("status_type", "2").p("result_type", "1"));
        }
    }

    public static final class h implements b0 {
        final /* synthetic */ WebGamePlayer a;

        h(WebGamePlayer r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.b0
        public void onFailed(int r3, @Nullable String r4) {
            com.yy.base.logger.m.d("WebGamePlayer", "subscribe failed code: %d, msg: %s", new Object[]{Integer.valueOf(r3), r4});
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20037895").p("function_id", "official_but_click").p("gid", this.a.Xj().getGameInfo().gid).p("status_type", "1").p("result_type", "2"));
        }

        @Override // com.yy.hiyo.game.service.b0
        public void onSuccess() {
            ToastUtils.l(com.yy.base.g.b, R.string.tips_subscr_success);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20037895").p("function_id", "official_but_click").p("gid", this.a.Xj().getGameInfo().gid).p("status_type", "1").p("result_type", "1"));
        }
    }

    public static final class i implements com.yy.hiyo.game.framework.container.ui.loading.d.c {
        final /* synthetic */ WebGamePlayer a;

        i(WebGamePlayer r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.framework.container.ui.loading.d.c
        public /* synthetic */ List a() {
            return com.yy.hiyo.game.framework.container.ui.loading.e.b(this);
        }

        @Override // com.yy.hiyo.game.framework.container.ui.loading.d.c
        @Nullable
        public com.yy.hiyo.dyres.inner.d b() {
            if (WebGamePlayer.DR(this.a).getGameInfo().isARGame() == true) goto L7;
            return null;
        L7:
            return com.yy.game.a.c;
        }

        @Override // com.yy.hiyo.game.framework.container.ui.loading.d.c
        public void c() {
            this.a.hP();
        }

        @Override // com.yy.hiyo.game.framework.container.ui.loading.d.c
        public /* synthetic */ long d() {
            return com.yy.hiyo.game.framework.container.ui.loading.e.a(this);
        }

        @Override // com.yy.hiyo.game.framework.container.ui.loading.d.c
        public int e() {
            GameInfo r0 = WebGamePlayer.DR(this.a).getGameInfo();
            if (r0.isWebIndineGame() == true) goto L7;
            if (r0.isUnityGame() == true) goto L7;
        L9:
            return 1;
        L7:
            if (r0.isARGame() == true) goto L9;
            return 2;
        }
    }

    public static final class j implements com.yy.game.gamemodule.webgame.a {
        final /* synthetic */ WebGamePlayer a;

        j(WebGamePlayer r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.webgame.a
        public void onBack() {
            this.a.d();
        }

        @Override // com.yy.game.gamemodule.webgame.a
        public void p() {
            com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20037895").p("function_id", "settings_but_click");
            com.yy.hiyo.game.service.bean.j r3 = this.a.Xj();
            if (r3 == null) goto L7;
            GameInfo r4 = r3.getGameInfo();
            if (r4 == null) goto L7;
            String r5 = r4.gid;
        L8:
            com.yy.yylite.commonbase.hiido.i.O(r0.p("gid", r5));
            if ((!WebGamePlayer.IR(this.a).isEmpty()) == false) goto L16;
            com.yy.yylite.commonbase.hiido.a r1 = com.yy.yylite.commonbase.hiido.a.o().d("20037895").p("function_id", "official_but_show").p("gid", this.a.Xj().getGameInfo().gid);
            if (WebGamePlayer.FR(this.a) == false) goto L13;
            String r2 = "2";
        L14:
            com.yy.yylite.commonbase.hiido.i.O(r1.p("status_type", r2));
            WebGamePlayer.ER(this.a).v(WebGamePlayer.IR(this.a), true, true);
            return;
        L13:
            r2 = "1";
            goto L14
        L16:
            return;
        L7:
            r5 = null;
            goto L8
        }

        @Override // com.yy.game.gamemodule.webgame.a
        public void q() {
            Bundle r0 = new Bundle();
            r0.putString("gameId", this.a.Xj().getGameInfo().gid);
            r0.putString("trigger_type", "1");
            Message r1 = new Message();
            r1.what = com.yy.appbase.growth.l.v;
            r1.setData(r0);
            this.a.sendMessage(r1);
        }
    }

    public static final class k implements com.yy.appbase.callback.b<GetMySubAccountInfoResp> {
        final /* synthetic */ String a;
        final /* synthetic */ WebGamePlayer b;

        k(String r1, WebGamePlayer r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetMySubAccountInfoResp r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @NotNull String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.base.logger.m.d("WebGamePlayer", "showMoreView onFail errCode: %d, msg: %s", new Object[]{Integer.valueOf(r2), r3});
            o r5 = WebGamePlayer.HR(this.b);
            if (r5 == null) goto L6;
            r5.h(false);
            return;
        }

        public void a(@NotNull GetMySubAccountInfoResp r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r6, "ext");
            com.yy.base.logger.m.l("WebGamePlayer", "getSubAccountInfo gid: %s, member: %s", new Object[]{this.a, Integer.valueOf(r5.getPop_modeValue()), r5.member});
            if (r5.getPop_modeValue() != PopWindowMode.NOTHING.getValue()) goto L8;
            o r7 = WebGamePlayer.HR(this.b);
            if (r7 == null) goto L18;
            r7.h(false);
            return;
        L18:
            return;
        L8:
            if (r5.member.__isDefaultInstance() == true) goto L13;
            o r8 = WebGamePlayer.HR(this.b);
            if (r8 == null) goto L12;
            r8.h(true);
        L12:
            WebGamePlayer r9 = this.b;
            String r10 = r5.info.sub_account_id;
            Intrinsics.checkNotNullExpressionValue(r10, "data.info.sub_account_id");
            String r1 = this.a;
            Intrinsics.checkNotNullExpressionValue(r1, "gid");
            WebGamePlayer.SR(r9, true, r10, r1);
            return;
        L13:
            o r11 = WebGamePlayer.HR(this.b);
            if (r11 == null) goto L16;
            r11.h(true);
        L16:
            WebGamePlayer r12 = this.b;
            String r13 = r5.info.sub_account_id;
            Intrinsics.checkNotNullExpressionValue(r13, "data.info.sub_account_id");
            String r2 = this.a;
            Intrinsics.checkNotNullExpressionValue(r2, "gid");
            WebGamePlayer.SR(r12, false, r13, r2);
        }
    }

    static {
        j0 = new a(null);
    }

    public WebGamePlayer(@Nullable com.yy.framework.core.m r1, @Nullable com.yy.hiyo.game.service.protocol.c r2) {
        super(r1, r2);
        this.a0 = true;
        this.b0 = new HashMap();
        this.d0 = new ArrayList(2);
        this.f0 = new d(this);
        this.g0 = new f(this);
        this.h0 = new com.yy.base.event.kvo.helper.a(this);
        this.i0 = new com.yy.game.gamemodule.webgame.f(this);
    }

    public static /* synthetic */ void AR(WebGamePlayer r0, int r1, Map r2) {
        jS(r0, r1, r2);
    }

    public static final /* synthetic */ void BR(WebGamePlayer r0, List r1, String r2, int r3, int r4) {
        r0.TR(r1, r2, r3, r4);
    }

    public static final /* synthetic */ void CR(WebGamePlayer r0) {
        r0.NQ();
    }

    public static final /* synthetic */ com.yy.hiyo.game.service.bean.j DR(WebGamePlayer r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h ER(WebGamePlayer r0) {
        return r0.mDialogLinkManager;
    }

    public static final /* synthetic */ boolean FR(WebGamePlayer r0) {
        return r0.c0;
    }

    public static final /* synthetic */ com.yy.hiyo.voice.base.roomvoice.e GR(WebGamePlayer r0) {
        return r0.U;
    }

    public static final /* synthetic */ o HR(WebGamePlayer r0) {
        return r0.X;
    }

    public static final /* synthetic */ List IR(WebGamePlayer r0) {
        return r0.d0;
    }

    public static final /* synthetic */ void JR(WebGamePlayer r0, Map r1, int r2) {
        r0.VR(r1, r2);
    }

    public static final /* synthetic */ void KR(WebGamePlayer r0) {
        r0.XR();
    }

    public static final /* synthetic */ void LR(WebGamePlayer r0, String r1, Map r2, int r3) {
        r0.YR(r1, r2, r3);
    }

    public static final /* synthetic */ void MR(WebGamePlayer r0, String r1, Map r2, int r3) {
        r0.ZR(r1, r2, r3);
    }

    public static final /* synthetic */ void NR(WebGamePlayer r0, Map r1) {
        r0.bS(r1);
    }

    public static final /* synthetic */ void OR(WebGamePlayer r0, String r1, Map r2, int r3) {
        r0.cS(r1, r2, r3);
    }

    public static final /* synthetic */ void PR(WebGamePlayer r0, String r1, Map r2, int r3) {
        r0.iS(r1, r2, r3);
    }

    public static final /* synthetic */ void QR(WebGamePlayer r0, long r1) {
        r0.qS(r1);
    }

    public static final /* synthetic */ void RR(WebGamePlayer r0, com.yy.hiyo.voice.base.roomvoice.e r1) {
        r0.U = r1;
    }

    public static final /* synthetic */ void SR(WebGamePlayer r0, boolean r1, String r2, String r3) {
        r0.xS(r1, r2, r3);
    }

    private final void TR(List<? extends GameUserInfo> r3, String r4, int r5, int r6) {
        HashMap r0 = new HashMap();
        String r7 = com.yy.base.utils.json.a.o(r3);
        Intrinsics.checkNotNullExpressionValue(r7, "toJson(userInfos)");
        r0.put("users", r7);
        r0.put("errMsg", r4);
        r0.put("errCode", Integer.valueOf(r5));
        jP().c("hg.getUserInfoByUids.callback", r0, r6);
        com.yy.base.logger.m.l("WebGamePlayer", "appGetUserInfoCallback:" + r0, new Object[0]);
    }

    private final boolean UR() {
        GameResultWebBean r0 = this.d;
        if (r0 == null) goto L9;
        GameResultExtBean r1 = r0.getExt();
        if (r1 == null) goto L9;
        if (r1.getMatchMode() != 1) goto L9;
        return true;
    L9:
        return false;
    }

    private final void VR(Map<String, ? extends Object> r12, int r13) {
        ArrayList r0 = new ArrayList();
        com.yy.base.logger.m.l("WebGamePlayer", "getUserInfo params %s", new Object[]{r12});
        if (r12 != null) goto L6;
        com.yy.base.logger.m.l("WebGamePlayer", "getUserInfo err,arg is empty", new Object[0]);
        TR(r0, "arg is empty", 1, r13);
        return;
    L6:
        String r14 = (String) r12.get("uids");
        ArrayList r6 = new ArrayList();
        JSONArray r7 = new JSONArray(r14);     // Catch: Exception -> L17
        int r15 = r7.length();     // Catch: Exception -> L17
        int r8 = 0;
    L8:
        if (r8 >= r15) goto L12;
        r6.add(Long.valueOf(r7.optLong(r8)));     // Catch: Exception -> L17
        r8 = r8 + 1;
        goto L8
    L12:
        if (r6.size() != 0) goto L15;
        com.yy.base.logger.m.l("WebGamePlayer", "getUserInfoFromApp err,arg is empty", new Object[0]);
        TR(r0, "arg is empty", 1, r13);
        return;
    L15:
        com.yy.base.logger.m.l("WebGamePlayer", "getUserInfoFromApp,uids:%s", new Object[]{r6});
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(r6, new b(this, r0, r13));
        return;
    L17:
        com.yy.base.logger.m.d("WebGamePlayer", "getUserInfo err,arg is empty", new Object[0]);
        TR(r0, "json parse error", 1, r13);
    }

    private final void WR() {
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        Bundle r1 = new Bundle();
        r1.putLong("target_uid", this.W);
        r1.putString("im_game_id", this.a.getGameInfo().getGid());
        r1.putInt("bundle_im_from", 4);
        r1.putInt("im_page_scene", 1);
        r1.putInt("im_panel_type", 1);
        r0.setData(r1);
        sendMessageSync(r0);
    }

    private final void XR() {
        com.yy.hiyo.game.framework.k.h("webGame", "on exit dialog ok click", new Object[0]);
        if (p1.E(this.a.getGameResult()) == false) goto L16;
        Object[] r1 = new Object[1];
        if (this.a.getGameInfo() == null) goto L7;
        String r3 = this.a.getGameInfo().gid;
    L8:
        r1[0] = r3;
        com.yy.hiyo.game.framework.k.h("webGame", "on user escape form game, gid:%s", r1);
        com.yy.hiyo.game.framework.msg.gamemsgproxy.gamebaseservice.a r0 = jP().e().tO();
        String r2 = this.a.getPlayerSessionId();
        if (qw().isWebGame() == false) goto L11;
    L14:
        String r4 = "hg.pkExit.notify";
    L15:
        r0.vO(r2, r4);
        u.X(this.g0, 500);
        return;
    L11:
        if (qw().isUnityGame() == true) goto L14;
        r4 = "appGameExit";
        goto L15
    L7:
        r3 = "";
        goto L8
    L16:
        u.W(new c(this));
    }

    private final void YR(String r2, Map<String, ? extends Object> r3, int r4) {
        com.yy.base.logger.m.l("WebGamePlayer", "handleGameLoad params %s", new Object[]{r3});
        if (r3 != null) goto L5;
        return;
    L5:
        Object r5 = r3.get("code");
        if ((r5 instanceof Long) == false) goto L9;
        qS(((Number) r5).longValue());
        return;
    }

    private final void ZR(String r3, Map<String, ? extends Object> r4, int r5) {
        int r6 = 1;
        com.yy.base.logger.m.l("WebGamePlayer", "handleShowCloseView params %s", new Object[]{r4});
        if (r4 != null) goto L5;
        return;
    L5:
        Object r7 = r4.get("show");
        Object r8 = r4.get("position");
        if ((r7 instanceof Boolean) == false) goto L8;
        boolean r9 = ((Boolean) r7).booleanValue();
    L9:
        this.a0 = r9;
        if ((r8 instanceof Long) == false) goto L12;
        r6 = r.p((Long) r8);
    L12:
        vS(r9, r6);
        return;
    L8:
        r9 = true;
        goto L9
    }

    private final void bS(Map<String, ? extends Object> r6) {
        com.yy.base.logger.m.l("WebGamePlayer", "joinVoiceRoom params %s", new Object[]{r6});
        if (r6 != null) goto L5;
        return;
    L5:
        String r7 = (String) r6.get(RemoteMessageConst.Notification.CHANNEL_ID);
        if (p1.E(r7) == false) goto L8;
        return;
    L8:
        com.yy.hiyo.voice.base.roomvoice.e<?> r8 = ((com.yy.hiyo.voice.base.roomvoice.b) getServiceManager().U(com.yy.hiyo.voice.base.roomvoice.b.class)).Ia(mS(r7), 11, new e(this));
        this.U = r8;
        if (r8 == null) goto L15;
        Intrinsics.e(r8);
        if (r8.a == 0) goto L13;
        com.yy.base.logger.m.l("WebGamePlayer", "joinVoiceRoom success", new Object[0]);
        com.yy.base.event.kvo.helper.a r9 = this.h0;
        com.yy.hiyo.voice.base.roomvoice.e<?> r0 = this.U;
        Intrinsics.e(r0);
        r9.d(r0.a.mMyStatus);
    L13:
        com.yy.base.event.kvo.helper.a r10 = this.h0;
        com.yy.hiyo.voice.base.roomvoice.e<?> r1 = this.U;
        Intrinsics.e(r1);
        r10.d(r1.a);
        return;
    }

    private final void cS(String r2, final Map<String, ? extends Object> r3, int r4) {
        com.yy.base.logger.m.l("WebGamePlayer", "leaveVoiceRoom params %s", new Object[]{r3});
        if (r3 != null) goto L5;
        return;
    L5:
        this.h0.a();
        final com.yy.hiyo.voice.base.roomvoice.e<?> r5 = this.U;
        if (r5 != null) goto L8;
        return;
    L8:
        T r6 = r5.a;
        this.U = null;
        if (r6 != 0) goto L11;
        return;
    L11:
        u.q(new com.yy.game.gamemodule.webgame.j(r3, this, r5));
    }

    private static final void dS(Map r1, WebGamePlayer r2, com.yy.hiyo.voice.base.roomvoice.e r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$roomSlot");
        String r4 = r2.mS((String) r1.get(RemoteMessageConst.Notification.CHANNEL_ID));
        if (r3.a != 0) goto L6;
        return;
    L6:
        if (p1.E(r4) == false) goto L8;
        return;
    L8:
        if (Intrinsics.c(r4, r3.a.mSessionId) == false) goto L12;
        ((com.yy.hiyo.voice.base.roomvoice.b) r2.getServiceManager().U(com.yy.hiyo.voice.base.roomvoice.b.class)).m6(r3, 11);
        return;
    }

    private final void eS() {
        this.h0.a();
        com.yy.hiyo.voice.base.roomvoice.e<?> r0 = this.U;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.a != 0) goto L9;
        this.U = null;
        return;
    L9:
        ((com.yy.hiyo.voice.base.roomvoice.b) getServiceManager().U(com.yy.hiyo.voice.base.roomvoice.b.class)).m6(r0, 9);
    }

    private static final void fS(WebGamePlayer r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        boolean r0 = r1.a.getGameInfo().isWebIndineGame();
        com.yy.hiyo.game.framework.core.gameview.e<? extends com.yy.hiyo.game.framework.core.gameview.b> r2 = r1.iP();
        if (r0 == false) goto L10;
        if (r2 == null) goto L18;
        AbsGameWindow r3 = r2.h();
        if (r3 == null) goto L19;
        com.yy.hiyo.game.framework.container.ui.loading.d r4 = r3.c;
        if (r4 == null) goto L20;
        boolean r5 = true;
    L16:
        r4.j0(r5);
        return;
    L20:
        return;
    L19:
        return;
    L18:
        return;
    L10:
        if (r2 == null) goto L21;
        AbsGameWindow r6 = r2.h();
        if (r6 == null) goto L22;
        r4 = r6.c;
        if (r4 == null) goto L23;
        r5 = false;
        goto L16
    L23:
        return;
    L22:
        return;
    }

    private static final void gS(WebGamePlayer r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.qS(1002);
    }

    private final void hS(boolean r2, String r3, String r4) {
        if (r2 == false) goto L5;
        ((p) getServiceManager().U(p.class)).It(r3, r4, new g(this));
        return;
    L5:
        ((p) getServiceManager().U(p.class)).ee(r3, new h(this));
    }

    private final void iS(String r4, final Map<String, ? extends Object> r5, final int r6) {
        com.yy.base.logger.m.l("WebGamePlayer", "operateMic params %s", new Object[]{r5});
        if (r5 != null) goto L6;
        kS(false, 10, r6);
        return;
    L6:
        u.q(new com.yy.game.gamemodule.webgame.h(this, r6, r5));
    }

    private static final void jS(WebGamePlayer r2, int r3, Map r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.voice.base.roomvoice.e<?> r0 = r2.U;
        if (r0 == null) goto L5;
        Object r1 = r0.a;
    L6:
        if (r1 != null) goto L8;
        r2.kS(false, 6, r3);
        return;
    L8:
        Object r5 = r4.get("operateMic");
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Boolean");
        boolean r6 = ((Boolean) r5).booleanValue();
        int r7 = r0.a.changeMicStatus(r6);
        r2.kS(r0.a.getMyStatus().isMicOpen(), r7, r3);
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void kS(final boolean r4, final int r5, final int r6) {
        com.yy.base.logger.m.l("WebGamePlayer", "operateMicCallback roomId: %s, isOpen: %s, code: %s", new Object[]{Boolean.valueOf(r4), Integer.valueOf(r5)});
        u.q(new l(r4, r5, this, r6));
    }

    private static final void lS(boolean r2, int r3, WebGamePlayer r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        HashMap r0 = new HashMap();
        r0.put("operateMic", Boolean.valueOf(r2));
        r0.put("code", Integer.valueOf(r3));
        r4.jP().c("hg.channel.operateMic.callback", r0, r5);
    }

    private final String mS(String r3) {
        com.yy.hiyo.game.service.bean.j r0 = Xj();
        if (r0 == null) goto L9;
        GameInfo r1 = r0.getGameInfo();
        if (r1 == null) goto L9;
        String r2 = r1.gid;
        if (r2 == null) goto L9;
        return r2 + "_" + r3;
    L9:
        return null;
    }

    private final void nS() {
        com.yy.hiyo.game.framework.core.gameview.e<? extends com.yy.hiyo.game.framework.core.gameview.b> r0 = iP();
        if (r0 == null) goto L5;
        r0.f();
    L5:
        String r1 = this.a.getGameInfo().getModulerUrl();
        com.yy.hiyo.game.service.bean.j r2 = Xj();
        BaseGameLoader r3 = kP();
        Intrinsics.checkNotNullExpressionValue(r1, "mainModuleUrl");
        r2.setGameUrl(r3.KO(r1));
        this.V = new YYFrameLayout(this.mContext);
        com.yy.hiyo.game.framework.core.gameview.e<? extends com.yy.hiyo.game.framework.core.gameview.b> r4 = iP();
        if (r4 == null) goto L12;
        AbsGameWindow r5 = r4.h();
        if (r5 == null) goto L12;
        RelativeLayout r6 = r5.getExtLayer();
        if (r6 == null) goto L12;
        r6.addView(this.V, new RelativeLayout.LayoutParams(-1, -2));
    L12:
        Xj().setPlayerSessionId(kP().IO());
        com.yy.hiyo.game.framework.core.gameview.e<? extends com.yy.hiyo.game.framework.core.gameview.b> r7 = iP();
        if (r7 == null) goto L19;
        AbsGameWindow r8 = r7.h();
        if (r8 == null) goto L19;
        com.yy.hiyo.game.framework.container.ui.loading.d r9 = r8.getLoadingPage();
        if (r9 == null) goto L19;
        r9.setCallBack(new i(this));
    L19:
        com.yy.hiyo.game.framework.core.gameview.e<? extends com.yy.hiyo.game.framework.core.gameview.b> r10 = iP();
        if (r10 == null) goto L22;
        r10.A();
    L22:
        u.X(this.i0, 2000);
    }

    private static final void oS(WebGamePlayer r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.OQ();
        r1.WQ(r1.a.getGameResultBean());
    }

    private final void pS() {
        Runnable r0 = this.Z;
        if (r0 == null) goto L6;
        u.Z(r0);
        this.Z = null;
        return;
    }

    private final void qS(final long r18) {
        pS();
        boolean r4 = false;
        if (this.Y == false) goto L6;
        com.yy.base.logger.m.d("WebGamePlayer", "has report game load!!!code:%d", new Object[]{Long.valueOf(r18)});
        return;
    L6:
        this.Y = true;
        long r12 = System.currentTimeMillis() - RQ();
        String r3 = "1";
        String r8 = "status";
        String r16 = null;
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("game_load");
        com.yy.hiyo.game.service.bean.j r7 = Xj();
        if (r18 != 0) goto L14;
        if (r7 == null) goto L12;
        GameInfo r9 = r7.getGameInfo();
        if (r9 == null) goto L12;
        String r10 = r9.gid;
    L13:
        com.yy.yylite.commonbase.hiido.a r11 = r6.p("gid", r10).p("status", "1");
        String r13 = String.valueOf(r12);
        r8 = "load_time";
    L20:
        com.yy.yylite.commonbase.hiido.i.O(r11.p(r8, r13));
        GameReportV1.Companion r14 = GameReportV1.Companion;
        com.yy.hiyo.game.service.bean.j r15 = Xj();
        if (r15 == null) goto L25;
        GameInfo r17 = r15.getGameInfo();
        if (r17 == null) goto L25;
        String r19 = r17.gid;
    L26:
        if (r19 != null) goto L28;
        r19 = "";
    L28:
        String r110 = r19;
        String r111 = String.valueOf(r18);
        BaseGameLoader r20 = kP();
        if (r20 != null) goto L31;
    L33:
        if (r4 == true) goto L36;
        r3 = "0";
    L36:
        r14.reportGameStartPlayedTime(r110, r12, r111, r3);
        BaseGameLoader r5 = kP();
        if (r5 == null) goto L39;
        r16 = r5.co(r18);
    L39:
        final String r21 = r16;
        if (com.yy.base.g.f == false) goto L43;
        u.W(new com.yy.game.gamemodule.webgame.e(r21, this, r18));
        return;
    L43:
        return;
    L31:
        if (r20.vC() != true) goto L33;
        r4 = true;
    L25:
        r19 = null;
    L12:
        r10 = null;
        goto L13
    L14:
        if (r7 == null) goto L18;
        GameInfo r22 = r7.getGameInfo();
        if (r22 == null) goto L18;
        String r23 = r22.gid;
    L19:
        r11 = r6.p("gid", r23);
        r13 = "2";
    L18:
        r23 = null;
        goto L19
    }

    private static final void rS(String r7, WebGamePlayer r8, long r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        if (r7 == null) goto L5;
        r8.mDialogLinkManager.x(new com.yy.appbase.ui.dialog.r("game load warning", r7, "OK", 0, true));
        return;
    L5:
        ToastUtils.q(com.yy.base.g.b, "report gameload " + r9, 1);
    }

    private final void sS() {
        ArrayList r0 = new ArrayList();
        com.yy.hiyo.voice.base.roomvoice.e<?> r1 = this.U;
        if (r1 == null) goto L11;
        Intrinsics.e(r1);
        if (r1.a == 0) goto L11;
        com.yy.hiyo.voice.base.roomvoice.e<?> r2 = this.U;
        Intrinsics.e(r2);
        Iterator<RoomUserMicStatus> r3 = r2.a.getRoomUserMicStatusList().iterator();
    L8:
        if (r3.hasNext() == false) goto L11;
        RoomUserMicStatus r4 = r3.next();
        r0.add(new MicStatusBean(Long.valueOf(r4.getUid()), r4.isMicOpen() ? 1 : 0));
    L11:
        if (PQ() == null) goto L15;
        PQ().a(r0, AppNotifyGameDefine.OnMicStatusChangeNotify);
        return;
    }

    public static /* synthetic */ void tR(WebGamePlayer r0) {
        oS(r0);
    }

    public static /* synthetic */ void uR(Map r0, WebGamePlayer r1, com.yy.hiyo.voice.base.roomvoice.e r2) {
        dS(r0, r1, r2);
    }

    private final void uS() {
        if (iP() != null) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("WebGamePlayer", "timeoutFail", new Object[0]);
        if (Xj().getFrom() != GameContextDef$JoinFrom.FROM_HAGO_GROUP) goto L8;
        int r0 = 14;
    L9:
        cP(r0);
        return;
    L8:
        r0 = 1;
        goto L9
    }

    public static /* synthetic */ void vR(WebGamePlayer r0) {
        gS(r0);
    }

    private final void vS(boolean r6, int r7) {
        boolean r1 = false;
        if (iP() != null) goto L7;
        com.yy.base.logger.m.d("WebGamePlayer", "game window null!!!", new Object[0]);
        return;
    L7:
        if (this.X != null) goto L15;
        Activity r2 = getContext();
        com.yy.hiyo.game.framework.core.gameview.e<? extends com.yy.hiyo.game.framework.core.gameview.b> r3 = iP();
        if (r3 == null) goto L13;
        AbsGameWindow r4 = r3.h();
        if (r4 == null) goto L13;
        RelativeLayout r5 = r4.getExtLayer();
    L14:
        this.X = new o(r2, r5, new j(this));
        Message r0 = new Message();
        r0.what = com.yy.appbase.growth.l.u;
        r0.obj = this.X;
        Bundle r8 = new Bundle();
        r8.putString("gameId", this.a.getGameInfo().gid);
        r0.setData(r8);
        sendMessage(r0);
    L13:
        r5 = null;
    L15:
        o r9 = this.X;
        if (r9 == null) goto L23;
        if (r6 == true) goto L19;
    L21:
        boolean r10 = false;
    L22:
        r9.j(r10, r7);
        goto L23
    L19:
        if (this.a0 == false) goto L21;
        r10 = true;
    L23:
        if (r6 == true) goto L25;
    L27:
        wS(r1);
        if (this.e0 == false) goto L31;
        A8();
        return;
    L31:
        return;
    L25:
        if (this.a0 == false) goto L27;
        r1 = true;
        goto L27
    }

    public static /* synthetic */ void wR(WebGamePlayer r0) {
        fS(r0);
    }

    private final void wS(boolean r3) {
        if (r3 == true) goto L6;
        o r4 = this.X;
        if (r4 == null) goto L8;
        r4.h(false);
        return;
    L8:
        return;
    L6:
        String r5 = Xj().getGameInfo().gid;
        p r0 = (p) getServiceManager().U(p.class);
        Intrinsics.checkNotNullExpressionValue(r5, "gid");
        r0.zw(r5, new k(r5, this));
    }

    public static /* synthetic */ void xR(String r0, WebGamePlayer r1, long r2) {
        rS(r0, r1, r2);
    }

    private final void xS(final boolean r7, final String r8, final String r9) {
        this.c0 = r7;
        this.d0.clear();
        if (r7 == false) goto L5;
        int r0 = R.string.btn_unsubsc_game_official;
    L6:
        this.d0.add(new com.yy.framework.core.ui.dialog.popmenu.a(x0.l(r0, new Object[]{Xj().getGameInfo().getGname()}), new com.yy.game.gamemodule.webgame.g(this, r7, r8, r9)));
        return;
    L5:
        r0 = R.string.btn_subsc_game_official;
        goto L6
    }

    public static /* synthetic */ void yR(WebGamePlayer r0, boolean r1, String r2, String r3) {
        yS(r0, r1, r2, r3);
    }

    private static final void yS(WebGamePlayer r1, boolean r2, String r3, String r4) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$subId");
        Intrinsics.checkNotNullParameter(r4, "$gid");
        r1.hS(r2, r3, r4);
    }

    public static /* synthetic */ void zR(boolean r0, int r1, WebGamePlayer r2, int r3) {
        lS(r0, r1, r2, r3);
    }

    @Override // com.yy.hiyo.game.service.z
    public void A8() {
        o r0 = this.X;
        if (r0 == null) goto L6;
        if (r0 == null) goto L8;
        r0.f();
        return;
    L8:
        return;
    L6:
        this.e0 = true;
    }

    @Override // com.yy.hiyo.game.service.z
    public void H(@NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, "reqJson");
        this.a.setGameResult(r7);
        long r0 = com.yy.appbase.account.b.n();
        com.yy.hiyo.game.service.bean.j r8 = this.a;
        long r2 = 0;
        if (r8 == null) goto L7;
        UserInfoKS r9 = r8.getOtherUserInfo();
        if (r9 == null) goto L7;
        long r4 = r9.uid;
    L8:
        this.R = com.yy.hiyo.game.framework.utils.d.c(r0, r4);
        com.yy.hiyo.game.service.bean.j r10 = this.a;
        if (r10 == null) goto L13;
        UserInfoKS r11 = r10.getOtherUserInfo();
        if (r11 == null) goto L13;
        r2 = r11.uid;
    L13:
        this.W = r2;
        u.q(new com.yy.game.gamemodule.webgame.i(this));
        com.yy.yylite.commonbase.hiido.a r12 = com.yy.yylite.commonbase.hiido.a.o().d("20029429").p("function_id", "result_receive");
        com.yy.hiyo.game.service.bean.j r1 = this.a;
        if (r1 == null) goto L18;
        GameInfo r3 = r1.getGameInfo();
        if (r3 == null) goto L18;
        String r5 = r3.gid;
    L19:
        com.yy.yylite.commonbase.hiido.i.O(r12.p("gid", r5));
        return;
    L18:
        r5 = null;
    L7:
        r4 = 0;
        goto L8
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    protected int MQ() {
        com.yy.appbase.ui.toast.h.g(x0.k(R.string.user_escape), 0);
        com.yy.hiyo.game.framework.report.h.m(this.a.buildGameModel(), (int) (System.currentTimeMillis() - SQ()), this.a.getFrom().getId(), GameStateDef$GAME_FINISH_REASON.NOT_START.value(), 0, this.f966J);
        if (this.a.getFrom().getId() != IGameService.GAME_FROM.FROM_IM.value()) goto L5;
    L11:
        return 1;
    L5:
        if (this.a.getFrom().getId() == IGameService.GAME_FROM.FROM_NOTIFY.value()) goto L11;
        if (this.a.getFrom() != GameContextDef$JoinFrom.FROM_HAGO_GROUP) goto L10;
        return 5;
    L10:
        return 2;
    }

    @Override // com.yy.hiyo.game.service.z
    public void Nh() {
        d();
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    @NotNull
    public com.yy.hiyo.game.framework.msg.controller.c QQ() {
        com.yy.framework.core.m r1 = getEnvironment();
        Intrinsics.checkNotNullExpressionValue(r1, "environment");
        com.yy.hiyo.game.service.c r2 = jP().d();
        Intrinsics.checkNotNullExpressionValue(r2, "cocosMessageProxy.cocosProxyController");
        return new com.yy.game.gamemodule.webgame.c(r1, r2, this);
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    public void UO(@NotNull String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "path");
        super.UO(r2, r3);
        kP().uO(r2, r3);
    }

    @Override // com.yy.hiyo.game.service.z
    public void V1(boolean r3) {
        if (r3 == false) goto L4;
        d();
        return;
    L4:
        qS(1001);
        dP(1002, 2);
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public synchronized void WP(@NotNull com.yy.hiyo.game.service.bean.j r2, int r3) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r2, "context");     // Catch: Throwable -> L13
        super.WP(r2, r3);     // Catch: Throwable -> L13
        if (YQ() == true) goto L8;
        com.yy.hiyo.game.framework.core.gameview.e<? extends com.yy.hiyo.game.framework.core.gameview.b> r4 = iP();     // Catch: Throwable -> L13
        if (r4 == null) goto L8;
        r4.m();     // Catch: Throwable -> L13
    L8:
        eS();     // Catch: Throwable -> L13
        downloader.b.u().B(DownloadBussinessGroup.j);     // Catch: Throwable -> L13
        this.V = null;     // Catch: Throwable -> L13
        if (UR() == false) goto L11;
        WR();     // Catch: Throwable -> L13
    L11:
        monitor-exit(this);
        return;
    L13:
        th = move-exception;
        throw th;
    }

    @NotNull
    public com.yy.hiyo.game.framework.core.gameview.f aS() {
        final com.yy.hiyo.game.framework.container.window.b r0 = new com.yy.hiyo.game.framework.container.window.b(this.a.getGameInfo().isSupportFullScreen());
        final Context r1 = this.mContext;
        final AbstractWindow.WindowLayerType r2 = AbstractWindow.WindowLayerType.USE_ALL_LAYER;
        AbsGameWindow r3 = new WebGamePlayer$initGameView$innerGameWindow$1(this, r0, r1, r2);
        com.yy.hiyo.game.framework.core.gameview.f.a r4 = this.A;
        Intrinsics.checkNotNullExpressionValue(r4, "mIWindowGameViewCallback");
        return new com.yy.hiyo.game.framework.core.gameview.f(r3, r4);
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    public synchronized void cP(int r1) {
        monitor-enter(this);
        super.cP(r1);     // Catch: Throwable -> L6
        pS();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    protected void d() {
        super.d();
        final String r0 = Xj().getGameInfo().gid;
        com.yy.hiyo.game.framework.module.growth.a.a.a(r0, new WebGamePlayer$onBackClick$1(this, r0));
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    public void hR() {
        dP(1004, 2);
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void kQ(@Nullable com.yy.hiyo.game.service.bean.j r1, int r2) {
        super.kQ(r1, r2);
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    public void kR(@NotNull com.yy.hiyo.game.service.bean.j r8, int r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        super.kR(r8, r9);
        if (r9 == 0) goto L10;
        if (r9 != 1) goto L6;
        kP().Ao().c(2);
    L14:
        u.Y(this.i0);
        return;
    L6:
        if (r9 != 3) goto L14;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.game_loading_fail), 0);
        com.yy.hiyo.game.framework.report.h.m(Xj().buildGameModel(), (int) (System.currentTimeMillis() - SQ()), Xj().getFrom().getId(), GameStateDef$GAME_FINISH_REASON.OVER_TIME.value(), 0, this.f966J);
        uS();
        kP().Ao().c(3);
        goto L14
    L10:
        com.yy.hiyo.game.framework.core.gameview.e<? extends com.yy.hiyo.game.framework.core.gameview.b> r10 = iP();
        if (r10 == null) goto L13;
        r10.A0();
    L13:
        vS(true, 1);
        kP().Ao().c(0);
        Runnable r11 = new com.yy.game.gamemodule.webgame.k(this);
        this.Z = r11;
        u.X(r11, 60000);
        new com.yy.appbase.util.m().a(getActivity());
        goto L14
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    protected void mR(@NotNull UserSpeakStatus r2) {
        Intrinsics.checkNotNullParameter(r2, "userSpeakStatus");
        tS(r2);
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void oQ(@Nullable com.yy.hiyo.game.service.bean.j r1) {
        super.oQ(r1);
        u.Y(this.g0);
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    public int oR(@NotNull com.yy.hiyo.game.service.bean.j r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        if (r2.getGameInfo() == null) goto L6;
        return 0;
    L6:
        if (com.yy.base.g.f == true) goto L10;
        return 1;
    L10:
        throw new IllegalArgumentException("onPreloadGame game info is null.");
    }

    @KvoMethodAnnotation(name = "micOpen", sourceClass = RoomUserMicStatus.class, thread = 1)
    public final void onMyMicStatusChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        com.yy.base.event.kvo.e r4 = r3.t();
        Intrinsics.checkNotNullExpressionValue(r4, "event.source<RoomUserMicStatus>()");
        com.yy.hiyo.game.framework.k.a("webGame", "RoomUserMicStatus %s", new Object[]{Boolean.valueOf(((RoomUserMicStatus) r4).isMicOpen())});
        sS();
    }

    @KvoMethodAnnotation(name = "mRoomUserMicStatusList", sourceClass = AbsVoiceRoom.class, thread = 1)
    public final void onRoomMicStatusChanged(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        com.yy.hiyo.game.framework.k.a("webGame", "onRoomMicStatusChanged %s", new Object[]{r3});
        sS();
    }

    @Override // com.yy.hiyo.game.framework.core.player.s, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(@NotNull AbstractWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "abstractWindow");
        super.onWindowAttach(r2);
        jP().d().ft(this.f0);
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@NotNull AbstractWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "abstractWindow");
        super.onWindowDetach(r2);
        jP().d().Vv(this.f0);
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    @NotNull
    public CocosProxyType[] qP() {
        return new CocosProxyType[0];
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void qQ(@NotNull com.yy.hiyo.game.service.bean.j r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super.qQ(r2);
        nS();
    }

    public final synchronized void tS(@Nullable UserSpeakStatus r5) {
        monitor-enter(this);
        if (r5 != null) goto L22;
        monitor-exit(this);
        return;
    L22:
        Integer r0 = this.b0.get(Long.valueOf(r5.getUid()));     // Catch: Throwable -> L19
        if (r0 == null) goto L12;
        int r1 = r5.getStatus();     // Catch: Throwable -> L19
        if (r0.intValue() != r1) goto L12;
        monitor-exit(this);
        return;
    L12:
        this.b0.put(Long.valueOf(r5.getUid()), Integer.valueOf(r5.getStatus()));     // Catch: Throwable -> L19
        ArrayList r2 = new ArrayList();     // Catch: Throwable -> L19
        r2.add(new GameUserSpeakStatus(r5.getUid(), r5.getStatus()));     // Catch: Throwable -> L19
        if (xP() == false) goto L15;
    L17:
        monitor-exit(this);
        return;
    L15:
        if (PQ() == null) goto L17;
        PQ().a(r2, AppNotifyGameDefine.OnSpeakStatusChangeNotify);     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public /* bridge */ /* synthetic */ com.yy.hiyo.game.framework.core.gameview.e vP() {
        return aS();
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    protected void vQ() {
        super.vQ();
        this.X = null;
        this.Y = false;
        this.a0 = true;
    }
}
