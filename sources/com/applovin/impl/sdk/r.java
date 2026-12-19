package com.applovin.impl.sdk;

import com.applovin.impl.kn;
import com.applovin.impl.qe;
import com.applovin.impl.sm;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {
    private static boolean a;

    public static void a() {
        a = true;
    }

    private static /* synthetic */ void a(k r2) {
        if (a == false) goto L5;
        return;
    L5:
        r2.B().a(o.b.l, "no_ads_loaded");
    }

    public static void b(final k r6) {
        Long r0 = (Long) r6.a(qe.H7);
        if (r0.longValue() > 0) goto L5;
        return;
    L5:
        r6.l0().a(new kn(r6, true, "submitIntegrationErrorReport", new w1(r6)), sm.b.f, TimeUnit.SECONDS.toMillis(r0.longValue()));
    }

    public static /* synthetic */ void c(k r0) {
        a(r0);
    }
}
