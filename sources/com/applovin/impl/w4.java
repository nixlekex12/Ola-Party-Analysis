package com.applovin.impl;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.applovin.creative.MaxCreativeDebuggerActivity;
import com.applovin.creative.MaxCreativeDebuggerDisplayedAdActivity;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.live.party.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class w4 implements q6.a {
    private static WeakReference m;
    private static final AtomicBoolean n = null;
    private final com.applovin.impl.sdk.k a;
    private final Context b;
    private final List c;
    private final Object d;
    private final v4 e;
    private WeakReference f;
    private q6 g;
    private ho h;
    private int i;
    private boolean j;
    private long k;
    private boolean l;

    class a extends p {
        final /* synthetic */ w4 a;

        a(w4 r1) {
            this.a = r1;
        }

        @Override // com.applovin.impl.p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity r2, Bundle r3) {
            if ((r2 instanceof MaxCreativeDebuggerActivity) == false) goto L11;
            com.applovin.impl.sdk.t.g("AppLovinSdk", "Started Creative Debugger");
            if (w4.a(this.a) == true) goto L7;
        L8:
            MaxCreativeDebuggerActivity r4 = (MaxCreativeDebuggerActivity) r2;
            w4.a(new WeakReference(r4));
            r4.a(w4.b(this.a), w4.c(this.a).e());
        L9:
            w4.d().set(false);
            return;
        L7:
            if (w4.c().get() == r2) goto L9;
        }

        @Override // com.applovin.impl.p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity r2) {
            if ((r2 instanceof MaxCreativeDebuggerActivity) == false) goto L6;
            com.applovin.impl.sdk.t.g("AppLovinSdk", "Creative Debugger destroyed");
            w4.a(null);
            return;
        }
    }

    class b implements r.b {
        final /* synthetic */ Object a;
        final /* synthetic */ w4 b;

        b(w4 r1, Object r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.applovin.impl.r.b
        public /* bridge */ /* synthetic */ void a(Activity r1) {
            a((MaxCreativeDebuggerDisplayedAdActivity) r1);
        }

        public void a(MaxCreativeDebuggerDisplayedAdActivity r5) {
            r5.a(new u6(this.a, w4.c(this.b).E().b()), w4.c(this.b));
            w4.d().set(false);
        }
    }

    static {
        n = new AtomicBoolean();
    }

    public w4(com.applovin.impl.sdk.k r3) {
        this.c = new ArrayList(10);
        this.d = new Object();
        this.f = new WeakReference(null);
        this.a = r3;
        Context r4 = com.applovin.impl.sdk.k.k();
        this.b = r4;
        this.e = new v4(r4);
    }

    private Bundle a(Object r6) {
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.a.L().a("CreativeDebuggerService", "Retrieving Ad Review info for ad: " + r6);
    L5:
        String r7 = zp.a(r6);
        Bundle r0 = this.a.h().a(r7);
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L8;
        this.a.L().a("CreativeDebuggerService", "Serve id: " + r7);
    L8:
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L11;
        this.a.L().a("CreativeDebuggerService", "Public data: " + r0);
    L11:
        if (r0 == null) goto L17;
        Iterator<String> r8 = r0.keySet().iterator();
    L14:
        if (r8.hasNext() == false) goto L16;
        String r1 = r8.next();
        Object r2 = r0.get(r1);
        r0.remove(r1);
        BundleUtils.put(StringUtils.toHumanReadableString(r1), r2, r0);
        goto L14
    L16:
        return r0;
    L17:
        return null;
    }

    private View a(final FrameLayout r6, Activity r7) {
        int r0 = AppLovinSdkUtils.dpToPx(r7, 40);
        int r1 = r0 / 10;
        FrameLayout.LayoutParams r2 = new FrameLayout.LayoutParams(r0, r0, 8388629);
        r2.setMargins(r1, r1, r1, r1);
        ImageButton r3 = new ImageButton(r7);     // Catch: Throwable -> L5
        r3.setImageDrawable(r7.getResources().getDrawable(R.drawable.applovin_ic_white_small));     // Catch: Throwable -> L5
        r3.setScaleType(ImageView.ScaleType.FIT_CENTER);     // Catch: Throwable -> L5
        r3.setPadding(r1, r1, r1, r1 * 2);     // Catch: Throwable -> L5
        View r4 = r3;
    L6:
        r4.setLayoutParams(r2);
        r4.setBackground(f());
        if (this.j == false) goto L9;
        r4.setOnTouchListener(new y80(this, r6));
    L11:
        if (x3.f() == false) goto L13;
        r4.setElevation(AppLovinSdkUtils.dpToPx(r7, 5));
    L13:
        return r4;
    L9:
        r4.setOnClickListener(new z80(this));
    L5:
        Button r5 = new Button(r7);
        r5.setText("ⓘ");
        r5.setTextColor(-1);
        r5.setAllCaps(false);
        r5.setTextSize(2, 20.0f);
        r5.setPadding(0, 0, 0, 0);
        r4 = r5;
        goto L6
    }

    static /* synthetic */ WeakReference a(WeakReference r0) {
        m = r0;
        return r0;
    }

    private /* synthetic */ void a(View r1) {
        n();
    }

    private /* synthetic */ void a(View r2, FrameLayout r3) {
        if (r2.getParent() == null) goto L5;
        return;
    L5:
        if (this.f.get() == null) goto L9;
        r3.addView(r2);
        return;
    }

    private /* synthetic */ void a(View r6, FrameLayout r7, ViewTreeObserver r8, ViewTreeObserver.OnGlobalLayoutListener r9) {
        if (this.k > 0) goto L5;
    L7:
        b(r6, r7);
    L9:
        if (r8.isAlive() == false) goto L12;
        r8.removeOnGlobalLayoutListener(r9);
        return;
    L12:
        return;
    L5:
        if (this.j == false) goto L7;
        r6.setVisibility(4);
        goto L9
    }

    private /* synthetic */ boolean a(FrameLayout r5, View r6, MotionEvent r7) {
        if (r7.getAction() != 0) goto L6;
        this.k = SystemClock.elapsedRealtime();
        AppLovinSdkUtils.runOnUiThreadDelayed(new x80(this), TimeUnit.SECONDS.toMillis(10));
    L13:
        return true;
    L6:
        if (r7.getAction() == 1) goto L10;
        if (r7.getAction() != 3) goto L13;
    L10:
        if (r6.getVisibility() != 0) goto L12;
        this.k = 0;
        n();
        goto L13
    L12:
        b(r6, r5);
        goto L13
    }

    static /* synthetic */ boolean a(w4 r0) {
        return r0.h();
    }

    static /* synthetic */ v4 b(w4 r0) {
        return r0.e;
    }

    private void b(View r5, FrameLayout r6) {
        if (this.j == false) goto L5;
        r5.setOnTouchListener(null);
        this.k = 0;
    L5:
        r6.removeView(r5);
        this.f = new WeakReference(null);
    }

    static /* synthetic */ com.applovin.impl.sdk.k c(w4 r0) {
        return r0.a;
    }

    static /* synthetic */ WeakReference c() {
        return m;
    }

    private boolean c(Object r2) {
        if ((r2 instanceof com.applovin.impl.sdk.ad.b) == false) goto L6;
        MaxAdFormat r3 = ((com.applovin.impl.sdk.ad.b) r2).getAdZone().d();
    L9:
        if (r3 != null) goto L11;
    L13:
        return false;
    L11:
        if (r3.isFullscreenAd() == false) goto L13;
        return true;
    L6:
        if ((r2 instanceof be) == false) goto L8;
        r3 = ((be) r2).getFormat();
        goto L9
    L8:
        r3 = null;
        goto L9
    }

    static /* synthetic */ AtomicBoolean d() {
        return n;
    }

    public static /* synthetic */ void d(w4 r0) {
        r0.j();
    }

    private void e() {
        if (g() == true) goto L5;
        return;
    L5:
        if (this.f.get() == null) goto L7;
        return;
    L7:
        if (h() == true) goto L23;
        Activity r0 = this.a.e().b();
        if (r0 != null) goto L15;
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L19;
        this.a.L().b("AppLovinSdk", "Failed to display Creative Debugger button");
        return;
    L19:
        return;
    L15:
        View r1 = r0.findViewById(android.R.id.content);
        if ((r1 instanceof FrameLayout) == false) goto L22;
        final FrameLayout r6 = (FrameLayout) r1;
        final View r2 = a(r6, r0);
        r6.addView(r2);
        AlphaAnimation r3 = new AlphaAnimation(0.0f, 1.0f);
        r3.setDuration(150);
        r2.startAnimation(r3);
        final ViewTreeObserver r7 = r1.getViewTreeObserver();
        final ViewTreeObserver.OnGlobalLayoutListener r8 = new v80(this, r2, r6);
        r7.addOnGlobalLayoutListener(r8);
        AppLovinSdkUtils.runOnUiThreadDelayed(new w80(this, r2, r6, r7, r8), TimeUnit.SECONDS.toMillis(5));
        this.f = new WeakReference(r2);
        return;
    L22:
        return;
    }

    public static /* synthetic */ void e(w4 r0, View r1, FrameLayout r2) {
        r0.a(r1, r2);
    }

    private void e(Object r4) {
        com.applovin.impl.sdk.t.g("AppLovinSdk", "Starting Creative Debugger for current fullscreen ad...");
        r.a(this.b, MaxCreativeDebuggerDisplayedAdActivity.class, this.a.e(), new b(this, r4));
    }

    private Drawable f() {
        GradientDrawable r0 = new GradientDrawable();
        r0.setShape(1);
        r0.setColor(Color.rgb(5, 131, 170));
        GradientDrawable r2 = new GradientDrawable();
        r2.setShape(1);
        r2.setColor(Color.rgb(2, 98, 127));
        StateListDrawable r3 = new StateListDrawable();
        r3.addState(new int[]{android.R.attr.state_pressed}, r2);
        r3.addState(new int[0], r0);
        return r3;
    }

    public static /* synthetic */ void f(w4 r0, View r1, FrameLayout r2, ViewTreeObserver r3, ViewTreeObserver.OnGlobalLayoutListener r4) {
        r0.a(r1, r2, r3, r4);
    }

    public static /* synthetic */ void g(w4 r0, View r1) {
        r0.a(r1);
    }

    private boolean h() {
        WeakReference r0 = m;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.get() == null) goto L7;
        return true;
    }

    public static /* synthetic */ boolean h(w4 r0, FrameLayout r1, View r2, MotionEvent r3) {
        return r0.a(r1, r2, r3);
    }

    private /* synthetic */ void i() {
        long r0 = TimeUnit.MILLISECONDS.toSeconds(SystemClock.elapsedRealtime() - this.k);
        if (this.k != 0) goto L5;
        return;
    L5:
        if (r0 < 10) goto L10;
        this.a.B().a(com.applovin.impl.sdk.o.b.k, "showingMediationDebuggerFromHoldingCreativeDebuggerButton");
        this.a.X0();
        return;
    }

    public static /* synthetic */ void i(w4 r0) {
        r0.i();
    }

    private /* synthetic */ void j() {
        this.i = 0;
    }

    public static /* synthetic */ void j(w4 r0) {
        r0.e();
    }

    private void m() {
        this.a.e().a(new a(this));
    }

    public String a(u6 r6) {
        Object r0 = r6.a();
        lc r1 = new lc();
        r1.b("Ad Info:\n");
        if ((r0 instanceof com.applovin.impl.sdk.ad.b) == false) goto L6;
        com.applovin.impl.sdk.ad.b r2 = (com.applovin.impl.sdk.ad.b) r0;
        r1.a("Network", "APPLOVIN").a(r2).b(r2);
    L8:
        r1.a(this.a);
        r1.a("Epoch Timestamp (ms)", Long.valueOf(r6.b()));
        if (this.a.y() == null) goto L11;
        String r7 = this.a.z().u();
    L12:
        lc r3 = r1.a("\nDebug Info:\n");
        if ("fireos".equals(r7) == false) goto L15;
        String r8 = "Fire OS";
    L16:
        lc r9 = r3.a("Platform", r8).a("AppLovin SDK Version", AppLovinSdk.VERSION).a("Plugin Version", this.a.a(oj.U3)).a("App Package Name", this.b.getPackageName()).a("Device", String.format("%s %s (%s)", new Object[]{Build.BRAND, Build.MODEL, Build.DEVICE})).a("OS Version", Build.VERSION.RELEASE).a("AppLovin Random Token", this.a.c0()).a("Ad Review Version", v.b()).a(a(r0));
        if (this.a.t0().c() == null) goto L19;
        String r4 = this.a.t0().c();
    L20:
        r9.a("User ID", r4).a("AEI", this.a.a(oj.z)).a("MEI", this.a.a(oj.A)).a("MD", this.a.a(oj.B));
        return r1.toString();
    L19:
        r4 = "None";
        goto L20
    L15:
        r8 = "Android";
        goto L16
    L11:
        r7 = this.a.x().v();
        goto L12
    L6:
        if ((r0 instanceof be) == false) goto L8;
        r1.a((be) r0);
        goto L8
    }

    @Override // com.applovin.impl.q6.a
    public void a() {
        int r0 = this.i;
        if ((r0 % 2) != 1) goto L6;
        this.i = r0 + 1;
    L6:
        if ((this.i / 2) != 2) goto L9;
        AppLovinSdkUtils.runOnUiThread(new u80(this));
        this.i = 0;
        this.h.a();
        return;
    }

    public void a(u6 r9, Context r10, boolean r11) {
        Object r0 = r9.a();
        String r12 = a(r9);
        lc r1 = new lc();
        if (r11 == false) goto L5;
        r1.b("Please describe the issue you had with this ad:\n\n\n\n");
    L5:
        r1.b(r12);
        String r13 = this.a.v().b(r0);
        if (r13 == null) goto L8;
        r1.a("\nBid Response:\n");
        r1.a(r13);
    L8:
        Intent r14 = new Intent("android.intent.action.SEND").setType("text/plain");
        String r3 = "AppLovin Ad Report";
        if ((r0 instanceof com.applovin.impl.sdk.ad.b) == false) goto L11;
        String r2 = "AppLovin Ad Report";
    L12:
        Intent r15 = Intent.createChooser(r14.putExtra("android.intent.extra.SUBJECT", r2).putExtra("android.intent.extra.TEXT", r1.toString()).setPackage(null), "Share Ad Report");
        if (r11 == true) goto L23;
    L20:
        r10.startActivity(r15);
        return;
    L23:
        Intent r16 = new Intent("android.intent.action.SENDTO", Uri.parse("mailto:"));     // Catch: ActivityNotFoundException -> L22
        if ((r0 instanceof com.applovin.impl.sdk.ad.b) == true) goto L18;
        r3 = "MAX Ad Report";
    L18:
        r10.startActivity(r16.putExtra("android.intent.extra.SUBJECT", r3).putExtra("android.intent.extra.TEXT", r1.toString()).setPackage("com.google.android.gm"));     // Catch: ActivityNotFoundException -> L22
        return;
    L11:
        r2 = "MAX Ad Report";
        goto L12
    }

    public String b(Object r3) {
        if ((r3 instanceof com.applovin.impl.sdk.ad.b) == false) goto L7;
        return ((com.applovin.impl.sdk.ad.b) r3).getOriginalFullResponse().toString();
    L7:
        if ((r3 instanceof be) == false) goto L15;
        String r0 = ((be) r3).C();
        if (ve.a(r3) == false) goto L14;
        JSONObject r4 = new w(r0, this.a).a();
        if (r4 == null) goto L14;
        return r4.toString();
    L14:
        return r0;
    L15:
        return null;
    }

    @Override // com.applovin.impl.q6.a
    public void b() {
        if (this.i != 0) goto L5;
        this.h = ho.a(TimeUnit.SECONDS.toMillis(3), this.a, new a90(this));
    L5:
        int r0 = this.i;
        if ((r0 % 2) != 0) goto L9;
        this.i = r0 + 1;
        return;
    }

    public void d(Object r7) {
        if (g() == true) goto L5;
        return;
    L5:
        if (r7 != null) goto L8;
        return;
    L8:
        if (ve.b(r7) == false) goto L13;
        if (c(r7) == true) goto L13;
        return;
    L13:
        if (ve.a(r7) == true) goto L15;
    L17:
        Object r0 = this.d;
        monitor-enter(r0);
        this.c.add(0, new u6(r7, System.currentTimeMillis()));     // Catch: Throwable -> L24
        if (this.c.size() <= 10) goto L22;
        List r8 = this.c;     // Catch: Throwable -> L24
        r8.remove(r8.size() - 1);     // Catch: Throwable -> L24
    L22:
        monitor-exit(r0);     // Catch: Throwable -> L24
        return;
    L24:
        th = move-exception;
        throw th;
    L15:
        if (c(r7) == false) goto L17;
    }

    public boolean g() {
        if (((Boolean) this.a.a(oj.D1)).booleanValue() == true) goto L5;
    L7:
        return false;
    L5:
        if (this.a.g0().isCreativeDebuggerEnabled() == false) goto L7;
        return true;
    }

    public void k() {
        q6 r0 = this.g;
        if (r0 == null) goto L6;
        r0.b();
        return;
    }

    public void l() {
        if (g() == true) goto L5;
        return;
    L5:
        this.j = ((Boolean) this.a.a(oj.E1)).booleanValue();
        if (this.g != null) goto L8;
        this.g = new q6(this.a, this);
    L8:
        this.g.a();
    }

    public void n() {
        if (h() == false) goto L5;
    L21:
        com.applovin.impl.sdk.t.h("AppLovinSdk", "Creative Debugger is already showing");
        return;
    L5:
        if (n.compareAndSet(false, true) == false) goto L21;
        Object r0 = this.a.E().a();
        if (r0 == null) goto L10;
        e(r0);
        return;
    L10:
        Object r1 = this.d;
        monitor-enter(r1);
        ArrayList r2 = new ArrayList(this.c);     // Catch: Throwable -> L18
        monitor-exit(r1);     // Catch: Throwable -> L18
        this.e.a(r2, this.a);
        if (this.l == true) goto L17;
        m();
        this.l = true;
    L17:
        com.applovin.impl.sdk.t.g("AppLovinSdk", "Starting Creative Debugger...");
        r.a(this.b, MaxCreativeDebuggerActivity.class);
        return;
    L18:
        th = move-exception;
        throw th;
    }
}
