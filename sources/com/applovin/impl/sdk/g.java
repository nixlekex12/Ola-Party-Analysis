package com.applovin.impl.sdk;

import android.app.Activity;
import android.app.ActivityManager;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.PixelCopy$OnPixelCopyFinishedListener;
import android.view.View;
import com.applovin.impl.oj;
import com.applovin.impl.zp;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class g {
    private final k a;
    private final t b;
    private final long c;
    private final long d;
    private final int e;
    private final int f;
    private final int g;
    private WeakReference h;
    private int i;
    private Integer j;
    private Handler k;
    private HandlerThread l;
    private final Runnable m;
    private c n;

    class a implements d {
        final /* synthetic */ int a;
        final /* synthetic */ int b;
        final /* synthetic */ g c;

        a(g r1, int r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.applovin.impl.sdk.g.d
        public void a(Bitmap r8) {
            int r0 = this.a / g.a(this.c);
            int r1 = this.b / g.a(this.c);
            int r2 = r0 / 2;
            int r3 = r1 / 2;
        L4:
            if (r3 >= this.b) goto L18;
            int r4 = r2;
        L7:
            if (r4 >= this.a) goto L17;
            int r5 = r8.getPixel(r4, r3);
            if (g.a(this.c, r5) == true) goto L10;
            if (g.d(this.c) != null) goto L16;
            g.a(this.c, Integer.valueOf(r5));
        L16:
            r4 = r4 + r0;
            goto L7
        L10:
            r8.recycle();
            g.b(this.c);
        L11:
            g.c(this.c);
            return;
        L17:
            r3 = r3 + r1;
            goto L4
        L18:
            g.e(this.c);
            r8.recycle();
            goto L11
        }

        @Override // com.applovin.impl.sdk.g.d
        public void a(boolean r1) {
            if (r1 == false) goto L4;
            g.f(this.c);
            return;
        L4:
            g.c(this.c);
        }
    }

    class b implements PixelCopy$OnPixelCopyFinishedListener {
        final /* synthetic */ d a;
        final /* synthetic */ Bitmap b;
        final /* synthetic */ g c;

        b(g r1, d r2, Bitmap r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public void onPixelCopyFinished(int r4) {
            if (r4 != 0) goto L4;
            this.a.a(this.b);
            return;
        L4:
            g.g(this.c);
            if (t.a() == false) goto L7;
            g.g(this.c).b("BlackViewDetector", "Failed to capture screenshot with error code: " + r4);
        L7:
            this.a.a(true);
        }
    }

    public interface c {
        void a(View r1);
    }

    private interface d {
        void a(Bitmap r1);

        void a(boolean r1);
    }

    public g(k r3) {
        this.h = new WeakReference(null);
        this.i = 0;
        this.j = null;
        this.m = new i0(this);
        this.a = r3;
        this.b = r3.L();
        this.c = ((Long) r3.a(oj.a6)).longValue();
        this.d = ((Long) r3.a(oj.Z5)).longValue();
        this.e = ((Integer) r3.a(oj.b6)).intValue();
        this.f = ((Integer) r3.a(oj.c6)).intValue();
        this.g = ((Integer) r3.a(oj.d6)).intValue();
    }

    static /* synthetic */ int a(g r0) {
        return r0.e;
    }

    static /* synthetic */ Integer a(g r0, Integer r1) {
        r0.j = r1;
        return r1;
    }

    private void a() {
        View r0 = (View) this.h.get();
        if (r0 == null) goto L5;
        Long r2 = (Long) this.a.a(oj.h6);
        if (r2.longValue() <= 0) goto L20;
        ActivityManager.MemoryInfo r3 = zp.a((ActivityManager) k.k().getSystemService("activity"));
        if (r3 == null) goto L20;
        if (r3.availMem >= r2.longValue()) goto L20;
        if (t.a() == false) goto L33;
        this.b.k("BlackViewDetector", "Cancelling black view detection due to low memory");
        return;
    L33:
        return;
    L20:
        if (t.a() == false) goto L22;
        this.b.a("BlackViewDetector", "Checking for black view: " + r0);
    L22:
        int r4 = r0.getMeasuredWidth();
        int r5 = r0.getMeasuredHeight();
        if (r4 == 0) goto L29;
        if (r5 == 0) goto L29;
        a(r0, new a(this, r4, r5));
        return;
    L29:
        if (t.a() == false) goto L31;
        this.b.k("BlackViewDetector", "Monitored view is not visible due to dimensions (width = " + r4 + ", height = " + r5 + ")");
    L31:
        f();
        d();
        return;
    L5:
        if (t.a() == false) goto L7;
        this.b.k("BlackViewDetector", "Monitored view no longer exists.");
    L7:
        g();
    }

    private /* synthetic */ void a(View r2) {
        c r0 = this.n;
        if (r0 == null) goto L6;
        r0.a(r2);
        return;
    }

    private void a(View r10, d r11) {
        if (Build.VERSION.SDK_INT < 26) goto L19;
        Activity r0 = this.a.e().a();
        if (r0 == null) goto L7;
        int r4 = r10.getMeasuredWidth();
        int r5 = r10.getMeasuredHeight();
        int[] r6 = new int[2];
        r10.getLocationInWindow(r6);
        int r3 = r6[0];
        int r7 = r6[1];
        Rect r12 = new Rect(r3, r7, r3 + r4, r7 + r5);
        Bitmap r8 = Bitmap.createBitmap(r4, r5, Bitmap.Config.ARGB_8888);     // Catch: Throwable -> L14
        h0.a(r0.getWindow(), r12, r8, new b(this, r11, r8), new Handler());     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        if (t.a() == false) goto L21;
        this.b.b("BlackViewDetector", "Failed to capture screenshot due to exception: " + th);
    L21:
        r11.a(true);
        return;
    L7:
        if (t.a() == false) goto L9;
        this.b.b("BlackViewDetector", "Failed to capture screenshot due to no active activity");
    L9:
        r11.a(false);
        return;
    L19:
        if (t.a() == false) goto L21;
        this.b.k("BlackViewDetector", "Unable to capture screenshots on views below API 26");
        goto L21
    }

    public static /* synthetic */ void a(g r0, View r1) {
        r0.a(r1);
    }

    private boolean a(int r9) {
        int r0 = Color.red(r9);
        int r1 = Color.green(r9);
        int r10 = Color.blue(r9);
        Integer r2 = this.j;
        if (r2 == null) goto L11;
        int r3 = Color.red(r2.intValue());
        int r5 = Color.green(this.j.intValue());
        int r6 = Color.blue(this.j.intValue());
        if (Math.abs(r0 - r3) <= this.g) goto L7;
    L10:
        boolean r4 = true;
    L12:
        int r7 = this.f;
        if (r0 > r7) goto L20;
        if (r1 > r7) goto L21;
        if (r10 > r7) goto L22;
        if (r4 == true) goto L23;
        return false;
    L23:
        return true;
    L22:
        return true;
    L21:
        return true;
    L20:
        return true;
    L7:
        if (Math.abs(r1 - r5) > this.g) goto L10;
        if (Math.abs(r10 - r6) > this.g) goto L10;
    L11:
        r4 = false;
        goto L12
    }

    static /* synthetic */ boolean a(g r0, int r1) {
        return r0.a(r1);
    }

    static /* synthetic */ void b(g r0) {
        r0.f();
    }

    private /* synthetic */ void c() {
        this.n = null;
    }

    static /* synthetic */ void c(g r0) {
        r0.d();
    }

    static /* synthetic */ Integer d(g r0) {
        return r0.j;
    }

    private void d() {
        long r0 = this.c;
        if (r0 <= 0) goto L14;
        if (this.i <= 1) goto L7;
    L6:
        e();
    L16:
        g();
        return;
    L7:
        Handler r2 = this.k;
        if (r2 == null) goto L11;
        r2.postDelayed(this.m, r0);
        return;
    L11:
        if (t.a() == false) goto L16;
        this.b.k("BlackViewDetector", "Monitoring handler was unexpectedly null");
        goto L16
    L14:
        if (this.i != 1) goto L16;
        goto L16
    }

    static /* synthetic */ int e(g r2) {
        int r0 = r2.i;
        r2.i = r0 + 1;
        return r0;
    }

    private void e() {
        final View r0 = (View) this.h.get();
        if (t.a() == false) goto L5;
        this.b.k("BlackViewDetector", "Detected black view: " + r0);
    L5:
        AppLovinSdkUtils.runOnUiThread(new k0(this, r0));
    }

    private void f() {
        this.i = 0;
        this.j = null;
    }

    static /* synthetic */ void f(g r0) {
        r0.g();
    }

    static /* synthetic */ t g(g r0) {
        return r0.b;
    }

    private void g() {
        if (this.h.get() != null) goto L5;
    L8:
        Handler r0 = this.k;
        if (r0 == null) goto L12;
        r0.removeCallbacks(this.m);
        this.k = null;
    L12:
        if (this.n == null) goto L15;
        AppLovinSdkUtils.runOnUiThread(new j0(this));
        return;
    L15:
        return;
    L5:
        if (t.a() == false) goto L7;
        this.b.a("BlackViewDetector", "Stopped monitoring view: " + this.h.get());
    L7:
        this.h.clear();
        goto L8
    }

    public static /* synthetic */ void h(g r0) {
        r0.c();
    }

    public static /* synthetic */ void i(g r0) {
        r0.a();
    }

    public void a(View r6, c r7) {
        if (((Boolean) this.a.a(oj.Y5)).booleanValue() == true) goto L5;
        return;
    L5:
        View r1 = (View) this.h.get();
        if (r1 == null) goto L12;
        if (t.a() == false) goto L25;
        this.b.k("BlackViewDetector", "Monitoring is already in progress for a view: " + r1);
        return;
    L25:
        return;
    L12:
        if (t.a() == false) goto L23;
        this.b.a("BlackViewDetector", "Started monitoring view: " + r6);
    L23:
    L20:
        th = move-exception;
        g();
        this.a.B().a("BlackViewDetector", "maybeStartMonitoring", th);
        return;
    L15:
        if (this.l != null) goto L17;
        com.yy.base.taskexecutor.hook.b r2 = new com.yy.base.taskexecutor.hook.b("AppLovinSdk:black_view_detector", "\u200bcom.applovin.impl.sdk.g", "com.applovin.impl.sdk.g#a");     // Catch: Throwable -> L20
        this.l = r2;     // Catch: Throwable -> L20
        com.yy.base.taskexecutor.hook.f.h(r2, "\u200bcom.applovin.impl.sdk.g").start();     // Catch: Throwable -> L20
    L18:
        this.n = r7;     // Catch: Throwable -> L20
        this.h = new WeakReference(r6);     // Catch: Throwable -> L20
        f();     // Catch: Throwable -> L20
        Handler r8 = new Handler(this.l.getLooper());     // Catch: Throwable -> L20
        this.k = r8;     // Catch: Throwable -> L20
        r8.postDelayed(this.m, this.d);     // Catch: Throwable -> L20
        return;
    L17:
        this.a.B().a(o.b.c, "BlackViewDetector:maybeStartMonitoring() unexpectedly called multiple times");     // Catch: Throwable -> L20
        g();     // Catch: Throwable -> L20
        goto L18
    }

    public void b() {
        g();
        HandlerThread r0 = this.l;
        if (r0 == null) goto L6;
        r0.quit();
        this.l = null;
        return;
    }
}
