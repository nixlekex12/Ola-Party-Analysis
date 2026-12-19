package it.sephiroth.android.library.exif2;

import android.util.SparseIntArray;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashSet;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes10.dex */
public class c {
    public static final int A = 0;
    public static final int A0 = 0;
    private static final DateFormat A1 = null;
    public static final int B = 0;
    public static final int B0 = 0;
    private static HashSet<Short> B1;
    public static final int C = 0;
    public static final int C0 = 0;
    protected static HashSet<Short> C1;
    public static final int D = 0;
    public static final int D0 = 0;
    public static final int E = 0;
    public static final int E0 = 0;
    public static final int F = 0;
    public static final int F0 = 0;
    public static final int G = 0;
    public static final int G0 = 0;
    public static final int H = 0;
    public static final int H0 = 0;
    public static final int I = 0;
    public static final int I0 = 0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final int f1022J = 0;
    public static final int J0 = 0;
    public static final int K = 0;
    public static final int K0 = 0;
    public static final int L = 0;
    public static final int L0 = 0;
    public static final int M = 0;
    public static final int M0 = 0;
    public static final int N = 0;
    public static final int N0 = 0;
    public static final int O = 0;
    public static final int O0 = 0;
    public static final int P = 0;
    public static final int P0 = 0;
    public static final int Q = 0;
    public static final int Q0 = 0;
    public static final int R = 0;
    public static final int R0 = 0;
    public static final int S = 0;
    public static final int S0 = 0;
    public static final int T = 0;
    public static final int T0 = 0;
    public static final int U = 0;
    public static final int U0 = 0;
    public static final int V = 0;
    public static final int V0 = 0;
    public static final int W = 0;
    public static final int W0 = 0;
    public static final int X = 0;
    public static final int X0 = 0;
    public static final int Y = 0;
    public static final int Y0 = 0;
    public static final int Z = 0;
    public static final int Z0 = 0;
    public static final int a0 = 0;
    public static final int a1 = 0;
    public static final int b0 = 0;
    public static final int b1 = 0;
    public static final int c0 = 0;
    public static final int c1 = 0;
    public static final int d = 0;
    public static final int d0 = 0;
    public static final int d1 = 0;
    public static final int e = 0;
    public static final int e0 = 0;
    public static final int e1 = 0;
    public static final int f = 0;
    public static final int f0 = 0;
    public static final int f1 = 0;
    public static final int g = 0;
    public static final int g0 = 0;
    public static final int g1 = 0;
    public static final int h = 0;
    public static final int h0 = 0;
    public static final int h1 = 0;
    public static final int i = 0;
    public static final int i0 = 0;
    public static final int i1 = 0;
    public static final int j = 0;
    public static final int j0 = 0;
    public static final int j1 = 0;
    public static final int k = 0;
    public static final int k0 = 0;
    public static final int k1 = 0;
    public static final int l = 0;
    public static final int l0 = 0;
    public static final int l1 = 0;
    public static final int m = 0;
    public static final int m0 = 0;
    public static final int m1 = 0;
    public static final int n = 0;
    public static final int n0 = 0;
    public static final int n1 = 0;
    public static final int o = 0;
    public static final int o0 = 0;
    public static final int o1 = 0;
    public static final int p = 0;
    public static final int p0 = 0;
    public static final int p1 = 0;
    public static final int q = 0;
    public static final int q0 = 0;
    public static final int q1 = 0;
    public static final int r = 0;
    public static final int r0 = 0;
    public static final int r1 = 0;
    public static final int s = 0;
    public static final int s0 = 0;
    public static final int s1 = 0;
    public static final int t = 0;
    public static final int t0 = 0;
    public static final int t1 = 0;
    public static final int u = 0;
    public static final int u0 = 0;
    public static final int u1 = 0;
    public static final int v = 0;
    public static final int v0 = 0;
    public static final int v1 = 0;
    public static final int w = 0;
    public static final int w0 = 0;
    public static final int w1 = 0;
    public static final int x = 0;
    public static final int x0 = 0;
    public static final int x1 = 0;
    public static final int y = 0;
    public static final int y0 = 0;
    public static final ByteOrder y1 = null;
    public static final int z = 0;
    public static final int z0 = 0;
    private static final DateFormat z1 = null;
    private b a;
    private final Calendar b;
    private SparseIntArray c;

