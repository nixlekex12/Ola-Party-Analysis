package com.applovin.impl;

import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdLoadListener;

/* JADX INFO: loaded from: classes.dex */
class in extends xl {
    private final fq h;
    private final AppLovinAdLoadListener i;

    class a extends en {
        final /* synthetic */ in n;

        a(in r1, com.applovin.impl.sdk.network.a r2, com.applovin.impl.sdk.k r3) {
            this.n = r1;
            super(r2, r3);
        }

        public void a(String r2, int r3, String r4, fs r5) {
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            this.c.b(this.b, "Unable to resolve VAST wrapper. Server returned " + r3);
        L5:
            in.a(this.n, r3);
        }

        @Override // com.applovin.impl.en, com.applovin.impl.b4.e
        public /* bridge */ /* synthetic */ void a(String r1, int r2, String r3, Object r4) {
            a(r1, r2, r3, (fs) r4);
        }

        public void a(String r2, fs r3, int r4) {
            bn r5 = bn.a(r3, in.a(this.n), in.b(this.n), this.n.a);
            this.a.l0().a(r5);
        }

        @Override // com.applovin.impl.en, com.applovin.impl.b4.e
        public /* bridge */ /* synthetic */ void a(String r1, Object r2, int r3) {
            a(r1, (fs) r2, r3);
        }
    }

    in(fq r2, AppLovinAdLoadListener r3, com.applovin.impl.sdk.k r4) {
        super("TaskResolveVastWrapper", r4);
        this.i = r3;
        this.h = r2;
    }

    static /* synthetic */ fq a(in r0) {
        return r0.h;
    }

    private void a(int r5) {
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.c.b(this.b, "Failed to resolve VAST wrapper due to error code " + r5);
    L6:
        if (r5 != (-1009)) goto L11;
        AppLovinAdLoadListener r0 = this.i;
        if (r0 == null) goto L16;
        r0.failedToReceiveAd(r5);
        return;
    L16:
        return;
    L11:
        if (r5 != (-1001)) goto L13;
        gq r1 = gq.i;
    L14:
        nq.a(this.h, this.i, r1, r5, this.a);
        return;
    L13:
        r1 = gq.h;
        goto L14
    }

    static /* synthetic */ void a(in r0, int r1) {
        r0.a(r1);
    }

    static /* synthetic */ AppLovinAdLoadListener b(in r0) {
        return r0.i;
    }

    @Override // java.lang.Runnable
    public void run() {
        String r0 = nq.a(this.h);
        if (StringUtils.isValidString(r0) == false) goto L14;
        if (com.applovin.impl.sdk.t.a() == false) goto L18;
        this.c.a(this.b, "Resolving VAST ad with depth " + this.h.d() + " at " + r0);
    L18:
        this.a.l0().a(new a(this, com.applovin.impl.sdk.network.a.a(this.a).b(r0).c("GET").a(fs.f).a(((Integer) this.a.a(oj.U4)).intValue()).c(((Integer) this.a.a(oj.V4)).intValue()).a(false).a(), this.a));     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        if (com.applovin.impl.sdk.t.a() == false) goto L16;
        this.c.a(this.b, "Unable to resolve VAST wrapper", th);
    L16:
        a(-1);
        return;
    L14:
        if (com.applovin.impl.sdk.t.a() == false) goto L16;
        this.c.b(this.b, "Resolving VAST failed. Could not find resolution URL");
        goto L16
    }
}
