package com.applovin.impl;

import android.media.AudioTrack;
import android.os.SystemClock;
import com.inmobi.commons.core.configs.CrashConfig;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
final class t1 {
    private long A;
    private long B;
    private long C;
    private boolean D;
    private long E;
    private long F;
    private final a a;
    private final long[] b;
    private AudioTrack c;
    private int d;
    private int e;
    private s1 f;
    private int g;
    private boolean h;
    private long i;
    private float j;
    private boolean k;
    private long l;
    private long m;
    private Method n;
    private long o;
    private boolean p;
    private boolean q;
    private long r;
    private long s;
    private long t;
    private long u;
    private int v;
    private int w;
    private long x;
    private long y;
    private long z;

    public interface a {
        void a(int r1, long r2);

        void a(long r1);

        void a(long r1, long r3, long r5, long r7);

        void b(long r1);

        void b(long r1, long r3, long r5, long r7);
    }

    public t1(a r3) {
        this.a = (a) a1.a(r3);
        if (yp.a >= 18) goto L8;
    L5:
        this.b = new long[10];
        return;
    L8:
        this.n = AudioTrack.class.getMethod("getLatency", null);     // Catch: NoSuchMethodException -> L7
        goto L5
    }

    private long a(long r3) {
        return (r3 * 1000000) / ((long) this.g);
    }

    private void a(long r12, long r14) {
        s1 r0 = (s1) a1.a(this.f);
        if (r0.a(r12) == true) goto L5;
        return;
    L5:
        long r5 = r0.c();
        long r3 = r0.b();
        if (Math.abs(r5 - r12) <= 5000000) goto L10;
        this.a.b(r3, r5, r12, r14);
    L8:
        r0.e();
        return;
    L10:
        if (Math.abs(a(r3) - r14) <= 5000000) goto L12;
        this.a.a(r3, r5, r12, r14);
        goto L8
    L12:
        r0.a();
    }

    private boolean a() {
        if (this.h == true) goto L5;
    L9:
        return false;
    L5:
        if (((AudioTrack) a1.a(this.c)).getPlayState() != 2) goto L9;
        if (b() != 0) goto L9;
        return true;
    }

    private static boolean a(int r2) {
        if (yp.a < 23) goto L5;
    L9:
        return false;
    L5:
        if (r2 != 5) goto L7;
    L8:
        return true;
    L7:
        if (r2 != 6) goto L9;
        goto L8
    }

    private long b() {
        AudioTrack r0 = (AudioTrack) a1.a(this.c);
        if (this.x != (-9223372036854775807L)) goto L5;
        int r1 = r0.getPlayState();
        if (r1 != 1) goto L9;
        return 0;
    L9:
        long r7 = ((long) r0.getPlaybackHeadPosition()) & 4294967295L;
        if (this.h == false) goto L18;
        if (r1 == 2) goto L14;
    L16:
        r7 = r7 + this.u;
        goto L18
    L14:
        if (r7 != 0) goto L16;
        this.u = this.s;
    L18:
        if (yp.a > 29) goto L32;
        if (r7 == 0) goto L22;
    L30:
        this.y = -9223372036854775807L;
        goto L32
    L22:
        if (this.s <= 0) goto L30;
        if (r1 != 3) goto L30;
        if (this.y != (-9223372036854775807L)) goto L29;
        this.y = SystemClock.elapsedRealtime();
    L29:
        return this.s;
    L32:
        if (this.s <= r7) goto L34;
        this.t++;
    L34:
        this.s = r7;
        return r7 + (this.t << 32);
    L5:
        return Math.min(this.A, this.z + ((((SystemClock.elapsedRealtime() * 1000) - this.x) * ((long) this.g)) / 1000000));
    }

    private long c() {
        return a(b());
    }

    private void e() {
        long r0 = c();
        if (r0 != 0) goto L5;
        return;
    L5:
        long r4 = System.nanoTime() / 1000;
        if ((r4 - this.m) < CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) goto L15;
        long[] r6 = this.b;
        int r7 = this.v;
        r6[r7] = r0 - r4;
        this.v = (r7 + 1) % 10;
        int r8 = this.w;
        if (r8 >= 10) goto L10;
        this.w = r8 + 1;
    L10:
        this.m = r4;
        this.l = 0;
        int r2 = 0;
    L11:
        int r3 = this.w;
        if (r2 >= r3) goto L15;
        this.l += this.b[r2] / ((long) r3);
        r2 = r2 + 1;
    L15:
        if (this.h == false) goto L17;
        return;
    L17:
        a(r4, r0);
        h(r4);
    }

    private void h() {
        this.l = 0;
        this.w = 0;
        this.v = 0;
        this.m = 0;
        this.C = 0;
        this.F = 0;
        this.k = false;
    }

