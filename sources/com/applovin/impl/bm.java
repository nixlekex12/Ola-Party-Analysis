package com.applovin.impl;

import android.net.Uri;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class bm extends am {
    private final com.applovin.impl.sdk.ad.a r;
    private boolean s;
    private boolean t;

    class a implements e1.a {
        final /* synthetic */ bm a;

        a(bm r1) {
            this.a = r1;
        }

        @Override // com.applovin.impl.e1.a
        public void a(Uri r4) {
            if (r4 != null) goto L4;
            return;
        L4:
            if (bm.a(this.a).I0() == false) goto L8;
            String r0 = bm.a(this.a).e1().replaceFirst(bm.a(this.a).h1(), r4.toString());
            bm.a(this.a).b(r0);
            com.applovin.impl.sdk.t r1 = this.a.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L8;
            bm r2 = this.a;
            r2.c.a(r2.b, "Replaced video URL with cached video URI in HTML for web video ad");
        L8:
            bm.a(this.a).l1();
            bm.a(this.a).d(r4);
        }
    }

    class b implements am.e {
        final /* synthetic */ bm a;

        b(bm r1) {
            this.a = r1;
        }

        @Override // com.applovin.impl.am.e
        public void a(String r5) {
            bm.a(this.a).b(bm.a(this.a, r5));
            bm.a(this.a).b(true);
            com.applovin.impl.sdk.t r6 = this.a.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            bm r7 = this.a;
            r7.c.a(r7.b, "Finish caching non-video resources for ad #" + bm.a(this.a).getAdIdNumber());
        L5:
            bm r8 = this.a;
            r8.c.f(r8.b, "Ad updated with cachedHTML = " + bm.a(this.a).e1());
        }
    }

    public bm(com.applovin.impl.sdk.ad.a r2, com.applovin.impl.sdk.k r3, AppLovinAdLoadListener r4) {
        super("TaskCacheAppLovinAd", r2, r3, r4);
        this.r = r2;
    }

    static /* synthetic */ com.applovin.impl.sdk.ad.a a(bm r0) {
        return r0.r;
    }

    static /* synthetic */ String a(bm r0, String r1) {
        return r0.d(r1);
    }

    private String d(String r2) {
        if (zp.h(com.applovin.impl.sdk.k.k()) == false) goto L6;
        r2 = zp.b(r2);
    L6:
        if (this.r.isOpenMeasurementEnabled() == true) goto L8;
        return r2;
    L8:
        return this.a.Y().a(r2);
    }

    private void m() {
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.c.a(this.b, "Caching HTML resources...");
    L5:
        this.r.b(d(a(a(this.r.e1(), this.r.f1(), this.r.m1(), this.r.X(), this.r.n1()), this.r.X(), this.r)));
        this.r.b(true);
        a(this.r);
        if (com.applovin.impl.sdk.t.a() == false) goto L8;
        this.c.a(this.b, "Finish caching non-video resources for ad #" + this.r.getAdIdNumber());
    L8:
        this.c.f(this.b, "Ad updated with cachedHTML = " + this.r.e1());
    }

    private void n() {
        if (l() == false) goto L5;
        return;
    L5:
        Uri r0 = c(this.r.j1());
        if (r0 != null) goto L8;
        return;
    L8:
        if (this.r.I0() == false) goto L12;
        String r1 = this.r.e1().replaceFirst(this.r.h1(), r0.toString());
        this.r.b(r1);
        if (com.applovin.impl.sdk.t.a() == false) goto L12;
        this.c.a(this.b, "Replaced video URL with cached video URI in HTML for web video ad");
    L12:
        this.r.l1();
        this.r.d(r0);
    }

    private d1 o() {
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.c.a(this.b, "Caching HTML resources...");
    L6:
        return a(this.r.e1(), this.r.X(), new b(this));
    }

    private e1 p() {
        return b(this.r.j1(), new a(this));
    }

    public void b(boolean r1) {
        this.t = r1;
    }

    public void c(boolean r1) {
        this.s = r1;
    }

    @Override // com.applovin.impl.am, java.lang.Runnable
    public void run() {
        super.run();
        boolean r0 = this.r.G0();
        boolean r1 = this.t;
        if (r0 == true) goto L24;
        if (r1 == true) goto L24;
        if (com.applovin.impl.sdk.t.a() == false) goto L10;
        this.c.a(this.b, "Begin processing for non-streaming ad #" + this.r.getAdIdNumber() + "...");
    L10:
        if (((Boolean) this.a.a(oj.c1)).booleanValue() == false) goto L21;
        ArrayList r2 = new ArrayList();
        if (x3.f() == true) goto L14;
        r2.addAll(e());
    L14:
        d1 r3 = o();
        if (r3 == null) goto L17;
        r2.add(r3);
    L17:
        e1 r4 = p();
        if (r4 == null) goto L20;
        r2.add(r4);
    L20:
        a(r2);
    L22:
        f();
    L61:
        k();
        return;
    L21:
        j();
        m();
        n();
    L24:
        if (com.applovin.impl.sdk.t.a() == false) goto L27;
        this.c.a(this.b, "Begin caching for streaming ad #" + this.r.getAdIdNumber() + "...");
    L27:
        if (((Boolean) this.a.a(oj.c1)).booleanValue() == true) goto L29;
        j();
        if (r0 == true) goto L54;
        f();
        m();
        goto L61
    L54:
        if (this.s == false) goto L56;
        f();
    L56:
        m();
        if (this.s == true) goto L59;
        f();
    L59:
        n();
        goto L61
    L29:
        if (x3.f() == true) goto L31;
        a(e());
    L31:
        ArrayList r5 = new ArrayList();
        if (r0 == true) goto L34;
        f();
        c1 r6 = o();
        if (r6 == null) goto L50;
    L49:
        r5.add(r6);
    L50:
        a(r5);
        goto L22
    L34:
        if (this.s == false) goto L41;
        f();
        d1 r7 = o();
        if (r7 == null) goto L38;
        r5.add(r7);
    L38:
        r6 = p();
        if (r6 == null) goto L50;
    L41:
        d1 r8 = o();
        if (r8 == null) goto L44;
        a(Arrays.asList(new c1[]{r8}));
    L44:
        f();
        r6 = p();
        if (r6 == null) goto L50;
        goto L50
    }
}
