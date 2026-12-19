package com.applovin.impl;

import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
class v5 implements x6 {
    public final List a;
    private final x7 b;
    private final a c;
    private final b d;
    private final int e;
    private final boolean f;
    private final boolean g;
    private final HashMap h;
    private final s4 i;
    private final hc j;
    final ld k;
    final UUID l;
    final e m;
    private int n;
    private int o;
    private HandlerThread p;
    private c q;
    private x4 r;
    private x6.a s;
    private byte[] t;
    private byte[] u;
    private x7.a v;
    private x7.d w;

    public interface a {
        void a();

        void a(v5 r1);

        void a(Exception r1, boolean r2);
    }

    public interface b {
        void a(v5 r1, int r2);

        void b(v5 r1, int r2);
    }

    private class c extends Handler {
        private boolean a;
        final /* synthetic */ v5 b;

        public c(v5 r1, Looper r2) {
            this.b = r1;
            super(r2);
        }

        private boolean a(Message r22, md r23) {
            d r3 = (d) r22.obj;
            if (r3.b == true) goto L5;
            return false;
        L5:
            int r4 = r3.e + 1;
            r3.e = r4;
            if (r4 <= v5.a(this.b).a(3)) goto L8;
            return false;
        L8:
            ic r5 = new ic(r3.a, r23.a, r23.b, r23.c, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - r3.c, r23.d);
            pd r6 = new pd(3);
            if ((r23.getCause() instanceof IOException) == false) goto L11;
            IOException r2 = (IOException) r23.getCause();
        L12:
            long r7 = v5.a(this.b).a(new hc.a(r5, r6, r2, r3.e));
            if (r7 != (-9223372036854775807L)) goto L15;
            return false;
        L15:
            monitor-enter(this);
        L24:
            th = move-exception;
            throw th;
        L17:
            if (this.a == true) goto L22;
            sendMessageDelayed(Message.obtain(r22), r7);     // Catch: Throwable -> L24
            monitor-exit(this);     // Catch: Throwable -> L24
            return true;
        L22:
            monitor-exit(this);     // Catch: Throwable -> L24
            return false;
        L11:
            r2 = new f(r23.getCause());
            goto L12
        }

        public synchronized void a() {
            monitor-enter(this);
            removeCallbacksAndMessages(null);     // Catch: Throwable -> L7
            this.a = true;     // Catch: Throwable -> L7
            monitor-exit(this);
            return;
        L7:
            th = move-exception;
            throw th;
        }

        void a(int r9, Object r10, boolean r11) {
            obtainMessage(r9, new d(ic.a(), r11, SystemClock.elapsedRealtime(), r10)).sendToTarget();
        }

        @Override // android.os.Handler
        public void handleMessage(Message r6) {
            d r0 = (d) r6.obj;
            int r1 = r6.what;     // Catch: Exception -> L12 md -> L14
            if (r1 != 0) goto L6;
            v5 r2 = this.b;     // Catch: Exception -> L12 md -> L14
            Object r3 = r2.k.a(r2.l, (x7.d) r0.d);     // Catch: Exception -> L12 md -> L14
        L18:
            v5.a(this.b).a(r0.a);
            monitor-enter(this);
        L25:
            th = move-exception;
            throw th;
        L21:
            if (this.a == true) goto L23;
            this.b.m.obtainMessage(r6.what, Pair.create(r0.d, r3)).sendToTarget();     // Catch: Throwable -> L25
        L23:
            monitor-exit(this);     // Catch: Throwable -> L25
            return;
        L6:
            if (r1 != 1) goto L9;
            v5 r4 = this.b;     // Catch: Exception -> L12 md -> L14
            r3 = r4.k.a(r4.l, (x7.a) r0.d);     // Catch: Exception -> L12 md -> L14
            goto L18
        L9:
            throw new RuntimeException();     // Catch: Exception -> L12 md -> L14
        L14:
            e = move-exception;
            boolean r5 = a(r6, e);
            r3 = e;
            if (r5 == false) goto L18;
            return;
        L12:
            e = move-exception;
            kc.c("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e);
            r3 = e;
            goto L18
        }
    }

