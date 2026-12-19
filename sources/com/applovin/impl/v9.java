package com.applovin.impl;

import android.R;
import android.app.Activity;
import android.graphics.Color;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.net.Uri;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class v9 extends n9 implements g0 {
    private final w9 L;
    private final com.applovin.impl.adview.g M;
    private final ImageView N;
    private final o O;
    private final boolean P;
    private double Q;
    private double R;
    private final AtomicBoolean S;
    private final AtomicBoolean T;
    private boolean U;
    private long V;
    private long W;

    static /* synthetic */ class a {
    }

    private class b implements View.OnClickListener {
        final /* synthetic */ v9 a;

        private b(v9 r1) {
            this.a = r1;
        }

        /* synthetic */ b(v9 r1, a r2) {
            this(r1);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r4) {
            if (r4 != v9.a(this.a)) goto L6;
            this.a.O();
            return;
        L6:
            if (r4 != v9.b(this.a)) goto L8;
            this.a.P();
            return;
        L8:
            com.applovin.impl.sdk.t r0 = this.a.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L14;
            this.a.c.b("AppLovinFullscreenActivity", "Unhandled click on widget: " + r4);
            return;
        }
    }

    public v9(com.applovin.impl.sdk.ad.b r6, Activity r7, Map r8, com.applovin.impl.sdk.k r9, AppLovinAdClickListener r10, AppLovinAdDisplayListener r11, AppLovinAdVideoPlaybackListener r12) {
        super(r6, r7, r8, r9, r10, r11, r12);
        this.L = new w9(this.a, this.d, this.b);
        boolean r13 = this.a.G0();
        this.P = r13;
        this.S = new AtomicBoolean();
        this.T = new AtomicBoolean();
        this.U = zp.e(this.b);
        this.V = -2;
        this.W = 0;
        if (zp.a(oj.n1, r9) == false) goto L5;
        a(false);
    L5:
        b r14 = new b(this, null);
        if (r6.k0() < 0) goto L8;
        com.applovin.impl.adview.g r15 = new com.applovin.impl.adview.g(r6.b0(), r7);
        this.M = r15;
        r15.setVisibility(8);
        r15.setOnClickListener(r14);
    L10:
        if (a(this.U, r9) == false) goto L12;
        ImageView r16 = new ImageView(r7);
        this.N = r16;
        r16.setScaleType(ImageView.ScaleType.FIT_CENTER);
        r16.setClickable(true);
        r16.setOnClickListener(r14);
        e(this.U);
    L13:
        if (r13 == false) goto L15;
        o r17 = new o(r7, ((Integer) r9.a(oj.F2)).intValue(), R.attr.progressBarStyleLarge);
        this.O = r17;
        r17.setColor(Color.parseColor("#75FFFFFF"));
        r17.setBackgroundColor(Color.parseColor("#00000000"));
        r17.setVisibility(8);
        return;
    L15:
        this.O = null;
        return;
    L12:
        this.N = null;
        goto L13
    L8:
        this.M = null;
        goto L10
    }

    private void E() {
        this.y++;
        if (this.a.B() == false) goto L9;
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.c.a("AppLovinFullscreenActivity", "Dismissing ad on video skip...");
    L7:
        f();
        return;
    L9:
        if (com.applovin.impl.sdk.t.a() == false) goto L11;
        this.c.a("AppLovinFullscreenActivity", "Skipping video...");
    L11:
        N();
    }

    public static /* synthetic */ void E(v9 r0) {
        r0.K();
    }

    public static /* synthetic */ void F(v9 r0) {
        r0.G();
    }

    private /* synthetic */ void G() {
        this.V = -1;
        this.W = SystemClock.elapsedRealtime();
    }

    public static /* synthetic */ void G(v9 r0) {
        r0.H();
    }

    private /* synthetic */ void H() {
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

    public static /* synthetic */ void H(v9 r0) {
        r0.I();
    }

    private /* synthetic */ void I() {
        this.q = SystemClock.elapsedRealtime();
    }

    private void K() {
        if (this.T.compareAndSet(false, true) == false) goto L6;
        a(this.M, this.a.k0(), new j80(this));
        return;
    }

    private void M() {
        this.L.a(this.l);
        this.q = SystemClock.elapsedRealtime();
        this.Q = 100.0d;
    }

    static /* synthetic */ com.applovin.impl.adview.g a(v9 r0) {
        return r0.M;
    }

    private static boolean a(boolean r2, com.applovin.impl.sdk.k r3) {
        if (((Boolean) r3.a(oj.u2)).booleanValue() == true) goto L7;
        return false;
    L7:
        if (((Boolean) r3.a(oj.v2)).booleanValue() == false) goto L12;
        if (r2 == false) goto L11;
        return true;
    L11:
        return ((Boolean) r3.a(oj.x2)).booleanValue();
    L12:
        return true;
    }

    static /* synthetic */ ImageView b(v9 r0) {
        return r0.N;
    }

    private void e(boolean r3) {
        if (x3.f() == false) goto L12;
        Activity r0 = this.d;
        if (r3 == false) goto L7;
        int r1 = com.live.party.R.drawable.applovin_ic_unmute_to_mute;
    L8:
        AnimatedVectorDrawable r2 = (AnimatedVectorDrawable) r0.getDrawable(r1);
        if (r2 == null) goto L12;
        this.N.setScaleType(ImageView.ScaleType.FIT_XY);
        this.N.setImageDrawable(r2);
        r2.start();
        return;
    L7:
        r1 = com.live.party.R.drawable.applovin_ic_mute_to_unmute;
    L12:
        if (r3 == false) goto L14;
        Uri r4 = this.a.L();
    L15:
        ImageViewUtils.setImageUri(this.N, r4, this.b);
        return;
    L14:
        r4 = this.a.e0();
        goto L15
    }

    @Override // com.applovin.impl.n9
    public void A() {
        a(null);
    }

    protected boolean F() {
        if (this.a.W0() == false) goto L7;
        return this.I;
    L7:
        if (this.Q < this.a.m0()) goto L9;
        return true;
    L9:
        return false;
    }

    protected void J() {
        long r2 = 0;
        if (this.a.U() < 0) goto L5;
    L6:
        long r0 = this.a.U();
        com.applovin.impl.sdk.ad.b r1 = this.a;
        if (r0 < 0) goto L9;
        long r3 = r1.U();
    L21:
        b(r3);
        return;
    L9:
        com.applovin.impl.sdk.ad.a r4 = (com.applovin.impl.sdk.ad.a) r1;
        double r5 = this.R;
        if (r5 <= 0.0d) goto L13;
        r2 = TimeUnit.SECONDS.toMillis((long) r5);
    L13:
        if (r4.T0() == false) goto L20;
        int r6 = (int) ((com.applovin.impl.sdk.ad.a) this.a).g1();
        if (r6 <= 0) goto L17;
    L16:
        r2 = r2 + TimeUnit.SECONDS.toMillis(r6);
        goto L20
    L17:
        r6 = (int) r4.p();
        if (r6 > 0) goto L16;
    L20:
        r3 = (long) (r2 * (((double) this.a.V()) / 100.0d));
        goto L21
    L5:
        if (this.a.V() >= 0) goto L6;
    }

    protected boolean L() {
        if (l() == true) goto L5;
    L7:
        return false;
    L5:
        if (F() == true) goto L7;
        return true;
    }

    public void N() {
        if (this.S.compareAndSet(false, true) == true) goto L5;
        return;
    L5:
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.c.a("AppLovinFullscreenActivity", "Showing postitial...");
    L7:
        c("javascript:al_showPostitial();");
        com.applovin.impl.adview.g r0 = this.M;
        if (r0 == null) goto L10;
        r0.setVisibility(8);
    L10:
        ImageView r1 = this.N;
        if (r1 == null) goto L13;
        r1.setVisibility(8);
    L13:
        o r2 = this.O;
        if (r2 == null) goto L17;
        r2.b();
    L17:
        if (this.k != null) goto L19;
    L22:
        this.i.getController().D();
        t();
        return;
    L19:
        if (this.a.p() < 0) goto L21;
        a(this.k, this.a.p(), new k80(this));
        goto L22
    L21:
        this.k.setVisibility(0);
        goto L22
    }

    public void O() {
        this.V = SystemClock.elapsedRealtime() - this.W;
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.c.a("AppLovinFullscreenActivity", "Attempting to skip video with skip time: " + this.V + "ms");
    L6:
        if (L() == false) goto L11;
        r();
        if (com.applovin.impl.sdk.t.a() == false) goto L10;
        this.c.a("AppLovinFullscreenActivity", "Prompting incentivized ad close warning");
    L10:
        this.F.e();
        return;
    L11:
        E();
    }

    protected void P() {
        this.U = !this.U;
        c("javascript:al_setVideoMuted(" + this.U + ");");
        e(this.U);
        a(this.U, 0);
    }

    @Override // com.applovin.impl.g0
    public void a() {
        o r0 = this.O;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    @Override // com.applovin.impl.g0
    public void a(double r1) {
        this.Q = r1;
    }

    @Override // com.applovin.impl.n9
    public void a(long r1) {
    }

    @Override // com.applovin.impl.n9
    public void a(ViewGroup r9) {
        this.L.a(this.N, this.M, this.k, this.O, this.j, this.i, r9);
        this.i.getController().a(this);
        if (zp.a(oj.n1, this.b) == true) goto L5;
        b(false);
    L5:
        o r10 = this.O;
        if (r10 == null) goto L8;
        r10.a();
    L8:
        com.applovin.impl.adview.k r11 = this.j;
        if (r11 == null) goto L11;
        r11.b();
    L11:
        this.i.renderAd(this.a);
        if (this.M == null) goto L14;
        this.b.l0().a(new kn(this.b, "scheduleSkipButton", new l80(this)), sm.b.d, this.a.l0(), true);
    L14:
        this.b.l0().a(new kn(this.b, "updateMainViewOM", new m80(this)), sm.b.f, 500);
        super.d(this.U);
    }

    @Override // com.applovin.impl.gb.a
    public void b() {
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.c.a("AppLovinFullscreenActivity", "Skipping video from prompt");
    L5:
        E();
    }

    @Override // com.applovin.impl.g0
    public void b(double r3) {
        c("javascript:al_setVideoMuted(" + this.U + ");");
        o r0 = this.O;
        if (r0 == null) goto L6;
        r0.b();
    L6:
        if (this.M == null) goto L8;
        K();
    L8:
        this.i.getController().C();
        this.R = r3;
        J();
        if (this.a.Z0() == false) goto L12;
        this.F.b(this.a, null);
        return;
    }

    @Override // com.applovin.impl.gb.a
    public void c() {
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.c.a("AppLovinFullscreenActivity", "Continue video from prompt - will resume in onWindowFocusChanged(true) when alert dismisses");
        return;
    }

    @Override // com.applovin.impl.g0
    public void d() {
        o r0 = this.O;
        if (r0 == null) goto L6;
        r0.b();
        return;
    }

    @Override // com.applovin.impl.g0
    public void e() {
        N();
    }

    @Override // com.applovin.impl.n9
    public void f() {
        q();
        super.f();
    }

    @Override // com.applovin.impl.n9
    public void i() {
        super.i();
        M();
    }

    @Override // com.applovin.impl.n9
    public void j() {
        super.j();
        M();
    }

    @Override // com.applovin.impl.n9
    protected void q() {
        super.a((int) this.Q, this.P, F(), this.V);
    }

    @Override // com.applovin.impl.n9
    public void z() {
    }
}
