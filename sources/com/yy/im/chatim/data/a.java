package com.yy.im.chatim.data;

import android.os.Bundle;
import com.yy.appbase.account.b;
import com.yy.appbase.growth.l;
import com.yy.appbase.im.GameMessageModel;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.d;
import com.yy.hiyo.game.base.PkMatchInteractionResult;
import com.yy.hiyo.im.h;
import com.yy.hiyo.im.i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @NotNull
    public static final C2555a f1010J = null;
    private boolean A;
    private boolean B;
    private int C;
    private boolean D;
    private boolean E;

    @NotNull
    private String F;
    private int G;

    @NotNull
    private String H;
    private boolean I;
    private boolean a;

    @NotNull
    private String b;
    private boolean c;
    private boolean d;
    private boolean e;

    @NotNull
    private String f;

    @NotNull
    private String g;

    @Nullable
    private h h;
    private int i;
    private int j;
    private int k;
    private int l;

    @Nullable
    private GameMessageModel m;
    private boolean n;
    private boolean o;
    private long p;

    @NotNull
    private String q;
    private boolean r;
    private boolean s;
    private int t;
    private boolean u;
    private long v;
    private int w;
    private int x;

    @NotNull
    private String y;
    private boolean z;

    /* JADX INFO: renamed from: com.yy.im.chatim.data.a$a, reason: collision with other inner class name */
    public static final class C2555a {
        private C2555a() {
        }

        public /* synthetic */ C2555a(DefaultConstructorMarker r1) {
            this();
        }

        private final int b(Integer r4, int r5) {
            if (r4 != null) goto L6;
        L8:
            if (r4 != null) goto L11;
        L13:
            if (r4 != null) goto L16;
        L18:
            return r5;
        L16:
            if (r4.intValue() != 3) goto L18;
            return 3;
        L11:
            if (r4.intValue() != 1) goto L13;
            return 2;
        L6:
            if (r4.intValue() != 2) goto L8;
            return 1;
        }

        @NotNull
        public final a a(@Nullable Bundle r11) {
            a r0 = new a();
            if (r11 != null) goto L6;
            return r0;
        L6:
            if (r11.containsKey("isReturnToWemeet") == false) goto L8;
            r0.g0(r11.getBoolean("isReturnToWemeet"));
        L8:
            boolean r2 = false;
            r0.Z(r11.getBoolean("mt_vip_match_user", false));
            r0.C(r11.getBoolean("mt_profile_card", false));
            if (r11.containsKey("im_game_id") == false) goto L12;
            String r3 = r11.getString("im_game_id", "");
            Intrinsics.checkNotNullExpressionValue(r3, "bundle.getString(Appbase…nt.BUNDLE_IM_GAME_ID, \"\")");
            r0.O(r3);
        L12:
            if (r11.containsKey("from_pk_game_result_page") == false) goto L15;
            r0.K(r11.getBoolean("from_pk_game_result_page", false));
        L15:
            if (r11.containsKey("is_pk_game_mode") == false) goto L18;
            r0.e0(r11.getBoolean("is_pk_game_mode", false));
        L18:
            if (r11.containsKey("is_game_win") == false) goto L21;
            r0.Q(r11.getBoolean("is_game_win", false));
        L21:
            if (r11.containsKey("im_post") == true) goto L23;
        L31:
            r0.J(r11.getBoolean("isFromDiscoveryChange", false));
            r0.T(r11.getInt("bundle_im_from", 0));
            r0.Y(r11.getInt("im_page_source", 0));
            r0.U(r11.getInt("im_page_match_source", -1));
            r0.X(r11.getInt("im_page_scene", 4));
            r0.R((GameMessageModel) r11.getSerializable("bundle_im_join_game"));
            r0.c0(r11.getBoolean("is_target_ai", false));
            if (r11.containsKey("target_uid") == false) goto L35;
            r0.a0(r11.getLong("target_uid"));
        L35:
            if (r11.containsKey("bundle_ai_guide_invation_game") == false) goto L38;
            r0.D(r11.getBoolean("bundle_ai_guide_invation_game"));
        L38:
            if (r11.containsKey("im_game_id") == false) goto L40;
            String r1 = r11.getString("im_game_id", "");
            Intrinsics.checkNotNullExpressionValue(r1, "bundle.getString(Appbase…nt.BUNDLE_IM_GAME_ID, \"\")");
            r0.N(r1);
        L40:
            r0.S(r11.getBoolean("im_room_invation", false));
            r0.M(r11.getBoolean("isFromWemeetMatch", false));
            r0.j0(b(Integer.valueOf(r11.getInt("im_panel_type", 0)), r0.u()));
            r0.F(r11.getBoolean("bundle_ai_push_invation_type", false));
            r0.L(r11.getLong("bundle_ai_push_invation_from_uid", 0));
            r0.E(r11.getInt("bundle_ai_push_invation_delay", 3));
            r0.b0(r11.getInt("im_page_mode", 0));
            String r4 = r11.getString("im_page_text", "");
            Intrinsics.checkNotNullExpressionValue(r4, "bundle.getString(Appbase…ntant.BUNDLE_IM_TEXT, \"\")");
            r0.k0(r4);
            Object r5 = v.r().i(l.j0);
            if ((r5 instanceof PkMatchInteractionResult) == false) goto L48;
            r0.H(true);
            PkMatchInteractionResult r6 = (PkMatchInteractionResult) r5;
            r0.j0(b(r6.getPanelOpenType(), r0.u()));
            Integer r7 = r6.getAction();
            if (r7 == null) goto L48;
            if (r7.intValue() != 1) goto L48;
            r0.G(true);
        L48:
            r0.h0(r11.getInt("im_bottom_game_tab_index", 0));
            String r8 = r11.getString("im_game_name", "");
            Intrinsics.checkNotNullExpressionValue(r8, "bundle.getString(Appbase….BUNDLE_IM_GAME_NAME, \"\")");
            r0.P(r8);
            r0.I(r11.getInt("discover_page_type", 0));
            if (r0.f() > 0) goto L51;
            long r9 = b.n();
        L52:
            String r10 = com.yy.hiyo.im.v.e(r9, r0.p());
            Intrinsics.checkNotNullExpressionValue(r10, "getSessionId(fromUid, msgBundle.mTargetUid)");
            r0.i0(r10);
            if (r11.getInt("im_page_source") != 22) goto L55;
            r2 = true;
        L55:
            r0.d0(r2);
            return r0;
        L51:
            r9 = r0.f();
            goto L52
        L23:
            if ((r11.getSerializable("im_post") instanceof BasePostInfo) == false) goto L31;
            BasePostInfo r12 = (BasePostInfo) r11.getSerializable("im_post");
            if (r12 == null) goto L27;
            String r13 = r12.getToken();
        L28:
            if (r13 != null) goto L30;
            r13 = "";
        L30:
            r0.W(r13);
            r0.V(d.a.b(20));
            r0.f0(i.a.a(r12));
            goto L31
        L27:
            r13 = null;
            goto L28
        }
    }

    static {
        f1010J = new C2555a(null);
    }

    public a() {
        this.b = "";
        this.f = "";
        this.g = "";
        this.j = -1;
        this.l = 4;
        this.q = "";
        this.y = "";
        this.E = true;
        this.F = "";
        this.H = "";
    }

    public final boolean A() {
        return this.I;
    }

    public final boolean B() {
        return this.a;
    }

    public final void C(boolean r1) {
        this.D = r1;
    }

    public final void D(boolean r1) {
        this.n = r1;
    }

    public final void E(int r1) {
        this.w = r1;
    }

    public final void F(boolean r1) {
        this.u = r1;
    }

    public final void G(boolean r1) {
        this.A = r1;
    }

    public final void H(boolean r1) {
        this.B = r1;
    }

    public final void I(int r1) {
        this.G = r1;
    }

    public final void J(boolean r1) {
        this.z = r1;
    }

    public final void K(boolean r1) {
        this.c = r1;
    }

    public final void L(long r1) {
        this.v = r1;
    }

    public final void M(boolean r1) {
        this.s = r1;
    }

    public final void N(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.q = r2;
    }

    public final void O(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void P(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.F = r2;
    }

    public final void Q(boolean r1) {
        this.e = r1;
    }

    public final void R(@Nullable GameMessageModel r1) {
        this.m = r1;
    }

    public final void S(boolean r1) {
        this.r = r1;
    }

    public final void T(int r1) {
        this.i = r1;
    }

    public final void U(int r1) {
        this.j = r1;
    }

    public final void V(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    public final void W(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void X(int r1) {
        this.l = r1;
    }

    public final void Y(int r1) {
        this.k = r1;
    }

    public final void Z(boolean r1) {
        this.E = r1;
    }

    public final int a() {
        return this.w;
    }

    public final void a0(long r1) {
        this.p = r1;
    }

    public final boolean b() {
        return this.u;
    }

    public final void b0(int r1) {
        this.x = r1;
    }

    public final boolean c() {
        return this.A;
    }

    public final void c0(boolean r1) {
        this.o = r1;
    }

    public final boolean d() {
        return this.B;
    }

    public final void d0(boolean r1) {
        this.I = r1;
    }

    public final int e() {
        return this.G;
    }

    public final void e0(boolean r1) {
        this.d = r1;
    }

    public final long f() {
        return this.v;
    }

    public final void f0(@Nullable h r1) {
        this.h = r1;
    }

    @NotNull
    public final String g() {
        return this.q;
    }

    public final void g0(boolean r1) {
        this.a = r1;
    }

    @NotNull
    public final String h() {
        return this.b;
    }

    public final void h0(int r1) {
        this.C = r1;
    }

    @NotNull
    public final String i() {
        return this.F;
    }

    public final void i0(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.H = r2;
    }

    @Nullable
    public final GameMessageModel j() {
        return this.m;
    }

    public final void j0(int r1) {
        this.t = r1;
    }

    public final boolean k() {
        return this.r;
    }

    public final void k0(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.y = r2;
    }

    public final int l() {
        return this.i;
    }

    public final int m() {
        return this.j;
    }

    public final int n() {
        return this.l;
    }

    public final int o() {
        return this.k;
    }

    public final long p() {
        return this.p;
    }

    public final int q() {
        return this.x;
    }

    @Nullable
    public final h r() {
        return this.h;
    }

    public final int s() {
        return this.C;
    }

    @NotNull
    public final String t() {
        return this.H;
    }

    public final int u() {
        return this.t;
    }

    @NotNull
    public final String v() {
        return this.y;
    }

    public final boolean w() {
        return this.z;
    }

    public final boolean x() {
        return this.c;
    }

    public final boolean y() {
        return this.s;
    }

    public final boolean z() {
        return this.o;
    }
}