    private static final class d {
        public final long a;
        public final boolean b;
        public final long c;
        public final Object d;
        public int e;

        public d(long r1, boolean r3, long r4, Object r6) {
            this.a = r1;
            this.b = r3;
            this.c = r4;
            this.d = r6;
        }
    }

    private class e extends Handler {
        final /* synthetic */ v5 a;

        public e(v5 r1, Looper r2) {
            this.a = r1;
            super(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r4) {
            Pair r0 = (Pair) r4.obj;
            Object r1 = r0.first;
            Object r2 = r0.second;
            int r5 = r4.what;
            if (r5 != 0) goto L5;
            v5.a(this.a, r1, r2);
            return;
        L5:
            if (r5 != 1) goto L11;
            v5.b(this.a, r1, r2);
            return;
        }
    }

    public static final class f extends IOException {
        public f(Throwable r1) {
            super(r1);
        }
    }

    public v5(UUID r2, x7 r3, a r4, b r5, List r6, int r7, boolean r8, boolean r9, byte[] r10, HashMap r11, ld r12, Looper r13, hc r14) {
        if (r7 != 1) goto L5;
    L6:
        a1.a(r10);
    L7:
        this.l = r2;
        this.c = r4;
        this.d = r5;
        this.b = r3;
        this.e = r7;
        this.f = r8;
        this.g = r9;
        if (r10 == null) goto L10;
        this.u = r10;
        List r15 = null;
    L11:
        this.a = r15;
        this.h = r11;
        this.k = r12;
        this.i = new s4();
        this.j = r14;
        this.n = 2;
        this.m = new e(this, r13);
        return;
    L10:
        r15 = Collections.unmodifiableList((List) a1.a(r6));
        goto L11
    L5:
        if (r7 != 3) goto L7;
        goto L6
    }

    private long a() {
        if (r2.d.equals(this.l) == true) goto L6;
        return Long.MAX_VALUE;
    L6:
        Pair r0 = (Pair) a1.a(cs.a(this));
        return Math.min(((Long) r0.first).longValue(), ((Long) r0.second).longValue());
    }

    static /* synthetic */ hc a(v5 r0) {
        return r0.j;
    }

    private static /* synthetic */ void a(int r0, y6.a r1) {
        r1.a(r0);
    }

    private void a(p4 r3) {
        Iterator r0 = this.i.a().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r3.accept((y6.a) r0.next());
        goto L4
    }

    static /* synthetic */ void a(v5 r0, Object r1, Object r2) {
        r0.b(r1, r2);
    }

    private void a(final Exception r2, int r3) {
        this.s = new x6.a(r2, b7.a(r2, r3));
        kc.a("DefaultDrmSession", "DRM session error", r2);
        a(new h80(r2));
        if (this.n == 4) goto L6;
        this.n = 1;
        return;
    }

    private static /* synthetic */ void a(Exception r0, y6.a r1) {
        r1.a(r0);
    }

    private void a(Exception r2, boolean r3) {
        if ((r2 instanceof NotProvisionedException) == false) goto L5;
        this.c.a(this);
        return;
    L5:
        if (r3 == false) goto L7;
        int r4 = 1;
    L8:
        a(r2, r4);
        return;
    L7:
        r4 = 2;
        goto L8
    }

