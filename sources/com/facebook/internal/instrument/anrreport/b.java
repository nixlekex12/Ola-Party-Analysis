package com.facebook.internal.instrument.anrreport;

import android.app.ActivityManager;
import android.os.Looper;
import android.os.Process;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import com.facebook.internal.instrument.InstrumentData;
import com.facebook.internal.instrument.j;
import com.facebook.w;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class b {

    @NotNull
    public static final b a = null;
    private static final int b = 0;
    private static final ScheduledExecutorService c = null;

    @Nullable
    private static String d;

    @NotNull
    private static final Runnable e = null;

    static {
        a = new b();
        b = Process.myUid();
        c = com.yy.base.taskexecutor.hook.a.j("\u200bcom.facebook.internal.instrument.anrreport.ANRDetector", "com.facebook.internal.instrument.anrreport.ANRDetector#<clinit>");
        d = "";
        e = new a();
    }

    private b() {
    }

    public static /* synthetic */ void a() {
        b();
    }

    private static final void b() {
        if (com.facebook.internal.instrument.crashshield.a.d(b.class) == false) goto L14;
        return;
    L14:
        Object r1 = w.l().getSystemService("activity");     // Catch: Throwable -> L10 Exception -> L13
        if (r1 == null) goto L9;
        c((ActivityManager) r1);     // Catch: Throwable -> L10 Exception -> L13
        return;
    L9:
        throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");     // Catch: Throwable -> L10 Exception -> L13
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, b.class);
        return;
    }

    @JvmStatic
    @VisibleForTesting
    public static final void c(@Nullable ActivityManager r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(b.class) == false) goto L5;
        return;
    L5:
        if (r5 == null) goto L42;
        List<ActivityManager.ProcessErrorStateInfo> r6 = r5.getProcessesInErrorState();     // Catch: Throwable -> L25
        if (r6 == null) goto L24;
        Iterator<T> r7 = r6.iterator();     // Catch: Throwable -> L25
    L12:
        if (r7.hasNext() == false) goto L43;
        ActivityManager.ProcessErrorStateInfo r1 = (ActivityManager.ProcessErrorStateInfo) r7.next();     // Catch: Throwable -> L25
        if (r1.condition != 2) goto L12;
        if (r1.uid != b) goto L12;
        Thread r2 = Looper.getMainLooper().getThread();     // Catch: Throwable -> L25
        Intrinsics.checkNotNullExpressionValue(r2, "getMainLooper().thread");     // Catch: Throwable -> L25
        String r3 = j.g(r2);     // Catch: Throwable -> L25
        if (Intrinsics.c(r3, d) == true) goto L12;
        if (j.k(r2) == false) goto L12;
        d = r3;     // Catch: Throwable -> L25
        InstrumentData.a r4 = InstrumentData.a.a;     // Catch: Throwable -> L25
        InstrumentData.a.a(r1.shortMsg, r3).g();     // Catch: Throwable -> L25
        goto L12
    L43:
        return;
    L24:
        return;
    L25:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, b.class);
        return;
    }

    @JvmStatic
    @VisibleForTesting
    public static final void d() {
        if (com.facebook.internal.instrument.crashshield.a.d(b.class) == false) goto L10;
        return;
    L10:
        c.scheduleWithFixedDelay(e, 0, 500, TimeUnit.MILLISECONDS);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, b.class);
    }
}
