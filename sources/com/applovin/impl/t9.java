package com.applovin.impl;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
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
import com.applovin.impl.adview.AppLovinVideoView;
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
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class t9 extends n9 implements AppLovinCommunicatorSubscriber {
    private final u9 L;
    private MediaPlayer M;
    protected final AppLovinVideoView N;
    protected final o O;
    protected final com.applovin.impl.adview.g P;
    protected f3 Q;
    protected final ImageView R;
    protected com.applovin.impl.adview.l S;
    protected final ProgressBar T;
    protected ProgressBar U;
    protected ImageView V;
    private final e W;
    private final d X;
    private final Handler Y;
    private final Handler Z;
    protected final t4 a0;
    protected final t4 b0;
    private final boolean c0;
    protected boolean d0;
    protected long e0;
    private int f0;
    private int g0;
    protected boolean h0;
    private boolean i0;
    private final AtomicBoolean j0;
    private final AtomicBoolean k0;
    private long l0;
    private long m0;

    class a implements t4.b {
        final /* synthetic */ int a;
        final /* synthetic */ t9 b;

        a(t9 r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.applovin.impl.t4.b
        public void a() {
            t9 r0 = this.b;
            if (r0.Q == null) goto L11;
            long r1 = ((long) this.a) - TimeUnit.MILLISECONDS.toSeconds(r0.N.getCurrentPosition());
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
        final /* synthetic */ t9 b;

        b(t9 r1, Integer r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.applovin.impl.t4.b
        public void a() {
            t9 r0 = this.b;
            if (r0.h0 == false) goto L5;
            r0.T.setVisibility(8);
            return;
        L5:
            this.b.T.setProgress((int) ((r0.N.getCurrentPosition() / this.b.e0) * this.a.intValue()));
        }

        @Override // com.applovin.impl.t4.b
        public boolean b() {
            return !this.b.h0;
        }
    }

    class c implements t4.b {
        final /* synthetic */ long a;
        final /* synthetic */ Integer b;
        final /* synthetic */ Long c;
        final /* synthetic */ t9 d;

        c(t9 r1, long r2, Integer r4, Long r5) {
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
        final /* synthetic */ t9 a;

        private d(t9 r1) {
            this.a = r1;
        }

        /* synthetic */ d(t9 r1, a r2) {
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

    private class e implements MediaPlayer.OnPreparedListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnCompletionListener, AppLovinTouchToClickListener.OnClickListener {
        final /* synthetic */ t9 a;

        private e(t9 r1) {
            this.a = r1;
        }

        /* synthetic */ e(t9 r1, a r2) {
            this(r1);
        }

        @Override // com.applovin.impl.adview.AppLovinTouchToClickListener.OnClickListener
        public void onClick(View r2, MotionEvent r3) {
            this.a.a(r3, null);
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer r3) {
            com.applovin.impl.sdk.t r4 = this.a.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            this.a.c.a("AppLovinFullscreenActivity", "Video completed");
        L5:
            t9.a(this.a, true);
            t9 r5 = this.a;
            if (r5.t == true) goto L9;
            r5.X();
            return;
        L9:
            if (r5.l() == false) goto L13;
            t9.d(this.a);
            return;
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer r3, int r4, int r5) {
            this.a.d("Video view error (" + r4 + "," + r5 + ")");
            this.a.N.start();
            return true;
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer r3, int r4, int r5) {
            com.applovin.impl.sdk.t r6 = this.a.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L6;
            this.a.c.a("AppLovinFullscreenActivity", "MediaPlayer Info: (" + r4 + ", " + r5 + ")");
        L6:
            if (r4 != 701) goto L9;
            this.a.W();
            return false;
        L9:
            if (r4 != 3) goto L17;
            this.a.a0.b();
            t9 r7 = this.a;
            if (r7.P == null) goto L13;
            t9.c(r7);
        L13:
            this.a.G();
            if (this.a.F.b() == false) goto L22;
            this.a.z();
            return false;
        L22:
            return false;
        L17:
            if (r4 != 702) goto L24;
            this.a.G();
            return false;
        L24:
            return false;
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer r5) {
            t9.a(this.a, r5);
            r5.setOnInfoListener(t9.b(this.a));
            r5.setOnErrorListener(t9.b(this.a));
            float r0 = !this.a.d0 ? 1 : 0;
            r5.setVolume(r0, r0);
            this.a.u = (int) TimeUnit.MILLISECONDS.toSeconds(r5.getDuration());
            this.a.c(r5.getDuration());
            this.a.R();
            com.applovin.impl.sdk.t r6 = this.a.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L6;
            this.a.c.a("AppLovinFullscreenActivity", "MediaPlayer prepared: " + t9.a(this.a));
            return;
        }
    }

    private class f implements View.OnClickListener {
        final /* synthetic */ t9 a;

        private f(t9 r1) {
            this.a = r1;
        }

        /* synthetic */ f(t9 r1, a r2) {
            this(r1);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r4) {
            t9 r0 = this.a;
            if (r4 != r0.P) goto L6;
            r0.Y();
            return;
        L6:
            if (r4 != r0.R) goto L9;
            r0.Z();
            return;
        L9:
            if (com.applovin.impl.sdk.t.a() == false) goto L14;
            this.a.c.b("AppLovinFullscreenActivity", "Unhandled click on widget: " + r4);
            return;
        }
    }

    public t9(com.applovin.impl.sdk.ad.b r8, Activity r9, Map r10, com.applovin.impl.sdk.k r11, AppLovinAdClickListener r12, AppLovinAdDisplayListener r13, AppLovinAdVideoPlaybackListener r14) {
        super(r8, r9, r10, r11, r12, r13, r14);
        this.L = new u9(this.a, this.d, this.b);
        a r15 = null;
        this.V = null;
        e r16 = new e(this, r15);
        this.W = r16;
        d r17 = new d(this, r15);
        this.X = r17;
        Handler r18 = new Handler(Looper.getMainLooper());
        this.Y = r18;
        Handler r0 = new Handler(Looper.getMainLooper());
        this.Z = r0;
        t4 r1 = new t4(r18, this.b);
        this.a0 = r1;
        this.b0 = new t4(r0, this.b);
        boolean r19 = this.a.G0();
        this.c0 = r19;
        this.d0 = zp.e(this.b);
        this.g0 = -1;
        this.j0 = new AtomicBoolean();
        this.k0 = new AtomicBoolean();
        this.l0 = -2;
        this.m0 = 0;
        if (r8.hasVideoUrl() == false) goto L37;
        if (zp.a(oj.n1, r11) == false) goto L7;
        a(!r19);
    L7:
        AppLovinVideoView r2 = new AppLovinVideoView(r9);
        this.N = r2;
        r2.setOnPreparedListener(r16);
        r2.setOnCompletionListener(r16);
        r2.setOnErrorListener(r16);
        r2.setOnTouchListener(new AppLovinTouchToClickListener(r11, oj.A0, r9, r16));
        r8.e().putString("video_view_address", ar.a(r2));
        f r110 = new f(this, r15);
        if (r8.k0() < 0) goto L10;
        com.applovin.impl.adview.g r3 = new com.applovin.impl.adview.g(r8.b0(), r9);
        this.P = r3;
        r3.setVisibility(8);
        r3.setOnClickListener(r110);
    L11:
        boolean r4 = true;
        if (a(this.d0, r11) == false) goto L14;
        ImageView r5 = new ImageView(r9);
        this.R = r5;
        r5.setScaleType(ImageView.ScaleType.FIT_CENTER);
        r5.setClickable(true);
        r5.setOnClickListener(r110);
        e(this.d0);
    L15:
        String r111 = r8.g0();
        if (StringUtils.isValidString(r111) == false) goto L18;
        sr r6 = new sr(r11);
        r6.a(new WeakReference(r17));
        com.applovin.impl.adview.l r112 = new com.applovin.impl.adview.l(r8.f0(), r8, r6, r9);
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
        if (r4 == false) goto L32;
        this.Q = new f3(r9);
        int r115 = r8.q();
        this.Q.setTextColor(r115);
        this.Q.setTextSize(((Integer) r11.a(oj.m2)).intValue());
        this.Q.setFinishedStrokeColor(r115);
        this.Q.setFinishedStrokeWidth(((Integer) r11.a(oj.l2)).intValue());
        this.Q.setMax(r114);
        this.Q.setProgress(r114);
        r1.a("COUNTDOWN_CLOCK", TimeUnit.SECONDS.toMillis(1), new a(this, r114));
    L32:
        if (r8.r0() == false) goto L34;
        Long r116 = (Long) r11.a(oj.C2);
        Integer r117 = (Integer) r11.a(oj.D2);
        ProgressBar r118 = new ProgressBar(r9, null, R.attr.progressBarStyleHorizontal);
        this.T = r118;
        a(r118, r8.q0(), r117.intValue());
        r1.a("PROGRESS_BAR", r116.longValue(), new b(this, r117));
        return;
    L34:
        this.T = null;
        return;
    L26:
        r4 = false;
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
    L37:
        throw new IllegalStateException("Attempting to use fullscreen video ad presenter for non-video ad");
    }

    public static /* synthetic */ void E(t9 r0, boolean r1, long r2) {
        r0.b(r1, r2);
    }

    public static /* synthetic */ void F(t9 r0) {
        r0.J();
    }

    public static /* synthetic */ void G(t9 r0, String r1) {
        r0.e(r1);
    }

    public static /* synthetic */ void H(t9 r0) {
        r0.N();
    }

    public static /* synthetic */ void I(t9 r0) {
        r0.O();
    }

    private /* synthetic */ void J() {
        o r0 = this.O;
        if (r0 == null) goto L6;
        r0.b();
        return;
    }

    public static /* synthetic */ void J(t9 r0) {
        r0.K();
    }

    private /* synthetic */ void K() {
        o r0 = this.O;
        if (r0 == null) goto L6;
        r0.a();
        final o r1 = this.O;
        Objects.requireNonNull(r1);
        a(new p70(r1), 2000);
        return;
    }

    public static /* synthetic */ void K(t9 r0) {
        r0.Q();
    }

    private /* synthetic */ void L() {
        this.l0 = -1;
        this.m0 = SystemClock.elapsedRealtime();
    }

    public static /* synthetic */ void L(t9 r0) {
        r0.M();
    }

    private /* synthetic */ void M() {
        a(250);
    }

    public static /* synthetic */ void M(t9 r0) {
        r0.S();
    }

    private /* synthetic */ void N() {
        o r0 = this.O;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    public static /* synthetic */ void N(t9 r0) {
        r0.L();
    }

    private /* synthetic */ void O() {
        this.q = SystemClock.elapsedRealtime();
    }

    private void P() {
        rq r0 = this.a.i0();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.j() == true) goto L7;
        return;
    L7:
        if (this.h0 == true) goto L18;
        com.applovin.impl.adview.l r1 = this.S;
        if (r1 != null) goto L11;
        return;
    L11:
        if (r1.getVisibility() != 4) goto L13;
        final boolean r2 = true;
    L14:
        final long r3 = r0.h();
        AppLovinSdkUtils.runOnUiThread(new o70(this, r2, r3));
        return;
    L13:
        r2 = false;
        goto L14
    }

    private void Q() {
        if (this.h0 == false) goto L9;
        if (com.applovin.impl.sdk.t.a() == false) goto L24;
        this.c.k("AppLovinFullscreenActivity", "Skip video resume - postitial shown");
        return;
    L24:
        return;
    L9:
        if (this.b.f0().isApplicationPaused() == false) goto L15;
        if (com.applovin.impl.sdk.t.a() == false) goto L25;
        this.c.k("AppLovinFullscreenActivity", "Skip video resume - app paused");
        return;
    L25:
        return;
    L15:
        if (this.g0 < 0) goto L21;
        if (com.applovin.impl.sdk.t.a() == false) goto L19;
        this.c.a("AppLovinFullscreenActivity", "Resuming video at position " + this.g0 + "ms for MediaPlayer: " + this.M);
    L19:
        this.N.seekTo(this.g0);
        this.N.start();
        this.a0.b();
        this.g0 = -1;
        a(new f70(this), 250);
        return;
    L21:
        if (com.applovin.impl.sdk.t.a() == false) goto L27;
        this.c.a("AppLovinFullscreenActivity", "Invalid last video position");
        return;
    }

    private void S() {
        if (this.k0.compareAndSet(false, true) == false) goto L6;
        a(this.P, this.a.k0(), new h70(this));
        return;
    }

    private void V() {
        this.L.a(this.l);
        this.q = SystemClock.elapsedRealtime();
    }

    static /* synthetic */ MediaPlayer a(t9 r0) {
        return r0.M;
    }

    static /* synthetic */ MediaPlayer a(t9 r0, MediaPlayer r1) {
        r0.M = r1;
        return r1;
    }

    private void a(ProgressBar r1, int r2, int r3) {
        r1.setMax(r3);
        r1.setPadding(0, 0, 0, 0);
        if (x3.f() == false) goto L6;
        r1.setProgressTintList(ColorStateList.valueOf(r2));
        return;
    }

    static /* synthetic */ boolean a(t9 r0, boolean r1) {
        r0.i0 = r1;
        return r1;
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

    static /* synthetic */ e b(t9 r0) {
        return r0.W;
    }

    private /* synthetic */ void b(boolean r2, long r3) {
        if (r2 == false) goto L5;
        ar.a(this.S, r3, null);
        return;
    L5:
        ar.b(this.S, r3, null);
    }

    static /* synthetic */ void c(t9 r0) {
        r0.S();
    }

    static /* synthetic */ void d(t9 r0) {
        r0.V();
    }

    private /* synthetic */ void e(String r4) {
        ur.a(this.S, r4, "AppLovinFullscreenActivity", this.b);
    }

    private void e(boolean r3) {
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

    private void f(boolean r2) {
        this.f0 = E();
        if (r2 == false) goto L5;
        this.N.pause();
        return;
    L5:
        this.N.stopPlayback();
    }

    @Override // com.applovin.impl.n9
    public void A() {
        a(null);
    }

    protected int E() {
        long r0 = this.N.getCurrentPosition();
        if (this.i0 == false) goto L7;
        return 100;
    L7:
        if (r0 <= 0) goto L11;
        return (int) ((r0 / this.e0) * 100.0f);
    L11:
        return this.f0;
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
        AppLovinSdkUtils.runOnUiThread(new g70(this));
    }

    protected boolean H() {
        if (this.a.W0() == false) goto L7;
        return this.I;
    L7:
        return I();
    }

    protected boolean I() {
        if (E() < this.a.m0()) goto L5;
        return true;
    L5:
        return false;
    }

    protected void R() {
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
        long r5 = this.e0;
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

    protected boolean T() {
        if (this.v == false) goto L5;
    L9:
        return false;
    L5:
        if (this.h0 == true) goto L9;
        if (this.N.isPlaying() == false) goto L9;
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
        AppLovinSdkUtils.runOnUiThread(new k70(this));
    }

    public void X() {
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.c.a("AppLovinFullscreenActivity", "Showing postitial...");
    L5:
        f(this.a.c1());
        long r3 = this.a.T();
        if (r3 <= 0) goto L8;
        this.r = 0;
        Long r6 = (Long) this.b.a(oj.L2);
        Integer r5 = (Integer) this.b.a(oj.O2);
        ProgressBar r0 = new ProgressBar(this.d, null, R.attr.progressBarStyleHorizontal);
        this.U = r0;
        a(r0, this.a.S(), r5.intValue());
        this.b0.a("POSTITIAL_PROGRESS_BAR", r6.longValue(), new c(this, r3, r5, r6));
        this.b0.b();
    L8:
        this.L.a(this.k, this.j, this.i, this.U);
        a("javascript:al_onPoststitialShow(" + this.y + "," + this.z + ");", this.a.D());
        if (this.k == null) goto L14;
        long r1 = this.a.p();
        com.applovin.impl.adview.g r2 = this.k;
        if (r1 < 0) goto L13;
        a(r2, this.a.p(), new l70(this));
        goto L14
    L13:
        r2.setVisibility(0);
    L14:
        ArrayList r4 = new ArrayList();
        com.applovin.impl.adview.g r7 = this.k;
        if (r7 == null) goto L17;
        r4.add(new kg(r7, FriendlyObstructionPurpose.CLOSE_AD, "close button"));
    L17:
        com.applovin.impl.adview.k r8 = this.j;
        if (r8 != null) goto L20;
    L22:
        ProgressBar r9 = this.U;
        if (r9 == null) goto L25;
        r4.add(new kg(r9, FriendlyObstructionPurpose.OTHER, "postitial progress bar"));
    L25:
        this.a.getAdEventTracker().b(this.i, r4);
        t();
        this.h0 = true;
        return;
    L20:
        if (r8.a() == false) goto L22;
        com.applovin.impl.adview.k r10 = this.j;
        r4.add(new kg(r10, FriendlyObstructionPurpose.NOT_VISIBLE, r10.getIdentifier()));
        goto L22
    }

    public void Y() {
        this.l0 = SystemClock.elapsedRealtime() - this.m0;
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.c.a("AppLovinFullscreenActivity", "Attempting to skip video with skip time: " + this.l0 + "ms");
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
        MediaPlayer r0 = this.M;
        if (r0 != null) goto L8;
        return;
    L8:
        float r1 = this.d0 ? 1.0f : 0.0f;     // Catch: Throwable -> L7
        r0.setVolume(r1, r1);     // Catch: Throwable -> L7
        boolean r2 = !this.d0;     // Catch: Throwable -> L7
        this.d0 = r2;     // Catch: Throwable -> L7
        e(r2);     // Catch: Throwable -> L7
        a(this.d0, 0);     // Catch: Throwable -> L7
        return;
    }

    @Override // com.applovin.impl.n9
    public void a(long r2) {
        a(new n70(this), r2);
    }

    protected void a(MotionEvent r9, Bundle r10) {
        if (this.a.F0() == true) goto L5;
        P();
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
        this.L.a(this.R, this.P, this.S, this.O, this.T, this.Q, this.N, this.i, this.j, this.V, r13);
        if (x3.i() == false) goto L7;
        String r14 = this.b.g0().getExtraParameters().get("audio_focus_request");
        if (r14 == null) goto L7;
        e70.a(this.N, Integer.parseInt(r14));
    L7:
        StrictMode.ThreadPolicy r15 = StrictMode.allowThreadDiskReads();
        if (zp.a(oj.n1, this.b) == true) goto L10;
        b(!this.c0);
    L10:
        this.N.setVideoURI(this.a.s0());
        StrictMode.setThreadPolicy(r15);
        if (this.a.Z0() == false) goto L13;
        this.F.b(this.a, new i70(this));
    L13:
        com.applovin.impl.adview.k r16 = this.j;
        if (r16 == null) goto L16;
        r16.b();
    L16:
        this.N.start();
        if (this.c0 == false) goto L19;
        W();
    L19:
        this.i.renderAd(this.a);
        if (this.P == null) goto L22;
        this.b.l0().a(new kn(this.b, "scheduleSkipButton", new j70(this)), sm.b.d, this.a.l0(), true);
    L22:
        super.d(this.d0);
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
        a(new m70(this, r4), r5);
        return;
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
        this.e0 = r1;
    }

    @Override // com.applovin.impl.n9
    public void c(boolean r3) {
        super.c(r3);
        if (r3 == false) goto L8;
        a(0);
        if (this.h0 == false) goto L12;
        this.b0.b();
        return;
    L12:
        return;
    L8:
        if (this.h0 == false) goto L10;
        this.b0.c();
        return;
    L10:
        z();
    }

    protected void d(String r4) {
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.c.b("AppLovinFullscreenActivity", "Encountered media error: " + r4 + " for ad: " + this.a);
    L6:
        if (this.j0.compareAndSet(false, true) == true) goto L8;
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
        String r1 = "handleVastVideoError";
    L17:
        this.b.B().a(r1, r4, this.a);
        f();
        return;
    L16:
        r1 = "handleVideoError";
        goto L17
    }

    @Override // com.applovin.impl.n9
    public void f() {
        this.a0.a();
        this.b0.a();
        this.Y.removeCallbacksAndMessages(null);
        this.Z.removeCallbacksAndMessages(null);
        q();
        super.f();
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "FullscreenVideoAdPresenter";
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
        if (this.h0 == true) goto L6;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage r6) {
        if ("video_caching_failed".equals(r6.getTopic()) == false) goto L20;
        Bundle r7 = r6.getMessageData();
        if (r7.getLong("ad_id") == this.a.getAdIdNumber()) goto L7;
        return;
    L7:
        if (this.c0 == false) goto L22;
        int r0 = r7.getInt("load_response_code");
        String r8 = r7.getString("load_exception_message");
        if (r8 != null) goto L15;
        if (r0 < 200) goto L15;
        if (r0 >= 300) goto L15;
        return;
    L15:
        if (this.i0 == false) goto L17;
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
        super.a(E(), this.c0, H(), this.l0);
    }

    @Override // com.applovin.impl.n9
    public void v() {
        if (com.applovin.impl.sdk.t.a() == false) goto L22;
        this.c.d("AppLovinFullscreenActivity", "Destroying video components");
    L22:
    L18:
        th = move-exception;
        com.applovin.impl.sdk.t.c("AppLovinFullscreenActivity", "Unable to destroy presenter", th);
    L20:
        super.v();
        return;
    L6:
        if (((Boolean) this.b.a(oj.i6)).booleanValue() == false) goto L9;
        ur.b(this.S);     // Catch: Throwable -> L18
        this.S = null;     // Catch: Throwable -> L18
    L9:
        if (this.c0 == false) goto L11;
        AppLovinCommunicator.getInstance(this.d).unsubscribe(this, "video_caching_failed");     // Catch: Throwable -> L18
    L11:
        AppLovinVideoView r0 = this.N;     // Catch: Throwable -> L18
        if (r0 == null) goto L14;
        r0.pause();     // Catch: Throwable -> L18
        this.N.stopPlayback();     // Catch: Throwable -> L18
    L14:
        MediaPlayer r1 = this.M;     // Catch: Throwable -> L18
        if (r1 == null) goto L20;
        r1.release();     // Catch: Throwable -> L18
        goto L20
    }

    @Override // com.applovin.impl.n9
    public void z() {
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.c.a("AppLovinFullscreenActivity", "Pausing video");
    L5:
        this.g0 = this.N.getCurrentPosition();
        this.N.pause();
        this.a0.c();
        if (com.applovin.impl.sdk.t.a() == false) goto L9;
        this.c.a("AppLovinFullscreenActivity", "Paused video at position " + this.g0 + "ms");
        return;
    }
}