    private void a(Object r2, Object r3) {
        if (r2 == this.v) goto L5;
        return;
    L5:
        if (g() == false) goto L33;
        this.v = null;
        if ((r3 instanceof Exception) == false) goto L29;
        a((Exception) r3, false);
        return;
    L29:
        byte[] r4 = (byte[]) r3;     // Catch: Exception -> L26
        if (this.e != 3) goto L15;
        this.b.b((byte[]) yp.a(this.u), r4);     // Catch: Exception -> L26
        p4 r5 = new f80();     // Catch: Exception -> L26
    L14:
        a(r5);     // Catch: Exception -> L26
        return;
    L15:
        byte[] r6 = this.b.b(this.t, r4);     // Catch: Exception -> L26
        int r7 = this.e;     // Catch: Exception -> L26
        if (r7 == 2) goto L20;
        if (r7 == 0) goto L19;
    L24:
        this.n = 4;     // Catch: Exception -> L26
        r5 = new g80();     // Catch: Exception -> L26
        goto L14
    L19:
        if (this.u == null) goto L24;
    L20:
        if (r6 == null) goto L24;
        if (r6.length == 0) goto L24;
        this.u = r6;     // Catch: Exception -> L26
    L26:
        e = move-exception;
        a(e, true);
        return;
    }

