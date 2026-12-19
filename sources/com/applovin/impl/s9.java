package com.applovin.impl;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.applovin.adview.AppLovinAdView;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.adview.AppLovinTouchToClickListener;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class s9 extends n9 implements AppLovinCommunicatorSubscriber {
    private final u9 L;
    protected final com.applovin.exoplayer2.ui.e M;
    protected final zj N;
    protected final o O;
    protected final com.applovin.impl.adview.g P;
    protected f3 Q;
    protected final ImageView R;
    protected com.applovin.impl.adview.l S;
    protected final ProgressBar T;
    protected ProgressBar U;
    private final d V;
    private final Handler W;
    private final Handler X;
    protected final t4 Y;
    protected final t4 Z;
    private final boolean a0;
    protected boolean b0;
    protected long c0;
    protected int d0;
    protected boolean e0;
    protected boolean f0;
    private long g0;
    private final AtomicBoolean h0;
    private final AtomicBoolean i0;
    private long j0;
    private long k0;

    class a implements t4.b {
        final /* synthetic */ int a;
        final /* synthetic */ s9 b;

        a(s9 r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.applovin.impl.t4.b
        public void a() {
            s9 r0 = this.b;
            if (r0.Q == null) goto L11;
            long r1 = ((long) this.a) - TimeUnit.MILLISECONDS.toSeconds(r0.M.getPlayer().getCurrentPosition());
            if (r1 > 0) goto L8;
            this.b.v = true;
            return;
        L8:
            if (this.b.T() == false) goto L13;
            this.b.Q.setProgress((int) r1);
            return;
        L13:
            return;
        }

        @Override // com.applovin.impl.t4.b
        public boolean b() {
            return this.b.T();
        }
    }

    class b implements t4.b {
        final /* synthetic */ Integer a;
        final /* synthetic */ s9 b;

        b(s9 r1, Integer r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.applovin.impl.t4.b
        public void a() {
            s9 r0 = this.b;
            if (r0.e0 == false) goto L5;
            r0.T.setVisibility(8);
            return;
        L5:
            this.b.T.setProgress((int) ((r0.N.getCurrentPosition() / this.b.c0) * this.a.intValue()));
        }

        @Override // com.applovin.impl.t4.b
        public boolean b() {
            return !this.b.e0;
        }
    }

    class c implements t4.b {
        final /* synthetic */ long a;
        final /* synthetic */ Integer b;
        final /* synthetic */ Long c;
        final /* synthetic */ s9 d;

        c(s9 r1, long r2, Integer r4, Long r5) {
            this.d = r1;
            this.a = r2;
            this.b = r4;
            this.c = r5;
        }

        @Override // com.applovin.impl.t4.b
        public void a() {
            this.d.U.setProgress((int) ((this.d.r / this.a) * this.b.intValue()));
            this.d.r += this.c.longValue();
        }

        @Override // com.applovin.impl.t4.b
        public boolean b() {
            if (this.d.r >= this.a) goto L5;
            return true;
        L5:
            return false;
        }
    }

    private class d implements sr.a {
        final /* synthetic */ s9 a;

        private d(s9 r1) {
            this.a = r1;
        }

        /* synthetic */ d(s9 r1, a r2) {
            this(r1);
        }

        @Override // com.applovin.impl.sr.a
        public void a(Uri r3, com.applovin.impl.adview.l r4) {
            com.applovin.impl.sdk.t r5 = this.a.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            this.a.c.a("AppLovinFullscreenActivity", "Attempting to load a url from video button...");
        L5:
            up.a(r3, this.a.i.getController(), this.a.b);
        }

        @Override // com.applovin.impl.sr.a
        public void a(com.applovin.impl.adview.l r3) {
            com.applovin.impl.sdk.t r4 = this.a.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            this.a.c.a("AppLovinFullscreenActivity", "Closing ad from video button...");
        L5:
            this.a.f();
        }

        @Override // com.applovin.impl.sr.a
        public void a(com.applovin.impl.adview.l r4, Bundle r5) {
            com.applovin.impl.sdk.t r0 = this.a.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            this.a.c.a("AppLovinFullscreenActivity", "Attempting to launch Direct Download from video button...");
        L5:
            this.a.a(r4.getAndClearLastClickEvent(), r5);
        }

        @Override // com.applovin.impl.sr.a
        public void b(Uri r3, com.applovin.impl.adview.l r4) {
            com.applovin.impl.sdk.t r5 = this.a.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            this.a.c.a("AppLovinFullscreenActivity", "Attempting to report a template error from video button...");
        L5:
            up.b(r3, this.a.i.getController().i(), this.a.b);
        }

        @Override // com.applovin.impl.sr.a
        public void b(com.applovin.impl.adview.l r4) {
            com.applovin.impl.sdk.t r0 = this.a.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            this.a.c.a("AppLovinFullscreenActivity", "Clicking through from video button...");
        L5:
            this.a.a(r4.getAndClearLastClickEvent(), null);
        }

        @Override // com.applovin.impl.sr.a
        public void c(com.applovin.impl.adview.l r3) {
            com.applovin.impl.sdk.t r4 = this.a.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            this.a.c.a("AppLovinFullscreenActivity", "Fully Watched from video button...");
        L5:
            this.a.I = true;
        }

        @Override // com.applovin.impl.sr.a
        public void d(com.applovin.impl.adview.l r3) {
            com.applovin.impl.sdk.t r4 = this.a.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            this.a.c.a("AppLovinFullscreenActivity", "Skipping video from video button...");
        L5:
            this.a.Y();
        }
    }

    private class e implements nh.c, com.applovin.exoplayer2.ui.d.e, AppLovinTouchToClickListener.OnClickListener {
        final /* synthetic */ s9 a;

        private e(s9 r1) {
            this.a = r1;
        }

        /* synthetic */ e(s9 r1, a r2) {
            this(r1);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void a(int r1) {
            t00.a(this, r1);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void a(go r1, int r2) {
            t00.b(this, r1, r2);
        }

        @Override // com.applovin.impl.nh.c
        public void a(kh r4) {
            this.a.d("Video view error (" + zp.a(r4, this.a.b) + ")");
            this.a.f();
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void a(mh r1) {
            t00.d(this, r1);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void a(nh.b r1) {
            t00.e(this, r1);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void a(nh.f r1, nh.f r2, int r3) {
            t00.f(this, r1, r2, r3);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void a(nh r1, nh.d r2) {
            t00.g(this, r1, r2);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void a(od r1, int r2) {
            t00.h(this, r1, r2);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void a(qd r1) {
            t00.i(this, r1);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void a(qo r1, uo r2) {
            t00.j(this, r1, r2);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void a(boolean r1, int r2) {
            t00.k(this, r1, r2);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void b() {
            t00.l(this);
        }

        @Override // com.applovin.impl.nh.c
        public void b(int r5) {
            com.applovin.impl.sdk.t r0 = this.a.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L6;
            this.a.c.a("AppLovinFullscreenActivity", "Player state changed to state " + r5 + " and will play when ready: " + this.a.N.l());
        L6:
            if (r5 != 2) goto L9;
            this.a.W();
            return;
        L9:
            if (r5 != 3) goto L20;
            s9 r6 = this.a;
            r6.N.a(!r6.b0 ? 1 : 0);
            s9 r7 = this.a;
            r7.u = (int) TimeUnit.MILLISECONDS.toSeconds(r7.N.getDuration());
            s9 r8 = this.a;
            r8.c(r8.N.getDuration());
            this.a.Q();
            com.applovin.impl.sdk.t r9 = this.a.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L13;
            this.a.c.a("AppLovinFullscreenActivity", "MediaPlayer prepared: " + this.a.N);
        L13:
            this.a.Y.b();
            s9 r10 = this.a;
            if (r10.P == null) goto L16;
            r10.R();
        L16:
            this.a.G();
            if (this.a.F.b() == false) goto L32;
            this.a.z();
            return;
        L32:
            return;
        L20:
            if (r5 != 4) goto L34;
            com.applovin.impl.sdk.t r11 = this.a.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L24;
            this.a.c.a("AppLovinFullscreenActivity", "Video completed");
        L24:
            s9 r12 = this.a;
            r12.f0 = true;
            if (r12.t == true) goto L28;
            r12.X();
            return;
        L28:
            if (r12.l() == false) goto L36;
            s9.a(this.a);
            return;
        L36:
            return;
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void b(kh r1) {
            t00.m(this, r1);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void b(boolean r1) {
            t00.n(this, r1);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void b(boolean r1, int r2) {
            t00.o(this, r1, r2);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void c(int r1) {
            t00.p(this, r1);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void c(boolean r1) {
            t00.q(this, r1);
        }

        @Override // com.applovin.exoplayer2.ui.d.e
        public void d(int r1) {
            if (r1 != 0) goto L5;
            this.a.M.c();
            return;
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void d(boolean r1) {
            t00.r(this, r1);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void e(int r1) {
            t00.s(this, r1);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void e(boolean r1) {
            t00.t(this, r1);
        }

        @Override // com.applovin.impl.adview.AppLovinTouchToClickListener.OnClickListener
        public void onClick(View r2, MotionEvent r3) {
            this.a.a(r3, null);
        }
    }

    private class f implements View.OnClickListener {
        final /* synthetic */ s9 a;

        private f(s9 r1) {
            this.a = r1;
        }

        /* synthetic */ f(s9 r1, a r2) {
            this(r1);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r4) {
            s9 r0 = this.a;
            if (r4 != r0.P) goto L6;
            r0.Y();
            return;
        L6:
            if (r4 != r0.R) goto L9;
            r0.a0();
            return;
        L9:
            if (com.applovin.impl.sdk.t.a() == false) goto L14;
            this.a.c.b("AppLovinFullscreenActivity", "Unhandled click on widget: " + r4);
            return;
        }
    }

    public s9(com.applovin.impl.sdk.ad.b r8, Activity r9, Map r10, com.applovin.impl.sdk.k r11, AppLovinAdClickListener r12, AppLovinAdDisplayListener r13, AppLovinAdVideoPlaybackListener r14) {
        super(r8, r9, r10, r11, r12, r13, r14);
        this.L = new u9(this.a, this.d, this.b);
        a r15 = null;
        d r16 = new d(this, r15);
        this.V = r16;
        Handler r17 = new Handler(Looper.getMainLooper());
        this.W = r17;
        Handler r18 = new Handler(Looper.getMainLooper());
        this.X = r18;
        t4 r0 = new t4(r17, this.b);
        this.Y = r0;
        this.Z = new t4(r18, this.b);
        boolean r19 = this.a.G0();
        this.a0 = r19;
        this.b0 = zp.e(this.b);
        this.g0 = -1;
        this.h0 = new AtomicBoolean();
        this.i0 = new AtomicBoolean();
        this.j0 = -2;
        this.k0 = 0;
        if (r8.hasVideoUrl() == false) goto L38;
        if (zp.a(oj.n1, r11) == false) goto L7;
        a(!r19);
    L7:
        f r110 = new f(this, r15);
        if (r8.k0() < 0) goto L10;
        com.applovin.impl.adview.g r1 = new com.applovin.impl.adview.g(r8.b0(), r9);
        this.P = r1;
        r1.setVisibility(8);
        r1.setOnClickListener(r110);
    L11:
        boolean r2 = true;
        if (a(this.b0, r11) == false) goto L14;
        ImageView r3 = new ImageView(r9);
        this.R = r3;
        r3.setScaleType(ImageView.ScaleType.FIT_CENTER);
        r3.setClickable(true);
        r3.setOnClickListener(r110);
        e(this.b0);
    L15:
        String r111 = r8.g0();
        if (StringUtils.isValidString(r111) == false) goto L18;
        sr r4 = new sr(r11);
        r4.a(new WeakReference(r16));
        com.applovin.impl.adview.l r112 = new com.applovin.impl.adview.l(r8.f0(), r8, r4, r9);
        this.S = r112;
        r112.a(r111);
    L19:
        if (r19 == false) goto L21;
        o r113 = new o(r9, ((Integer) r11.a(oj.F2)).intValue(), R.attr.progressBarStyleLarge);
        this.O = r113;
        r113.setColor(Color.parseColor("#75FFFFFF"));
        r113.setBackgroundColor(Color.parseColor("#00000000"));
        r113.setVisibility(8);
        AppLovinCommunicator.getInstance(r9).subscribe(this, "video_caching_failed");
    L22:
        int r114 = g();
        if (((Boolean) r11.a(oj.n2)).booleanValue() == false) goto L26;
        if (r114 <= 0) goto L26;
    L28:
        if (this.Q != null) goto L32;
        if (r2 == false) goto L32;
        this.Q = new f3(r9);
        int r115 = r8.q();
        this.Q.setTextColor(r115);
        this.Q.setTextSize(((Integer) r11.a(oj.m2)).intValue());
        this.Q.setFinishedStrokeColor(r115);
        this.Q.setFinishedStrokeWidth(((Integer) r11.a(oj.l2)).intValue());
        this.Q.setMax(r114);
        this.Q.setProgress(r114);
        r0.a("COUNTDOWN_CLOCK", TimeUnit.SECONDS.toMillis(1), new a(this, r114));
    L32:
        if (r8.r0() == false) goto L34;
        Long r116 = (Long) r11.a(oj.C2);
        Integer r117 = (Integer) r11.a(oj.D2);
        ProgressBar r5 = new ProgressBar(r9, null, R.attr.progressBarStyleHorizontal);
        this.T = r5;
        a(r5, r8.q0(), r117.intValue());
        r0.a("PROGRESS_BAR", r116.longValue(), new b(this, r117));
    L35:
        zj r118 = new zj.b(r9).a();
        this.N = r118;
        e r119 = new e(this, r15);
        r118.a(r119);
        r118.a(0);
        com.applovin.exoplayer2.ui.e r120 = new com.applovin.exoplayer2.ui.e(r9);
        this.M = r120;
        r120.c();
        r120.setControllerVisibilityListener(r119);
        r120.setPlayer(r118);
        r120.setOnTouchListener(new AppLovinTouchToClickListener(r11, oj.A0, r9, r119));
        r8.e().putString("video_view_address", ar.a(r120));
        S();
        return;
    L34:
        this.T = null;
    L26:
        r2 = false;
        goto L28
    L21:
        this.O = null;
        goto L22
    L18:
        this.S = null;
        goto L19
    L14:
        this.R = null;
        goto L15
    L10:
        this.P = null;
        goto L11
    L38:
        throw new IllegalStateException("Attempting to use fullscreen video ad presenter for non-video ad");
    }

    public static /* synthetic */ void E(s9 r0) {
        r0.M();
    }

    public static /* synthetic */ void F(s9 r0, boolean r1, long r2) {
        r0.b(r1, r2);
    }

    public static /* synthetic */ void G(s9 r0) {
        r0.N();
    }

    public static /* synthetic */ void H(s9 r0) {
        r0.J();
    }

    public static /* synthetic */ void I(s9 r0) {
        r0.L();
    }

    private /* synthetic */ void J() {
        o r0 = this.O;
        if (r0 == null) goto L6;
        r0.b();
        return;
    }

    public static /* synthetic */ void J(s9 r0) {
        r0.K();
    }

    private /* synthetic */ void K() {
        this.j0 = -1;
        this.k0 = SystemClock.elapsedRealtime();
    }

    public static /* synthetic */ void K(s9 r0, String r1) {
        r0.e(r1);
    }

    private /* synthetic */ void L() {
        a(250);
    }

    private /* synthetic */ void M() {
        o r0 = this.O;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    private /* synthetic */ void N() {
        this.q = SystemClock.elapsedRealtime();
    }

    private void O() {
        rq r0 = this.a.i0();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.j() == true) goto L7;
        return;
    L7:
        if (this.e0 == true) goto L18;
        com.applovin.impl.adview.l r1 = this.S;
        if (r1 != null) goto L11;
        return;
    L11:
        if (r1.getVisibility() != 4) goto L13;
        final boolean r2 = true;
    L14:
        final long r3 = r0.h();
        AppLovinSdkUtils.runOnUiThread(new w60(this, r2, r3));
        return;
    L13:
        r2 = false;
        goto L14
    }

    private void V() {
        this.L.a(this.l);
        this.q = SystemClock.elapsedRealtime();
    }

    private void a(ProgressBar r1, int r2, int r3) {
        r1.setMax(r3);
        r1.setPadding(0, 0, 0, 0);
        if (x3.f() == false) goto L6;
        r1.setProgressTintList(ColorStateList.valueOf(r2));
        return;
    }

    static /* synthetic */ void a(s9 r0) {
        r0.V();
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

    private /* synthetic */ void b(boolean r2, long r3) {
        if (r2 == false) goto L5;
        ar.a(this.S, r3, null);
        return;
    L5:
        ar.b(this.S, r3, null);
    }

    private /* synthetic */ void e(String r4) {
        ur.a(this.S, r4, "AppLovinFullscreenActivity", this.b);
    }

    @Override // com.applovin.impl.n9
    public void A() {
        a(null);
    }

    protected int E() {
        zj r0 = this.N;
        if (r0 != null) goto L6;
        return 0;
    L6:
        long r1 = r0.getCurrentPosition();
        if (this.f0 == false) goto L11;
        return 100;
    L11:
        if (r1 <= 0) goto L15;
        return (int) ((r1 / this.c0) * 100.0f);
    L15:
        return this.d0;
    }

    public void F() {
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
        X();
    }

    protected void G() {
        AppLovinSdkUtils.runOnUiThread(new t60(this));
    }

    protected boolean H() {
        com.applovin.impl.sdk.ad.b r0 = this.a;
        if (r0 != null) goto L7;
        return false;
    L7:
        if (r0.W0() == false) goto L11;
        return this.I;
    L11:
        return I();
    }

    protected boolean I() {
        if (E() < this.a.m0()) goto L5;
        return true;
    L5:
        return false;
    }

    protected void P() {
        if (this.e0 == false) goto L9;
        if (com.applovin.impl.sdk.t.a() == false) goto L26;
        this.c.k("AppLovinFullscreenActivity", "Skip video resume - postitial shown");
        return;
    L26:
        return;
    L9:
        if (this.b.f0().isApplicationPaused() == true) goto L11;
        long r2 = this.g0;
        if (r2 < 0) goto L23;
        if (com.applovin.impl.sdk.t.a() == false) goto L19;
        this.c.a("AppLovinFullscreenActivity", "Resuming video at position " + r2 + "ms for MediaPlayer: " + this.N);
    L19:
        this.N.a(true);
        this.Y.b();
        this.g0 = -1;
        if (this.N.isPlaying() == true) goto L28;
        W();
        return;
    L28:
        return;
    L23:
        if (com.applovin.impl.sdk.t.a() == false) goto L30;
        this.c.a("AppLovinFullscreenActivity", "Invalid last video position, isVideoPlaying=" + this.N.isPlaying());
        return;
    L30:
        return;
    L11:
        if (com.applovin.impl.sdk.t.a() == false) goto L27;
        this.c.k("AppLovinFullscreenActivity", "Skip video resume - app paused");
        return;
    }

    protected void Q() {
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
        long r5 = this.c0;
        if (r5 <= 0) goto L13;
        r2 = r5;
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

    protected void R() {
        if (this.i0.compareAndSet(false, true) == false) goto L6;
        a(this.P, this.a.k0(), new v60(this));
        return;
    }

    protected void S() {
        if (zp.a(oj.n1, this.b) == true) goto L5;
        b(!this.a0);
    L5:
        Activity r1 = this.d;
        yh r0 = new yh.b(new u5(r1, yp.a(r1, "com.applovin.sdk"))).a(od.a(this.a.s0()));
        this.N.a(!this.b0 ? 1 : 0);
        this.N.a(r0);
        this.N.b();
        this.N.a(false);
    }

    protected boolean T() {
        if (this.v == false) goto L5;
    L9:
        return false;
    L5:
        if (this.e0 == true) goto L9;
        if (this.M.getPlayer().isPlaying() == false) goto L9;
        return true;
    }

    protected boolean U() {
        if (l() == true) goto L5;
    L7:
        return false;
    L5:
        if (H() == true) goto L7;
        return true;
    }

    protected void W() {
        AppLovinSdkUtils.runOnUiThread(new x60(this));
    }

    public void X() {
        Z();
        long r3 = this.a.T();
        if (r3 <= 0) goto L5;
        this.r = 0;
        Long r6 = (Long) this.b.a(oj.L2);
        Integer r5 = (Integer) this.b.a(oj.O2);
        ProgressBar r0 = new ProgressBar(this.d, null, R.attr.progressBarStyleHorizontal);
        this.U = r0;
        a(r0, this.a.S(), r5.intValue());
        this.Z.a("POSTITIAL_PROGRESS_BAR", r6.longValue(), new c(this, r3, r5, r6));
        this.Z.b();
    L5:
        this.L.a(this.k, this.j, this.i, this.U);
        a("javascript:al_onPoststitialShow(" + this.y + "," + this.z + ");", this.a.D());
        if (this.k == null) goto L11;
        long r1 = this.a.p();
        com.applovin.impl.adview.g r2 = this.k;
        if (r1 < 0) goto L10;
        a(r2, this.a.p(), new r60(this));
        goto L11
    L10:
        r2.setVisibility(0);
    L11:
        ArrayList r4 = new ArrayList();
        com.applovin.impl.adview.g r7 = this.k;
        if (r7 == null) goto L14;
        r4.add(new kg(r7, FriendlyObstructionPurpose.CLOSE_AD, "close button"));
    L14:
        com.applovin.impl.adview.k r8 = this.j;
        if (r8 != null) goto L17;
    L19:
        ProgressBar r9 = this.U;
        if (r9 == null) goto L22;
        r4.add(new kg(r9, FriendlyObstructionPurpose.OTHER, "postitial progress bar"));
    L22:
        this.a.getAdEventTracker().b(this.i, r4);
        t();
        this.e0 = true;
        return;
    L17:
        if (r8.a() == false) goto L19;
        com.applovin.impl.adview.k r10 = this.j;
        r4.add(new kg(r10, FriendlyObstructionPurpose.NOT_VISIBLE, r10.getIdentifier()));
        goto L19
    }

    public void Y() {
        this.j0 = SystemClock.elapsedRealtime() - this.k0;
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.c.a("AppLovinFullscreenActivity", "Attempting to skip video with skip time: " + this.j0 + "ms");
    L6:
        if (U() == false) goto L11;
        z();
        r();
        if (com.applovin.impl.sdk.t.a() == false) goto L10;
        this.c.a("AppLovinFullscreenActivity", "Prompting incentivized ad close warning");
    L10:
        this.F.e();
        return;
    L11:
        F();
    }

    protected void Z() {
        this.d0 = E();
        this.N.a(false);
    }

    @Override // com.applovin.impl.n9
    public void a(long r2) {
        a(new u60(this), r2);
    }

    protected void a(MotionEvent r9, Bundle r10) {
        if (this.a.F0() == true) goto L5;
        O();
        return;
    L5:
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.c.a("AppLovinFullscreenActivity", "Clicking through video");
    L7:
        Uri r3 = this.a.j0();
        if (r3 != null) goto L10;
        return;
    L10:
        if (((Boolean) this.b.a(oj.N)).booleanValue() == false) goto L14;
        Context r0 = this.d;
        if (r0 == null) goto L14;
    L18:
        this.b.i().trackAndLaunchVideoClick(this.a, r3, r9, r10, this, r0);
        bc.a(this.C, this.a);
        this.z++;
        return;
    L14:
        AppLovinAdView r1 = this.i;
        if (r1 == null) goto L17;
        r0 = r1.getContext();
        goto L18
    L17:
        r0 = com.applovin.impl.sdk.k.k();
        goto L18
    }

    @Override // com.applovin.impl.n9
    public void a(ViewGroup r13) {
        this.L.a(this.R, this.P, this.S, this.O, this.T, this.Q, this.M, this.i, this.j, null, r13);
        com.applovin.impl.adview.k r14 = this.j;
        if (r14 == null) goto L5;
        r14.b();
    L5:
        this.N.a(true);
        if (this.a.Z0() == false) goto L9;
        this.F.b(this.a, new y60(this));
    L9:
        if (this.a0 == false) goto L11;
        W();
    L11:
        this.i.renderAd(this.a);
        if (this.P == null) goto L14;
        this.b.l0().a(new kn(this.b, "scheduleSkipButton", new z60(this)), sm.b.d, this.a.l0(), true);
    L14:
        super.d(this.b0);
    }

    @Override // com.applovin.impl.n9
    protected void a(final String r4, long r5) {
        super.a(r4, r5);
        if (this.S != null) goto L5;
        return;
    L5:
        if (r5 >= 0) goto L7;
        return;
    L7:
        if (StringUtils.isValidString(r4) == true) goto L9;
        return;
    L9:
        if (((Boolean) this.b.a(oj.R2)).booleanValue() == false) goto L15;
        a(new s60(this, r4), r5);
        return;
    }

    protected void a0() {
        boolean r0 = this.b0;
        this.b0 = !r0;
        this.N.a(r0 ? 1.0f : 0.0f);
        e(this.b0);
        a(this.b0, 0);
    }

    @Override // com.applovin.impl.gb.a
    public void b() {
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.c.a("AppLovinFullscreenActivity", "Skipping video from prompt");
    L5:
        F();
    }

    @Override // com.applovin.impl.gb.a
    public void c() {
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.c.a("AppLovinFullscreenActivity", "Continue video from prompt - will resume in onWindowFocusChanged(true) when alert dismisses");
        return;
    }

    protected void c(long r1) {
        this.c0 = r1;
    }

    @Override // com.applovin.impl.n9
    public void c(boolean r3) {
        super.c(r3);
        if (r3 == false) goto L8;
        a(0);
        if (this.e0 == false) goto L12;
        this.Z.b();
        return;
    L12:
        return;
    L8:
        if (this.e0 == false) goto L10;
        this.Z.c();
        return;
    L10:
        z();
    }

    protected void d(String r4) {
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.c.b("AppLovinFullscreenActivity", "Encountered media error: " + r4 + " for ad: " + this.a);
    L6:
        if (this.h0.compareAndSet(false, true) == true) goto L8;
        return;
    L8:
        if (zp.a(oj.j1, this.b) == false) goto L10;
        this.b.D().d(this.a, com.applovin.impl.sdk.k.k());
    L10:
        AppLovinAdDisplayListener r0 = this.D;
        if ((r0 instanceof lb) == false) goto L14;
        ((lb) r0).onAdDisplayFailed(r4);
    L14:
        if ((this.a instanceof bq) == false) goto L16;
        String r1 = "handleVastExoPlayerError";
    L17:
        this.b.B().a(r1, r4, this.a);
        f();
        return;
    L16:
        r1 = "handleExoPlayerError";
        goto L17
    }

    protected void e(boolean r3) {
        if (x3.f() == false) goto L12;
        Activity r0 = this.d;
        if (r3 == false) goto L7;
        int r1 = com.live.party.R.drawable.applovin_ic_unmute_to_mute;
    L8:
        AnimatedVectorDrawable r2 = (AnimatedVectorDrawable) r0.getDrawable(r1);
        if (r2 == null) goto L12;
        this.R.setScaleType(ImageView.ScaleType.FIT_XY);
        this.R.setImageDrawable(r2);
        r2.start();
        return;
    L7:
        r1 = com.live.party.R.drawable.applovin_ic_mute_to_unmute;
    L12:
        if (r3 == false) goto L14;
        Uri r4 = this.a.L();
    L15:
        ImageViewUtils.setImageUri(this.R, r4, this.b);
        return;
    L14:
        r4 = this.a.e0();
        goto L15
    }

    @Override // com.applovin.impl.n9
    public void f() {
        this.Y.a();
        this.Z.a();
        this.W.removeCallbacksAndMessages(null);
        this.X.removeCallbacksAndMessages(null);
        q();
        super.f();
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "FullscreenVideoAdExoPlayerPresenter";
    }

    @Override // com.applovin.impl.n9
    public void i() {
        super.i();
        V();
    }

    @Override // com.applovin.impl.n9
    public void j() {
        super.j();
        this.L.a(this.S);
        this.L.a(this.P);
        if (l() == true) goto L5;
    L6:
        V();
        return;
    L5:
        if (this.e0 == true) goto L6;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage r6) {
        if ("video_caching_failed".equals(r6.getTopic()) == false) goto L20;
        Bundle r7 = r6.getMessageData();
        if (r7.getLong("ad_id") == this.a.getAdIdNumber()) goto L7;
        return;
    L7:
        if (this.a0 == false) goto L22;
        int r0 = r7.getInt("load_response_code");
        String r8 = r7.getString("load_exception_message");
        if (r8 != null) goto L15;
        if (r0 < 200) goto L15;
        if (r0 >= 300) goto L15;
        return;
    L15:
        if (this.f0 == false) goto L17;
        return;
    L17:
        if (this.N.isPlaying() == true) goto L25;
        d("Video cache error during stream. ResponseCode=" + r0 + ", exception=" + r8);
        return;
    L25:
        return;
    L22:
        return;
    }

    @Override // com.applovin.impl.n9
    protected void q() {
        super.a(E(), this.a0, H(), this.j0);
    }

    @Override // com.applovin.impl.n9
    public void v() {
        if (((Boolean) this.b.a(oj.i6)).booleanValue() == false) goto L5;
        ur.b(this.S);
        this.S = null;
    L5:
        this.N.V();
        if (this.a0 == false) goto L8;
        AppLovinCommunicator.getInstance(this.d).unsubscribe(this, "video_caching_failed");
    L8:
        super.v();
    }

    @Override // com.applovin.impl.n9
    public void z() {
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.c.a("AppLovinFullscreenActivity", "Pausing video");
    L6:
        if (this.N.isPlaying() == false) goto L11;
        this.g0 = this.N.getCurrentPosition();
        this.N.a(false);
        this.Y.c();
        if (com.applovin.impl.sdk.t.a() == false) goto L15;
        com.applovin.impl.sdk.t r0 = this.c;
        String r2 = "Paused video at position " + this.g0 + "ms";
    L13:
        r0.a("AppLovinFullscreenActivity", r2);
        return;
    L15:
        return;
    L11:
        if (com.applovin.impl.sdk.t.a() == false) goto L16;
        r0 = this.c;
        r2 = "Nothing to pause";
        goto L13
    }
}
