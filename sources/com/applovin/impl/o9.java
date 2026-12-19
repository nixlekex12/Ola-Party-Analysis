package com.applovin.impl;

import android.app.Activity;
import android.os.SystemClock;
import android.view.ViewGroup;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class o9 extends n9 {
    private final p9 L;
    private w1 M;
    private long N;
    private final AtomicBoolean O;

    public o9(com.applovin.impl.sdk.ad.b r1, Activity r2, Map r3, com.applovin.impl.sdk.k r4, AppLovinAdClickListener r5, AppLovinAdDisplayListener r6, AppLovinAdVideoPlaybackListener r7) {
        super(r1, r2, r3, r4, r5, r6, r7);
        this.L = new p9(this.a, this.d, this.b);
        this.O = new AtomicBoolean();
        if (zp.a(oj.n1, r4) == false) goto L6;
        a(false);
        return;
    }

    private long E() {
        com.applovin.impl.sdk.ad.b r0 = this.a;
        if ((r0 instanceof com.applovin.impl.sdk.ad.a) == false) goto L10;
        float r1 = ((com.applovin.impl.sdk.ad.a) r0).g1();
        if (r1 > 0.0f) goto L9;
        r1 = this.a.p();
    L9:
        return (long) (zp.c(r1) * (((double) this.a.E()) / 100.0d));
    L10:
        return 0;
    }

    public static /* synthetic */ void E(o9 r0) {
        r0.H();
    }

    private int F() {
        int r1 = 100;
        if (l() == true) goto L5;
    L12:
        return r1;
    L5:
        if (G() == true) goto L10;
        w1 r0 = this.M;
        if (r0 == null) goto L10;
        r1 = (int) Math.min(100.0d, ((this.N - r0.b()) / this.N) * 100.0d);
    L10:
        if (com.applovin.impl.sdk.t.a() == false) goto L12;
        this.c.a("AppLovinFullscreenActivity", "Ad engaged at " + r1 + "%");
        goto L12
    }

    public static /* synthetic */ void F(o9 r0) {
        r0.J();
    }

    public static /* synthetic */ void G(o9 r0) {
        r0.I();
    }

    private /* synthetic */ void H() {
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.c.a("AppLovinFullscreenActivity", "Marking ad as fully watched");
    L5:
        this.O.set(true);
    }

    private /* synthetic */ void I() {
        this.q = SystemClock.elapsedRealtime();
    }

    private /* synthetic */ void J() {
        ArrayList r0 = new ArrayList();
        com.applovin.impl.adview.g r1 = this.k;
        if (r1 == null) goto L5;
        r0.add(new kg(r1, FriendlyObstructionPurpose.CLOSE_AD, "close button"));
    L5:
        com.applovin.impl.adview.k r2 = this.j;
        if (r2 != null) goto L8;
    L10:
        this.a.getAdEventTracker().b(this.i, r0);
        return;
    L8:
        if (r2.a() == false) goto L10;
        com.applovin.impl.adview.k r3 = this.j;
        r0.add(new kg(r3, FriendlyObstructionPurpose.NOT_VISIBLE, r3.getIdentifier()));
        goto L10
    }

    private void L() {
        this.L.a(this.l);
        this.q = SystemClock.elapsedRealtime();
        this.O.set(true);
    }

    @Override // com.applovin.impl.n9
    public void A() {
        a(null);
    }

    protected boolean G() {
        if (this.a.W0() == false) goto L7;
        return this.I;
    L7:
        if (l() == true) goto L9;
        return true;
    L9:
        return this.O.get();
    }

    protected void K() {
        long r2 = 0;
        if (this.a.U() < 0) goto L5;
    L6:
        long r0 = this.a.U();
        com.applovin.impl.sdk.ad.b r1 = this.a;
        if (r0 < 0) goto L10;
        long r3 = r1.U();
    L18:
        b(r3);
        return;
    L10:
        if (r1.T0() == false) goto L17;
        int r4 = (int) ((com.applovin.impl.sdk.ad.a) this.a).g1();
        if (r4 <= 0) goto L14;
        r2 = TimeUnit.SECONDS.toMillis(r4);
        goto L17
    L14:
        int r5 = (int) this.a.p();
        if (r5 <= 0) goto L17;
        r2 = TimeUnit.SECONDS.toMillis(r5);
    L17:
        r3 = (long) (r2 * (((double) this.a.V()) / 100.0d));
        goto L18
    L5:
        if (this.a.V() >= 0) goto L6;
    }

    @Override // com.applovin.impl.n9
    public void a(long r1) {
    }

    @Override // com.applovin.impl.n9
    public void a(ViewGroup r7) {
        this.L.a(this.k, this.j, this.i, r7);
        if (zp.a(oj.n1, this.b) == true) goto L5;
        b(false);
    L5:
        com.applovin.impl.adview.k r8 = this.j;
        if (r8 == null) goto L8;
        r8.b();
    L8:
        this.i.renderAd(this.a);
        a("javascript:al_onPoststitialShow();", this.a.D());
        if (l() == false) goto L17;
        long r3 = E();
        this.N = r3;
        if (r3 <= 0) goto L17;
        if (com.applovin.impl.sdk.t.a() == false) goto L15;
        this.c.a("AppLovinFullscreenActivity", "Scheduling timer for ad fully watched in " + this.N + "ms...");
    L15:
        this.M = w1.a(this.N, this.b, new w00(this));
    L17:
        if (this.k != null) goto L19;
    L22:
        K();
        this.b.l0().a(new kn(this.b, "updateMainViewOM", new y00(this)), sm.b.f, TimeUnit.SECONDS.toMillis(1));
        t();
        super.d(zp.e(this.b));
        return;
    L19:
        if (this.a.p() < 0) goto L21;
        a(this.k, this.a.p(), new x00(this));
        goto L22
    L21:
        this.k.setVisibility(0);
        goto L22
    }

    @Override // com.applovin.impl.gb.a
    public void b() {
    }

    @Override // com.applovin.impl.gb.a
    public void c() {
    }

    @Override // com.applovin.impl.n9
    public void f() {
        q();
        w1 r0 = this.M;
        if (r0 == null) goto L5;
        r0.a();
        this.M = null;
    L5:
        super.f();
    }

    @Override // com.applovin.impl.n9
    public void i() {
        super.i();
        L();
    }

    @Override // com.applovin.impl.n9
    public void j() {
        super.j();
        L();
    }

    @Override // com.applovin.impl.n9
    protected void q() {
        super.a(F(), false, G(), -2);
    }

    @Override // com.applovin.impl.n9
    public void z() {
    }
}
