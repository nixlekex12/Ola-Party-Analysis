package com.yy.hiyo.wallet.base.bean;

import com.yy.socialplatformbase.data.AdPlatform;

/* JADX INFO: loaded from: classes9.dex */
public class a {
    private String a;
    private int b;
    private int c;
    private String d;

    public a(String r1, int r2, int r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public static a a(a r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        a r0 = new a(r4.a, r4.b, r4.c);
        r0.j(r4.d);
        return r0;
    }

    public int b() {
        return this.b;
    }

    public AdPlatform c() {
        int r0 = this.c;
        if (r0 == 5) goto L28;
        if (r0 == 6) goto L26;
        if (r0 == 31) goto L24;
        if (r0 == 41) goto L22;
        switch(r0) {
            case 101: goto L20;
            case 102: goto L18;
            case 103: goto L16;
            case 104: goto L14;
            default: goto L12;
        };
    L12:
        return AdPlatform.unknown;
    L14:
        return AdPlatform.liffoff;
    L16:
        return AdPlatform.tradplus;
    L18:
        return AdPlatform.unity;
    L20:
        return AdPlatform.vungle;
    L22:
        return AdPlatform.topon;
    L24:
        return AdPlatform.pangle;
    L26:
        return AdPlatform.google;
    L28:
        return AdPlatform.facebook;
    }

    public int d() {
        return this.c;
    }

    public String e() {
        return this.a;
    }

    public String f() {
        return this.d;
    }

    public void g(int r1) {
        this.b = r1;
    }

    public void h(int r1) {
        this.c = r1;
    }

    public void i(String r1) {
        this.a = r1;
    }

    public void j(String r1) {
        this.d = r1;
    }

    public String toString() {
        return "AdConfigBean{placementId='" + this.a + "', adContentType=" + this.b + ", adPlatformId=" + this.c + ", sceneId=" + this.d + '}';
    }
}
