package com.yy.hiyo.game.framework.net.moitor;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.d1;
import com.yy.base.utils.t1;
import com.yy.yylite.commonbase.hiido.CalActionDefine;
import com.yy.yylite.commonbase.hiido.HiidoGroupReporter;
import com.yy.yylite.commonbase.hiido.HiidoNormalEvent;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    public static final C1862a l = null;

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;
    private volatile boolean d;
    private volatile boolean e;
    private volatile boolean f;

    @NotNull
    private String g;
    private long h;

    @NotNull
    private String i;
    private boolean j;

    @Nullable
    private com.yy.hiyo.game.framework.net.a k;

    /* JADX INFO: renamed from: com.yy.hiyo.game.framework.net.moitor.a$a, reason: collision with other inner class name */
    public static final class C1862a {
        private C1862a() {
        }

        public /* synthetic */ C1862a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        l = new C1862a(null);
    }

    public a(@NotNull String r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "gameId");
        Intrinsics.checkNotNullParameter(r3, "netType");
        Intrinsics.checkNotNullParameter(r4, "roomId");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.g = "0";
        this.i = "";
    }

    private final String a(String r3) {
        return "ly_connect_" + r3 + '/' + this.a;
    }

    private final String b(String r3) {
        return "ly_connected_" + r3 + '/' + this.a;
    }

    private final boolean c() {
        if (this.f == false) goto L5;
    L7:
        return false;
    L5:
        if (this.e == true) goto L7;
        return true;
    }

    private final void m(String r7) {
        if (this.j == true) goto L5;
        return;
    L5:
        HiidoNormalEvent r0 = new HiidoNormalEvent("app_game_connection", "create", this.c);
        long r1 = System.currentTimeMillis();
        String r3 = t1.d(this.i);
        Intrinsics.checkNotNullExpressionValue(r3, "getDomainName(mUrl)");
        HiidoNormalEvent r4 = r0.e("d2", r3).e("d1", this.a);
        com.yy.hiyo.game.framework.net.a r5 = this.k;
        if (r5 == null) goto L9;
        String r6 = r5.a();
        if (r6 == null) goto L9;
    L10:
        HiidoNormalEvent r8 = r4.e("d3", r6);
        Intrinsics.e(r7);
        r8.e("d4", r7).j("v2", Long.valueOf(r1 - this.h), CalActionDefine.SUM).h("ud1", this.b);
        HiidoGroupReporter r9 = HiidoGroupReporter.a;
        r9.i(r0);
        r9.d(r0);
        return;
    L9:
        r6 = "";
        goto L10
    }

    private final void n(String r3, String r4, String r5, long r6) {
        i.I(a(r4), System.currentTimeMillis() - r6, r5);
    }

    private final void o(String r3, String r4, String r5, long r6) {
        i.I(a(r4), System.currentTimeMillis() - r6, r5);
    }

    private final void p(String r3, String r4, String r5, long r6) {
        i.I(b(r4), System.currentTimeMillis() - r6, r5);
    }

    private final void q(byte[] r4, boolean r5) {
        if (r4.length <= 1048576) goto L10;
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20045761").e("game_websocket_msg_limit").p("gameId", this.a).p("roomId", this.c);
        if (r5 == false) goto L7;
        String r6 = "1";
    L8:
        i.O(r0.p("send", r6).p("size", String.valueOf(r4.length)));
        return;
    L7:
        r6 = "0";
        goto L8
    }

    private final void r(byte[] r7, int r8, boolean r9) {
        if (this.j == true) goto L5;
        return;
    L5:
        HiidoNormalEvent r0 = new HiidoNormalEvent("app_game_connection", "connection", this.c);
        long r1 = System.currentTimeMillis();
        String r3 = t1.d(this.i);
        Intrinsics.checkNotNullExpressionValue(r3, "getDomainName(mUrl)");
        HiidoNormalEvent r4 = r0.e("d2", r3).e("d1", this.a);
        com.yy.hiyo.game.framework.net.a r5 = this.k;
        if (r5 == null) goto L9;
        String r6 = r5.a();
        if (r6 == null) goto L9;
    L10:
        HiidoNormalEvent r10 = r4.e("d3", r6).e("d4", String.valueOf(r8)).j("v1", Long.valueOf(r1 - this.h), CalActionDefine.MAX);
        CalActionDefine r2 = CalActionDefine.SUM;
        r10.j("v3", 1, r2).j("v5", Integer.valueOf(r7.length), r2).h("ud1", this.b);
        HiidoGroupReporter r11 = HiidoGroupReporter.a;
        r11.i(r0);
        if (r9 == false) goto L14;
        r11.d(r0);
        return;
    L14:
        return;
    L9:
        r6 = "";
        goto L10
    }

    private final void s(byte[] r7) {
        if (this.j == true) goto L5;
        return;
    L5:
        HiidoNormalEvent r0 = new HiidoNormalEvent("app_game_connection", "connection", this.c);
        long r1 = System.currentTimeMillis();
        String r3 = t1.d(this.i);
        Intrinsics.checkNotNullExpressionValue(r3, "getDomainName(mUrl)");
        HiidoNormalEvent r4 = r0.e("d2", r3).e("d1", this.a);
        com.yy.hiyo.game.framework.net.a r5 = this.k;
        if (r5 == null) goto L9;
        String r6 = r5.a();
        if (r6 == null) goto L9;
    L10:
        HiidoNormalEvent r2 = r4.e("d3", r6).e("d4", "0").j("v1", Long.valueOf(r1 - this.h), CalActionDefine.MAX);
        CalActionDefine r8 = CalActionDefine.SUM;
        r2.j("v2", 1, r8).j("v4", Integer.valueOf(r7.length), r8).h("ud1", this.b);
        HiidoGroupReporter.a.i(r0);
        return;
    L9:
        r6 = "";
        goto L10
    }

    public final void d(int r9) {
        if (this.e == false) goto L5;
    L7:
        this.f = true;
        return;
    L5:
        if (this.f == true) goto L7;
        p(this.i, this.b, String.valueOf(r9), this.h);
        r(new byte[0], r9, true);
        goto L7
    }

    public final void e(@Nullable Throwable r8, int r9) {
        if (this.f == false) goto L5;
        return;
    L5:
        if (this.e == true) goto L14;
        this.e = true;
        boolean r0 = this.d;
        String r2 = this.i;
        String r3 = this.b;
        String r4 = String.valueOf(r9);
        long r5 = this.h;
        if (r0 == false) goto L10;
        p(r2, r3, r4, r5);
        r(new byte[0], r9, true);
        return;
    L10:
        n(r2, r3, r4, r5);
        m(String.valueOf(r9));
        return;
    }

    public final void f(@Nullable String r2) {
        if (c() == true) goto L5;
        return;
    L5:
        if (r2 == null) goto L10;
        byte[] r3 = r2.getBytes(b.b);
        Intrinsics.checkNotNullExpressionValue(r3, "this as java.lang.String).getBytes(charset)");
        if (r3 == null) goto L11;
        r(r3, 0, false);
        q(r3, false);
        return;
    L11:
        return;
    }

    public final void g(@NotNull byte[] r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
        if (c() == true) goto L5;
        return;
    L5:
        r(r2, 0, false);
        q(r2, false);
    }

    public final void h(@NotNull com.yy.hiyo.game.framework.net.a r8) {
        Intrinsics.checkNotNullParameter(r8, "gameWebInfo");
        this.d = true;
        this.k = r8;
        o(this.i, this.b, this.g, this.h);
        m("0");
    }

    public final void i() {
        d(0);
    }

    public final void j(@Nullable String r2) {
        if (c() == true) goto L5;
        return;
    L5:
        if (r2 == null) goto L10;
        byte[] r3 = r2.getBytes(b.b);
        Intrinsics.checkNotNullExpressionValue(r3, "this as java.lang.String).getBytes(charset)");
        if (r3 == null) goto L11;
        s(r3);
        q(r3, true);
        return;
    L11:
        return;
    }

    public final void k(@Nullable byte[] r2) {
        if (c() == true) goto L5;
        return;
    L5:
        if (r2 == null) goto L8;
        s(r2);
        q(r2, true);
        return;
    }

    public final void l(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        this.j = d1.g("key_hiido_group_report", false);
        this.i = r3;
        this.h = System.currentTimeMillis();
    }
}