    static {
        d = a(0, 256);
        e = a(0, 257);
        f = a(0, 258);
        g = a(0, 259);
        h = a(0, 262);
        i = a(0, 270);
        j = a(0, 271);
        k = a(0, 272);
        int r2 = a(0, 273);
        l = r2;
        m = a(0, 274);
        n = a(0, 277);
        o = a(0, 278);
        int r3 = a(0, 279);
        p = r3;
        q = a(0, 282);
        r = a(0, 283);
        s = a(0, 284);
        t = a(0, 296);
        u = a(0, 301);
        v = a(0, 305);
        w = a(0, 306);
        x = a(0, 315);
        y = a(0, 318);
        z = a(0, 319);
        A = a(0, 529);
        B = a(0, 530);
        C = a(0, 531);
        D = a(0, 532);
        E = a(0, -32104);
        int r4 = a(0, -30871);
        F = r4;
        int r5 = a(0, -30683);
        G = r5;
        int r6 = a(1, 513);
        H = r6;
        int r7 = a(1, 514);
        I = r7;
        f1022J = a(2, -32102);
        K = a(2, -32099);
        L = a(2, -30686);
        M = a(2, -30684);
        N = a(2, -30681);
        O = a(2, -30680);
        P = a(2, -28672);
        Q = a(2, -28669);
        R = a(2, -28668);
        S = a(2, -28415);
        T = a(2, -28414);
        U = a(2, -28159);
        V = a(2, -28158);
        W = a(2, -28157);
        X = a(2, -28156);
        Y = a(2, -28155);
        Z = a(2, -28154);
        a0 = a(2, -28153);
        b0 = a(2, -28152);
        c0 = a(2, -28151);
        d0 = a(2, -28150);
        e0 = a(2, -28140);
        f0 = a(2, -28036);
        g0 = a(2, -28026);
        h0 = a(2, -28016);
        i0 = a(2, -28015);
        j0 = a(2, -28014);
        k0 = a(2, -24576);
        l0 = a(2, -24575);
        m0 = a(2, -24574);
        n0 = a(2, -24573);
        o0 = a(2, -24572);
        int r9 = a(2, -24571);
        p0 = r9;
        q0 = a(2, -24053);
        r0 = a(2, -24052);
        s0 = a(2, -24050);
        t0 = a(2, -24049);
        u0 = a(2, -24048);
        v0 = a(2, -24044);
        w0 = a(2, -24043);
        x0 = a(2, -24041);
        y0 = a(2, -23808);
        z0 = a(2, -23807);
        A0 = a(2, -23806);
        B0 = a(2, -23551);
        C0 = a(2, -23550);
        D0 = a(2, -23549);
        E0 = a(2, -23548);
        F0 = a(2, -23547);
        G0 = a(2, -23546);
        H0 = a(2, -23545);
        I0 = a(2, -23544);
        J0 = a(2, -23543);
        K0 = a(2, -23542);
        L0 = a(2, -23541);
        M0 = a(2, -23540);
        N0 = a(2, -23520);
        O0 = a(2, -23502);
        P0 = a(2, -23501);
        Q0 = a(2, -23500);
        R0 = a(2, -30672);
        S0 = a(4, 0);
        T0 = a(4, 1);
        U0 = a(4, 2);
        V0 = a(4, 3);
        W0 = a(4, 4);
        X0 = a(4, 5);
        Y0 = a(4, 6);
        Z0 = a(4, 7);
        a1 = a(4, 8);
        b1 = a(4, 9);
        c1 = a(4, 10);
        d1 = a(4, 11);
        e1 = a(4, 12);
        f1 = a(4, 13);
        g1 = a(4, 14);
        h1 = a(4, 15);
        i1 = a(4, 16);
        j1 = a(4, 17);
        k1 = a(4, 18);
        l1 = a(4, 19);
        m1 = a(4, 20);
        n1 = a(4, 21);
        o1 = a(4, 22);
        p1 = a(4, 23);
        q1 = a(4, 24);
        r1 = a(4, 25);
        s1 = a(4, 26);
        t1 = a(4, 27);
        u1 = a(4, 28);
        v1 = a(4, 29);
        w1 = a(4, 30);
        x1 = a(3, 1);
        y1 = ByteOrder.BIG_ENDIAN;
        z1 = new SimpleDateFormat("yyyy:MM:dd");
        A1 = new SimpleDateFormat("yyyy:MM:dd kk:mm:ss");
        HashSet<Short> r8 = new HashSet();
        B1 = r8;
        r8.add(Short.valueOf(i(r5)));
        B1.add(Short.valueOf(i(r4)));
        B1.add(Short.valueOf(i(r6)));
        B1.add(Short.valueOf(i(r9)));
        B1.add(Short.valueOf(i(r2)));
        HashSet<Short> r10 = new HashSet(B1);
        C1 = r10;
        r10.add(Short.valueOf(i(-1)));
        C1.add(Short.valueOf(i(r7)));
        C1.add(Short.valueOf(i(r3)));
    }

