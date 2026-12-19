package com.applovin.impl;

import android.util.Pair;
import android.util.SparseArray;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public class h9 implements i8 {
    public static final m8 I = null;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final byte[] f822J = null;
    private static final d9 K = null;
    private int A;
    private int B;
    private int C;
    private boolean D;
    private k8 E;
    private ro[] F;
    private ro[] G;
    private boolean H;
    private final int a;
    private final mo b;
    private final List c;
    private final SparseArray d;
    private final yg e;
    private final yg f;
    private final yg g;
    private final byte[] h;
    private final yg i;
    private final io j;
    private final w7 k;
    private final yg l;
    private final ArrayDeque m;
    private final ArrayDeque n;
    private final ro o;
    private int p;
    private int q;
    private long r;
    private int s;
    private yg t;
    private long u;
    private int v;
    private long w;
    private long x;
    private long y;
    private b z;

    private static final class a {
        public final long a;
        public final int b;

        public a(long r1, int r3) {
            this.a = r1;
            this.b = r3;
        }
    }

    private static final class b {
        public final ro a;
        public final oo b;
        public final yg c;
        public so d;
        public j6 e;
        public int f;
        public int g;
        public int h;
        public int i;
        private final yg j;
        private final yg k;
        private boolean l;

        public b(ro r2, so r3, j6 r4) {
            this.a = r2;
            this.d = r3;
            this.e = r4;
            this.b = new oo();
            this.c = new yg();
            this.j = new yg(1);
            this.k = new yg();
            a(r3, r4);
        }

        static /* synthetic */ boolean a(b r0) {
            return r0.l;
        }

        static /* synthetic */ boolean a(b r0, boolean r1) {
            r0.l = r1;
            return r1;
        }

        public int a() {
            if (this.l == true) goto L6;
            int r0 = this.d.g[this.f];
        L10:
            if (e() != null) goto L12;
            return r0;
        L12:
            return r0 | 1073741824;
        L6:
            if (this.b.l[this.f] == false) goto L8;
            r0 = 1;
            goto L10
        L8:
            r0 = 0;
            goto L10
        }

        public int a(int r11, int r12) {
            no r0 = e();
            if (r0 != null) goto L5;
            return 0;
        L5:
            int r2 = r0.d;
            if (r2 == 0) goto L8;
            yg r1 = this.b.p;
        L9:
            boolean r3 = this.b.c(this.f);
            if (r3 == true) goto L14;
            if (r12 != 0) goto L14;
            boolean r5 = false;
        L15:
            byte[] r6 = this.j.c();
            if (r5 == false) goto L18;
            int r7 = TJ.FLAG_FORCESSE3;
        L19:
            r6[0] = (byte) (r7 | r2);
            this.j.f(0);
            this.a.a(this.j, 1, 1);
            this.a.a(r1, r2, 1);
            if (r5 == true) goto L24;
            return r2 + 1;
        L24:
            if (r3 == true) goto L27;
            this.c.d(8);
            byte[] r4 = this.c.c();
            r4[0] = 0;
            r4[1] = 1;
            r4[2] = (byte) ((r12 >> 8) & 255);
            r4[3] = (byte) (r12 & 255);
            r4[4] = (byte) ((r11 >> 24) & 255);
            r4[5] = (byte) ((r11 >> 16) & 255);
            r4[6] = (byte) ((r11 >> 8) & 255);
            r4[7] = (byte) (r11 & 255);
            this.a.a(this.c, 8, 1);
            return r2 + 9;
        L27:
            yg r13 = this.b.p;
            int r8 = r13.C();
            r13.g(-2);
            int r9 = (r8 * 6) + 2;
            if (r12 == 0) goto L30;
            this.c.d(r9);
            byte[] r10 = this.c.c();
            r13.a(r10, 0, r9);
            int r14 = (((r10[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (r10[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) + r12;
            r10[2] = (byte) ((r14 >> 8) & 255);
            r10[3] = (byte) (r14 & 255);
            r13 = this.c;
        L30:
            this.a.a(r13, r9, 1);
            return (r2 + 1) + r9;
        L18:
            r7 = 0;
        L14:
            r5 = true;
            goto L15
        L8:
            byte[] r15 = (byte[]) yp.a(r0.e);
            this.k.a(r15, r15.length);
            yg r16 = this.k;
            r2 = r15.length;
            r1 = r16;
            goto L9
        }

        public void a(long r5) {
            int r0 = this.f;
        L3:
            oo r1 = this.b;
            if (r0 >= r1.f) goto L11;
            if (r1.a(r0) >= r5) goto L16;
            if (this.b.l[r0] == false) goto L10;
            this.i = r0;
        L10:
            r0 = r0 + 1;
            goto L3
        L16:
            return;
        }

        public void a(so r1, j6 r2) {
            this.d = r1;
            this.e = r2;
            this.a.a(r1.a.f);
            g();
        }

        public void a(w6 r3) {
            no r0 = this.d.a.a(((j6) yp.a(this.b.a)).a);
            if (r0 == null) goto L5;
            String r1 = r0.b;
        L6:
            w6 r4 = r3.a(r1);
            d9 r5 = this.d.a.f.a().a(r4).a();
            this.a.a(r5);
            return;
        L5:
            r1 = null;
            goto L6
        }

        public long b() {
            if (this.l == true) goto L6;
            return this.d.c[this.f];
        L6:
            return this.b.g[this.h];
        }

        public long c() {
            if (this.l == true) goto L6;
            return this.d.f[this.f];
        L6:
            return this.b.a(this.f);
        }

        public int d() {
            if (this.l == true) goto L6;
            return this.d.d[this.f];
        L6:
            return this.b.i[this.f];
        }

        public no e() {
            if (this.l == true) goto L5;
            return null;
        L5:
            int r0 = ((j6) yp.a(this.b.a)).a;
            no r2 = this.b.o;
            if (r2 != null) goto L9;
            r2 = this.d.a.a(r0);
        L9:
            if (r2 != null) goto L11;
            return null;
        L11:
            if (r2.a == true) goto L13;
            return null;
        L13:
            return r2;
        }

        public boolean f() {
            this.f++;
            if (this.l == true) goto L5;
            return false;
        L5:
            int r0 = this.g + 1;
            this.g = r0;
            int[] r3 = this.b.h;
            int r4 = this.h;
            if (r0 != r3[r4]) goto L9;
            this.h = r4 + 1;
            this.g = 0;
            return false;
        L9:
            return true;
        }

        public void g() {
            this.b.a();
            this.f = 0;
            this.h = 0;
            this.g = 0;
            this.i = 0;
            this.l = false;
        }

        public void h() {
            no r0 = e();
            if (r0 != null) goto L5;
            return;
        L5:
            yg r1 = this.b.p;
            int r2 = r0.d;
            if (r2 == 0) goto L9;
            r1.g(r2);
        L9:
            if (this.b.c(this.f) == false) goto L12;
            r1.g(r1.C() * 6);
            return;
        }
    }

    static {
        I = new cy();
        f822J = new byte[]{-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
        K = new d9.b().f("application/x-emsg").a();
    }

    public h9() {
        this(0);
    }

    public h9(int r2) {
        this(r2, null);
    }

    public h9(int r3, io r4) {
        this(r3, r4, null, Collections.emptyList());
    }

    public h9(int r7, io r8, mo r9, List r10) {
        this(r7, r8, r9, r10, null);
    }

    public h9(int r1, io r2, mo r3, List r4, ro r5) {
        this.a = r1;
        this.j = r2;
        this.b = r3;
        this.c = Collections.unmodifiableList(r4);
        this.o = r5;
        this.k = new w7();
        this.l = new yg(16);
        this.e = new yg(uf.a);
        this.f = new yg(5);
        this.g = new yg();
        byte[] r6 = new byte[16];
        this.h = r6;
        this.i = new yg(r6);
        this.m = new ArrayDeque();
        this.n = new ArrayDeque();
        this.d = new SparseArray();
        this.x = -9223372036854775807L;
        this.w = -9223372036854775807L;
        this.y = -9223372036854775807L;
        this.E = k8.e;
        this.F = new ro[0];
        this.G = new ro[0];
    }

    private static int a(int r2) {
        if (r2 < 0) goto L5;
        return r2;
    L5:
        throw ah.a("Unexpected negative value: " + r2, null);
    }

    private static int a(b r36, int r37, int r38, yg r39, int r40) {
        b r0 = r36;
        r39.f(8);
        int r1 = i1.b(r39.j());
        mo r3 = r0.d.a;
        oo r4 = r0.b;
        j6 r5 = (j6) yp.a(r4.a);
        r4.h[r37] = r39.A();
        long[] r6 = r4.g;
        long r7 = r4.c;
        r6[r37] = r7;
        if ((r1 & 1) == 0) goto L6;
        r6[r37] = r7 + ((long) r39.j());
    L6:
        if ((r1 & 4) == 0) goto L8;
        boolean r8 = true;
    L9:
        int r9 = r5.d;
        if (r8 == false) goto L13;
        r9 = r39.j();
    L13:
        if ((r1 & 256) == 0) goto L15;
        boolean r10 = true;
    L17:
        if ((r1 & 512) == 0) goto L19;
        boolean r11 = true;
    L21:
        if ((r1 & Segment.SHARE_MINIMUM) == 0) goto L23;
        boolean r12 = true;
    L25:
        if ((r1 & 2048) == 0) goto L27;
        boolean r2 = true;
    L28:
        long[] r13 = r3.h;
        if (r13 != null) goto L31;
    L35:
        long r16 = 0;
    L36:
        long r14 = r16;
    L37:
        int[] r15 = r4.i;
        int[] r17 = r4.j;
        long[] r18 = r4.k;
        boolean[] r19 = r4.l;
        int r110 = r9;
        if (r3.b == 2) goto L40;
    L42:
        boolean r20 = false;
    L43:
        int r21 = r40 + r4.h[r37];
        boolean r310 = r20;
        long r22 = r3.c;
        long r27 = r14;
        long r29 = r4.r;
        int r111 = r40;
    L44:
        if (r111 >= r21) goto L73;
        if (r10 == false) goto L47;
        int r112 = r39.j();
    L48:
        int r113 = a(r112);
        if (r11 == false) goto L51;
        int r114 = r39.j();
    L52:
        int r115 = a(r114);
        if (r12 == false) goto L55;
        int r23 = r39.j();
    L59:
        boolean r32 = r2;
        if (r2 == false) goto L62;
        r17[r111] = (int) ((((long) r39.j()) * 1000000) / r22);
    L63:
        long r116 = yp.c(r29, 1000000, r22) - r27;
        r18[r111] = r116;
        if (r4.s == true) goto L66;
        r18[r111] = r116 + r0.d.h;
    L66:
        r15[r111] = r115;
        if (((r23 >> 16) & 1) != 0) goto L71;
        if (r310 == false) goto L70;
        if (r111 != 0) goto L71;
    L70:
        boolean r24 = true;
    L72:
        r19[r111] = r24;
        long r25 = r29;
        r29 = r25 + ((long) r113);
        r111 = r111 + 1;
        r0 = r36;
        r10 = r10;
        r22 = r22;
        r8 = r8;
        r2 = r32;
        r11 = r11;
        r12 = r12;
    L71:
        r24 = false;
        goto L72
    L62:
        r17[r111] = 0;
        goto L63
    L55:
        if (r111 != 0) goto L58;
        if (r8 == false) goto L58;
        r23 = r110;
    L58:
        r23 = r5.d;
        goto L59
    L51:
        r114 = r5.c;
        goto L52
    L47:
        r112 = r5.b;
        goto L48
    L73:
        r4.r = r29;
        return r21;
    L40:
        if ((r38 & 1) == 0) goto L42;
        r20 = true;
        goto L43
    L31:
        if (r13.length != 1) goto L35;
        r16 = 0;
        if (r13[0] != 0) goto L36;
        r14 = yp.c(((long[]) yp.a(r3.i))[0], 1000000, r3.c);
        goto L37
    L27:
        r2 = false;
        goto L28
    L23:
        r12 = false;
        goto L25
    L19:
        r11 = false;
        goto L21
    L15:
        r10 = false;
        goto L17
    L8:
        r8 = false;
        goto L9
    }

    private static Pair a(yg r25, long r26) {
        r25.f(8);
        int r1 = i1.c(r25.j());
        r25.g(4);
        long r9 = r25.y();
        if (r1 != 0) goto L5;
        long r3 = r25.y();
        long r5 = r25.y();
    L6:
        long r11 = r3;
        long r13 = r26 + r5;
        long r15 = yp.c(r11, 1000000, r9);
        r25.g(2);
        int r2 = r25.C();
        int[] r7 = new int[r2];
        long[] r8 = new long[r2];
        long[] r6 = new long[r2];
        long[] r10 = new long[r2];
        long r4 = r11;
        long r17 = r15;
        int r12 = 0;
    L7:
        if (r12 >= r2) goto L13;
        int r14 = r25.j();
        if ((r14 & Integer.MIN_VALUE) != 0) goto L12;
        long r19 = r25.y();
        r7[r12] = r14 & Integer.MAX_VALUE;
        r8[r12] = r13;
        r10[r12] = r17;
        long r18 = r4 + r19;
        long[] r16 = r6;
        long[] r20 = r10;
        int r27 = r2;
        int[] r21 = r7;
        long r22 = yp.c(r18, 1000000, r9);
        r16[r12] = r22 - r20[r12];
        r25.g(4);
        r13 = r13 + ((long) r21[r12]);
        r12 = r12 + 1;
        r7 = r21;
        r10 = r20;
        r6 = r16;
        r8 = r8;
        r2 = r27;
        r4 = r18;
        r17 = r22;
        goto L7
    L12:
        throw ah.a("Unhandled indirect reference", null);
    L13:
        int[] r23 = r7;
        long[] r24 = r8;
        return Pair.create(Long.valueOf(r15), new e3(r23, r24, r6, r10));
    L5:
        r3 = r25.B();
        r5 = r25.B();
        goto L6
    }

    private static b a(SparseArray r9) {
        int r0 = r9.size();
        b r1 = null;
        long r2 = Long.MAX_VALUE;
        int r4 = 0;
    L3:
        if (r4 >= r0) goto L17;
        b r5 = (b) r9.valueAt(r4);
        if (b.a(r5) == true) goto L9;
        if (r5.f != r5.d.b) goto L9;
    L16:
        r4 = r4 + 1;
    L9:
        if (b.a(r5) == true) goto L11;
    L13:
        long r6 = r5.b();
        if (r6 >= r2) goto L16;
        r1 = r5;
        r2 = r6;
        goto L16
    L11:
        if (r5.h != r5.b.e) goto L13;
    L17:
        return r1;
    }

    private static b a(yg r4, SparseArray r5, boolean r6) {
        r4.f(8);
        int r0 = i1.b(r4.j());
        int r1 = r4.j();
        if (r6 == false) goto L5;
        Object r7 = r5.valueAt(0);
    L6:
        b r8 = (b) r7;
        if (r8 != null) goto L11;
        return null;
    L11:
        if ((r0 & 1) == 0) goto L13;
        long r2 = r4.B();
        oo r9 = r8.b;
        r9.c = r2;
        r9.d = r2;
    L13:
        j6 r10 = r8.e;
        if ((r0 & 2) == 0) goto L16;
        int r3 = r4.j() - 1;
    L18:
        if ((r0 & 8) == 0) goto L20;
        int r11 = r4.j();
    L22:
        if ((r0 & 16) == 0) goto L24;
        int r12 = r4.j();
    L26:
        if ((r0 & 32) == 0) goto L28;
        int r13 = r4.j();
    L29:
        r8.b.a = new j6(r3, r11, r12, r13);
        return r8;
    L28:
        r13 = r10.d;
        goto L29
    L24:
        r12 = r10.c;
        goto L26
    L20:
        r11 = r10.b;
        goto L22
    L16:
        r3 = r10.a;
        goto L18
    L5:
        r7 = r5.get(r1);
        goto L6
    }

    private j6 a(SparseArray r3, int r4) {
        if (r3.size() != 1) goto L7;
        Object r5 = r3.valueAt(0);
    L6:
        return (j6) r5;
    L7:
        r5 = a1.a((j6) r3.get(r4));
        goto L6
    }

    private static w6 a(List r8) {
        int r0 = r8.size();
        int r2 = 0;
        ArrayList r3 = null;
    L3:
        if (r2 >= r0) goto L13;
        i1.b r4 = (i1.b) r8.get(r2);
        if (r4.a != 1886614376) goto L12;
        if (r3 != null) goto L8;
        r3 = new ArrayList();
    L8:
        byte[] r5 = r4.b.c();
        UUID r6 = fi.c(r5);
        if (r6 != null) goto L11;
        kc.d("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
        goto L12
    L11:
        r3.add(new w6.b(r6, "video/mp4", r5));
    L12:
        r2 = r2 + 1;
        goto L3
    L13:
        if (r3 != null) goto L16;
        return null;
    L16:
        return new w6(r3);
    }

    private void a(long r14) {
    L3:
        if (this.n.isEmpty() == true) goto L10;
        a r0 = (a) this.n.removeFirst();
        this.v -= r0.b;
        long r1 = r0.a + r14;
        io r3 = this.j;
        if (r3 == null) goto L7;
        r1 = r3.a(r1);
    L7:
        ro[] r10 = this.F;
        int r11 = r10.length;
        int r12 = 0;
    L8:
        if (r12 >= r11) goto L3;
        r10[r12].a(r1, 1, r0.b, this.v, null);
        r12 = r12 + 1;
        goto L8
    }

    private void a(i1.a r3) {
        int r0 = r3.a;
        if (r0 != 1836019574) goto L6;
        c(r3);
        return;
    L6:
        if (r0 != 1836019558) goto L9;
        b(r3);
        return;
    L9:
        if (this.m.isEmpty() == true) goto L14;
        ((i1.a) this.m.peek()).a(r3);
        return;
    }

    private static void a(i1.a r5, SparseArray r6, boolean r7, int r8, byte[] r9) {
        int r0 = r5.d.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        i1.a r2 = (i1.a) r5.d.get(r1);
        if (r2.a != 1953653094) goto L7;
        b(r2, r6, r7, r8, r9);
    L7:
        r1 = r1 + 1;
        goto L3
    }

    private static void a(i1.a r8, b r9, int r10) {
        List r11 = r8.c;
        int r0 = r11.size();
        int r1 = 0;
        int r2 = 0;
        int r3 = 0;
        int r4 = 0;
    L4:
        if (r2 >= r0) goto L11;
        i1.b r6 = (i1.b) r11.get(r2);
        if (r6.a != 1953658222) goto L10;
        yg r5 = r6.b;
        r5.f(12);
        int r7 = r5.A();
        if (r7 <= 0) goto L10;
        r4 = r4 + r7;
        r3 = r3 + 1;
    L10:
        r2 = r2 + 1;
        goto L4
    L11:
        r9.h = 0;
        r9.g = 0;
        r9.f = 0;
        r9.b.a(r3, r4);
        int r12 = 0;
        int r13 = 0;
    L12:
        if (r1 >= r0) goto L17;
        i1.b r14 = (i1.b) r11.get(r1);
        if (r14.a != 1953658222) goto L16;
        int r15 = r12 + 1;
        r13 = a(r9, r12, r10, r14.b, r13);
        r12 = r15;
    L16:
        r1 = r1 + 1;
        goto L12
    }

    private static void a(i1.a r17, String r18, oo r19) {
        byte[] r2 = null;
        yg r5 = null;
        yg r6 = null;
        int r4 = 0;
    L4:
        if (r4 >= r17.c.size()) goto L16;
        i1.b r7 = (i1.b) r17.c.get(r4);
        yg r8 = r7.b;
        int r9 = r7.a;
        if (r9 != 1935828848) goto L11;
        r8.f(12);
        if (r8.j() != 1936025959) goto L15;
        r5 = r8;
    L15:
        r4 = r4 + 1;
        goto L4
    L11:
        if (r9 != 1936158820) goto L15;
        r8.f(12);
        if (r8.j() != 1936025959) goto L15;
        r6 = r8;
        goto L15
    L16:
        if (r5 == null) goto L51;
        if (r6 == null) goto L58;
        r5.f(8);
        int r10 = i1.c(r5.j());
        r5.g(4);
        if (r10 != 1) goto L23;
        r5.g(4);
    L23:
        if (r5.j() != 1) goto L50;
        r6.f(8);
        int r0 = i1.c(r6.j());
        r6.g(4);
        if (r0 != 1) goto L32;
        if (r6.y() != 0) goto L35;
        throw ah.a("Variable length description in sgpd found (unsupported)");
    L35:
        if (r6.y() != 1) goto L48;
        r6.g(1);
        int r1 = r6.w();
        int r14 = (r1 & 240) >> 4;
        int r15 = r1 & 15;
        if (r6.w() != 1) goto L39;
        boolean r11 = true;
    L40:
        if (r11 == true) goto L42;
        return;
    L42:
        int r12 = r6.w();
        byte[] r13 = new byte[16];
        r6.a(r13, 0, 16);
        if (r12 != 0) goto L45;
        int r3 = r6.w();
        r2 = new byte[r3];
        r6.a(r2, 0, r3);
    L45:
        r19.m = true;
        r19.o = new no(r11, r18, r12, r13, r14, r15, r2);
        return;
    L39:
        r11 = false;
        goto L40
    L48:
        throw ah.a("Entry count in sgpd != 1 (unsupported).");
    L32:
        if (r0 < 2) goto L35;
        r6.g(4);
        goto L35
    L50:
        throw ah.a("Entry count in sbgp != 1 (unsupported).");
    L58:
        return;
    }

    private void a(i1.b r3, long r4) {
        if (this.m.isEmpty() == true) goto L5;
        ((i1.a) this.m.peek()).a(r3);
        return;
    L5:
        int r0 = r3.a;
        if (r0 != 1936286840) goto L9;
        Pair r5 = a(r3.b, r4);
        this.y = ((Long) r5.first).longValue();
        this.E.a((ej) r5.second);
        this.H = true;
        return;
    L9:
        if (r0 != 1701671783) goto L14;
        a(r3.b);
        return;
    }

    private static void a(no r7, yg r8, oo r9) {
        int r10 = r7.d;
        r8.f(8);
        boolean r2 = true;
        if ((i1.b(r8.j()) & 1) != 1) goto L5;
        r8.g(8);
    L5:
        int r0 = r8.w();
        int r1 = r8.A();
        if (r1 > r9.f) goto L25;
        if (r0 != 0) goto L16;
        boolean[] r3 = r9.n;
        int r4 = 0;
        int r5 = 0;
    L10:
        if (r4 >= r1) goto L20;
        int r6 = r8.w();
        r5 = r5 + r6;
        if (r6 <= r10) goto L14;
        boolean r11 = true;
    L15:
        r3[r4] = r11;
        r4 = r4 + 1;
        goto L10
    L14:
        r11 = false;
    L20:
        Arrays.fill(r9.n, r1, r9.f, false);
        if (r5 <= 0) goto L29;
        r9.b(r5);
        return;
    L29:
        return;
    L16:
        if (r0 > r10) goto L19;
        r2 = false;
    L19:
        r5 = r0 * r1;
        Arrays.fill(r9.n, 0, r1, r2);
        goto L20
    L25:
        throw ah.a("Saiz sample count " + r1 + " is greater than fragment sample count" + r9.f, null);
    }

    private void a(yg r27) {
        if (this.F.length != 0) goto L5;
        return;
    L5:
        r27.f(8);
        int r2 = i1.c(r27.j());
        if (r2 != 0) goto L8;
        String r3 = (String) a1.a(r27.t());
        String r9 = (String) a1.a(r27.t());
        long r5 = r27.y();
        long r7 = yp.c(r27.y(), 1000000, r5);
        long r10 = this.y;
        if (r10 == (-9223372036854775807L)) goto L15;
        long r16 = r10 + r7;
    L16:
        String r19 = r3;
        long r21 = yp.c(r27.y(), 1000, r5);
        String r20 = r9;
        long r23 = r27.y();
        long r13 = r16;
    L17:
        byte[] r4 = new byte[r27.a()];
        int r6 = 0;
        r27.a(r4, 0, r27.a());
        yg r8 = new yg(this.k.a(new u7(r19, r20, r21, r23, r4)));
        int r1 = r8.a();
        ro[] r11 = this.F;
        int r12 = r11.length;
        int r14 = 0;
    L18:
        if (r14 >= r12) goto L21;
        ro r15 = r11[r14];
        r8.f(0);
        r15.a(r8, r1);
        r14 = r14 + 1;
        goto L18
    L21:
        if (r13 != (-9223372036854775807L)) goto L23;
        this.n.addLast(new a(r7, r1));
        this.v += r1;
        return;
    L23:
        io r17 = this.j;
        if (r17 == null) goto L26;
        r13 = r17.a(r13);
    L26:
        ro[] r18 = this.F;
        int r22 = r18.length;
    L27:
        if (r6 >= r22) goto L32;
        r18[r6].a(r13, 1, r1, 0, null);
        r6 = r6 + 1;
        goto L27
    L32:
        return;
    L15:
        r16 = -9223372036854775807L;
        goto L16
    L8:
        if (r2 == 1) goto L11;
        kc.d("FragmentedMp4Extractor", "Skipping unsupported emsg version: " + r2);
        return;
    L11:
        long r110 = r27.y();
        r13 = yp.c(r27.B(), 1000000, r110);
        long r24 = yp.c(r27.y(), 1000, r110);
        long r25 = r27.y();
        r19 = (String) a1.a(r27.t());
        r21 = r24;
        r23 = r25;
        r20 = (String) a1.a(r27.t());
        r7 = -9223372036854775807L;
        goto L17
    }

    private static void a(yg r3, int r4, oo r5) {
        r3.f(r4 + 8);
        int r6 = i1.b(r3.j());
        if ((r6 & 1) != 0) goto L19;
        if ((r6 & 2) == 0) goto L7;
        boolean r7 = true;
    L8:
        int r1 = r3.A();
        if (r1 != 0) goto L13;
        Arrays.fill(r5.n, 0, r5.f, false);
        return;
    L13:
        if (r1 != r5.f) goto L17;
        Arrays.fill(r5.n, 0, r1, r7);
        r5.b(r3.a());
        r5.a(r3);
        return;
    L17:
        throw ah.a("Senc sample count " + r1 + " is different from fragment sample count" + r5.f, null);
    L7:
        r7 = false;
        goto L8
    L19:
        throw ah.a("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    private static void a(yg r5, oo r6) {
        r5.f(8);
        int r1 = r5.j();
        if ((i1.b(r1) & 1) != 1) goto L5;
        r5.g(8);
    L5:
        int r0 = r5.A();
        if (r0 != 1) goto L14;
        int r2 = i1.c(r1);
        long r3 = r6.d;
        if (r2 != 0) goto L10;
        long r4 = r5.y();
    L11:
        r6.d = r3 + r4;
        return;
    L10:
        r4 = r5.B();
        goto L11
    L14:
        throw ah.a("Unexpected saio entry count: " + r0, null);
    }

    private static void a(yg r2, oo r3, byte[] r4) {
        r2.f(8);
        r2.a(r4, 0, 16);
        if (Arrays.equals(r4, f822J) == true) goto L5;
        return;
    L5:
        a(r2, 16, r3);
    }

    private static long b(yg r2) {
        r2.f(8);
        if (i1.c(r2.j()) != 0) goto L6;
        return r2.y();
    L6:
        return r2.B();
    }

    private void b() {
        this.p = 0;
        this.s = 0;
    }

    private void b(long r4) {
    L3:
        if (this.m.isEmpty() == true) goto L7;
        if (((i1.a) this.m.peek()).b != r4) goto L7;
        a((i1.a) this.m.pop());
    L7:
        b();
    }

    private void b(i1.a r8) {
        SparseArray r0 = this.d;
        int r2 = 0;
        if (this.b == null) goto L5;
        boolean r1 = true;
    L6:
        a(r8, r0, r1, this.a, this.h);
        w6 r9 = a(r8.c);
        if (r9 == null) goto L12;
        int r3 = this.d.size();
        int r4 = 0;
    L9:
        if (r4 >= r3) goto L12;
        ((b) this.d.valueAt(r4)).a(r9);
        r4 = r4 + 1;
    L12:
        if (this.w == (-9223372036854775807L)) goto L20;
        int r10 = this.d.size();
    L14:
        if (r2 >= r10) goto L16;
        ((b) this.d.valueAt(r2)).a(this.w);
        r2 = r2 + 1;
        goto L14
    L16:
        this.w = -9223372036854775807L;
        return;
    L20:
        return;
    L5:
        r1 = false;
        goto L6
    }

    private static void b(i1.a r6, SparseArray r7, boolean r8, int r9, byte[] r10) {
        b r11 = a(((i1.b) a1.a(r6.e(1952868452))).b, r7, r8);
        if (r11 != null) goto L5;
        return;
    L5:
        oo r12 = r11.b;
        long r0 = r12.r;
        boolean r2 = r12.s;
        r11.g();
        b.a(r11, true);
        i1.b r4 = r6.e(1952867444);
        if (r4 != null) goto L8;
    L10:
        r12.r = r0;
        r12.s = r2;
    L11:
        a(r6, r11, r9);
        no r13 = r11.d.a.a(((j6) a1.a(r12.a)).a);
        i1.b r14 = r6.e(1935763834);
        if (r14 == null) goto L14;
        a((no) a1.a(r13), r14.b, r12);
    L14:
        i1.b r15 = r6.e(1935763823);
        if (r15 == null) goto L17;
        a(r15.b, r12);
    L17:
        i1.b r16 = r6.e(1936027235);
        if (r16 == null) goto L20;
        b(r16.b, r12);
    L20:
        if (r13 == null) goto L22;
        String r17 = r13.b;
    L23:
        a(r6, r17, r12);
        int r18 = r6.c.size();
        int r19 = 0;
    L24:
        if (r19 >= r18) goto L29;
        i1.b r1 = (i1.b) r6.c.get(r19);
        if (r1.a != 1970628964) goto L28;
        a(r1.b, r12, r10);
    L28:
        r19 = r19 + 1;
        goto L24
    L29:
        return;
    L22:
        r17 = null;
        goto L23
    L8:
        if ((r9 & 2) != 0) goto L10;
        r12.r = c(r4.b);
        r12.s = true;
        goto L11
    }

    private static void b(yg r1, oo r2) {
        a(r1, 0, r2);
    }

    private static boolean b(int r1) {
        if (r1 != 1836019574) goto L5;
    L22:
        return true;
    L5:
        if (r1 == 1953653099) goto L22;
        if (r1 == 1835297121) goto L22;
        if (r1 == 1835626086) goto L22;
        if (r1 == 1937007212) goto L22;
        if (r1 == 1836019558) goto L22;
        if (r1 == 1953653094) goto L22;
        if (r1 == 1836475768) goto L22;
        if (r1 == 1701082227) goto L22;
        return false;
    }

    private boolean b(j8 r12) {
        if (this.s == 0) goto L5;
    L8:
        long r4 = this.r;
        if (r4 != 1) goto L13;
        r12.d(this.l.c(), 8, 8);
        this.s += 8;
        long r5 = this.l.B();
    L11:
        this.r = r5;
    L23:
        if (this.r < this.s) goto L64;
        long r6 = r12.f() - ((long) this.s);
        int r0 = this.q;
        if (r0 == 1836019558) goto L28;
        if (r0 == 1835295092) goto L28;
    L31:
        if (this.q != 1836019558) goto L35;
        int r1 = this.d.size();
        int r7 = 0;
    L33:
        if (r7 >= r1) goto L35;
        oo r8 = ((b) this.d.valueAt(r7)).b;
        r8.b = r6;
        r8.d = r6;
        r8.c = r6;
        r7 = r7 + 1;
    L35:
        int r2 = this.q;
        if (r2 != 1835295092) goto L40;
        this.z = null;
        this.u = r6 + this.r;
        this.p = 2;
        return true;
    L40:
        if (b(r2) == false) goto L46;
        long r3 = (r12.f() + this.r) - 8;
        this.m.push(new i1.a(this.q, r3));
        if (this.r != this.s) goto L44;
        b(r3);
    L60:
        return true;
    L44:
        b();
        goto L60
    L46:
        if (c(this.q) == false) goto L57;
        if (this.s != 8) goto L55;
        long r9 = this.r;
        if (r9 > 2147483647L) goto L53;
        yg r13 = new yg((int) r9);
        System.arraycopy(this.l.c(), 0, r13.c(), 0, 8);
        this.t = r13;
    L59:
        this.p = 1;
        goto L60
    L53:
        throw ah.a("Leaf atom with length > 2147483647 (unsupported).");
    L55:
        throw ah.a("Leaf atom defines extended atom size (unsupported).");
    L57:
        if (this.r > 2147483647L) goto L62;
        this.t = null;
        goto L59
    L62:
        throw ah.a("Skipping atom with length > 2147483647 (unsupported).");
    L28:
        if (this.H == true) goto L31;
        this.E.a(new ej.b(this.x, r6));
        this.H = true;
        goto L31
    L64:
        throw ah.a("Atom size less than header length (unsupported).");
    L13:
        if (r4 != 0) goto L23;
        long r10 = r12.a();
        if (r10 != (-1)) goto L20;
        if (this.m.isEmpty() == true) goto L20;
        r10 = ((i1.a) this.m.peek()).b;
    L20:
        if (r10 == (-1)) goto L23;
        r5 = (r10 - r12.f()) + ((long) this.s);
        goto L11
    L5:
        if (r12.a(this.l.c(), 0, 8, true) == true) goto L7;
        return false;
    L7:
        this.s = 8;
        this.l.f(0);
        this.r = this.l.y();
        this.q = this.l.j();
        goto L8
    }

    private static long c(yg r2) {
        r2.f(8);
        if (i1.c(r2.j()) != 1) goto L6;
        return r2.B();
    L6:
        return r2.y();
    }

    private void c() {
        ro[] r0 = new ro[2];
        this.F = r0;
        ro r1 = this.o;
        int r2 = 0;
        if (r1 == null) goto L5;
        r0[0] = r1;
        int r3 = 1;
    L6:
        int r4 = 100;
        if ((this.a & 4) == 0) goto L9;
        r0[r3] = this.E.a(100, 5);
        r3 = r3 + 1;
        r4 = 101;
    L9:
        ro[] r5 = (ro[]) yp.a(this.F, r3);
        this.F = r5;
        int r6 = r5.length;
        int r7 = 0;
    L10:
        if (r7 >= r6) goto L12;
        r5[r7].a(K);
        r7 = r7 + 1;
        goto L10
    L12:
        this.G = new ro[this.c.size()];
    L14:
        if (r2 >= this.G.length) goto L16;
        ro r8 = this.E.a(r4, 3);
        r8.a((d9) this.c.get(r2));
        this.G[r2] = r8;
        r2 = r2 + 1;
        r4 = r4 + 1;
        goto L14
    L16:
        return;
    L5:
        r3 = 0;
        goto L6
    }

    private void c(i1.a r14) {
        boolean r1 = true;
        int r2 = 0;
        if (this.b != null) goto L5;
        boolean r0 = true;
    L6:
        a1.b(r0, "Unexpected moov box.");
        w6 r7 = a(r14.c);
        i1.a r3 = (i1.a) a1.a(r14.d(1836475768));
        SparseArray r11 = new SparseArray();
        int r5 = r3.c.size();
        long r8 = -9223372036854775807L;
        int r4 = 0;
    L7:
        if (r4 >= r5) goto L15;
        i1.b r6 = (i1.b) r3.c.get(r4);
        int r9 = r6.a;
        if (r9 != 1953654136) goto L12;
        Pair r10 = d(r6.b);
        r11.put(((Integer) r10.first).intValue(), (j6) r10.second);
    L14:
        r4 = r4 + 1;
        goto L7
    L12:
        if (r9 != 1835362404) goto L14;
        r8 = b(r6.b);
        goto L14
    L15:
        x9 r12 = new x9();
        if ((this.a & 16) == 0) goto L18;
        boolean r13 = true;
    L19:
        List r15 = j1.a(r14, r12, r8, r7, r13, false, new dy(this));
        int r16 = r15.size();
        if (this.d.size() != 0) goto L25;
    L21:
        if (r2 >= r16) goto L23;
        so r17 = (so) r15.get(r2);
        mo r18 = r17.a;
        this.d.put(r18.a, new b(this.E.a(r2, r18.b), r17, a(r11, r18.a)));
        this.x = Math.max(this.x, r18.e);
        r2 = r2 + 1;
        goto L21
    L23:
        this.E.c();
        return;
    L25:
        if (this.d.size() == r16) goto L28;
        r1 = false;
    L28:
        a1.b(r1);
    L29:
        if (r2 >= r16) goto L38;
        so r19 = (so) r15.get(r2);
        mo r20 = r19.a;
        ((b) this.d.get(r20.a)).a(r19, a(r11, r20.a));
        r2 = r2 + 1;
        goto L29
    L38:
        return;
    L18:
        r13 = false;
        goto L19
    L5:
        r0 = false;
        goto L6
    }

    private void c(j8 r5) {
        int r1 = ((int) this.r) - this.s;
        yg r0 = this.t;
        if (r0 == null) goto L5;
        r5.d(r0.c(), 8, r1);
        a(new i1.b(this.q, r0), r5.f());
    L6:
        b(r5.f());
        return;
    L5:
        r5.a(r1);
        goto L6
    }

    private static boolean c(int r1) {
        if (r1 != 1751411826) goto L5;
    L60:
        return true;
    L5:
        if (r1 == 1835296868) goto L60;
        if (r1 == 1836476516) goto L60;
        if (r1 == 1936286840) goto L60;
        if (r1 == 1937011556) goto L60;
        if (r1 == 1937011827) goto L60;
        if (r1 == 1668576371) goto L60;
        if (r1 == 1937011555) goto L60;
        if (r1 == 1937011578) goto L60;
        if (r1 == 1937013298) goto L60;
        if (r1 == 1937007471) goto L60;
        if (r1 == 1668232756) goto L60;
        if (r1 == 1937011571) goto L60;
        if (r1 == 1952867444) goto L60;
        if (r1 == 1952868452) goto L60;
        if (r1 == 1953196132) goto L60;
        if (r1 == 1953654136) goto L60;
        if (r1 == 1953658222) goto L60;
        if (r1 == 1886614376) goto L60;
        if (r1 == 1935763834) goto L60;
        if (r1 == 1935763823) goto L60;
        if (r1 == 1936027235) goto L60;
        if (r1 == 1970628964) goto L60;
        if (r1 == 1935828848) goto L60;
        if (r1 == 1936158820) goto L60;
        if (r1 == 1701606260) goto L60;
        if (r1 == 1835362404) goto L60;
        if (r1 == 1701671783) goto L60;
        return false;
    }

    private static Pair d(yg r5) {
        r5.f(12);
        return Pair.create(Integer.valueOf(r5.j()), new j6(r5.j() - 1, r5.j(), r5.j(), r5.j()));
    }

    private void d(j8 r10) {
        int r0 = this.d.size();
        long r2 = Long.MAX_VALUE;
        int r4 = 0;
        b r5 = null;
    L3:
        if (r4 >= r0) goto L10;
        oo r6 = ((b) this.d.valueAt(r4)).b;
        if (r6.q == false) goto L9;
        long r7 = r6.d;
        if (r7 >= r2) goto L9;
        r5 = (b) this.d.valueAt(r4);
        r2 = r7;
    L9:
        r4 = r4 + 1;
        goto L3
    L10:
        if (r5 != null) goto L13;
        this.p = 3;
        return;
    L13:
        int r1 = (int) (r2 - r10.f());
        if (r1 < 0) goto L18;
        r10.a(r1);
        r5.b.a(r10);
        return;
    L18:
        throw ah.a("Offset to encryption data was negative.", null);
    }

    private static /* synthetic */ i8[] d() {
        return new i8[]{new h9()};
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private boolean e(j8 r17) {
        b r2 = this.z;
        Throwable r3 = null;
        if (r2 != null) goto L16;
        r2 = a(this.d);
        if (r2 != null) goto L12;
        int r4 = (int) (this.u - r17.f());
        if (r4 < 0) goto L11;
        r17.a(r4);
        b();
        return false;
    L11:
        throw ah.a("Offset to end of mdat was negative.", null);
    L12:
        int r6 = (int) (r2.b() - r17.f());
        if (r6 >= 0) goto L15;
        kc.d("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
        r6 = 0;
    L15:
        r17.a(r6);
        this.z = r2;
    L16:
        int r7 = 4;
        int r8 = 1;
        if (this.p != 3) goto L33;
        int r5 = r2.d();
        this.A = r5;
        if (r2.f >= r2.i) goto L26;
        r17.a(r5);
        r2.h();
        if (r2.f() == true) goto L23;
        this.z = null;
    L23:
        this.p = 3;
        return true;
    L26:
        if (r2.d.a.g != 1) goto L29;
        this.A = r5 - 8;
        r17.a(8);
    L29:
        if ("audio/ac4".equals(r2.d.a.f.m) == false) goto L31;
        this.B = r2.a(this.A, 7);
        n.a(this.A, this.i);
        r2.a.a(this.i, 7);
        int r9 = this.B + 7;
    L32:
        this.B = r9;
        this.A += this.B;
        this.p = 4;
        this.C = 0;
        goto L33
    L31:
        r9 = r2.a(this.A, 0);
    L33:
        mo r10 = r2.d.a;
        ro r11 = r2.a;
        long r12 = r2.c();
        io r13 = this.j;
        if (r13 == null) goto L36;
        r12 = r13.a(r12);
    L36:
        long r14 = r12;
        if (r10.j == 0) goto L59;
        byte[] r15 = this.f.c();
        r15[0] = 0;
        r15[1] = 0;
        r15[2] = 0;
        int r16 = r10.j;
        int r18 = r16 + 1;
        int r19 = 4 - r16;
    L40:
        if (this.B >= this.A) goto L62;
        int r20 = this.C;
        if (r20 == 0) goto L43;
        if (this.D == false) goto L57;
        this.g.d(r20);
        r17.d(this.g.c(), 0, this.C);
        r11.a(this.g, this.C);
        int r21 = this.C;
        int r22 = uf.c(this.g.c(), this.g.e());
        this.g.f("video/hevc".equals(r10.f.m) ? 1 : 0);
        this.g.e(r22);
        a3.a(r14, this.g, this.G);
    L58:
        this.B += r21;
        this.C -= r21;
        r3 = null;
        r7 = 4;
        r8 = 1;
        goto L40
    L57:
        r21 = r11.a(r17, r20, false);
        goto L58
    L43:
        r17.d(r15, r19, r18);
        this.f.f(0);
        int r23 = this.f.j();
        if (r23 < r8) goto L53;
        this.C = r23 - 1;
        this.e.f(0);
        r11.a(this.e, r7);
        r11.a(this.f, r8);
        if (this.G.length > 0) goto L48;
    L50:
        boolean r24 = false;
    L51:
        this.D = r24;
        this.B += 5;
        this.A += r19;
        goto L40
    L48:
        if (uf.a(r10.f.m, r15[r7]) == false) goto L50;
        r24 = true;
        goto L51
    L53:
        throw ah.a("Invalid NAL length", r3);
    L62:
        int r110 = r2.a();
        no r1 = r2.e();
        if (r1 == null) goto L65;
        ro.a r25 = r1.c;
    L66:
        r11.a(r14, r110, this.A, 0, r25);
        a(r14);
        if (r2.f() == true) goto L69;
        this.z = null;
    L69:
        this.p = 3;
        return true;
    L65:
        r25 = null;
    L59:
        int r26 = this.B;
        int r27 = this.A;
        if (r26 >= r27) goto L62;
        this.B += r11.a(r17, r27 - r26, false);
        goto L59
    }

    public static /* synthetic */ i8[] e() {
        return d();
    }

    @Override // com.applovin.impl.i8
    public int a(j8 r2, qh r3) {
    L2:
        int r4 = this.p;
        if (r4 != 0) goto L5;
        if (b(r2) == true) goto L2;
        return -1;
    L5:
        if (r4 != 1) goto L7;
        c(r2);
        goto L2
    L7:
        if (r4 != 2) goto L9;
        d(r2);
        goto L2
    L9:
        if (e(r2) == false) goto L2;
        return 0;
    }

    protected mo a(mo r1) {
        return r1;
    }

    @Override // com.applovin.impl.i8
    public void a() {
    }

    @Override // com.applovin.impl.i8
    public void a(long r3, long r5) {
        int r4 = this.d.size();
        int r0 = 0;
    L3:
        if (r0 >= r4) goto L5;
        ((b) this.d.valueAt(r0)).g();
        r0 = r0 + 1;
        goto L3
    L5:
        this.n.clear();
        this.v = 0;
        this.w = r5;
        this.m.clear();
        b();
    }

    @Override // com.applovin.impl.i8
    public void a(k8 r13) {
        this.E = r13;
        b();
        c();
        mo r0 = this.b;
        if (r0 == null) goto L6;
        b r1 = new b(r13.a(0, r0.b), new so(this.b, new long[0], new int[0], 0, new long[0], new int[0], 0), new j6(0, 0, 0, 0));
        this.d.put(0, r1);
        this.E.c();
        return;
    }

    @Override // com.applovin.impl.i8
    public boolean a(j8 r1) {
        return ik.a(r1);
    }
}
