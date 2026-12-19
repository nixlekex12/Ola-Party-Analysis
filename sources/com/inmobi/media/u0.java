package com.inmobi.media;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.util.Log;
import androidx.annotation.RequiresApi;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@RequiresApi
public final class u0 extends s3 {

    @NotNull
    public final Context b;
    public final long c;
    public final int d;

    @NotNull
    public ActivityManager e;

    @NotNull
    public final t6 f;

    public u0(@NotNull Context r2, @NotNull s3.a r3, long r4, int r6) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "listener");
        super(r3);
        this.b = r2;
        this.c = r4;
        this.d = r6;
        Object r5 = r2.getSystemService("activity");
        if (r5 == null) goto L7;
        this.e = (ActivityManager) r5;
        this.f = t6.b.a(r2, "appClose");
        return;
    L7:
        throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
    }

    public static final void a(final u0 r12) {
        Intrinsics.checkNotNullParameter(r12, "this$0");
        List r0 = androidx.work.impl.utils.c.a(r12.e, r12.b.getPackageName(), 0, 10);
        Intrinsics.checkNotNullExpressionValue(r0, "activityManager.getHisto…ackageName, PID, MAX_NUM)");
        long r3 = r12.f.a("exitReasonTimestamp", 0);
        Iterator r1 = r0.iterator();
        long r5 = r3;
    L4:
        if (r1.hasNext() == false) goto L10;
        final ApplicationExitInfo r2 = (ApplicationExitInfo) r1.next();
        if (hk.a(r2) <= r3) goto L4;
        long r7 = r12.c;
        Runnable r9 = new kk(r12, r2);
        ScheduledExecutorService r10 = me.a;
        Intrinsics.checkNotNullParameter(r9, "runnable");
        me.a.schedule(r9, r7, TimeUnit.MILLISECONDS);
        if (hk.a(r2) <= r5) goto L4;
        r5 = hk.a(r2);
        goto L4
    L10:
        r12.f.b("exitReasonTimestamp", r5);
    }

    public static final void a(u0 r17, ApplicationExitInfo r18) {
        Intrinsics.checkNotNullParameter(r17, "this$0");
        s3.a r1 = r17.a;
        int r3 = androidx.work.impl.utils.d.a(r18);
        String r4 = ik.a(r18);
        InputStream r5 = jk.a(r18);
        int r0 = r17.d;
        Intrinsics.checkNotNullParameter("\"main\"", "startMarker");
        Intrinsics.checkNotNullParameter("ZygoteInit.java", "endMarker");
        StringBuilder r8 = new StringBuilder();
        StringBuilder r9 = new StringBuilder();
        if (r5 != null) goto L52;
        boolean r10 = true;
    L42:
        if (r8.length() == 0) goto L45;
        r10 = false;
    L45:
        if (r10 == false) goto L47;
        String r2 = r9.toString();
        String r6 = "stackTrace.toString()";
    L48:
        Intrinsics.checkNotNullExpressionValue(r2, r6);
        r1.a(new v0(r3, r4, r2));
        return;
    L47:
        r2 = r8.toString();
        r6 = "mainStackTrace.toString()";
        goto L48
    L52:
        BufferedReader r12 = new BufferedReader(new InputStreamReader(r5));     // Catch: IOException -> L37
        int r7 = r0;
        boolean r13 = false;
    L50:
        String r14 = r12.readLine();     // Catch: Throwable -> L34
        if (r14 == null) goto L30;
        if (r0 <= 0) goto L12;
        if (r13 == true) goto L12;
        r9.append(r14);     // Catch: Throwable -> L34
        r9.append("\n");     // Catch: Throwable -> L34
        r0 = r0 - 1;     // Catch: Throwable -> L34
    L12:
        int r19 = r0;
        boolean r16 = r13;
        if (kotlin.text.h.P(r14, "\"main\"", false, 2, null) != true) goto L15;
        boolean r11 = true;
    L16:
        if (r11 == false) goto L18;
        kotlin.text.h.j(r9);     // Catch: Throwable -> L34
        r13 = true;
    L19:
        if (r13 == false) goto L22;
        r7 = r7 - 1;     // Catch: Throwable -> L34
        r8.append(r14);     // Catch: Throwable -> L34
        r8.append("\n");     // Catch: Throwable -> L34
    L22:
        r10 = true;
        if (kotlin.text.h.U(r14, "ZygoteInit.java", false, 2, null) != true) goto L25;
        boolean r15 = true;
    L26:
        if (r15 == true) goto L31;
        if (r7 <= 0) goto L31;
        r0 = r19;
    L31:
        r12.close();     // Catch: IOException -> L32
        goto L42
    L25:
        r15 = false;
        goto L26
    L18:
        r13 = r16;
        goto L19
    L15:
        r11 = false;
        goto L16
    L30:
        r10 = true;
        goto L31
    L34:
        th = move-exception;
        r12.close();     // Catch: IOException -> L32
        throw th;     // Catch: IOException -> L32
    L32:
        e = e;
    L39:
        Log.e("CommonExt", "Error reading from input stream", e);
    L37:
        e = e;
        r10 = true;
        goto L39
    }

    @Override // com.inmobi.media.s3
    public void a() {
        me.a(new lk(this));
    }

    @Override // com.inmobi.media.s3
    public void b() {
    }
}
