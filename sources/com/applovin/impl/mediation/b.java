package com.applovin.impl.mediation;

import com.applovin.impl.bc;
import com.applovin.impl.de;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: classes.dex */
public class b implements a.InterfaceC0127a, c.a {
    private final com.applovin.impl.sdk.k a;
    private final a b;
    private final c c;

    public b(com.applovin.impl.sdk.k r2) {
        this.a = r2;
        this.b = new a(r2);
        this.c = new c(r2, this);
    }

    public static /* synthetic */ void a(b r0, de r1) {
        r0.c(r1);
    }

    private /* synthetic */ void c(de r1) {
        d(r1);
    }

    private void d(de r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.v().compareAndSet(false, true) == false) goto L8;
        bc.e(r4.z().c(), r4);
        return;
    }

    public void a() {
        this.c.a();
        this.b.a();
    }

    @Override // com.applovin.impl.mediation.c.a
    public void a(de r1) {
        d(r1);
    }

    @Override // com.applovin.impl.mediation.a.InterfaceC0127a
    public void b(final de r4) {
        long r0 = r4.f0();
        AppLovinSdkUtils.runOnUiThreadDelayed(new l(this, r4), r0);
    }

    public void e(de r6) {
        long r0 = r6.g0();
        if (r0 < 0) goto L5;
        this.c.a(r6, r0);
    L5:
        boolean r1 = Boolean.parseBoolean(this.a.g0().getExtraParameters().get("should_schedule_ad_hidden_on_ad_destroy"));
        if (r6.p0() == false) goto L8;
    L10:
        this.b.a(r1);
        this.b.a(r6, this);
        return;
    L8:
        if (r6.q0() == true) goto L10;
        if (r1 == true) goto L10;
    }
}
