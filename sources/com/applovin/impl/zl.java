package com.applovin.impl;

import android.app.Activity;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class zl extends xl {
    private final List h;
    private final Activity i;

    public zl(List r3, Activity r4, com.applovin.impl.sdk.k r5) {
        super("TaskAutoInitAdapters", r5, true);
        this.h = r3;
        this.i = r4;
    }

    private /* synthetic */ void a(ke r5) {
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.c.a(this.b, "Auto-initing adapter: " + r5);
    L5:
        this.a.N().a(r5, this.i);
    }

    public static /* synthetic */ void e(zl r0, ke r1) {
        r0.a(r1);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.h.size() > 0) goto L5;
        return;
    L5:
        if (com.applovin.impl.sdk.t.a() == false) goto L12;
        com.applovin.impl.sdk.t r0 = this.c;
        String r1 = this.b;
        StringBuilder r2 = new StringBuilder();
        r2.append("Auto-initing ");
        r2.append(this.h.size());
        r2.append(" adapters");
        if (this.a.n0().c() == false) goto L9;
        String r3 = " in test mode";
    L10:
        r2.append(r3);
        r2.append("...");
        r0.a(r1, r2.toString());
        goto L12
    L9:
        r3 = "";
    L12:
        if (TextUtils.isEmpty(this.a.Q()) == false) goto L15;
        this.a.e("max");
    L18:
        if (this.i != null) goto L20;
        com.applovin.impl.sdk.t.h("AppLovinSdk", "\n**********\nAttempting to init 3rd-party SDKs without an Activity instance.\n**********\n");
    L20:
        Iterator r4 = this.h.iterator();
    L22:
        if (r4.hasNext() == false) goto L26;
        final ke r5 = (ke) r4.next();
        this.a.l0().a(new sb0(this, r5), sm.b.c);
        goto L22
    L26:
        return;
    L15:
        if (this.a.D0() == true) goto L18;
        com.applovin.impl.sdk.t.h("AppLovinSdk", "Auto-initing adapters for non-MAX mediation provider: " + this.a.Q());
        goto L18
    }
}
