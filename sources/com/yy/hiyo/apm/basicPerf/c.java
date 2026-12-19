package com.yy.hiyo.apm.basicPerf;

import android.content.Context;
import android.os.Handler;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.hiyo.apm.basicPerf.memory.DiffRamInfo;
import com.yy.hiyo.apm.basicPerf.memory.RamInfo;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class c {

    @NotNull
    public static final c a = null;

    @Nullable
    private static RamInfo b;

    @Nullable
    private static RamInfo c;

    @Nullable
    private static Float d;

    @Nullable
    private static d e;

    @Nullable
    private static String f;

    @Nullable
    private static Handler g;

    @Nullable
    private static com.yy.hiyo.apm.basicPerf.cpu.a h;

    @NotNull
    private static final Runnable i = null;

    @NotNull
    private static final Runnable j = null;

    static {
        a = new c();
        i = new a();
        j = new b();
    }

    private c() {
    }

    public static /* synthetic */ void a() {
        c();
    }

    public static /* synthetic */ void b() {
        d();
    }

    private static final void c() {
        com.yy.hiyo.apm.basicPerf.memory.a r0 = com.yy.hiyo.apm.basicPerf.memory.a.a;     // Catch: Exception -> L6
        Context r1 = g.b;     // Catch: Exception -> L6
        Intrinsics.checkNotNullExpressionValue(r1, "sApplicationContext");     // Catch: Exception -> L6
        b = r0.b(r1);     // Catch: Exception -> L6
        com.yy.hiyo.apm.basicPerf.cpu.a r2 = h;     // Catch: Exception -> L6
        if (r2 == null) goto L11;
        r2.d();     // Catch: Exception -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        m.e("BasicPerfTracer", e);
    }

    private static final void d() {
        com.yy.hiyo.apm.basicPerf.memory.a r0 = com.yy.hiyo.apm.basicPerf.memory.a.a;     // Catch: Throwable -> L19 Exception -> L21
        Context r1 = g.b;     // Catch: Throwable -> L19 Exception -> L21
        Intrinsics.checkNotNullExpressionValue(r1, "sApplicationContext");     // Catch: Throwable -> L19 Exception -> L21
        c = r0.b(r1);     // Catch: Throwable -> L19 Exception -> L21
        DiffRamInfo r2 = new DiffRamInfo();     // Catch: Throwable -> L19 Exception -> L21
        RamInfo r3 = c;     // Catch: Throwable -> L19 Exception -> L21
        if (r3 == null) goto L9;
        RamInfo r4 = b;     // Catch: Throwable -> L19 Exception -> L21
        if (r4 == null) goto L7;
        long r5 = r4.getAvailMemKb() - r3.getAvailMemKb();     // Catch: Throwable -> L19 Exception -> L21
    L8:
        r2.setConsumeMemKb(r5);     // Catch: Throwable -> L19 Exception -> L21
        r2.setLowMemory(r3.isLowMemory());     // Catch: Throwable -> L19 Exception -> L21
        r2.setTotalMemKb(r3.getTotalMemKb());     // Catch: Throwable -> L19 Exception -> L21
        r2.setLowMemThresholdKb(r3.getLowMemThresholdKb());     // Catch: Throwable -> L19 Exception -> L21
        goto L9
    L7:
        r5 = 0;
    L9:
        com.yy.hiyo.apm.basicPerf.cpu.a r6 = h;     // Catch: Throwable -> L19 Exception -> L21
        if (r6 == null) goto L12;
        Float r7 = Float.valueOf(r6.d());     // Catch: Throwable -> L19 Exception -> L21
    L13:
        d = r7;     // Catch: Throwable -> L19 Exception -> L21
        if (r7 == null) goto L23;
        float r8 = r7.floatValue();     // Catch: Throwable -> L19 Exception -> L21
        d r9 = e;     // Catch: Throwable -> L19 Exception -> L21
        if (r9 == null) goto L23;
        String r10 = f;     // Catch: Throwable -> L19 Exception -> L21
        Intrinsics.e(r10);     // Catch: Throwable -> L19 Exception -> L21
        r9.a(r10, r8, r2);     // Catch: Throwable -> L19 Exception -> L21
    L23:
        a.e();
        return;
    L12:
        r7 = null;
    L19:
        th = move-exception;
        a.e();
        throw th;
    L21:
        e = move-exception;
        m.e("BasicPerfTracer", e);     // Catch: Throwable -> L19
        goto L23
    }

    private final void e() {
        Handler r0 = g;
        if (r0 == null) goto L5;
        r0.removeCallbacks(j);
    L5:
        Handler r1 = g;
        if (r1 == null) goto L8;
        r1.removeCallbacks(i);
    L8:
        f = null;
        d = Float.valueOf(0.0f);
        b = null;
        c = null;
        com.yy.hiyo.apm.basicPerf.cpu.a r2 = h;
        if (r2 == null) goto L12;
        r2.e();
        return;
    }

    public final void f(@Nullable d r1) {
        e = r1;
    }
}
