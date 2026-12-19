package com.applovin.impl;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioTrack;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import com.huawei.hms.android.HwBuildEx;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public class zj extends c2 {
    private int A;
    private int B;
    private l5 C;
    private l5 D;
    private int E;
    private k1 F;
    private float G;
    private boolean H;
    private List I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f833J;
    private boolean K;
    private boolean L;
    private boolean M;
    private p6 N;
    private yq O;
    protected final li[] b;
    private final a4 c;
    private final Context d;
    private final a8 e;
    private final c f;
    private final d g;
    private final CopyOnWriteArraySet h;
    private final r0 i;
    private final l1 j;
    private final n1 k;
    private final fl l;
    private final hr m;
    private final ds n;
    private final long o;
    private d9 p;
    private d9 q;
    private AudioTrack r;
    private Object s;
    private Surface t;
    private SurfaceHolder u;
    private ok v;
    private boolean w;
    private TextureView x;
    private int y;
    private int z;

    static /* synthetic */ class a {
    }

    public static final class b {
        private final Context a;
        private final oi b;
        private j3 c;
        private long d;
        private wo e;
        private yd f;
        private gc g;
        private x1 h;
        private r0 i;
        private Looper j;
        private k1 k;
        private boolean l;
        private int m;
        private boolean n;
        private boolean o;
        private int p;
        private int q;
        private boolean r;
        private fj s;
        private long t;
        private long u;
        private fc v;
        private long w;
        private long x;
        private boolean y;
        private boolean z;

        public b(Context r3) {
            this(r3, new i6(r3), new a6());
        }

        public b(Context r9, oi r10, m8 r11) {
            this(r9, r10, new k6(r9), new g6(r9, r11), new d6(), r5.a(r9), new r0(j3.a));
        }

        public b(Context r1, oi r2, wo r3, yd r4, gc r5, x1 r6, r0 r7) {
            this.a = r1;
            this.b = r2;
            this.e = r3;
            this.f = r4;
            this.g = r5;
            this.h = r6;
            this.i = r7;
            this.j = yp.d();
            this.k = k1.g;
            this.m = 0;
            this.p = 1;
            this.q = 0;
            this.r = true;
            this.s = fj.g;
            this.t = 5000;
            this.u = 15000;
            this.v = new c6.b().a();
            this.c = j3.a;
            this.w = 500;
            this.x = 2000;
        }

        static /* synthetic */ Context a(b r0) {
            return r0.a;
        }

        static /* synthetic */ r0 b(b r0) {
            return r0.i;
        }

        static /* synthetic */ Looper c(b r0) {
            return r0.j;
        }

        static /* synthetic */ oi d(b r0) {
            return r0.b;
        }

        static /* synthetic */ wo e(b r0) {
            return r0.e;
        }

        static /* synthetic */ yd f(b r0) {
            return r0.f;
        }

        static /* synthetic */ gc g(b r0) {
            return r0.g;
        }

        static /* synthetic */ x1 h(b r0) {
            return r0.h;
        }

        static /* synthetic */ boolean i(b r0) {
            return r0.r;
        }

        static /* synthetic */ fj j(b r0) {
            return r0.s;
        }

        static /* synthetic */ long k(b r2) {
            return r2.t;
        }

        static /* synthetic */ long l(b r2) {
            return r2.u;
        }

        static /* synthetic */ rh m(b r0) {
            r0.getClass();
            return null;
        }

        static /* synthetic */ fc n(b r0) {
            return r0.v;
        }

        static /* synthetic */ long o(b r2) {
            return r2.w;
        }

        static /* synthetic */ boolean p(b r0) {
            return r0.y;
        }

        static /* synthetic */ j3 q(b r0) {
            return r0.c;
        }

        static /* synthetic */ long r(b r2) {
            return r2.d;
        }

        static /* synthetic */ boolean s(b r0) {
            return r0.n;
        }

        static /* synthetic */ boolean t(b r0) {
            return r0.l;
        }

        static /* synthetic */ int u(b r0) {
            return r0.m;
        }

        static /* synthetic */ k1 v(b r0) {
            return r0.k;
        }

        static /* synthetic */ int w(b r0) {
            return r0.p;
        }

        static /* synthetic */ int x(b r0) {
            return r0.q;
        }

        static /* synthetic */ boolean y(b r0) {
            return r0.o;
        }

        static /* synthetic */ long z(b r2) {
            return r2.x;
        }

        public zj a() {
            a1.b(!this.z);
            this.z = true;
            return new zj(this);
        }
    }

    private final class c implements xq, p1, bo, af, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, ok.b, n1.b, l1.b, fl.b, nh.c, z7 {
        final /* synthetic */ zj a;

        private c(zj r1) {
            this.a = r1;
        }

        /* synthetic */ c(zj r1, a r2) {
            this(r1);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void a(int r1) {
            t00.a(this, r1);
        }

        @Override // com.applovin.impl.xq
        public void a(int r2, long r3) {
            zj.a(this.a).a(r2, r3);
        }

        @Override // com.applovin.impl.fl.b
        public void a(int r3, boolean r4) {
            Iterator r0 = zj.b(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((nh.e) r0.next()).b(r3, r4);
            goto L4
        }

        @Override // com.applovin.impl.p1
        public void a(long r2) {
            zj.a(this.a).a(r2);
        }

        @Override // com.applovin.impl.xq
        public void a(long r2, int r4) {
            zj.a(this.a).a(r2, r4);
        }

        @Override // com.applovin.impl.ok.b
        public void a(Surface r2) {
            zj.a(this.a, null);
        }

        @Override // com.applovin.impl.xq
        public /* synthetic */ void a(d9 r1) {
            ea0.a(this, r1);
        }

        @Override // com.applovin.impl.xq
        public void a(d9 r2, o5 r3) {
            zj.a(this.a, r2);
            zj.a(this.a).a(r2, r3);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void a(go r1, int r2) {
            t00.b(this, r1, r2);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void a(kh r1) {
            t00.c(this, r1);
        }

        @Override // com.applovin.impl.p1
        public void a(l5 r2) {
            zj.b(this.a, r2);
            zj.a(this.a).a(r2);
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

        @Override // com.applovin.impl.af
        public void a(we r3) {
            zj.a(this.a).a(r3);
            zj.f(this.a).a(r3);
            Iterator r0 = zj.b(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((nh.e) r0.next()).a(r3);
            goto L4
        }

        @Override // com.applovin.impl.xq
        public void a(yq r3) {
            zj.a(this.a, r3);
            zj.a(this.a).a(r3);
            Iterator r0 = zj.b(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((nh.e) r0.next()).a(r3);
            goto L4
        }

        @Override // com.applovin.impl.p1
        public void a(Exception r2) {
            zj.a(this.a).a(r2);
        }

        @Override // com.applovin.impl.xq
        public void a(Object r2, long r3) {
            zj.a(this.a).a(r2, r3);
            if (zj.c(this.a) != r2) goto L8;
            Iterator r4 = zj.b(this.a).iterator();
        L6:
            if (r4.hasNext() == false) goto L10;
            ((nh.e) r4.next()).a();
            goto L6
        L10:
            return;
        }

        @Override // com.applovin.impl.xq
        public void a(String r2) {
            zj.a(this.a).a(r2);
        }

        @Override // com.applovin.impl.p1
        public void a(String r8, long r9, long r11) {
            zj.a(this.a).a(r8, r9, r11);
        }

        @Override // com.applovin.impl.bo
        public void a(List r3) {
            zj.a(this.a, r3);
            Iterator r0 = zj.b(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((nh.e) r0.next()).a(r3);
            goto L4
        }

        @Override // com.applovin.impl.p1
        public void a(boolean r2) {
            if (zj.d(this.a) != r2) goto L5;
            return;
        L5:
            zj.a(this.a, r2);
            zj.e(this.a);
        }

        @Override // com.applovin.impl.nh.c
        public void a(boolean r1, int r2) {
            zj.l(this.a);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void b() {
            t00.l(this);
        }

        @Override // com.applovin.impl.n1.b
        public void b(float r1) {
            zj.h(this.a);
        }

        @Override // com.applovin.impl.nh.c
        public void b(int r1) {
            zj.l(this.a);
        }

        @Override // com.applovin.impl.p1
        public void b(int r8, long r9, long r11) {
            zj.a(this.a).b(r8, r9, r11);
        }

        @Override // com.applovin.impl.ok.b
        public void b(Surface r2) {
            zj.a(this.a, r2);
        }

        @Override // com.applovin.impl.p1
        public /* synthetic */ void b(d9 r1) {
            b20.a(this, r1);
        }

        @Override // com.applovin.impl.p1
        public void b(d9 r2, o5 r3) {
            zj.b(this.a, r2);
            zj.a(this.a).b(r2, r3);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void b(kh r1) {
            t00.m(this, r1);
        }

        @Override // com.applovin.impl.xq
        public void b(l5 r2) {
            zj.a(this.a).b(r2);
            zj.a(this.a, null);
            zj.a(this.a, null);
        }

        @Override // com.applovin.impl.xq
        public void b(Exception r2) {
            zj.a(this.a).b(r2);
        }

        @Override // com.applovin.impl.p1
        public void b(String r2) {
            zj.a(this.a).b(r2);
        }

        @Override // com.applovin.impl.xq
        public void b(String r8, long r9, long r11) {
            zj.a(this.a).b(r8, r9, r11);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void b(boolean r1) {
            t00.n(this, r1);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void b(boolean r1, int r2) {
            t00.o(this, r1, r2);
        }

        @Override // com.applovin.impl.l1.b
        public void c() {
            zj.a(this.a, false, -1, 3);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void c(int r1) {
            t00.p(this, r1);
        }

        @Override // com.applovin.impl.p1
        public void c(l5 r2) {
            zj.a(this.a).c(r2);
            zj.b(this.a, null);
            zj.b(this.a, null);
        }

        @Override // com.applovin.impl.p1
        public void c(Exception r2) {
            zj.a(this.a).c(r2);
        }

        @Override // com.applovin.impl.nh.c
        public void c(boolean r1) {
            zj.k(this.a);
        }

        @Override // com.applovin.impl.fl.b
        public void d(int r3) {
            p6 r4 = zj.a(zj.i(this.a));
            if (r4.equals(zj.j(this.a)) == true) goto L8;
            zj.a(this.a, r4);
            Iterator r0 = zj.b(this.a).iterator();
        L6:
            if (r0.hasNext() == false) goto L10;
            ((nh.e) r0.next()).a(r4);
            goto L6
        L10:
            return;
        }

        @Override // com.applovin.impl.xq
        public void d(l5 r2) {
            zj.a(this.a, r2);
            zj.a(this.a).d(r2);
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

        @Override // com.applovin.impl.n1.b
        public void f(int r4) {
            boolean r0 = this.a.l();
            zj.a(this.a, r0, r4, zj.a(r0, r4));
        }

        @Override // com.applovin.impl.z7
        public /* synthetic */ void f(boolean r1) {
            mb0.a(this, r1);
        }

        @Override // com.applovin.impl.z7
        public void g(boolean r1) {
            zj.l(this.a);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture r2, int r3, int r4) {
            zj.a(this.a, r2);
            zj.a(this.a, r3, r4);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture r2) {
            zj.a(this.a, null);
            zj.a(this.a, 0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture r1, int r2, int r3) {
            zj.a(this.a, r2, r3);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture r1) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder r1, int r2, int r3, int r4) {
            zj.a(this.a, r3, r4);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder r2) {
            if (zj.g(this.a) == false) goto L6;
            zj.a(this.a, r2.getSurface());
            return;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder r2) {
            if (zj.g(this.a) == false) goto L5;
            zj.a(this.a, null);
        L5:
            zj.a(this.a, 0, 0);
        }
    }

    private static final class d implements vq, t2, oh.b {
        private vq a;
        private t2 b;
        private vq c;
        private t2 d;

        private d() {
        }

        /* synthetic */ d(a r1) {
            this();
        }

        @Override // com.applovin.impl.t2
        public void a() {
            t2 r0 = this.d;
            if (r0 == null) goto L5;
            r0.a();
        L5:
            t2 r1 = this.b;
            if (r1 == null) goto L9;
            r1.a();
            return;
        }

        @Override // com.applovin.impl.oh.b
        public void a(int r2, Object r3) {
            if (r2 != 7) goto L5;
            this.a = (vq) r3;
            return;
        L5:
            if (r2 != 8) goto L7;
            this.b = (t2) r3;
            return;
        L7:
            if (r2 != 10000) goto L19;
            ok r4 = (ok) r3;
            if (r4 != null) goto L12;
            t2 r5 = null;
            this.c = null;
        L13:
            this.d = r5;
            return;
        L12:
            this.c = r4.getVideoFrameMetadataListener();
            r5 = r4.getCameraMotionListener();
            goto L13
        }

        @Override // com.applovin.impl.vq
        public void a(long r9, long r11, d9 r13, MediaFormat r14) {
            vq r0 = this.c;
            if (r0 == null) goto L5;
            r0.a(r9, r11, r13, r14);
        L5:
            vq r1 = this.a;
            if (r1 == null) goto L9;
            r1.a(r9, r11, r13, r14);
            return;
        }

        @Override // com.applovin.impl.t2
        public void a(long r2, float[] r4) {
            t2 r0 = this.d;
            if (r0 == null) goto L5;
            r0.a(r2, r4);
        L5:
            t2 r1 = this.b;
            if (r1 == null) goto L9;
            r1.a(r2, r4);
            return;
        }
    }

    protected zj(b r38) {
        a4 r0 = new a4();
        this.c = r0;
        Context r1 = b.a(r38).getApplicationContext();     // Catch: Throwable -> L34
        this.d = r1;     // Catch: Throwable -> L34
        r0 r7 = b.b(r38);     // Catch: Throwable -> L34
        this.i = r7;     // Catch: Throwable -> L34
        b.m(r38);     // Catch: Throwable -> L34
        this.F = b.v(r38);     // Catch: Throwable -> L34
        this.y = b.w(r38);     // Catch: Throwable -> L34
        this.z = b.x(r38);     // Catch: Throwable -> L34
        this.H = b.y(r38);     // Catch: Throwable -> L34
        this.o = b.z(r38);     // Catch: Throwable -> L34
        a r6 = null;
        c r14 = new c(this, r6);     // Catch: Throwable -> L34
        this.f = r14;     // Catch: Throwable -> L34
        d r5 = new d(r6);     // Catch: Throwable -> L34
        this.g = r5;     // Catch: Throwable -> L34
        this.h = new CopyOnWriteArraySet();     // Catch: Throwable -> L34
        Handler r4 = new Handler(b.c(r38));     // Catch: Throwable -> L34
        li[] r2 = b.d(r38).a(r4, r14, r14, r14, r14);     // Catch: Throwable -> L34
        this.b = r2;     // Catch: Throwable -> L34
        this.G = 1.0f;     // Catch: Throwable -> L34
        if (yp.a >= 21) goto L7;
        int r3 = d(0);     // Catch: Throwable -> L34
    L6:
        this.E = r3;     // Catch: Throwable -> L34
        this.I = Collections.emptyList();     // Catch: Throwable -> L34
        this.f833J = true;     // Catch: Throwable -> L34
        a8 r8 = new a8(r2, b.e(r38), b.f(r38), b.g(r38), b.h(r38), r7, b.i(r38), b.j(r38), b.k(r38), b.l(r38), b.n(r38), b.o(r38), b.p(r38), b.q(r38), b.c(r38), this, new nh.b.a().a(new int[]{20, 21, 22, 23, 24, 25, 26, 27}).a());     // Catch: Throwable -> L32
        zj r9 = this;
        r9.e = r8;     // Catch: Throwable -> L30
        r8.a(r14);     // Catch: Throwable -> L30
        r8.a(r14);     // Catch: Throwable -> L30
        if (b.r(r38) <= 0) goto L15;
        r8.c(b.r(r38));     // Catch: Throwable -> L30
    L15:
        l1 r10 = new l1(b.a(r38), r4, r14);     // Catch: Throwable -> L30
        r9.j = r10;     // Catch: Throwable -> L30
        r10.a(b.s(r38));     // Catch: Throwable -> L30
        n1 r11 = new n1(b.a(r38), r4, r14);     // Catch: Throwable -> L30
        r9.k = r11;     // Catch: Throwable -> L30
        if (b.t(r38) == false) goto L18;
        k1 r12 = r9.F;     // Catch: Throwable -> L30
    L19:
        r11.b(r12);     // Catch: Throwable -> L30
        fl r13 = new fl(b.a(r38), r4, r14);     // Catch: Throwable -> L30
        r9.l = r13;     // Catch: Throwable -> L30
        r13.a(yp.e(r9.F.c));     // Catch: Throwable -> L30
        hr r15 = new hr(b.a(r38));     // Catch: Throwable -> L30
        r9.m = r15;     // Catch: Throwable -> L30
        if (b.u(r38) == 0) goto L22;
        boolean r16 = true;
    L23:
        r15.a(r16);     // Catch: Throwable -> L30
        ds r17 = new ds(b.a(r38));     // Catch: Throwable -> L30
        r9.n = r17;     // Catch: Throwable -> L30
        if (b.u(r38) != 2) goto L26;
        boolean r18 = true;
    L27:
        r17.a(r18);     // Catch: Throwable -> L30
        r9.N = b(r13);     // Catch: Throwable -> L30
        r9.O = yq.f;     // Catch: Throwable -> L30
        r9.a(1, 10, Integer.valueOf(r9.E));     // Catch: Throwable -> L30
        r9.a(2, 10, Integer.valueOf(r9.E));     // Catch: Throwable -> L30
        r9.a(1, 3, r9.F);     // Catch: Throwable -> L30
        r9.a(2, 4, Integer.valueOf(r9.y));     // Catch: Throwable -> L30
        r9.a(2, 5, Integer.valueOf(r9.z));     // Catch: Throwable -> L30
        r9.a(1, 9, Boolean.valueOf(r9.H));     // Catch: Throwable -> L30
        r9.a(2, 7, r5);     // Catch: Throwable -> L30
        r9.a(6, 8, r5);     // Catch: Throwable -> L30
        r0.e();
        return;
    L26:
        r18 = false;
        goto L27
    L22:
        r16 = false;
        goto L23
    L18:
        r12 = null;
    L30:
        th = th;
    L36:
        r9.c.e();
        throw th;
    L32:
        th = th;
        r9 = this;
        goto L36
    L7:
        r3 = r2.a(r1);     // Catch: Throwable -> L34
    L34:
        th = th;
        r9 = this;
        goto L36
    }

    private void U() {
        this.i.a(this.H);
        Iterator r0 = this.h.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((nh.e) r0.next()).a(this.H);
        goto L4
    }

    private void W() {
        if (this.v == null) goto L5;
        this.e.a(this.g).a(HwBuildEx.VersionCodes.CUR_DEVELOPMENT).a(null).j();
        this.v.b(this.f);
        this.v = null;
    L5:
        TextureView r0 = this.x;
        if (r0 != null) goto L8;
    L12:
        SurfaceHolder r1 = this.u;
        if (r1 == null) goto L16;
        r1.removeCallback(this.f);
        this.u = null;
        return;
    L16:
        return;
    L8:
        if (r0.getSurfaceTextureListener() == this.f) goto L10;
        kc.d("SimpleExoPlayer", "SurfaceTextureListener already unset or replaced.");
    L11:
        this.x = null;
        goto L12
    L10:
        this.x.setSurfaceTextureListener(null);
        goto L11
    }

    private void X() {
        a(1, 2, Float.valueOf(this.G * this.k.d()));
    }

    private void Y() {
        int r0 = o();
        boolean r1 = true;
        if (r0 != 1) goto L5;
    L19:
        this.m.b(false);
        this.n.b(false);
        return;
    L5:
        if (r0 != 2) goto L7;
    L13:
        boolean r2 = S();
        hr r3 = this.m;
        if (l() == false) goto L17;
        if (r2 == true) goto L17;
    L18:
        r3.b(r1);
        this.n.b(l());
        return;
    L17:
        r1 = false;
        goto L18
    L7:
        if (r0 == 3) goto L13;
        if (r0 == 4) goto L19;
        throw new IllegalStateException();
    }

    private void Z() {
        this.c.b();
        if (Thread.currentThread() == p().getThread()) goto L13;
        String r1 = yp.a("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://exoplayer.dev/issues/player-accessed-on-wrong-thread", new Object[]{Thread.currentThread().getName(), p().getThread().getName()});
        if (this.f833J == true) goto L12;
        if (this.K == false) goto L9;
        IllegalStateException r2 = null;
    L10:
        kc.c("SimpleExoPlayer", r1, r2);
        this.K = true;
        return;
    L9:
        r2 = new IllegalStateException();
        goto L10
    L12:
        throw new IllegalStateException(r1);
    }

    static /* synthetic */ int a(boolean r0, int r1) {
        return b(r0, r1);
    }

    static /* synthetic */ d9 a(zj r0, d9 r1) {
        r0.p = r1;
        return r1;
    }

    static /* synthetic */ l5 a(zj r0, l5 r1) {
        r0.C = r1;
        return r1;
    }

    static /* synthetic */ p6 a(fl r0) {
        return b(r0);
    }

    static /* synthetic */ p6 a(zj r0, p6 r1) {
        r0.N = r1;
        return r1;
    }

    static /* synthetic */ r0 a(zj r0) {
        return r0.i;
    }

    static /* synthetic */ yq a(zj r0, yq r1) {
        r0.O = r1;
        return r1;
    }

    static /* synthetic */ List a(zj r0, List r1) {
        r0.I = r1;
        return r1;
    }

    private void a(int r3, int r4) {
        if (r3 == this.A) goto L5;
    L6:
        this.A = r3;
        this.B = r4;
        this.i.a(r3, r4);
        Iterator r0 = this.h.iterator();
    L8:
        if (r0.hasNext() == false) goto L12;
        ((nh.e) r0.next()).a(r3, r4);
        goto L8
    L12:
        return;
    L5:
        if (r4 != this.B) goto L6;
    }

    private void a(int r6, int r7, Object r8) {
        li[] r0 = this.b;
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L8;
        li r3 = r0[r2];
        if (r3.e() != r6) goto L7;
        this.e.a(r3).a(r7).a(r8).j();
    L7:
        r2 = r2 + 1;
        goto L3
    }

    private void a(SurfaceTexture r2) {
        Surface r0 = new Surface(r2);
        a(r0);
        this.t = r0;
    }

    static /* synthetic */ void a(zj r0, int r1, int r2) {
        r0.a(r1, r2);
    }

    static /* synthetic */ void a(zj r0, SurfaceTexture r1) {
        r0.a(r1);
    }

    static /* synthetic */ void a(zj r0, Object r1) {
        r0.a(r1);
    }

    static /* synthetic */ void a(zj r0, boolean r1, int r2, int r3) {
        r0.a(r1, r2, r3);
    }

    private void a(Object r10) {
        ArrayList r0 = new ArrayList();
        li[] r1 = this.b;
        int r2 = r1.length;
        int r4 = 0;
    L3:
        boolean r5 = true;
        if (r4 >= r2) goto L9;
        li r6 = r1[r4];
        if (r6.e() != 2) goto L8;
        r0.add(this.e.a(r6).a(1).a(r10).j());
    L8:
        r4 = r4 + 1;
        goto L3
    L9:
        Object r3 = this.s;
        if (r3 == null) goto L23;
        if (r3 == r10) goto L23;
        Iterator r7 = r0.iterator();     // Catch: TimeoutException -> L17 InterruptedException -> L18
    L14:
        if (r7.hasNext() == false) goto L19;
        ((oh) r7.next()).a(this.o);     // Catch: TimeoutException -> L17 InterruptedException -> L18
    L19:
        r5 = false;
    L18:
        Thread.currentThread().interrupt();
    L20:
        Object r8 = this.s;
        Surface r9 = this.t;
        if (r8 != r9) goto L24;
        r9.release();
        this.t = null;
    L24:
        this.s = r10;
        if (r5 == false) goto L35;
        this.e.a(false, y7.a(new e8(3), 1003));
        return;
    L35:
        return;
    L23:
        r5 = false;
        goto L24
    }

    private void a(boolean r3, int r4, int r5) {
        int r0 = 0;
        if (r3 == true) goto L5;
    L7:
        boolean r6 = false;
    L8:
        if (r6 == false) goto L11;
        if (r4 == 1) goto L11;
        r0 = 1;
    L11:
        this.e.a(r6, r0, r5);
        return;
    L5:
        if (r4 == (-1)) goto L7;
        r6 = true;
        goto L8
    }

    static /* synthetic */ boolean a(zj r0, boolean r1) {
        r0.H = r1;
        return r1;
    }

    private static int b(boolean r1, int r2) {
        if (r1 == false) goto L7;
        if (r2 == 1) goto L8;
        return 2;
    L8:
        return 1;
    L7:
        return 1;
    }

    static /* synthetic */ d9 b(zj r0, d9 r1) {
        r0.q = r1;
        return r1;
    }

    static /* synthetic */ l5 b(zj r0, l5 r1) {
        r0.D = r1;
        return r1;
    }

    private static p6 b(fl r3) {
        return new p6(0, r3.b(), r3.a());
    }

    static /* synthetic */ CopyOnWriteArraySet b(zj r0) {
        return r0.h;
    }

    private void b(SurfaceHolder r3) {
        this.w = false;
        this.u = r3;
        r3.addCallback(this.f);
        Surface r4 = this.u.getSurface();
        if (r4 != null) goto L5;
    L7:
        a(0, 0);
        return;
    L5:
        if (r4.isValid() == false) goto L7;
        Rect r5 = this.u.getSurfaceFrame();
        a(r5.width(), r5.height());
    }

    static /* synthetic */ Object c(zj r0) {
        return r0.s;
    }

    private int d(int r10) {
        AudioTrack r0 = this.r;
        if (r0 == null) goto L8;
        if (r0.getAudioSessionId() == r10) goto L8;
        this.r.release();
        this.r = null;
    L8:
        if (this.r != null) goto L11;
        this.r = new AudioTrack(3, 4000, 4, 2, 2, 0, r10);
    L11:
        return this.r.getAudioSessionId();
    }

    static /* synthetic */ boolean d(zj r0) {
        return r0.H;
    }

    static /* synthetic */ void e(zj r0) {
        r0.U();
    }

    static /* synthetic */ a8 f(zj r0) {
        return r0.e;
    }

    static /* synthetic */ boolean g(zj r0) {
        return r0.w;
    }

    static /* synthetic */ void h(zj r0) {
        r0.X();
    }

    static /* synthetic */ fl i(zj r0) {
        return r0.l;
    }

    static /* synthetic */ p6 j(zj r0) {
        return r0.N;
    }

    static /* synthetic */ rh k(zj r0) {
        r0.getClass();
        return null;
    }

    static /* synthetic */ void l(zj r0) {
        r0.Y();
    }

    @Override // com.applovin.impl.nh
    public uo A() {
        Z();
        return this.e.A();
    }

    @Override // com.applovin.impl.nh
    public qd C() {
        return this.e.C();
    }

    @Override // com.applovin.impl.nh
    public int E() {
        Z();
        return this.e.E();
    }

    @Override // com.applovin.impl.nh
    public long F() {
        Z();
        return this.e.F();
    }

    public void R() {
        Z();
        W();
        a(null);
        a(0, 0);
    }

    public boolean S() {
        Z();
        return this.e.S();
    }

    public y7 T() {
        Z();
        return this.e.V();
    }

    public void V() {
        Z();
        if (yp.a >= 21) goto L7;
        AudioTrack r0 = this.r;
        if (r0 == null) goto L7;
        r0.release();
        this.r = null;
    L7:
        this.j.a(false);
        this.l.c();
        this.m.b(false);
        this.n.b(false);
        this.k.e();
        this.e.W();
        this.i.i();
        W();
        Surface r1 = this.t;
        if (r1 == null) goto L11;
        r1.release();
        this.t = null;
    L11:
        if (this.L == true) goto L14;
        this.I = Collections.emptyList();
        this.M = true;
        return;
    L14:
        b8.a(a1.a(null));
        throw null;
    }

    @Override // com.applovin.impl.nh
    public mh a() {
        Z();
        return this.e.a();
    }

    public void a(float r3) {
        Z();
        float r4 = yp.a(r3, 0.0f, 1.0f);
        if (this.G != r4) goto L5;
        return;
    L5:
        this.G = r4;
        X();
        this.i.a(r4);
        Iterator r0 = this.h.iterator();
    L7:
        if (r0.hasNext() == false) goto L9;
        ((nh.e) r0.next()).a(r4);
        goto L7
    }

    @Override // com.applovin.impl.nh
    public void a(int r2) {
        Z();
        this.e.a(r2);
    }

    @Override // com.applovin.impl.nh
    public void a(int r2, long r3) {
        Z();
        this.i.h();
        this.e.a(r2, r3);
    }

    public void a(SurfaceHolder r2) {
        Z();
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2 != this.u) goto L9;
        R();
        return;
    }

    @Override // com.applovin.impl.nh
    public void a(SurfaceView r3) {
        Z();
        if ((r3 instanceof uq) == false) goto L7;
        W();
        a(r3);
    L5:
        b(r3.getHolder());
        return;
    L7:
        if ((r3 instanceof ok) == false) goto L9;
        W();
        this.v = (ok) r3;
        this.e.a(this.g).a(HwBuildEx.VersionCodes.CUR_DEVELOPMENT).a(this.v).j();
        this.v.a(this.f);
        a(this.v.getVideoSurface());
        goto L5
    L9:
        if (r3 != null) goto L11;
        SurfaceHolder r4 = null;
    L12:
        c(r4);
        return;
    L11:
        r4 = r3.getHolder();
        goto L12
    }

    @Override // com.applovin.impl.nh
    public void a(TextureView r3) {
        Z();
        if (r3 != null) goto L5;
        R();
        return;
    L5:
        W();
        this.x = r3;
        if (r3.getSurfaceTextureListener() == null) goto L8;
        kc.d("SimpleExoPlayer", "Replacing existing SurfaceTextureListener.");
    L8:
        r3.setSurfaceTextureListener(this.f);
        if (r3.isAvailable() == false) goto L11;
        SurfaceTexture r0 = r3.getSurfaceTexture();
    L12:
        if (r0 != null) goto L14;
        a(null);
        a(0, 0);
        return;
    L14:
        a(r0);
        a(r3.getWidth(), r3.getHeight());
        return;
    L11:
        r0 = null;
        goto L12
    }

    public void a(nh.c r2) {
        a1.a(r2);
        this.e.a(r2);
    }

    @Override // com.applovin.impl.nh
    public void a(nh.e r2) {
        a1.a(r2);
        this.h.remove(r2);
        b(r2);
    }

    public void a(wd r2) {
        Z();
        this.e.a(r2);
    }

    @Override // com.applovin.impl.nh
    public void a(boolean r3) {
        Z();
        int r0 = this.k.a(r3, o());
        a(r3, r0, b(r3, r0));
    }

    @Override // com.applovin.impl.nh
    public void b() {
        Z();
        boolean r0 = l();
        int r1 = this.k.a(r0, 2);
        a(r0, r1, b(r0, r1));
        this.e.b();
    }

    @Override // com.applovin.impl.nh
    public void b(SurfaceView r1) {
        Z();
        if (r1 != null) goto L5;
        SurfaceHolder r2 = null;
    L6:
        a(r2);
        return;
    L5:
        r2 = r1.getHolder();
        goto L6
    }

    @Override // com.applovin.impl.nh
    public void b(TextureView r2) {
        Z();
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2 != this.x) goto L9;
        R();
        return;
    }

    public void b(nh.c r2) {
        this.e.e(r2);
    }

    @Override // com.applovin.impl.nh
    public void b(nh.e r2) {
        a1.a(r2);
        this.h.add(r2);
        a(r2);
    }

    @Override // com.applovin.impl.nh
    public void b(boolean r2) {
        Z();
        this.e.b(r2);
    }

    @Override // com.applovin.impl.nh
    public /* bridge */ /* synthetic */ kh c() {
        return T();
    }

    public void c(SurfaceHolder r3) {
        Z();
        if (r3 != null) goto L5;
        R();
        return;
    L5:
        W();
        this.w = true;
        this.u = r3;
        r3.addCallback(this.f);
        Surface r0 = r3.getSurface();
        if (r0 != null) goto L8;
    L10:
        a(null);
        a(0, 0);
        return;
    L8:
        if (r0.isValid() == false) goto L10;
        a(r0);
        Rect r4 = r3.getSurfaceFrame();
        a(r4.width(), r4.height());
    }

    @Override // com.applovin.impl.nh
    public boolean d() {
        Z();
        return this.e.d();
    }

    @Override // com.applovin.impl.nh
    public long e() {
        Z();
        return this.e.e();
    }

    @Override // com.applovin.impl.nh
    public int f() {
        Z();
        return this.e.f();
    }

    @Override // com.applovin.impl.nh
    public long g() {
        Z();
        return this.e.g();
    }

    @Override // com.applovin.impl.nh
    public long getCurrentPosition() {
        Z();
        return this.e.getCurrentPosition();
    }

    @Override // com.applovin.impl.nh
    public long getDuration() {
        Z();
        return this.e.getDuration();
    }

    @Override // com.applovin.impl.nh
    public long h() {
        Z();
        return this.e.h();
    }

    @Override // com.applovin.impl.nh
    public nh.b i() {
        Z();
        return this.e.i();
    }

    @Override // com.applovin.impl.nh
    public int j() {
        Z();
        return this.e.j();
    }

    @Override // com.applovin.impl.nh
    public qo k() {
        Z();
        return this.e.k();
    }

    @Override // com.applovin.impl.nh
    public boolean l() {
        Z();
        return this.e.l();
    }

    @Override // com.applovin.impl.nh
    public int m() {
        Z();
        return this.e.m();
    }

    @Override // com.applovin.impl.nh
    public go n() {
        Z();
        return this.e.n();
    }

    @Override // com.applovin.impl.nh
    public int o() {
        Z();
        return this.e.o();
    }

    @Override // com.applovin.impl.nh
    public Looper p() {
        return this.e.p();
    }

    @Override // com.applovin.impl.nh
    public long q() {
        Z();
        return this.e.q();
    }

    @Override // com.applovin.impl.nh
    public boolean r() {
        Z();
        return this.e.r();
    }

    @Override // com.applovin.impl.nh
    public long s() {
        Z();
        return this.e.s();
    }

    @Override // com.applovin.impl.nh
    public int t() {
        Z();
        return this.e.t();
    }

    @Override // com.applovin.impl.nh
    public int v() {
        Z();
        return this.e.v();
    }

    @Override // com.applovin.impl.nh
    public List x() {
        Z();
        return this.I;
    }

    @Override // com.applovin.impl.nh
    public yq z() {
        return this.O;
    }
}
