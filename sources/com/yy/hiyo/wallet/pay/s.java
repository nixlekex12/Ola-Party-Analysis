package com.yy.hiyo.wallet.pay;

import com.inmobi.unification.sdk.InitializationStatus;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class s {

    @NotNull
    public static final s a = null;

    static {
        a = new s();
    }

    private s() {
    }

    public static /* synthetic */ void a(com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a r0) {
        d(r0);
    }

    private final void c(final com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a r2) {
        com.yy.base.taskexecutor.u.q(new r(r2));
    }

    private static final void d(com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a r1) {
        Intrinsics.checkNotNullParameter(r1, "$info");
        a.f().e(r1);
    }

    private final com.yy.hiyo.wallet.base.revenue.internal.c<?> f() {
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class);
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.wallet.pay.PayService");
        com.yy.hiyo.wallet.base.revenue.internal.c<?> r1 = ((f) r0).p();
        Intrinsics.checkNotNullExpressionValue(r1, "ServiceManagerProxy.getS…yService).rechargeService");
        return r1;
    }

    private final String j(int r2) {
        if (r2 == (-1)) goto L36;
        if (r2 != 0) goto L6;
        return "unkonw";
    L6:
        if (r2 != 1) goto L8;
        return "me";
    L8:
        if (r2 != 2) goto L10;
        return "game";
    L10:
        if (r2 != 3) goto L12;
        return "gift";
    L12:
        if (r2 != 4) goto L14;
        return "send";
    L14:
        if (r2 != 6) goto L16;
        return "envelope";
    L16:
        if (r2 != 7) goto L18;
        return "spinach";
    L18:
        if (r2 == 1000) goto L28;
        switch(r2) {
            case 100: goto L27;
            case 101: goto L26;
            case 102: goto L25;
            case 103: goto L24;
            case 104: goto L23;
            case 105: goto L22;
            case 106: goto L23;
            case 107: goto L21;
            default: goto L20;
        };
    L20:
        return "other";
    L21:
        return "im";
    L22:
        return ActivityAction.MORA_LINK_URL;
    L23:
        return "room";
    L24:
        return "retry";
    L25:
        return "gamecurrency";
    L26:
        return "giftpack";
    L27:
        return "h5";
    L28:
        return "checkoutH5";
    L36:
        return "cache";
    }

    public final void b(@NotNull String r4, @NotNull String r5, int r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r4, "pageId");
        Intrinsics.checkNotNullParameter(r5, "prodId");
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a r0 = new com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a("103");
        r0.D(System.currentTimeMillis());
        r0.P(r5);
        r0.O(String.valueOf(r6));
        r0.K(r4);
        if (r7 == false) goto L5;
        String r8 = "native";
    L6:
        r0.W(r8);
        r0.N("Android");
        r0.X(String.valueOf(com.yy.appbase.account.b.n()));
        c(r0);
        return;
    L5:
        r8 = "h5";
        goto L6
    }

    @NotNull
    public final String e() {
        return f().a();
    }

    public final void g(int r4, @NotNull String r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r5, "pageId");
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a r0 = new com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a("event_entrance_request");
        r0.U(a.j(r4));
        r0.D(System.currentTimeMillis());
        r0.K(r5);
        r0.N("Android");
        r0.X(String.valueOf(com.yy.appbase.account.b.n()));
        if (r6 == false) goto L5;
        String r7 = "1";
    L6:
        r0.G(r7);
        c(r0);
        return;
    L5:
        r7 = "0";
        goto L6
    }

    public final void h(@NotNull String r4, boolean r5, long r6) {
        Intrinsics.checkNotNullParameter(r4, "pageId");
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a r0 = new com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a("101");
        r0.D(System.currentTimeMillis());
        r0.K(r4);
        r0.N("Android");
        r0.X(String.valueOf(com.yy.appbase.account.b.n()));
        if (r5 == false) goto L5;
        String r7 = "native";
    L6:
        r0.W(r7);
        r0.H("2");
        r0.E(r0.c() - r6);
        c(r0);
        return;
    L5:
        r7 = "h5";
        goto L6
    }

    public final void i(@NotNull String r4, long r5, @Nullable String r7, boolean r8, int r9) {
        Intrinsics.checkNotNullParameter(r4, "pageId");
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a r0 = new com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a("event_h5_loading");
        r0.D(System.currentTimeMillis());
        r0.E(r0.c() - r5);
        r0.K(r4);
        if (r7 != null) goto L5;
        r7 = "";
    L5:
        r0.Y(r7);
        r0.N("Android");
        if (r8 == false) goto L8;
        String r6 = InitializationStatus.SUCCESS;
    L9:
        r0.S(r6);
        r0.T(String.valueOf(r9));
        r0.X(String.valueOf(com.yy.appbase.account.b.n()));
        c(r0);
        return;
    L8:
        r6 = "Fail";
        goto L9
    }
}
