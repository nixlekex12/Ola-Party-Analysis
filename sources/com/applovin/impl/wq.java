package com.applovin.impl;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.Surface;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes.dex */
public final class wq {
    private final p8 a;
    private final b b;
    private final e c;
    private boolean d;
    private Surface e;
    private float f;
    private float g;
    private float h;
    private float i;
    private int j;
    private long k;
    private long l;
    private long m;
    private long n;
    private long o;
    private long p;
    private long q;

    private static final class a {
        public static void a(Surface r1, float r2) {
            if (r2 != 0.0f) goto L5;
            int r0 = 0;
        L11:
            j90.a(r1, r2, r0);     // Catch: IllegalStateException -> L8
            return;
        L8:
            e = move-exception;
            kc.a("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e);
            return;
        L5:
            r0 = 1;
            goto L11
        }
    }

    private interface b {

        public interface a {
            void a(Display r1);
        }

        void a();

        void a(a r1);
    }

    private static final class c implements b {
        private final WindowManager a;

        private c(WindowManager r1) {
            this.a = r1;
        }

        public static b a(Context r1) {
            WindowManager r2 = (WindowManager) r1.getSystemService("window");
            if (r2 != null) goto L7;
            return null;
        L7:
            return new c(r2);
        }

        @Override // com.applovin.impl.wq.b
        public void a() {
        }

        @Override // com.applovin.impl.wq.b
        public void a(b.a r2) {
            r2.a(this.a.getDefaultDisplay());
        }
    }

    private static final class d implements b, DisplayManager.DisplayListener {
        private final DisplayManager a;
        private b.a b;

        private d(DisplayManager r1) {
            this.a = r1;
        }

        public static b a(Context r1) {
            DisplayManager r2 = (DisplayManager) r1.getSystemService("display");
            if (r2 != null) goto L7;
            return null;
        L7:
            return new d(r2);
        }

        private Display b() {
            return this.a.getDisplay(0);
        }

        @Override // com.applovin.impl.wq.b
        public void a() {
            this.a.unregisterDisplayListener(this);
            this.b = null;
        }

        @Override // com.applovin.impl.wq.b
        public void a(b.a r3) {
            this.b = r3;
            this.a.registerDisplayListener(this, yp.a());
            r3.a(b());
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int r1) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int r2) {
            b.a r0 = this.b;
            if (r0 == null) goto L7;
            if (r2 != 0) goto L8;
            r0.a(b());
            return;
        L8:
            return;
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int r1) {
        }
    }

    private static final class e implements Choreographer.FrameCallback, Handler.Callback {
        private static final e g = null;
        public volatile long a;
        private final Handler b;
        private final HandlerThread c;
        private Choreographer d;
        private int f;

        static {
            g = new e();
        }

        private e() {
            this.a = -9223372036854775807L;
            com.yy.base.taskexecutor.hook.b r0 = new com.yy.base.taskexecutor.hook.b("ExoPlayer:FrameReleaseChoreographer", "\u200bcom.applovin.impl.wq$e", "com.applovin.impl.wq$e#<init>");
            this.c = r0;
            com.yy.base.taskexecutor.hook.f.h(r0, "\u200bcom.applovin.impl.wq$e").start();
            Handler r1 = yp.a(r0.getLooper(), this);
            this.b = r1;
            r1.sendEmptyMessage(0);
        }

        private void b() {
            int r0 = this.f + 1;
            this.f = r0;
            if (r0 != 1) goto L6;
            ((Choreographer) a1.a(this.d)).postFrameCallback(this);
            return;
        }

        private void c() {
            this.d = Choreographer.getInstance();
        }

        public static e d() {
            return g;
        }

        private void f() {
            int r0 = this.f - 1;
            this.f = r0;
            if (r0 != 0) goto L6;
            ((Choreographer) a1.a(this.d)).removeFrameCallback(this);
            this.a = -9223372036854775807L;
            return;
        }

        public void a() {
            this.b.sendEmptyMessage(1);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long r3) {
            this.a = r3;
            ((Choreographer) a1.a(this.d)).postFrameCallbackDelayed(this, 500);
        }

        public void e() {
            this.b.sendEmptyMessage(2);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message r3) {
            int r4 = r3.what;
            if (r4 == 0) goto L13;
            if (r4 != 1) goto L6;
            b();
            return true;
        L6:
            if (r4 == 2) goto L9;
            return false;
        L9:
            f();
            return true;
        L13:
            c();
            return true;
        }
    }

    public wq(Context r3) {
        this.a = new p8();
        b r4 = a(r3);
        this.b = r4;
        if (r4 == null) goto L5;
        e r5 = e.d();
    L6:
        this.c = r5;
        this.k = -9223372036854775807L;
        this.l = -9223372036854775807L;
        this.f = -1.0f;
        this.i = 1.0f;
        this.j = 0;
        return;
    L5:
        r5 = null;
        goto L6
    }

    private static long a(long r5, long r7, long r9) {
        long r8 = r7 + (((r5 - r7) / r9) * r9);
        if (r5 > r8) goto L5;
        long r10 = r8 - r9;
    L7:
        if ((r8 - r5) >= (r5 - r10)) goto L10;
        return r8;
    L10:
        return r10;
    L5:
        r8 = r9 + r8;
        r10 = r8;
        goto L7
    }

