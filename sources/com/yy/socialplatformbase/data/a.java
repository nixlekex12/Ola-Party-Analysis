package com.yy.socialplatformbase.data;

import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.s1;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    private final String a;
    private final Object b;
    public String c;
    public boolean d;
    public String e;
    public String f;
    public String g;
    public int h;
    public String i;
    public String j;
    public int k;
    public long l;
    private volatile boolean m;
    private volatile Runnable n;
    private final long o;
    private int p;
    private int q;
    public int r;
    private int s;

    public a(String r3, Object r4) {
        this.o = s1.l();
        this.a = r3;
        this.b = r4;
    }

    public void a(Runnable r2) {
        if (this.m == false) goto L5;
        this.n = r2;
        return;
    L5:
        r2.run();
    }

    public int b() {
        return this.q;
    }

    public int c() {
        return this.p;
    }

    public int d() {
        return this.h;
    }

    public long e() {
        return this.o;
    }

    public Object f() {
        return this.b;
    }

    public String g() {
        return this.a;
    }

    public int h() {
        return this.s;
    }

    public boolean i() {
        return this.m;
    }

    public void j(int r1) {
        this.q = r1;
    }

    public void k(int r4) {
        m.l("AdEntity", "setAdPlatformId: %s, placementId %s, nativeAdObject %s", new Object[]{Integer.valueOf(r4), this.a, this.b});
        this.p = r4;
    }

    public void l(boolean r1) {
        this.m = r1;
        if (r1 == true) goto L5;
        return;
    L5:
        if (this.n == null) goto L9;
        this.n.run();
        this.n = null;
        return;
    }

    public void m(int r1) {
        this.s = r1;
    }

    public void n(boolean r2) {
        if (this.n == null) goto L10;
        this.m = false;
        if (r2 == false) goto L7;
        u.W(this.n);
    L8:
        this.n = null;
        return;
    L7:
        this.n.run();
        goto L8
    }

    public String toString() {
        return "AdEntity{placementId='" + this.a + "', nativeAdObject=" + this.b + ", adCallToActionText='" + this.c + "', hasCallToAction=" + this.d + ", advertiserName='" + this.e + "', adSocialContext='" + this.f + "', sponsoredTranslationText='" + this.g + "', biddingType=" + this.h + ", sourceName='" + this.i + "', mediationGroupName='" + this.j + "', precision=" + this.k + ", adRevenue=" + this.l + ", needDelayReport=" + this.m + ", adPlatformId=" + this.p + '}';
    }
}
