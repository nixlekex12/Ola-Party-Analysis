package com.inmobi.media;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class wd {

    @NotNull
    public static final wd a = null;

    static {
        a = new wd();
    }

    public wd() {
    }

    public static final void a(long r3) {
        fd.a("AdGetSignalsSucceeded", kotlin.collections.j0.j(new Pair[]{kotlin.o.a("latency", Long.valueOf(System.currentTimeMillis() - r3)), kotlin.o.a("networkType", u3.q()), kotlin.o.a("plType", "AB")}), null, 4);
    }

    public static final void a(long r4, int r6) {
        fd.a("AdGetSignalsFailed", kotlin.collections.j0.j(new Pair[]{kotlin.o.a("latency", Long.valueOf(System.currentTimeMillis() - r4)), kotlin.o.a("networkType", u3.q()), kotlin.o.a("errorCode", Integer.valueOf(r6)), kotlin.o.a("plType", "AB")}), null, 4);
    }

    public static final void b() {
        fd.a("AdGetSignalsCalled", kotlin.collections.j0.j(new Pair[]{kotlin.o.a("networkType", u3.q()), kotlin.o.a("plType", "AB")}), null, 4);
    }

    public final void a() {
        vc.a(new fm());
    }

    public final void a(final int r4, final long r5, l5 r7) {
        if (r7 == null) goto L5;
        Intrinsics.checkNotNullExpressionValue("com.inmobi.media.wd", "LOG_TAG");
        ((m5) r7).a("com.inmobi.media.wd", "submitAdGetSignalsFailed - errorCode - " + r4 + ", startTime - " + r5);
    L5:
        vc.a(new gm(r5, r4));
        if (r7 == null) goto L10;
        ((m5) r7).a();
        return;
    }

    public final void a(final long r4, l5 r6) {
        if (r6 == null) goto L5;
        Intrinsics.checkNotNullExpressionValue("com.inmobi.media.wd", "LOG_TAG");
        m5 r2 = (m5) r6;
        r2.a("com.inmobi.media.wd", Intrinsics.o("submitAdGetSignalsSucceeded - startTime - ", Long.valueOf(r4)));
    L5:
        vc.a(new em(r4));
        if (r6 == null) goto L10;
        ((m5) r6).a();
        return;
    }
}
