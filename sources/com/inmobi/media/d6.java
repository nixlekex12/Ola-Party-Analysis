package com.inmobi.media;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class d6 {
    public final long a;

    public d6(long r1) {
        this.a = r1;
    }

    public static final void a(d6 r19, long r20, String r22, int r23, String r24) {
        Intrinsics.checkNotNullParameter(r19, "this$0");
        Intrinsics.checkNotNullParameter(r22, "$message");
        Intrinsics.checkNotNullParameter(r24, "$exitData");
        ArrayList r0 = new ArrayList();
        n5 r6 = n5.a;
        ArrayList r7 = new ArrayList();
        b6 r8 = new b6();
        ArrayList r9 = new ArrayList();
        h7 r10 = nc.a.e();
        s7.a(u1.a(r10, "hasLoggerFinished=0", null, null, null, null, Integer.valueOf(u1.b(r10, null, null, null, null, null, null, 63, null)), 30, null), new a6(r8, r9));
        s7.a(r9, new o5(r7));
        r0.addAll(r7);
        Iterator r11 = r0.iterator();
        Intrinsics.checkNotNullExpressionValue(r11, "incompleteLoggers.iterator()");
    L4:
        if (r11.hasNext() == false) goto L27;
        Object r1 = r11.next();
        Intrinsics.checkNotNullExpressionValue(r1, "iterator.next()");
        e6 r2 = (e6) r1;
        r19.getClass();
        if (r20 >= r2.b()) goto L8;
    L10:
        boolean r12 = false;
    L11:
        if (r12 == false) goto L4;
        r2.a("IncompleteLogFinalizer", "Message - " + r22 + ", Reason - " + r23 + ", Timestamp - " + r20 + ", Data - " + r24);
        r2.a("IncompleteLogFinalizer", "exitReason", String.valueOf(r23));
        Throwable r13 = Result.m829exceptionOrNullimpl(r2.a("IncompleteLogFinalizer"));
        if (r13 == null) goto L4;
        g2 r14 = new g2(r13);     // Catch: Throwable -> L24
        w5 r15 = w5.a;     // Catch: Throwable -> L24
        r15.a(r14);     // Catch: Throwable -> L24
        Object r3 = r2.a();     // Catch: Throwable -> L24
        Throwable r16 = Result.m829exceptionOrNullimpl(r3);     // Catch: Throwable -> L24
        if (r16 == null) goto L22;
        r15.a(new g2(r16));     // Catch: Throwable -> L20
        r3 = Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        Result.a r17 = Result.Companion;     // Catch: Throwable -> L24
        r3 = Result.m826constructorimpl(kotlin.n.a(th));     // Catch: Throwable -> L24
    L22:
        Result.m826constructorimpl(Result.m825boximpl(r3));     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        Result.a r18 = Result.Companion;
        Result.m826constructorimpl(kotlin.n.a(th));
        goto L4
    L8:
        if ((r20 - r2.b()) > r19.a) goto L10;
        r12 = true;
        goto L11
    }

    public final void a(@NotNull final String r10, @NotNull final String r11, final int r12, final long r13) {
        Intrinsics.checkNotNullParameter(r10, CrashHianalyticsData.MESSAGE);
        Intrinsics.checkNotNullParameter(r11, "exitData");
        r7.a.a(new dg(this, r13, r10, r12, r11));
    }
}