    public c() {
        this.a = new b(y1);
        this.b = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        this.c = null;
        z1.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    public static int a(int r2, short r3) {
        int r4 = r2 << 16;
        return r4 | (r3 & 65535);
    }

    protected static int b(int r2) {
        return r2 >>> 24;
    }

    protected static int d(int[] r8) {
        if (r8 != null) goto L5;
    L18:
        return 0;
    L5:
        if (r8.length == 0) goto L18;
        int[] r2 = g.c();
        int r3 = 0;
        int r4 = 0;
    L9:
        if (r3 >= 5) goto L17;
        int r5 = r8.length;
        int r6 = 0;
    L11:
        if (r6 >= r5) goto L16;
        int r7 = r8[r6];
        if (r2[r3] == r7) goto L14;
        r6 = r6 + 1;
        goto L11
    L14:
        r4 = r4 | (1 << r3);
    L16:
        r3 = r3 + 1;
        goto L9
    L17:
        return r4;
    }

    public static int h(int r2) {
        return r2 >>> 16;
    }

    public static short i(int r2) {
        return (short) r2;
    }

    private void j() {
        int r2 = d(new int[]{0, 1}) << 24;
        int r6 = r2 | 131072;
        this.c.put(j, r6);
        int r8 = r2 | 262144;
        int r9 = r8 | 1;
        this.c.put(d, r9);
        this.c.put(e, r9);
        int r11 = r2 | 196608;
        this.c.put(f, r11 | 3);
        int r12 = r11 | 1;
        this.c.put(g, r12);
        this.c.put(h, r12);
        this.c.put(m, r12);
        this.c.put(n, r12);
        this.c.put(s, r12);
        this.c.put(B, r11 | 2);
        this.c.put(C, r12);
        int r3 = r2 | 327680;
        int r14 = r3 | 1;
        this.c.put(q, r14);
        this.c.put(r, r14);
        this.c.put(t, r12);
        this.c.put(l, r8);
        this.c.put(o, r9);
        this.c.put(p, r8);
        this.c.put(u, r11 | 768);
        this.c.put(y, r3 | 2);
        int r10 = r3 | 6;
        this.c.put(z, r10);
        this.c.put(A, r3 | 3);
        this.c.put(D, r10);
        this.c.put(w, r6 | 20);
        this.c.put(i, r6);
        this.c.put(k, r6);
        this.c.put(v, r6);
        this.c.put(x, r6);
        this.c.put(E, r6);
        this.c.put(F, r9);
        this.c.put(G, r9);
        int r4 = ((d(new int[]{1}) << 24) | 262144) | 1;
        this.c.put(H, r4);
        this.c.put(I, r4);
        int r5 = d(new int[]{2}) << 24;
        int r13 = r5 | 458752;
        int r15 = r13 | 4;
        this.c.put(P, r15);
        this.c.put(k0, r15);
        int r16 = r5 | 196608;
        int r17 = r16 | 1;
        this.c.put(l0, r17);
        this.c.put(S, r15);
        int r18 = (r5 | 327680) | 1;
        this.c.put(T, r18);
        int r7 = (262144 | r5) | 1;
        this.c.put(m0, r7);
        this.c.put(n0, r7);
        this.c.put(f0, r13);
        this.c.put(g0, r13);
        int r19 = r5 | 131072;
        this.c.put(o0, r19 | 13);
        int r110 = r19 | 20;
        this.c.put(Q, r110);
        this.c.put(R, r110);
        this.c.put(h0, r19);
        this.c.put(i0, r19);
        this.c.put(j0, r19);
        this.c.put(N0, r19 | 33);
        int r20 = r5 | 655360;
        this.c.put(O0, r20 | 3);
        this.c.put(P0, r19);
        this.c.put(Q0, r19);
        this.c.put(R0, r17);
        this.c.put(f1022J, r18);
        this.c.put(K, r18);
        this.c.put(L, r17);
        this.c.put(M, r19);
        this.c.put(N, r16);
        this.c.put(O, r13);
        int r21 = r20 | 1;
        this.c.put(U, r21);
        this.c.put(V, r18);
        this.c.put(W, r21);
        this.c.put(X, r21);
        this.c.put(Y, r18);
        this.c.put(Z, r18);
        this.c.put(a0, r17);
        this.c.put(b0, r17);
        this.c.put(c0, r17);
        this.c.put(d0, r18);
        this.c.put(e0, r16);
        this.c.put(q0, r18);
        this.c.put(r0, r13);
        this.c.put(s0, r18);
        this.c.put(t0, r18);
        this.c.put(u0, r17);
        this.c.put(v0, 2 | r16);
        this.c.put(w0, r18);
        this.c.put(x0, r17);
        int r22 = r13 | 1;
        this.c.put(y0, r22);
        this.c.put(z0, r22);
        this.c.put(A0, r13);
        this.c.put(B0, r17);
        this.c.put(C0, r17);
        this.c.put(D0, r17);
        this.c.put(E0, r18);
        this.c.put(F0, r17);
        this.c.put(G0, r17);
        this.c.put(H0, r18);
        this.c.put(I0, r17);
        this.c.put(J0, r17);
        this.c.put(K0, r17);
        this.c.put(L0, r13);
        this.c.put(M0, r17);
        this.c.put(p0, r7);
        int r23 = d(new int[]{4}) << 24;
        int r24 = 65536 | r23;
        this.c.put(S0, r24 | 4);
        int r25 = r23 | 131072;
        int r26 = r25 | 2;
        this.c.put(T0, r26);
        this.c.put(V0, r26);
        int r111 = (r23 | 655360) | 3;
        this.c.put(U0, r111);
        this.c.put(W0, r111);
        this.c.put(X0, r24 | 1);
        int r27 = 327680 | r23;
        int r112 = r27 | 1;
        this.c.put(Y0, r112);
        this.c.put(Z0, r27 | 3);
        this.c.put(a1, r25);
        this.c.put(b1, r26);
        this.c.put(c1, r26);
        this.c.put(d1, r112);
        this.c.put(e1, r26);
        this.c.put(f1, r112);
        this.c.put(g1, r26);
        this.c.put(h1, r112);
        this.c.put(i1, r26);
        this.c.put(j1, r112);
        this.c.put(k1, r25);
        this.c.put(l1, r26);
        this.c.put(m1, r112);
        this.c.put(p1, r26);
        this.c.put(q1, r112);
        this.c.put(r1, r26);
        this.c.put(s1, r112);
        int r28 = 458752 | r23;
        this.c.put(t1, r28);
        this.c.put(u1, r28);
        this.c.put(v1, r25 | 11);
        this.c.put(w1, (r23 | 196608) | 11);
        this.c.put(x1, (d(new int[]{3}) << 24) | 131072);
    }

    protected static boolean k(int r5, int r6) {
        int[] r2 = g.c();
        int r7 = b(r5);
        int r3 = 0;
    L4:
        if (r3 >= r2.length) goto L11;
        if (r6 != r2[r3]) goto L10;
        if (((r7 >> r3) & 1) != 1) goto L10;
        return true;
    L10:
        r3 = r3 + 1;
        goto L4
    L11:
        return false;
    }

    protected static boolean l(short r2) {
        return B1.contains(Short.valueOf(r2));
    }

    public int c(int r2) {
        if (g().get(r2) != 0) goto L7;
        return -1;
    L7:
        return h(r2);
    }

    public f e(int r2) {
        return f(r2, c(r2));
    }

    public f f(int r2, int r3) {
        if (f.v(r3) == true) goto L7;
        return null;
    L7:
        return this.a.c(i(r2), r3);
    }

    protected SparseIntArray g() {
        if (this.c != null) goto L6;
        this.c = new SparseIntArray();
        j();
    L6:
        return this.c;
    }

    public void m(InputStream r3, int r4) throws IOException {
        if (r3 == null) goto L10;
        this.a = new e(this).a(r3, r4);
        return;
    L6:
        e = move-exception;
        throw new IOException("Invalid exif format : " + e);
    L10:
        throw new IllegalArgumentException("Argument is null");
    }

    public void n() {
        this.a.d(null);
    }

    public boolean o(int r2, int r3, Object r4) {
        f r5 = f(r2, r3);
        if (r5 != null) goto L5;
    L7:
        return false;
    L5:
        if (r5.E(r4) == false) goto L7;
        return true;
    }

    public boolean p(int r2, Object r3) {
        return o(r2, c(r2), r3);
    }
}
