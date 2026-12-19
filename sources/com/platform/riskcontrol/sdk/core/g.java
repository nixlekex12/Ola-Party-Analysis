package com.platform.riskcontrol.sdk.core;

import android.content.Context;
import androidx.annotation.NonNull;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class g implements c {
    private static volatile c f;
    public com.platform.riskcontrol.sdk.core.utils.b a;
    public Context b;
    public e c;
    private String d;
    private com.platform.riskcontrol.sdk.core.anti.a e;

    static {
    }

    public g() {
        this.d = "";
    }

    public static /* synthetic */ void h(com.platform.riskcontrol.sdk.core.anti.d r0, String r1) {
        j(r0, r1);
    }

    public static c i() {
        if (f != null) goto L15;
        monitor-enter(g.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (f != null) goto L9;
        f = new g();     // Catch: Throwable -> L11
    L9:
        monitor-exit(g.class);     // Catch: Throwable -> L11
    L15:
        return f;
    }

    private static /* synthetic */ void j(com.platform.riskcontrol.sdk.core.anti.d r0, String r1) {
        if (r0 == null) goto L5;
        r0.a(r1);
        return;
    }

    @Override // com.platform.riskcontrol.sdk.core.c
    public boolean a(@NotNull String r8, long r9, int r11, @Nullable com.platform.riskcontrol.sdk.core.anti.d r12) {
        return k(r8, "launch", r9, r11, r12);
    }

    @Override // com.platform.riskcontrol.sdk.core.c
    public e b() {
        return this.c;
    }

    @Override // com.platform.riskcontrol.sdk.core.c
    public void c(boolean r2) {
        com.platform.riskcontrol.sdk.core.anti.a r0 = this.e;
        if (r0 == null) goto L6;
        r0.s(r2);
        return;
    }

    @Override // com.platform.riskcontrol.sdk.core.c
    @Nullable
    public String d() {
        com.platform.riskcontrol.sdk.core.anti.a r0 = this.e;
        if (r0 == null) goto L7;
        return r0.o();
    L7:
        throw new UnInitException();
    }

    @Override // com.platform.riskcontrol.sdk.core.c
    public void e(@NonNull String r1, @NonNull d<String> r2) {
        ChallengeHelper.showVerifyViewWithInfoString(r1, r2);
    }

    @Override // com.platform.riskcontrol.sdk.core.c
    public void f(e r5) {
        if (f != null) goto L5;
        return;
    L5:
        monitor-enter(g.class);
    L18:
        th = move-exception;
        throw th;
    L7:
        if (f == null) goto L16;
        this.c = r5;     // Catch: Throwable -> L18
        this.b = r5.n();     // Catch: Throwable -> L18
        com.platform.riskcontrol.sdk.core.utils.b r1 = r5.s();     // Catch: Throwable -> L18
        this.a = r1;     // Catch: Throwable -> L18
        if (r1 == null) goto L11;
        com.platform.riskcontrol.sdk.core.utils.d.c("RiskImpl", "iRLogDelegate != null", new Object[0]);     // Catch: Throwable -> L18
        com.platform.riskcontrol.sdk.core.utils.d.a(this.a);     // Catch: Throwable -> L18
    L12:
        com.platform.riskcontrol.sdk.core.report.a r2 = r5.t();     // Catch: Throwable -> L18
        if (r2 == null) goto L15;
        this.d = r2.c(this.b);     // Catch: Throwable -> L18
    L15:
        com.platform.riskcontrol.sdk.core.report.c.a.a(this.b);     // Catch: Throwable -> L18
        com.platform.riskcontrol.sdk.core.anti.b.d(r5.w());     // Catch: Throwable -> L18
        this.e = new com.platform.riskcontrol.sdk.core.anti.a(this.b, r2, r5);     // Catch: Throwable -> L18
        com.platform.riskcontrol.sdk.core.net.b.a(r5);     // Catch: Throwable -> L18
        ChallengeHelper.init(this.b, this.e);     // Catch: Throwable -> L18
        goto L16
    L11:
        com.platform.riskcontrol.sdk.core.utils.d.c("RiskImpl", "iRLogDelegate == null", new Object[0]);     // Catch: Throwable -> L18
    L16:
        monitor-exit(g.class);     // Catch: Throwable -> L18
    }

    @Override // com.platform.riskcontrol.sdk.core.c
    public boolean g(@NotNull String r9, @NotNull String r10, long r11, byte[] r13, int r14, int r15) {
        com.platform.riskcontrol.sdk.core.anti.a r0 = this.e;
        if (r0 == null) goto L7;
        return r0.m(r9, r10, r11, r13, r14, r15);
    L7:
        throw new UnInitException();
    }

    public boolean k(@NotNull String r9, @NotNull String r10, long r11, int r13, @Nullable final com.platform.riskcontrol.sdk.core.anti.d r14) {
        com.platform.riskcontrol.sdk.core.anti.a r0 = this.e;
        if (r0 == null) goto L7;
        r0.r(new f(r14));
        return this.e.t(r11, r9, r10, r13);
    L7:
        throw new UnInitException();
    }
}
