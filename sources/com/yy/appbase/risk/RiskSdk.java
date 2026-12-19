package com.yy.appbase.risk;

import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class RiskSdk {

    @NotNull
    public static final RiskSdk a = null;

    @NotNull
    private static final j b = null;

    @NotNull
    private static final j c = null;

    @Nullable
    private static volatile String d;

    static {
        a = new RiskSdk();
        b = k.b(RiskSdk$mRiskImp$2.INSTANCE);
        c = k.b(RiskSdk$udbToken$2.INSTANCE);
        d = d1.o("risk_control_device_id");
    }

    private RiskSdk() {
    }

    public static /* synthetic */ void a(String r0) {
        e(r0);
    }

    public static final /* synthetic */ com.platform.riskcontrol.sdk.core.utils.c b(RiskSdk r0) {
        return r0.l();
    }

    public static final /* synthetic */ boolean c(RiskSdk r0) {
        return r0.m();
    }

    private static final void e(String r1) {
        a.n(r1);
    }

    private final com.platform.riskcontrol.sdk.core.c h() {
        Object r0 = b.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-mRiskImp>(...)");
        return (com.platform.riskcontrol.sdk.core.c) r0;
    }

    private final synchronized String k() {
        monitor-enter(this);
        String r0 = d;     // Catch: Throwable -> L20
        if (r0 != null) goto L6;
    L9:
        boolean r1 = true;
    L10:
        if (r1 == true) goto L23;
    L15:
        String r2 = d;     // Catch: Throwable -> L20
        if (r2 != null) goto L18;
        r2 = "";
    L18:
        monitor-exit(this);
        return r2;
    L23:
        d = j().d();     // Catch: Exception -> L13 Throwable -> L20
    L13:
        e = move-exception;
        m.e("RiskSdk", e);     // Catch: Throwable -> L20
        goto L15
    L6:
        if (r0.length() == 0) goto L9;
        r1 = false;
    L20:
        th = move-exception;
        throw th;
    }

    private final com.platform.riskcontrol.sdk.core.utils.c l() {
        return (com.platform.riskcontrol.sdk.core.utils.c) c.getValue();
    }

    private final boolean m() {
        return d1.g("key_risk_sdk_init_sensor", true);
    L5:
        e = move-exception;
        m.c("RiskSdk", "get risk_sdk config fail", e, new Object[0]);
        return true;
    }

    private final synchronized void n(String r2) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (Intrinsics.c(d, r2) == true) goto L6;
        d = r2;     // Catch: Throwable -> L8
        d1.y("risk_control_device_id", r2);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    public final void d() {
        int r6 = d1.l("key_app_list_read_remind_authorization_result", 2);
        com.platform.riskcontrol.sdk.core.c r2 = j();
        if (com.yy.appbase.account.b.n() >= 0) goto L5;
        long r4 = 0;
    L6:
        r2.a("hago_andr", r4, r6, new c());
        return;
    L5:
        r4 = com.yy.appbase.account.b.n();
        goto L6
    }

    public final void f(long r13, @NotNull String r15) {
        Intrinsics.checkNotNullParameter(r15, "token");
        if (g.f == true) goto L13;
        m.l("RiskSdk", "check", new Object[0]);
    L13:
        int r11 = d1.l("key_app_list_read_remind_authorization_result", 2);     // Catch: Exception -> L8
        com.platform.riskcontrol.sdk.core.c r4 = j();     // Catch: Exception -> L8
        byte[] r9 = r15.getBytes(kotlin.text.b.b);     // Catch: Exception -> L8
        Intrinsics.checkNotNullExpressionValue(r9, "this as java.lang.String).getBytes(charset)");     // Catch: Exception -> L8
        r4.g("hago_andr", "login", r13, r9, 1, r11);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        m.c("RiskSdk", "check error", e, new Object[0]);
        if (g.f == true) goto L12;
        return;
    L12:
        throw e;
    }

    public final void g(long r13, @NotNull String r15) {
        Intrinsics.checkNotNullParameter(r15, "token");
        if (g.f == true) goto L13;
        m.l("RiskSdk", "checkAfterLogin", new Object[0]);
    L13:
        int r11 = d1.l("key_app_list_read_remind_authorization_result", 2);     // Catch: Exception -> L8
        com.platform.riskcontrol.sdk.core.c r4 = j();     // Catch: Exception -> L8
        byte[] r9 = r15.getBytes(kotlin.text.b.b);     // Catch: Exception -> L8
        Intrinsics.checkNotNullExpressionValue(r9, "this as java.lang.String).getBytes(charset)");     // Catch: Exception -> L8
        r4.g("hago_andr", "login", r13, r9, 1, r11);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        m.c("RiskSdk", "checkAfterLogin error", e, new Object[0]);
        if (g.f == true) goto L12;
        return;
    L12:
        throw e;
    }

    @NotNull
    public final String i() {
        return k();
    }

    @NotNull
    public final com.platform.riskcontrol.sdk.core.c j() {
        return h();
    }
}
