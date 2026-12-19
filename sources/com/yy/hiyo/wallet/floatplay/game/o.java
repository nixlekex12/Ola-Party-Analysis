package com.yy.hiyo.wallet.floatplay.game;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.r;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameShowUrlData;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.widget.GameWebPanel;
import com.yy.hiyo.game.service.callback.t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class o implements t {

    @NotNull
    public static final a e = null;

    @NotNull
    private final l a;

    @Nullable
    private t b;
    private boolean c;

    @Nullable
    private GameWebPanel d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.service.web.d {
        final /* synthetic */ o a;

        b(o r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.web.d
        public void a() {
            this.a.e();
        }

        @Override // com.yy.appbase.service.web.d
        public /* synthetic */ void onRefreshComplete(String r1, String r2) {
            com.yy.appbase.service.web.c.b(this, r1, r2);
        }

        @Override // com.yy.appbase.service.web.d
        public /* synthetic */ void showNetError(String r1, int r2, String r3, String r4) {
            com.yy.appbase.service.web.c.c(this, r1, r2, r3, r4);
        }
    }

    static {
        e = new a(null);
    }

    public o(@NotNull l r2) {
        Intrinsics.checkNotNullParameter(r2, "playerCallback");
        this.a = r2;
    }

    public static /* synthetic */ void a(o r0, String[] r1) {
        i(r0, r1);
    }

    public static /* synthetic */ void b(String[] r0, String r1) {
        h(r0, r1);
    }

    private final boolean c(String r4, boolean r5) {
        if (this.c == true) goto L9;
        if (r5 == false) goto L9;
        com.yy.base.logger.m.e("FloatPlayRoomGameBridgeWrap", new IllegalAccessException("不在语音房，不能调语音房相关的接口(" + r4 + ')'));
        if (com.yy.base.g.f == false) goto L9;
        ToastUtils.q(com.yy.base.g.b, "调试：不在语音房，不能调语音房相关的接口(" + r4 + ')', 1);
    L9:
        return this.c;
    }

    static /* synthetic */ boolean d(o r0, String r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = true;
    L6:
        return r0.c(r1, r2);
    }

    private final void g(final String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        final String[] r0 = new String[1];
        u.t(new m(r0, r3), new n(this, r0));
    }

    private static final void h(String[] r1, String r2) {
        Intrinsics.checkNotNullParameter(r1, "$url");
        r1[0] = ((GameShowUrlData) com.yy.base.utils.json.a.j(r2, GameShowUrlData.class)).getUrl();
    }

    private static final void i(o r1, String[] r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$url");
        r1.l(r2[0]);
    }

    private final void l(String r4) {
        if (r.e(r4) == false) goto L5;
        return;
    L5:
        GameWebPanel r0 = new GameWebPanel(this.a.getContext());
        this.d = r0;
        r0.setCanKeyback(true);
        r0.setCanHideOutside(true);
        r0.showBlackMask(false);
        r0.setWebViewBackgroundColor(0);
        r0.loadUrl(r4, new b(this));
        this.a.a().xc(this.d, true);
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void A0(@Nullable String r5) {
        if (d(this, "notifyAssistMember", false, 2, null) == true) goto L5;
        return;
    L5:
        t r0 = this.b;
        if (r0 == null) goto L9;
        r0.A0(r5);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void B0(@Nullable String r5, @Nullable IComGameCallAppCallBack r6) {
        if (d(this, "getVoiceRoomData", false, 2, null) == true) goto L5;
        return;
    L5:
        t r0 = this.b;
        if (r0 == null) goto L9;
        r0.B0(r5, r6);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void C0(@Nullable String r4) {
        d(this, "notifyAssistGameState", false, 2, null);
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void D0(@Nullable IComGameCallAppCallBack r1) {
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void E0(@Nullable String r5) {
        if (d(this, "notifyAssistGameStateAndMemberList", false, 2, null) == true) goto L5;
        return;
    L5:
        t r0 = this.b;
        if (r0 == null) goto L9;
        r0.E0(r5);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void F0(@Nullable String r1) {
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void G0(@Nullable String r5) {
        if (d(this, "notifyAssistGameResult", false, 2, null) == true) goto L5;
        return;
    L5:
        t r0 = this.b;
        if (r0 == null) goto L9;
        r0.G0(r5);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void H0(@Nullable String r5, @Nullable IComGameCallAppCallBack r6) {
        if (d(this, "follow", false, 2, null) == true) goto L5;
        return;
    L5:
        t r0 = this.b;
        if (r0 == null) goto L9;
        r0.H0(r5, r6);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void I0(@Nullable IComGameCallAppCallBack r1) {
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void J0(int r1) {
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void K0(@Nullable String r1) {
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void L0(@Nullable String r1) {
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void M0(@Nullable String r5, @Nullable IComGameCallAppCallBack r6) {
        if (d(this, "getRoomUserInfo", false, 2, null) == true) goto L5;
        return;
    L5:
        t r0 = this.b;
        if (r0 == null) goto L9;
        r0.M0(r5, r6);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void N0(@Nullable String r5, @Nullable IComGameCallAppCallBack r6) {
        if (d(this, "getRoomViewParams", false, 2, null) == true) goto L5;
        return;
    L5:
        t r0 = this.b;
        if (r0 == null) goto L9;
        r0.N0(r5, r6);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void O0(@Nullable String r1) {
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void P0(@Nullable String r1) {
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void Q0(@Nullable IComGameCallAppCallBack r1) {
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void R0(@NotNull CocosProxyType r5, @NotNull String r6, @NotNull IComGameCallAppCallBack r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r5, "type");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r7, "callback");
        Intrinsics.checkNotNullParameter(r8, "gameCallAppType");
        if (d(this, "onCommonGameReq type:" + r5, false, 2, null) == true) goto L5;
        return;
    L5:
        t r0 = this.b;
        if (r0 == null) goto L9;
        r0.R0(r5, r6, r7, r8);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void S0(@Nullable String r5, @Nullable IComGameCallAppCallBack r6) {
        if (d(this, "operateAppSeat", false, 2, null) == true) goto L5;
        return;
    L5:
        t r0 = this.b;
        if (r0 == null) goto L9;
        r0.S0(r5, r6);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void T0(@Nullable String r5) {
        if (d(this, "showGameRule", false, 2, null) == true) goto L5;
        return;
    L5:
        t r0 = this.b;
        if (r0 == null) goto L9;
        r0.T0(r5);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void U0(@Nullable String r5, @Nullable IComGameCallAppCallBack r6) {
        if (d(this, "getRoomEntry", false, 2, null) == true) goto L5;
        return;
    L5:
        t r0 = this.b;
        if (r0 == null) goto L9;
        r0.U0(r5, r6);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void V0() {
        if (d(this, "playerHasLeftGame", false, 2, null) == true) goto L5;
        return;
    L5:
        t r0 = this.b;
        if (r0 == null) goto L9;
        r0.V0();
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void W0(@Nullable String r5) {
        if (d(this, "sendPublicScreen", false, 2, null) == true) goto L5;
        return;
    L5:
        t r0 = this.b;
        if (r0 == null) goto L9;
        r0.W0(r5);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void X0() {
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void Y0(@Nullable IComGameCallAppCallBack r1) {
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void Z0(@Nullable String r5) {
        if (d(this, "changeSeatStyle", false, 2, null) == true) goto L5;
        return;
    L5:
        t r0 = this.b;
        if (r0 == null) goto L9;
        r0.Z0(r5);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void a1(@Nullable String r5) {
        if (d(this, "operateRoomSelfMic", false, 2, null) == true) goto L5;
        return;
    L5:
        t r0 = this.b;
        if (r0 == null) goto L9;
        r0.a1(r5);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void b1(@Nullable String r5, @Nullable IComGameCallAppCallBack r6) {
        if (d(this, "checkFollowStatus", false, 2, null) == true) goto L5;
        return;
    L5:
        t r0 = this.b;
        if (r0 == null) goto L9;
        r0.b1(r5, r6);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void c1(@Nullable String r1) {
        g(r1);
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void d1(@Nullable String r5, boolean r6) {
        if (d(this, "postGameUserAvatorView", false, 2, null) == true) goto L5;
        return;
    L5:
        t r0 = this.b;
        if (r0 == null) goto L9;
        r0.d1(r5, r6);
        return;
    }

    public final void e() {
        GameWebPanel r0 = this.d;
        if (r0 == null) goto L5;
        this.a.a().jc(r0, true);
        r0.destroy();
    L5:
        this.d = null;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void e1(@Nullable String r5) {
        if (d(this, "notifyGameSeat", false, 2, null) == true) goto L5;
        return;
    L5:
        t r0 = this.b;
        if (r0 == null) goto L9;
        r0.e1(r5);
        return;
    }

    public final boolean f() {
        GameWebPanel r0 = this.d;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.isShowing();
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void f1(@Nullable String r1) {
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void g1(@Nullable String r5) {
        if (d(this, "notifyGameStatus", false, 2, null) == true) goto L5;
        return;
    L5:
        t r0 = this.b;
        if (r0 == null) goto L9;
        r0.g1(r5);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    @Nullable
    public com.yy.hiyo.game.service.callback.a h1() {
        return null;
    }

    public final void j(boolean r1) {
        this.c = r1;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void j0() {
        if (d(this, "showGiftPanel", false, 2, null) == true) goto L5;
        return;
    L5:
        t r0 = this.b;
        if (r0 == null) goto L9;
        r0.j0();
        return;
    }

    public final void k(@Nullable t r1) {
        this.b = r1;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void k0(long r5) {
        if (d(this, "openUserCard", false, 2, null) == true) goto L5;
        return;
    L5:
        t r0 = this.b;
        if (r0 == null) goto L9;
        r0.k0(r5);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void l0(@Nullable String r5, @Nullable IComGameCallAppCallBack r6) {
        if (d(this, "micListStatusQuery", false, 2, null) == true) goto L5;
        return;
    L5:
        t r0 = this.b;
        if (r0 == null) goto L9;
        r0.l0(r5, r6);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void m0(@Nullable IComGameCallAppCallBack r1) {
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void n0(@Nullable String r1) {
    }

    @Override // com.yy.hiyo.game.service.callback.t
    @Nullable
    public com.yy.hiyo.game.service.callback.interactiveGame.a o0() {
        return null;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void p0(@Nullable String r5) {
        if (d(this, "showGameRuleList", false, 2, null) == true) goto L5;
        return;
    L5:
        t r0 = this.b;
        if (r0 == null) goto L9;
        r0.p0(r5);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void q0(@Nullable String r1) {
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void r0(@Nullable String r1) {
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void s0(@Nullable String r5, @Nullable IComGameCallAppCallBack r6) {
        if (d(this, "forbidMic", false, 2, null) == true) goto L5;
        return;
    L5:
        t r0 = this.b;
        if (r0 == null) goto L9;
        r0.s0(r5, r6);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void t0(@Nullable String r1, @Nullable IComGameCallAppCallBack r2) {
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void u0(@Nullable GameInfo r5, @Nullable String r6) {
        if (d(this, "showShareView", false, 2, null) == true) goto L5;
        return;
    L5:
        t r0 = this.b;
        if (r0 == null) goto L9;
        r0.u0(r5, r6);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void v0(@Nullable String r1) {
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void w0(@Nullable String r1) {
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void x0(@Nullable String r5) {
        if (d(this, "changeRoomBackground", false, 2, null) == true) goto L5;
        return;
    L5:
        t r0 = this.b;
        if (r0 == null) goto L9;
        r0.x0(r5);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void y0(@Nullable String r5) {
        if (d(this, "changeRoomGame", false, 2, null) == true) goto L5;
        return;
    L5:
        t r0 = this.b;
        if (r0 == null) goto L9;
        r0.y0(r5);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void z0(@Nullable String r5, @Nullable IComGameCallAppCallBack r6) {
        if (d(this, "queryChannelInfoById", false, 2, null) == true) goto L5;
        return;
    L5:
        t r0 = this.b;
        if (r0 == null) goto L9;
        r0.z0(r5, r6);
        return;
    }
}