    private static b a(Context r3) {
        b r0 = null;
        if (r3 == null) goto L10;
        Context r4 = r3.getApplicationContext();
        if (yp.a < 17) goto L7;
        r0 = d.a(r4);
    L7:
        if (r0 == null) goto L9;
        return r0;
    L9:
        return c.a(r4);
    L10:
        return null;
    }

    private void a() {
        if (yp.a < 30) goto L13;
        Surface r0 = this.e;
        if (r0 != null) goto L7;
        return;
    L7:
        if (this.j != Integer.MIN_VALUE) goto L9;
        return;
    L9:
        if (this.h == 0.0f) goto L16;
        this.h = 0.0f;
        a.a(r0, 0.0f);
        return;
    L16:
        return;
    }

    private void a(Display r5) {
        if (r5 == null) goto L4;
        long r0 = (long) (1.0E9d / ((double) r5.getRefreshRate()));
        this.k = r0;
        long r1 = (r0 * 80) / 100;
    L5:
        this.l = r1;
        return;
    L4:
        kc.d("VideoFrameReleaseHelper", "Unable to query display refresh rate");
        r1 = -9223372036854775807L;
        this.k = -9223372036854775807L;
        goto L5
    }

    public static /* synthetic */ void a(wq r0, Display r1) {
        r0.a(r1);
    }

    private void a(boolean r5) {
        if (yp.a < 30) goto L20;
        Surface r0 = this.e;
        if (r0 != null) goto L7;
        return;
    L7:
        if (this.j == Integer.MIN_VALUE) goto L22;
        float r1 = 0.0f;
        if (this.d == false) goto L14;
        float r2 = this.g;
        if (r2 == (-1.0f)) goto L14;
        r1 = this.i * r2;
    L14:
        if (r5 == false) goto L16;
    L18:
        this.h = r1;
        a.a(r0, r1);
        return;
    L16:
        if (this.h != r1) goto L18;
        return;
    L22:
        return;
    }

    private static boolean a(long r1, long r3) {
        if (Math.abs(r1 - r3) > 20000000) goto L5;
        return true;
    L5:
        return false;
    }

    private void g() {
        this.m = 0;
        this.p = -1;
        this.n = -1;
    }

    private void h() {
        if (yp.a >= 30) goto L5;
        return;
    L5:
        if (this.e != null) goto L8;
        return;
    L8:
        if (this.a.e() == false) goto L10;
        float r0 = this.a.b();
    L11:
        float r2 = this.g;
        if (r0 != r2) goto L15;
        return;
    L15:
        if (r0 != (-1.0f)) goto L17;
    L27:
        if (r0 == (-1.0f)) goto L30;
    L31:
        this.g = r0;
        a(false);
        return;
    L30:
        if (this.a.c() >= 30) goto L31;
        return;
    L17:
        if (r2 == (-1.0f)) goto L27;
        if (this.a.e() == true) goto L21;
    L23:
        float r1 = 1.0f;
    L25:
        if (Math.abs(r0 - this.g) >= r1) goto L31;
        return;
    L21:
        if (this.a.d() < 5000000000L) goto L23;
        r1 = 0.02f;
        goto L25
    L10:
        r0 = this.f;
        goto L11
    }

    public long a(long r11) {
        if (this.p != (-1)) goto L5;
    L10:
        long r4 = r11;
    L11:
        this.n = this.m;
        this.o = r4;
        e r12 = this.c;
        if (r12 != null) goto L14;
    L21:
        return r4;
    L14:
        if (this.k == (-9223372036854775807L)) goto L21;
        long r6 = r12.a;
        if (r6 != (-9223372036854775807L)) goto L20;
        return r4;
    L20:
        return a(r4, r6, this.k) - this.l;
    L5:
        if (this.a.e() == false) goto L10;
        long r2 = this.q + ((long) ((this.a.a() * (this.m - this.p)) / this.i));
        if (a(r11, r2) == false) goto L9;
        r4 = r2;
        goto L11
    L9:
        g();
        goto L10
    }

    public void a(float r1) {
        this.f = r1;
        this.a.f();
        h();
    }

    public void a(int r2) {
        if (this.j != r2) goto L5;
        return;
    L5:
        this.j = r2;
        a(true);
    }

    public void a(Surface r2) {
        if ((r2 instanceof f7) == false) goto L6;
        r2 = null;
    L6:
        if (this.e != r2) goto L8;
        return;
    L8:
        a();
        this.e = r2;
        a(true);
    }

    public void b() {
        b r0 = this.b;
        if (r0 == null) goto L6;
        r0.a();
        ((e) a1.a(this.c)).e();
        return;
    }

    public void b(float r1) {
        this.i = r1;
        g();
        a(false);
    }

    public void b(long r6) {
        long r0 = this.n;
        if (r0 == (-1)) goto L5;
        this.p = r0;
        this.q = this.o;
    L5:
        this.m++;
        this.a.a(r6 * 1000);
        h();
    }

    public void c() {
        if (this.b == null) goto L6;
        ((e) a1.a(this.c)).a();
        this.b.a(new i90(this));
        return;
    }

    public void d() {
        g();
    }

    public void e() {
        this.d = true;
        g();
        a(false);
    }

    public void f() {
        this.d = false;
        a();
    }
}
