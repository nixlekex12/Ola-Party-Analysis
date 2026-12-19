package com.inmobi.media;

import androidx.annotation.WorkerThread;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class r7 {

    @NotNull
    public static final a a = null;

    @NotNull
    public static final ScheduledExecutorService b = null;
    public static final ExecutorService c = null;

    @NotNull
    public static Semaphore d;

    @NotNull
    public static final AtomicBoolean e = null;

    public static final class a {
        public a() {
        }

        public static final void b(h7 r10, long r11, int r13) {
            Intrinsics.checkNotNullParameter(r10, "$dao");
            r10.getClass();
            Iterator r12 = u1.a(r10, "id NOT IN (SELECT id FROM ( SELECT id FROM logs_v2 WHERE saveTimestamp > " + r11 + " ORDER BY saveTimestamp DESC LIMIT " + r13 + ") AS foo);", null, null, null, null, null, 62, null).iterator();
        L4:
            if (r12.hasNext() == false) goto L9;
            g7 r14 = (g7) r12.next();
            if (r14 == null) goto L4;
            s7.a(r14.a);
            r10.a(r14);
            goto L4
        L9:
            r7.e.set(false);
        }

        @WorkerThread
        @NotNull
        public final Object a(@NotNull Function0<Unit> r3) {
            Intrinsics.checkNotNullParameter(r3, "run");
            Result.a r0 = Result.Companion;     // Catch: Throwable -> L13
            r7.d.acquire();     // Catch: Throwable -> L6 Exception -> L8
            r3.invoke();     // Catch: Throwable -> L6 Exception -> L8
        L10:
            r7.d.release();     // Catch: Throwable -> L13
        L21:
            return Result.m826constructorimpl(Unit.a);
        L6:
            th = move-exception;
            r7.d.release();     // Catch: Throwable -> L13
            throw th;     // Catch: Throwable -> L13
        L8:
            e = move-exception;
            w5.a.a(new g2(e));     // Catch: Throwable -> L6
        L13:
            th = move-exception;
            Result.a r1 = Result.Companion;
            return Result.m826constructorimpl(kotlin.n.a(th));
        }

        public final void a(@NotNull final h7 r3, final long r4, final int r6) {
            Intrinsics.checkNotNullParameter(r3, "dao");
            if (r7.e.getAndSet(true) == true) goto L6;
            Runnable r0 = new wj(r3, r4, r6);
            ScheduledExecutorService r5 = me.a;
            Intrinsics.checkNotNullParameter(r0, "runnable");
            me.a.schedule(r0, 10000, TimeUnit.MILLISECONDS);
            return;
        }

        public final void a(@NotNull Runnable r2) {
            Intrinsics.checkNotNullParameter(r2, "runnable");
            r7.b.submit(r2);
        }
    }

    static {
        a = new a();
        ScheduledExecutorService r0 = com.yy.base.taskexecutor.hook.a.g(5, new q5("Log", true), "\u200bcom.inmobi.media.r7", "com.inmobi.media.r7#<clinit>");
        Intrinsics.checkNotNullExpressionValue(r0, "newScheduledThreadPool(P…tical in nature\n        )");
        b = r0;
        c = com.yy.base.taskexecutor.hook.a.i(new q5("LogSingle", true), "\u200bcom.inmobi.media.r7", "com.inmobi.media.r7#<clinit>");
        d = new Semaphore(1);
        e = new AtomicBoolean(false);
    }
}
