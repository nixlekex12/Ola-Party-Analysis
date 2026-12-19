package com.inmobi.media;

import java.lang.ref.WeakReference;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public final class qe {
    public static final int e = 0;
    public static final int f = 0;

    @NotNull
    public static final ThreadFactory g = null;

    @NotNull
    public static final BlockingQueue<Runnable> h = null;

    @Nullable
    public static Executor i;

    @Nullable
    public final l5 a;

    @Nullable
    public final CountDownLatch b;

    @NotNull
    public final ea c;

    @NotNull
    public final WeakReference<pe> d;

    public static final class a implements ThreadFactory {

        @NotNull
        public final AtomicInteger a;

        public a() {
            this.a = new AtomicInteger(1);
        }

        @Override // java.util.concurrent.ThreadFactory
        @NotNull
        public Thread newThread(@NotNull Runnable r5) {
            Intrinsics.checkNotNullParameter(r5, "r");
            return new com.yy.base.taskexecutor.hook.f(r5, Intrinsics.o("VastNetworkTask #", Integer.valueOf(this.a.getAndIncrement())), "\u200bcom.inmobi.media.qe$a", "com.inmobi.media.qe$a#newThread");
        }
    }

    static {
        int r0 = Runtime.getRuntime().availableProcessors();
        e = Math.max(2, Math.min(r0 - 1, 4));
        f = (r0 * 2) + 1;
        g = new a();
        h = new LinkedBlockingQueue(TJ.FLAG_FORCESSE3);
    }

    public qe(@NotNull pe r11, int r12, @Nullable CountDownLatch r13, @Nullable l5 r14) {
        Intrinsics.checkNotNullParameter(r11, "vastMediaFile");
        this.a = null;
        ea r15 = new ea("GET", r11.a(), false, null, null);
        this.c = r15;
        r15.e(false);
        r15.d(false);
        r15.c(false);
        r15.a(r12);
        r15.b(true);
        this.d = new WeakReference(r11);
        this.b = r13;
        com.yy.base.taskexecutor.hook.g r16 = new com.yy.base.taskexecutor.hook.g(e, f, 30, TimeUnit.SECONDS, h, g, "\u200bcom.inmobi.media.qe", "com.inmobi.media.qe#<init>");
        r16.allowCoreThreadTimeOut(true);
        i = r16;
    }

    public static final void a(qe r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        fa r0 = r4.c.b();     // Catch: Exception -> L8
        if (r0.d() == false) goto L6;
        r4.a(r0);     // Catch: Exception -> L8
    L15:
        return;
    L6:
        r4.b(r0);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("qe", "TAG");
        Intrinsics.o("Network request failed with unexpected error: ", e.getMessage());
        Intrinsics.checkNotNullParameter(g4.e, "errorCode");
        l5 r1 = r4.a;
        if (r1 == null) goto L13;
        Intrinsics.checkNotNullExpressionValue("qe", "TAG");
        r1.b("qe", Intrinsics.o("Vast Media Header Request fetch failed:", "Network request failed with unknown error"));
    L13:
        r4.b();
    }

    public final void a() {
        Executor r0 = i;
        if (r0 == null) goto L7;
        r0.execute(new pj(this));
        return;
    }

    public final void a(fa r4) {
        l5 r0 = this.a;
        if (r0 == null) goto L10;
        Intrinsics.checkNotNullExpressionValue("qe", "TAG");
        ca r5 = r4.c;
        if (r5 != null) goto L8;
        String r6 = null;
    L9:
        r0.b("qe", Intrinsics.o("Vast Media Header Request fetch failed:", r6));
        goto L10
    L8:
        r6 = r5.b;
    L10:
        b();
    }

    public final void b() {
        CountDownLatch r0 = this.b;
        if (r0 == null) goto L7;
        r0.countDown();
        return;
    }

    public final void b(fa r8) {
        l5 r2 = this.a;     // Catch: Throwable -> L11 Exception -> L13
        if (r2 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("qe", "TAG");     // Catch: Throwable -> L11 Exception -> L13
        r2.a("qe", "onNetworkTaskSucceeded");     // Catch: Throwable -> L11 Exception -> L13
    L7:
        pe r3 = this.d.get();     // Catch: Throwable -> L11 Exception -> L13
        if (r3 == null) goto L10;
        r3.c = (((double) r8.d) * 1.0d) / ((double) 1048576);     // Catch: Throwable -> L11 Exception -> L13
    L10:
        b();
        return;
    L13:
        e = move-exception;
        l5 r4 = this.a;     // Catch: Throwable -> L11
        if (r4 == null) goto L18;
        Intrinsics.checkNotNullExpressionValue("qe", "TAG");     // Catch: Throwable -> L11
        r4.b("qe", Intrinsics.o("Handling Vast Media Header Request success encountered an unexpected error: ", e.getMessage()));     // Catch: Throwable -> L11
    L18:
        w5.a.a(new g2(e));     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        b();
        throw th;
    }
}