    private void h(long r8) {
        if (this.q == false) goto L17;
        Method r0 = this.n;
        if (r0 != null) goto L7;
        return;
    L7:
        if ((r8 - this.r) < 500000) goto L19;
        long r1 = (((long) ((Integer) yp.a((Integer) r0.invoke(a1.a(this.c), new Object[0]))).intValue()) * 1000) - this.i;     // Catch: Exception -> L12
        this.o = r1;     // Catch: Exception -> L12
        long r2 = Math.max(r1, 0);     // Catch: Exception -> L12
        this.o = r2;     // Catch: Exception -> L12
        if (r2 <= 5000000) goto L13;
        this.a.b(r2);     // Catch: Exception -> L12
        this.o = 0;     // Catch: Exception -> L12
    L13:
        this.r = r8;
        return;
    L12:
        this.n = null;
        goto L13
    L19:
        return;
    }

    public long a(boolean r18) {
        if (((AudioTrack) a1.a(this.c)).getPlayState() != 3) goto L5;
        e();
    L5:
        long r1 = System.nanoTime() / 1000;
        s1 r5 = (s1) a1.a(this.f);
        boolean r6 = r5.d();
        if (r6 == false) goto L9;
        long r7 = a(r5.b()) + yp.a(r1 - r5.c(), this.j);
    L15:
        if (this.D == r6) goto L17;
        this.F = this.C;
        this.E = this.B;
    L17:
        long r9 = r1 - this.F;
        if (r9 >= 1000000) goto L21;
        long r13 = this.E + yp.a(r9, this.j);
        long r10 = (r9 * 1000) / 1000000;
        r7 = ((r7 * r10) + ((1000 - r10) * r13)) / 1000;
    L21:
        if (this.k == true) goto L25;
        long r3 = this.B;
        if (r7 <= r3) goto L25;
        this.k = true;
        long r4 = yp.b(r2.b(r7 - r3), this.j);
        long r11 = System.currentTimeMillis() - r2.b(r4);
        this.a.a(r11);
    L25:
        this.C = r1;
        this.B = r7;
        this.D = r6;
        return r7;
    L9:
        if (this.w != 0) goto L11;
        r7 = c();
    L12:
        if (r18 == true) goto L15;
        r7 = Math.max(0, r7 - this.o);
        goto L15
    L11:
        r7 = this.l + r1;
        goto L12
    }

    public void a(float r1) {
        this.j = r1;
        s1 r2 = this.f;
        if (r2 == null) goto L6;
        r2.f();
        return;
    }

    public void a(AudioTrack r3, boolean r4, int r5, int r6, int r7) {
        this.c = r3;
        this.d = r6;
        this.e = r7;
        this.f = new s1(r3);
        this.g = r3.getSampleRate();
        if (r4 == true) goto L5;
    L7:
        boolean r8 = false;
    L8:
        this.h = r8;
        boolean r9 = yp.g(r5);
        this.q = r9;
        if (r9 == false) goto L11;
        long r10 = a(r7 / r6);
    L12:
        this.i = r10;
        this.s = 0;
        this.t = 0;
        this.u = 0;
        this.p = false;
        this.x = -9223372036854775807L;
        this.y = -9223372036854775807L;
        this.r = 0;
        this.o = 0;
        this.j = 1.0f;
        return;
    L11:
        r10 = -9223372036854775807L;
        goto L12
    L5:
        if (a(r5) == false) goto L7;
        r8 = true;
        goto L8
    }

    public int b(long r5) {
        int r6 = (int) (r5 - (b() * ((long) this.d)));
        return this.e - r6;
    }

    public long c(long r3) {
        return r2.b(a(r3 - b()));
    }

    public void d(long r5) {
        this.z = b();
        this.x = SystemClock.elapsedRealtime() * 1000;
        this.A = r5;
    }

    public boolean d() {
        if (((AudioTrack) a1.a(this.c)).getPlayState() != 3) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean e(long r4) {
        if (r4 <= b()) goto L5;
    L8:
        return true;
    L5:
        if (a() == true) goto L8;
        return false;
    }

    public boolean f() {
        h();
        if (this.x != (-9223372036854775807L)) goto L6;
        ((s1) a1.a(this.f)).f();
        return true;
    L6:
        return false;
    }

    public boolean f(long r6) {
        if (this.y != (-9223372036854775807L)) goto L5;
    L9:
        return false;
    L5:
        if (r6 <= 0) goto L9;
        if ((SystemClock.elapsedRealtime() - this.y) < 200) goto L9;
        return true;
    }

    public void g() {
        h();
        this.c = null;
        this.f = null;
    }

    public boolean g(long r9) {
        int r0 = ((AudioTrack) a1.a(this.c)).getPlayState();
        if (this.h == true) goto L5;
    L12:
        boolean r1 = this.p;
        boolean r10 = e(r9);
        this.p = r10;
        if (r1 == false) goto L17;
        if (r10 == true) goto L17;
        if (r0 == 1) goto L17;
        this.a.a(this.e, r2.b(this.i));
    L17:
        return true;
    L5:
        if (r0 != 2) goto L8;
        this.p = false;
        return false;
    L8:
        if (r0 != 1) goto L12;
        if (b() != 0) goto L12;
        return false;
    }

    public void i() {
        ((s1) a1.a(this.f)).f();
    }
}
