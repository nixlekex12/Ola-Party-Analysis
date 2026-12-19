package com.applovin.impl;

import com.yy.appbase.unifyconfig.config.ChangedBindAccount;

/* JADX INFO: loaded from: classes.dex */
public class u6 {
    private final long a;
    private final Object b;
    private String c;
    private String d;

    public u6(Object r1, long r2) {
        this.b = r1;
        this.a = r2;
        if ((r1 instanceof com.applovin.impl.sdk.ad.b) == false) goto L10;
        com.applovin.impl.sdk.ad.b r3 = (com.applovin.impl.sdk.ad.b) r1;
        if (r3.getAdZone().d() == null) goto L7;
        String r4 = r3.getAdZone().d().getLabel();
    L8:
        this.c = r4;
        String r5 = "AppLovin";
    L12:
        this.d = r5;
        return;
    L7:
        r4 = null;
        goto L8
    L10:
        if ((r1 instanceof be) == false) goto L14;
        be r6 = (be) r1;
        this.c = r6.getFormat().getLabel();
        r5 = r6.getNetworkName();
        goto L12
    }

    public Object a() {
        return this.b;
    }

    public long b() {
        return this.a;
    }

    public String c() {
        String r0 = this.c;
        if (r0 != null) goto L7;
        return ChangedBindAccount.PayPlatform.UNKNOWN;
    L7:
        return r0;
    }

    public String d() {
        String r0 = this.d;
        if (r0 != null) goto L7;
        return ChangedBindAccount.PayPlatform.UNKNOWN;
    L7:
        return r0;
    }
}
