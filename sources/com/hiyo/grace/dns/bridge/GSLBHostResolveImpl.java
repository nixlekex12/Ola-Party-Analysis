package com.hiyo.grace.dns.bridge;

import android.content.Context;
import android.os.SystemClock;
import com.hiyo.grace.dns.e;
import com.hiyo.grace.dns.f;
import com.hiyo.grace.dns.g;
import com.hiyo.grace.dns.i;
import com.hiyo.grace.dns.m;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class GSLBHostResolveImpl implements com.yy.gslbsdk.statistic.d.c {

    @NotNull
    private final f a;

    @NotNull
    private final String b;

    @Nullable
    private volatile com.yy.gslbsdk.c c;

    @NotNull
    private final j d;

    public GSLBHostResolveImpl(@NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = r2;
        this.b = "GSLBHostResolver";
        this.d = k.b(new GSLBHostResolveImpl$mGSLBExecutor$2(this));
    }

    public static /* synthetic */ void b(GSLBHostResolveImpl r0, String r1) {
        m(r0, r1);
    }

    public static /* synthetic */ void c(String r0, Ref$ObjectRef r1, GSLBHostResolveImpl r2) {
        j(r0, r1, r2);
    }

    public static final /* synthetic */ f d(GSLBHostResolveImpl r0) {
        return r0.a;
    }

    private final com.hiyo.grace.dns.k h() {
        return (com.hiyo.grace.dns.k) this.d.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void j(String r1, Ref$ObjectRef r2, GSLBHostResolveImpl r3) {
        Intrinsics.checkNotNullParameter(r1, "$host");
        Intrinsics.checkNotNullParameter(r2, "$info");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Pair<String, Map<String, String>> r4 = m.b.d(r1, (com.yy.gslbsdk.b) r2.element);
        r3.a.f(r4.getFirst(), r4.getSecond());
    }

    private static final void m(GSLBHostResolveImpl r3, String r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
        r3.a.i(r3.b, "GSLB event message: " + r4);
    }

    @Override // com.yy.gslbsdk.statistic.d.c
    public void a(@NotNull String r3, @Nullable Map<String, String> r4) {
        Intrinsics.checkNotNullParameter(r3, "uri");
        if (r4 != null) goto L5;
    L8:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L11;
        return;
    L11:
        HashMap r1 = new HashMap(r4);
        r1.put("ret", m.b.b(r3, r1));
        this.a.f(r3, r1);
        return;
    L5:
        if (r4.isEmpty() == true) goto L8;
        r0 = false;
        goto L9
    }

    public final void e(boolean r1) {
        com.yy.gslbsdk.c.n(r1);
    }

    public final void f(boolean r2) {
        com.yy.gslbsdk.c r0 = this.c;
        if (r0 == null) goto L6;
        r0.m(r2);
        return;
    }

    public final void g(@NotNull String... r14) {
        Intrinsics.checkNotNullParameter(r14, "hosts");
        com.yy.gslbsdk.c r0 = this.c;
        if (r0 == null) goto L5;
        r0.a((String[]) Arrays.copyOf(r14, r14.length));
    L5:
        this.a.d(this.b, "clear cache of: " + kotlin.collections.j.U(r14, ",", null, null, 0, null, null, 62, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final i i(@NotNull final String r14) {
        Intrinsics.checkNotNullParameter(r14, "host");
        this.a.d(this.b, "begin lookup: " + r14);
        com.yy.gslbsdk.c r0 = this.c;
        e r1 = this.a.config();
        long r2 = SystemClock.uptimeMillis();
        final Ref$ObjectRef r4 = new Ref$ObjectRef();
        g r5 = r1.d().get(r14);
        ArrayList r6 = null;
        int r7 = 1;
        if (r0 != null) goto L47;
        T r3 = 0;
    L17:
        r4.element = r3;     // Catch: Exception -> L14
        if (r3 != 0) goto L20;
        String r8 = "gslb service is null";
    L23:
        long r9 = SystemClock.uptimeMillis() - r2;
        T r10 = r4.element;
        if (r10 == 0) goto L39;
        String[] r11 = ((com.yy.gslbsdk.b) r10).d;
        if (r11 == null) goto L39;
        ArrayList r12 = new ArrayList();
        int r13 = r11.length;
        int r15 = 0;
    L28:
        if (r15 >= r13) goto L38;
        String r16 = r11[r15];
        if (r16.length() != 0) goto L32;
        boolean r17 = true;
    L33:
        if (r17 == false) goto L35;
        r16 = null;
    L35:
        if (r16 == null) goto L37;
        r12.add(r16);
    L37:
        r15 = r15 + 1;
        goto L28
    L32:
        r17 = false;
        goto L33
    L38:
        r6 = r12;
    L39:
        com.yy.gslbsdk.b r18 = (com.yy.gslbsdk.b) r4.element;
        if (r18 != null) goto L42;
    L44:
        r7 = 0;
    L45:
        i r19 = new i(r14, r7);
        r19.g(r6, r9, r8);
        this.a.queue().execute(new d(r14, r4, this));
        return r19;
    L42:
        if (r18.c != 4) goto L44;
    L20:
        r8 = "gslb requestId: " + ((com.yy.gslbsdk.b) r4.element).a;     // Catch: Exception -> L14
    L14:
        e = move-exception;
        this.a.e(this.b, "lookup host: " + r14 + " fail", e);
        StringBuilder r20 = new StringBuilder();
        r20.append("call gslb exception: ");
        r20.append(e);
        r8 = r20.toString();
        goto L23
    L47:
        boolean r21 = r1.b();     // Catch: Exception -> L14
        if (r5 != null) goto L7;
    L9:
        boolean r22 = false;
    L10:
        if (r22 == true) goto L12;
        boolean r23 = true;
    L13:
        r3 = r0.e(r14, r21, r23);     // Catch: Exception -> L14
        goto L17
    L12:
        r23 = false;
        goto L13
    L7:
        if (r5.b() != true) goto L9;
        r22 = true;
        goto L10
    }

    public final void k(@NotNull List<String> r3) {
        Intrinsics.checkNotNullParameter(r3, "hosts");
        if (r3.isEmpty() == false) goto L5;
        return;
    L5:
        com.yy.gslbsdk.c r0 = this.c;
        if (r0 == null) goto L9;
        r0.r(new ArrayList(r3));
        return;
    }

    public final synchronized void l(@NotNull b r11) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r11, "setupData");     // Catch: Throwable -> L35
        int r1 = 2;
        if (r11.d() == false) goto L6;
        int r0 = 2;
    L7:
        com.yy.gslbsdk.util.e.h(r0);     // Catch: Throwable -> L35
        e r2 = this.a.config();     // Catch: Throwable -> L35
        int r3 = r2.a();     // Catch: Throwable -> L35
        if (r3 == com.yy.gslbsdk.util.c.G) goto L10;
        com.yy.gslbsdk.util.c.G = r3;     // Catch: Throwable -> L35
        this.a.i(this.b, "update gslb dns timeout: " + r3);     // Catch: Throwable -> L35
    L10:
        int r4 = r2.f();     // Catch: Throwable -> L35
        if (r4 == com.yy.gslbsdk.util.c.H) goto L13;
        com.yy.gslbsdk.util.c.H = r4;     // Catch: Throwable -> L35
        this.a.i(this.b, "update gslb query timeout: " + r4);     // Catch: Throwable -> L35
    L13:
        Object r5 = this.a.appContext();     // Catch: Throwable -> L35
        Intrinsics.f(r5, "null cannot be cast to non-null type android.content.Context");     // Catch: Throwable -> L35
        Context r6 = (Context) r5;     // Catch: Throwable -> L35
        String r7 = r11.a();     // Catch: Throwable -> L35
        if (r2.h() == false) goto L16;
        com.hiyo.grace.dns.k r8 = h();     // Catch: Throwable -> L35
    L17:
        this.c = com.yy.gslbsdk.c.j(r6, r7, r8, r11.c(), r11.b(), r11.e());     // Catch: Throwable -> L35
        com.yy.gslbsdk.c r9 = this.c;     // Catch: Throwable -> L35
        if (r9 == null) goto L20;
        r9.t(r11.b(), r11.e());     // Catch: Throwable -> L35
    L20:
        com.yy.gslbsdk.c r12 = this.c;     // Catch: Throwable -> L35
        if (r12 == null) goto L23;
        r12.o(new c(this));     // Catch: Throwable -> L35
    L23:
        com.yy.gslbsdk.c r13 = this.c;     // Catch: Throwable -> L35
        if (r13 != null) goto L26;
    L30:
        com.yy.gslbsdk.c r14 = this.c;     // Catch: Throwable -> L35
        if (r14 == null) goto L33;
        r14.p(this);     // Catch: Throwable -> L35
    L33:
        monitor-exit(this);
        return;
    L26:
        if (this.a.config().g() == true) goto L29;
        r1 = 0;
    L29:
        r13.q(r1);     // Catch: Throwable -> L35
        goto L30
    L16:
        r8 = null;
        goto L17
    L6:
        r0 = 4;
    L35:
        th = move-exception;
        throw th;
    }
}
