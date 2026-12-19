package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class xp {
    private final com.applovin.impl.sdk.k a;
    private String b;
    private final String c;
    private final String d;

    public xp(com.applovin.impl.sdk.k r4) {
        this.a = r4;
        String r0 = (String) sj.a(qj.h, null, com.applovin.impl.sdk.k.k());
        this.c = a(qj.i, r0);
        String r5 = (String) r4.a(oj.g);
        this.d = a(qj.j, r5);
        a(d());
    }

    private String a(qj r3, String r4) {
        String r0 = (String) sj.a(r3, null, com.applovin.impl.sdk.k.k());
        if (StringUtils.isValidString(r0) == false) goto L6;
        return r0;
    L6:
        if (StringUtils.isValidString(r4) == true) goto L9;
        r4 = UUID.randomUUID().toString().toLowerCase(Locale.US);
    L9:
        sj.b(r3, r4, com.applovin.impl.sdk.k.k());
        return r4;
    }

    public static String a(com.applovin.impl.sdk.k r5) {
        qj r0 = qj.k;
        String r1 = (String) r5.a(r0);
        if (TextUtils.isEmpty(r1) == false) goto L6;
        String r2 = String.valueOf(((int) (Math.random() * 100.0d)) + 1);
        r5.b(r0, r2);
        return r2;
    L6:
        return r1;
    }

    private String d() {
        if (((Boolean) this.a.a(oj.T3)).booleanValue() == true) goto L5;
        this.a.c(qj.g);
    L5:
        String r0 = (String) this.a.a(qj.g);
        if (StringUtils.isValidString(r0) == false) goto L11;
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L10;
        this.a.L().a("AppLovinSdk", "Using identifier (" + r0 + ") from previous session");
    L10:
        return r0;
    L11:
        return null;
    }

    public String a() {
        return this.d;
    }

    public void a(String r3) {
        if (((Boolean) this.a.a(oj.T3)).booleanValue() == false) goto L5;
        this.a.b(qj.g, r3);
    L5:
        this.b = r3;
        this.a.o().b(r3, a());
    }

    public String b() {
        return this.c;
    }

    public String c() {
        return this.b;
    }
}
