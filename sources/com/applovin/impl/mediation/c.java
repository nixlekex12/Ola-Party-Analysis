package com.applovin.impl.mediation;

import com.applovin.impl.de;
import com.applovin.impl.w1;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private final com.applovin.impl.sdk.k a;
    private final com.applovin.impl.sdk.t b;
    private final a c;
    private w1 d;

    public interface a {
        void a(de r1);
    }

    c(com.applovin.impl.sdk.k r1, a r2) {
        this.a = r1;
        this.b = r1.L();
        this.c = r2;
    }

    private /* synthetic */ void a(de r4) {
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.b.a("AdHiddenCallbackTimeoutManager", "Timing out...");
    L5:
        this.c.a(r4);
    }

    public static /* synthetic */ void a(c r0, de r1) {
        r0.a(r1);
    }

    public void a() {
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.b.a("AdHiddenCallbackTimeoutManager", "Cancelling timeout");
    L5:
        w1 r0 = this.d;
        if (r0 == null) goto L9;
        r0.a();
        this.d = null;
        return;
    }

    public void a(final de r4, long r5) {
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.b.a("AdHiddenCallbackTimeoutManager", "Scheduling in " + r5 + "ms...");
    L5:
        this.d = w1.a(r5, this.a, new m(this, r4));
    }
}