    private void a(boolean r9) {
        if (this.g == false) goto L5;
        return;
    L5:
        byte[] r0 = (byte[]) yp.a(this.t);
        int r1 = this.e;
        if (r1 == 0) goto L19;
        if (r1 == 1) goto L19;
        if (r1 == 2) goto L14;
        if (r1 != 3) goto L41;
        a1.a(this.u);
        a1.a(this.t);
        a(this.u, 3, r9);
        return;
    L41:
        return;
    L14:
        if (this.u != null) goto L16;
    L17:
        a(r0, 2, r9);
        return;
    L16:
        if (l() == true) goto L17;
        return;
    L19:
        if (this.u != null) goto L22;
        a(r0, 1, r9);
        return;
    L22:
        if (this.n != 4) goto L24;
    L25:
        long r4 = a();
        if (this.e != 0) goto L31;
        if (r4 > 60) goto L31;
        kc.a("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + r4);
    L31:
        if (r4 > 0) goto L33;
        a(new ub(), 2);
        return;
    L33:
        this.n = 4;
        a(new e80());
        return;
    L24:
        if (l() == true) goto L25;
    }

    private void a(byte[] r5, int r6, boolean r7) {
        this.v = this.b.a(r5, this.a, r6, this.h);     // Catch: Exception -> L5
        ((c) yp.a(this.q)).a(1, a1.a(this.v), r7);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        a(e, true);
    }

    public static /* synthetic */ void b(int r0, y6.a r1) {
        a(r0, r1);
    }

    static /* synthetic */ void b(v5 r0, Object r1, Object r2) {
        r0.a(r1, r2);
    }

    private void b(Object r2, Object r3) {
        if (r2 == this.w) goto L5;
        return;
    L5:
        if (this.n != 2) goto L7;
    L9:
        this.w = null;
        if ((r3 instanceof Exception) == false) goto L19;
        this.c.a((Exception) r3, false);
        return;
    L19:
        this.b.a((byte[]) r3);     // Catch: Exception -> L16
        this.c.a();
        return;
    L16:
        e = move-exception;
        this.c.a(e, true);
        return;
    L7:
        if (g() == true) goto L9;
    }

    public static /* synthetic */ void c(Exception r0, y6.a r1) {
        a(r0, r1);
    }

    private boolean g() {
        int r0 = this.n;
        if (r0 != 3) goto L5;
    L8:
        return true;
    L5:
        if (r0 == 4) goto L8;
        return false;
    }

    private void h() {
        if (this.e == 0) goto L5;
        return;
    L5:
        if (this.n != 4) goto L9;
        yp.a(this.t);
        a(false);
        return;
    }

    private boolean j() {
        if (g() == false) goto L12;
        return true;
    L12:
        byte[] r0 = this.b.d();     // Catch: Exception -> L7 NotProvisionedException -> L9
        this.t = r0;     // Catch: Exception -> L7 NotProvisionedException -> L9
        this.r = this.b.d(r0);     // Catch: Exception -> L7 NotProvisionedException -> L9
        final int r1 = 3;
        this.n = 3;     // Catch: Exception -> L7 NotProvisionedException -> L9
        a(new i80(r1));     // Catch: Exception -> L7 NotProvisionedException -> L9
        a1.a(this.t);     // Catch: Exception -> L7 NotProvisionedException -> L9
        return true;
    L9:
        this.c.a(this);
        return false;
    L7:
        e = move-exception;
        a(e, 1);
        return false;
    }

    private boolean l() {
        this.b.a(this.t, this.u);     // Catch: Exception -> L5
        return true;
    L5:
        e = move-exception;
        a(e, 1);
        return false;
    }

    public void a(int r2) {
        if (r2 != 2) goto L7;
        h();
        return;
    }

    @Override // com.applovin.impl.x6
    public void a(y6.a r4) {
        if (this.o <= 0) goto L5;
        boolean r0 = true;
    L6:
        a1.b(r0);
        int r1 = this.o - 1;
        this.o = r1;
        if (r1 != 0) goto L11;
        this.n = 0;
        ((e) yp.a(this.m)).removeCallbacksAndMessages(null);
        ((c) yp.a(this.q)).a();
        this.q = null;
        ((HandlerThread) yp.a(this.p)).quit();
        this.p = null;
        this.r = null;
        this.s = null;
        this.v = null;
        this.w = null;
        byte[] r2 = this.t;
        if (r2 == null) goto L11;
        this.b.c(r2);
        this.t = null;
    L11:
        if (r4 == null) goto L15;
        this.i.c(r4);
        if (this.i.b(r4) != 0) goto L15;
        r4.d();
    L15:
        this.d.b(this, this.o);
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.applovin.impl.x6
    public boolean a(String r3) {
        return this.b.a((byte[]) a1.b(this.t), r3);
    }

    public boolean a(byte[] r2) {
        return Arrays.equals(this.t, r2);
    }

    @Override // com.applovin.impl.x6
    public final int b() {
        return this.n;
    }

    @Override // com.applovin.impl.x6
    public void b(y6.a r5) {
        boolean r1 = false;
        if (this.o < 0) goto L5;
        boolean r0 = true;
    L6:
        a1.b(r0);
        if (r5 == null) goto L9;
        this.i.a(r5);
    L9:
        int r2 = this.o + 1;
        this.o = r2;
        if (r2 == 1) goto L12;
        if (r5 != null) goto L19;
    L23:
        this.d.a(this, this.o);
        return;
    L19:
        if (g() == false) goto L23;
        if (this.i.b(r5) != 1) goto L23;
        r5.a(this.n);
        goto L23
    L12:
        if (this.n != 2) goto L14;
        r1 = true;
    L14:
        a1.b(r1);
        com.yy.base.taskexecutor.hook.b r6 = new com.yy.base.taskexecutor.hook.b("ExoPlayer:DrmRequestHandler", "\u200bcom.applovin.impl.v5", "com.applovin.impl.v5#b");
        this.p = r6;
        com.yy.base.taskexecutor.hook.f.h(r6, "\u200bcom.applovin.impl.v5").start();
        this.q = new c(this, this.p.getLooper());
        if (j() == false) goto L23;
        a(true);
        goto L23
    L5:
        r0 = false;
        goto L6
    }

    public void b(Exception r1, boolean r2) {
        if (r2 == false) goto L4;
        int r3 = 1;
    L5:
        a(r1, r3);
        return;
    L4:
        r3 = 3;
        goto L5
    }

    @Override // com.applovin.impl.x6
    public boolean c() {
        return this.f;
    }

    @Override // com.applovin.impl.x6
    public Map d() {
        byte[] r0 = this.t;
        if (r0 != null) goto L6;
        return null;
    L6:
        return this.b.b(r0);
    }

    @Override // com.applovin.impl.x6
    public final UUID e() {
        return this.l;
    }

    @Override // com.applovin.impl.x6
    public final x4 f() {
        return this.r;
    }

    @Override // com.applovin.impl.x6
    public final x6.a getError() {
        if (this.n == 1) goto L7;
        return null;
    L7:
        return this.s;
    }

    public void i() {
        if (j() == false) goto L6;
        a(true);
        return;
    }

    public void k() {
        this.w = this.b.b();
        ((c) yp.a(this.q)).a(0, a1.a(this.w), true);
    }
}
