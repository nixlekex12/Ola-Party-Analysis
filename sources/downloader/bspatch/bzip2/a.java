package downloader.bspatch.bzip2;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public class a extends e {
    private int b;
    private int c;
    private int d;
    private boolean f;
    private final c g;
    private int h;
    private b i;
    private final boolean j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private int r;
    private int s;
    private int t;
    private int u;
    private int v;
    private int w;
    private char x;
    private C2740a y;

    /* JADX INFO: renamed from: downloader.bspatch.bzip2.a$a, reason: collision with other inner class name */
    private static final class C2740a {
        final boolean[] a;
        final byte[] b;
        final byte[] c;
        final byte[] d;
        final int[] e;
        final int[][] f;
        final int[][] g;
        final int[][] h;
        final int[] i;
        final int[] j;
        final char[] k;
        final char[][] l;
        final byte[] m;
        int[] n;
        byte[] o;

        C2740a(int r5) {
            this.a = new boolean[256];
            this.b = new byte[256];
            this.c = new byte[18002];
            this.d = new byte[18002];
            this.e = new int[256];
            Class r3 = Integer.TYPE;
            this.f = (int[][]) Array.newInstance(r3, new int[]{6, 258});
            this.g = (int[][]) Array.newInstance(r3, new int[]{6, 258});
            this.h = (int[][]) Array.newInstance(r3, new int[]{6, 258});
            this.i = new int[6];
            this.j = new int[257];
            this.k = new char[256];
            Class r1 = Character.TYPE;
            this.l = (char[][]) Array.newInstance(r1, new int[]{6, 258});
            this.m = new byte[6];
            this.o = new byte[r5 * 100000];
        }

        int[] a(int r3) {
            int[] r0 = this.n;
            if (r0 != null) goto L5;
        L6:
            int[] r1 = new int[r3];
            this.n = r1;
            return r1;
        L5:
            if (r0.length < r3) goto L6;
            return r0;
        }
    }

    public a(InputStream r2) throws IOException {
        this(r2, false);
    }

    public a(InputStream r4, boolean r5) throws IOException {
        this.g = new c();
        this.k = 1;
        if (r4 != System.in) goto L5;
        r4 = new d(r4);
    L5:
        this.i = new b(r4, ByteOrder.BIG_ENDIAN);
        this.j = r5;
        s(true);
        u();
    }

    private int B(b r3) throws IOException {
        return (int) r3.d(8);
    }

    private void C() throws IOException {
        b r0 = this.i;
        C2740a r1 = this.y;
        boolean[] r2 = r1.a;
        byte[] r3 = r1.m;
        byte[] r4 = r1.c;
        byte[] r5 = r1.d;
        int r7 = 0;
        int r8 = 0;
    L4:
        if (r7 >= 16) goto L9;
        if (c(r0) == false) goto L8;
        r8 = r8 | (1 << r7);
    L8:
        r7 = r7 + 1;
        goto L4
    L9:
        Arrays.fill(r2, false);
        int r9 = 0;
    L10:
        if (r9 >= 16) goto L20;
        if (((1 << r9) & r8) == 0) goto L19;
        int r11 = r9 << 4;
        int r12 = 0;
    L14:
        if (r12 >= 16) goto L19;
        if (c(r0) == false) goto L18;
        r2[r11 + r12] = true;
    L18:
        r12 = r12 + 1;
    L19:
        r9 = r9 + 1;
        goto L10
    L20:
        v();
        int r6 = this.h + 2;
        int r10 = g(r0, 3);
        int r13 = g(r0, 15);
        h(r6, 259, "alphaSize");
        h(r10, 7, "nGroups");
        h(r13, 18003, "nSelectors");
        int r14 = 0;
    L21:
        if (r14 >= r13) goto L27;
        int r15 = 0;
    L24:
        if (c(r0) == false) goto L26;
        r15 = r15 + 1;
        goto L24
    L26:
        r5[r14] = (byte) r15;
        r14 = r14 + 1;
        goto L21
    L27:
        int r16 = r10;
    L28:
        r16 = r16 - 1;
        if (r16 < 0) goto L31;
        r3[r16] = (byte) r16;
        goto L28
    L31:
        int r17 = 0;
    L32:
        if (r17 >= r13) goto L37;
        int r18 = r5[r17] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        h(r18, 6, "selectorMtf");
        byte r19 = r3[r18];
    L34:
        if (r18 <= 0) goto L36;
        r3[r18] = r3[r18 - 1];
        r18 = r18 - 1;
        goto L34
    L36:
        r3[0] = r19;
        r4[r17] = r19;
        r17 = r17 + 1;
        goto L32
    L37:
        char[][] r20 = r1.l;
        int r21 = 0;
    L38:
        if (r21 >= r10) goto L50;
        int r22 = g(r0, 5);
        char[] r23 = r20[r21];
        int r24 = 0;
    L40:
        if (r24 >= r6) goto L49;
    L42:
        if (c(r0) == false) goto L48;
        if (c(r0) == false) goto L46;
        int r25 = -1;
    L47:
        r22 = r22 + r25;
        goto L42
    L46:
        r25 = 1;
        goto L47
    L48:
        r23[r24] = (char) r22;
        r24 = r24 + 1;
        goto L40
    L49:
        r21 = r21 + 1;
        goto L38
    L50:
        j(r6, r10);
    }

    private int K() throws IOException {
        if (this.k == 0) goto L25;
        C2740a r0 = this.y;
        if (r0 == null) goto L29;
        int[] r1 = r0.j;
        int r3 = 1;
        int r2 = this.b + 1;
        int[] r4 = r0.a(r2);
        C2740a r5 = this.y;
        byte[] r6 = r5.o;
        r1[0] = 0;
        System.arraycopy(r5.e, 0, r1, 1, 256);
        int r7 = r1[0];
    L8:
        if (r3 > 256) goto L10;
        r7 = r7 + r1[r3];
        r1[r3] = r7;
        r3 = r3 + 1;
        goto L8
    L10:
        int r8 = this.b;
        int r9 = 0;
    L11:
        if (r9 > r8) goto L13;
        int r10 = r6[r9] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r11 = r1[r10];
        r1[r10] = r11 + 1;
        h(r11, r2, "tt index");
        r4[r11] = r9;
        r9 = r9 + 1;
        goto L11
    L13:
        int r12 = this.c;
        if (r12 < 0) goto L24;
        if (r12 >= r4.length) goto L24;
        this.w = r4[r12];
        this.p = 0;
        this.s = 0;
        this.q = 256;
        if (this.f == false) goto L22;
        this.u = 0;
        this.v = 0;
        return V();
    L22:
        return O();
    L24:
        throw new IOException("stream corrupted");
    L29:
        return -1;
    L25:
        return -1;
    }

    private int O() throws IOException {
        if (this.s > this.b) goto L6;
        this.r = this.q;
        C2740a r0 = this.y;
        byte[] r1 = r0.o;
        int r2 = this.w;
        int r3 = r1[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.q = r3;
        h(r2, r0.n.length, "mSuTPos");
        this.w = this.y.n[this.w];
        this.s++;
        this.k = 6;
        this.g.c(r3);
        return r3;
    L6:
        this.k = 5;
        k();
        u();
        return K();
    }

    private int Q() throws IOException {
        if (this.q == this.r) goto L6;
        this.p = 1;
        return O();
    L6:
        int r0 = this.p + 1;
        this.p = r0;
        if (r0 < 4) goto L11;
        h(this.w, this.y.o.length, "mSuTPos");
        C2740a r1 = this.y;
        byte[] r2 = r1.o;
        int r3 = this.w;
        this.x = (char) (r2[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        this.w = r1.n[r3];
        this.t = 0;
        return R();
    L11:
        return O();
    }

    private int R() throws IOException {
        if (this.t >= this.x) goto L6;
        int r0 = this.q;
        this.g.c(r0);
        this.t++;
        this.k = 7;
        return r0;
    L6:
        this.s++;
        this.p = 0;
        return O();
    }

    private int V() throws IOException {
        if (this.s > this.b) goto L15;
        this.r = this.q;
        C2740a r0 = this.y;
        byte[] r1 = r0.o;
        int r2 = this.w;
        int r3 = r1[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        h(r2, r0.n.length, "mSuTPos");
        this.w = this.y.n[this.w];
        int r4 = this.u;
        int r5 = 0;
        if (r4 != 0) goto L9;
        this.u = g.a(this.v) - 1;
        int r6 = this.v + 1;
        this.v = r6;
        if (r6 != 512) goto L11;
        this.v = 0;
    L11:
        if (this.u != 1) goto L13;
        r5 = 1;
    L13:
        int r7 = r3 ^ r5;
        this.q = r7;
        this.s++;
        this.k = 3;
        this.g.c(r7);
        return r7;
    L9:
        this.u = r4 - 1;
        goto L11
    L15:
        k();
        u();
        return K();
    }

    private int W() throws IOException {
        if (this.q == this.r) goto L7;
        this.k = 2;
        this.p = 1;
    L6:
        return V();
    L7:
        int r0 = this.p + 1;
        this.p = r0;
        if (r0 < 4) goto L20;
        C2740a r1 = this.y;
        byte[] r2 = r1.o;
        int r4 = this.w;
        this.x = (char) (r2[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        h(r4, r1.n.length, "mSuTPos");
        this.w = this.y.n[this.w];
        int r3 = this.u;
        if (r3 != 0) goto L14;
        this.u = g.a(this.v) - 1;
        int r5 = this.v + 1;
        this.v = r5;
        if (r5 != 512) goto L15;
        this.v = 0;
    L15:
        this.t = 0;
        this.k = 4;
        if (this.u != 1) goto L19;
        this.x = (char) (this.x ^ 1);
    L19:
        return a0();
    L14:
        this.u = r3 - 1;
        goto L15
    L20:
        this.k = 2;
        goto L6
    }

    private int a0() throws IOException {
        if (this.t >= this.x) goto L6;
        this.g.c(this.q);
        this.t++;
        return this.q;
    L6:
        this.k = 2;
        this.s++;
        this.p = 0;
        return V();
    }

    private static boolean c(b r1) throws IOException {
        if (g(r1, 1) != 0) goto L7;
        return false;
    L7:
        return true;
    }

    private static int d(b r1) throws IOException {
        return g(r1, 32);
    }

    private static char e(b r1) throws IOException {
        return (char) g(r1, 8);
    }

    private static int g(b r3, int r4) throws IOException {
        long r5 = r3.d(r4);
        if (r5 < 0) goto L7;
        return (int) r5;
    L7:
        throw new IOException("unexpected end of stream");
    }

    private static void h(int r1, int r2, String r3) throws IOException {
        if (r1 < 0) goto L9;
        if (r1 >= r2) goto L7;
        return;
    L7:
        throw new IOException("Corrupted input, " + r3 + " value too big");
    L9:
        throw new IOException("Corrupted input, " + r3 + " value negative");
    }

    private boolean i() throws IOException {
        int r0 = d(this.i);
        this.m = r0;
        this.k = 0;
        this.y = null;
        if (r0 != this.o) goto L11;
        if (this.j == true) goto L7;
    L8:
        return true;
    L7:
        if (s(false) == false) goto L8;
        return false;
    L11:
        throw new IOException("BZip2 CRC error");
    }

    private void j(int r19, int r20) throws IOException {
        C2740a r1 = this.y;
        char[][] r2 = r1.l;
        int[] r3 = r1.i;
        int[][] r4 = r1.f;
        int[][] r5 = r1.g;
        int[][] r6 = r1.h;
        int r8 = 0;
    L3:
        if (r8 >= r20) goto L13;
        char r9 = ' ';
        char[] r10 = r2[r8];
        int r11 = r19;
        char r15 = 0;
    L5:
        r11 = r11 - 1;
        if (r11 < 0) goto L12;
        char r12 = r10[r11];
        if (r12 <= r15) goto L10;
        r15 = r12;
    L10:
        if (r12 >= r9) goto L5;
        r9 = r12;
        goto L5
    L12:
        p(r4[r8], r5[r8], r6[r8], r2[r8], r9, r15, r19);
        r3[r8] = r9;
        r8 = r8 + 1;
        goto L3
    }

    private void k() throws IOException {
        int r0 = this.g.a();
        this.n = r0;
        int r1 = this.l;
        if (r1 != r0) goto L6;
        int r2 = this.o;
        int r3 = r2 << 1;
        this.o = r0 ^ ((r2 >>> 31) | r3);
        return;
    L6:
        int r4 = this.m;
        int r5 = r4 << 1;
        this.o = ((r4 >>> 31) | r5) ^ r1;
        throw new IOException("BZip2 CRC error");
    }

    private void m() throws IOException {
        a r0 = this;
        b r1 = r0.i;
        r0.c = g(r1, 24);
        C();
        C2740a r2 = r0.y;
        byte[] r3 = r2.o;
        int[] r4 = r2.e;
        byte[] r5 = r2.c;
        byte[] r6 = r2.b;
        char[] r7 = r2.k;
        int[] r8 = r2.i;
        int[][] r9 = r2.f;
        int[][] r10 = r2.g;
        int[][] r11 = r2.h;
        int r12 = r0.d * 100000;
        int r13 = 256;
    L3:
        r13 = r13 - 1;
        if (r13 < 0) goto L6;
        r7[r13] = (char) r13;
        r4[r13] = 0;
        goto L3
    L6:
        int r14 = r0.h + 1;
        int r16 = n();
        int r15 = r5[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        h(r15, 6, "zt");
        int[] r18 = r10[r15];
        int[] r19 = r9[r15];
        int[] r20 = r11[r15];
        int r22 = r8[r15];
        int r17 = r16;
        int r110 = -1;
        int r23 = 0;
        int r24 = 49;
    L7:
        if (r17 == r14) goto L52;
        r14 = r14;
        String r21 = "groupNo";
        b r28 = r1;
        if (r17 != 0) goto L11;
    L32:
        int[] r31 = r8;
        int r26 = r17;
        int r111 = r12;
        r17 = r26;
        int r27 = -1;
        int r29 = r24;
        int r25 = r23;
        int r210 = r22;
        int[] r211 = r20;
        int[] r212 = r19;
        int[] r112 = r18;
        int r113 = 1;
    L33:
        if (r17 != 0) goto L35;
        r27 = r27 + r113;
        byte[] r213 = r3;
    L38:
        if (r29 != 0) goto L40;
        int r30 = r25 + 1;
        h(r30, 18002, r21);
        int r114 = r5[r30] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        h(r114, 6, "zt");
        r112 = r10[r114];
        r212 = r9[r114];
        r211 = r11[r114];
        r25 = r30;
        int r32 = r31[r114];
        int r115 = 258;
        r29 = 49;
    L41:
        h(r32, r115, "zn");
        int r33 = g(r28, r32);
        int r116 = r32;
    L43:
        if (r33 <= r212[r116]) goto L45;
        int r117 = r116 + 1;
        h(r117, 258, "zn");
        r33 = (r33 << 1) | g(r28, 1);
        r116 = r117;
        r11 = r11;
        goto L43
    L45:
        int r34 = r33 - r112[r116];
        h(r34, 258, "zvec");
        r113 = r113 << 1;
        r17 = r211[r34];
        r210 = r32;
        r3 = r213;
        r21 = r21;
        r11 = r11;
        goto L33
    L40:
        r29 = r29 - 1;
        r32 = r210;
        r115 = 258;
        goto L41
    L35:
        r213 = r3;
        if (r17 != 1) goto L46;
        r27 = r27 + (r113 << 1);
        goto L38
    L46:
        int[][] r35 = r11;
        char r36 = r7[0];
        h(r36, 256, "yy");
        byte r37 = r6[r36];
        int r38 = r37 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        r4[r38] = r4[r38] + (r27 + 1);
        int r118 = r110 + 1;
        int r39 = r118 + r27;
        Arrays.fill(r213, r118, r39 + 1, r37);
        if (r39 >= r111) goto L51;
        r3 = r213;
        r110 = r39;
        r1 = r28;
        r18 = r112;
        r19 = r212;
        r20 = r211;
        r22 = r210;
        r23 = r25;
        r24 = r29;
        r8 = r31;
        r11 = r35;
        r12 = r111;
    L49:
        r0 = this;
        goto L7
    L51:
        throw new IOException("block overrun while expanding RLE in MTF, " + r39 + " exceeds " + r111);
    L11:
        if (r17 == 1) goto L32;
        r110 = r110 + 1;
        if (r110 >= r12) goto L31;
        int r310 = r12;
        h(r17, 257, "nextSym");
        int r40 = r17 - 1;
        char r119 = r7[r40];
        int[] r311 = r8;
        h(r119, 256, "yy");
        byte r41 = r6[r119];
        int r120 = r41 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        r4[r120] = r4[r120] + 1;
        r3[r110] = r41;
        if (r17 > 16) goto L20;
    L17:
        if (r40 <= 0) goto L19;
        int r42 = r40 - 1;
        r7[r40] = r7[r42];
        r40 = r42;
        goto L17
    L19:
        char r43 = 0;
    L21:
        r7[r43] = r119;
        if (r24 != 0) goto L24;
        int r44 = r23 + 1;
        h(r44, 18002, "groupNo");
        int r45 = r5[r44] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        h(r45, 6, "zt");
        int[] r46 = r10[r45];
        int[] r121 = r9[r45];
        int[] r122 = r11[r45];
        int r47 = r311[r45];
        r23 = r44;
        r18 = r46;
        r19 = r121;
        r20 = r122;
        int r48 = 258;
        r24 = 49;
    L25:
        h(r47, r48, r29);
        int r123 = g(r28, r47);
        int r124 = r47;
    L27:
        if (r123 <= r19[r124]) goto L29;
        r124 = r124 + 1;
        h(r124, 258, "zn");
        r123 = (r123 << 1) | g(r28, 1);
        goto L27
    L29:
        int r125 = r123 - r18[r124];
        h(r125, 258, "zvec");
        r17 = r20[r125];
        r22 = r47;
        r1 = r28;
        r12 = r310;
        r8 = r311;
        goto L49
    L24:
        r24 = r24 - 1;
        r47 = r22;
        r48 = 258;
        goto L25
    L20:
        r43 = 0;
        System.arraycopy(r7, 0, r7, 1, r40);
        goto L21
    L31:
        throw new IOException("block overrun in MTF, " + r110 + " exceeds " + r12);
    L52:
        r0.b = r110;
    }

    private int n() throws IOException {
        C2740a r0 = this.y;
        int r1 = r0.c[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        h(r1, 6, "zt");
        int[] r2 = r0.f[r1];
        int r3 = r0.i[r1];
        h(r3, 258, "zn");
        int r6 = g(this.i, r3);
    L4:
        if (r6 <= r2[r3]) goto L6;
        r3 = r3 + 1;
        h(r3, 258, "zn");
        r6 = (r6 << 1) | g(this.i, 1);
        goto L4
    L6:
        int r7 = r6 - r0.g[r1][r3];
        h(r7, 258, "zvec");
        return r0.h[r1][r7];
    }

    private static void p(int[] r6, int[] r7, int[] r8, char[] r9, int r10, int r11, int r12) throws IOException {
        int r0 = 0;
        int r1 = r10;
        int r2 = 0;
    L3:
        if (r1 > r11) goto L11;
        int r3 = 0;
    L5:
        if (r3 >= r12) goto L10;
        if (r9[r3] != r1) goto L9;
        r8[r2] = r3;
        r2 = r2 + 1;
    L9:
        r3 = r3 + 1;
        goto L5
    L10:
        r1 = r1 + 1;
        goto L3
    L11:
        int r4 = 23;
    L12:
        r4 = r4 - 1;
        if (r4 <= 0) goto L15;
        r7[r4] = 0;
        r6[r4] = 0;
        goto L12
    L15:
        int r5 = 0;
    L17:
        if (r5 >= r12) goto L19;
        char r13 = r9[r5];
        h(r13, 258, "length");
        int r14 = r13 + 1;
        r7[r14] = r7[r14] + 1;
        r5 = r5 + 1;
        goto L17
    L19:
        int r15 = r7[0];
        int r16 = 1;
    L20:
        if (r16 >= 23) goto L22;
        r15 = r15 + r7[r16];
        r7[r16] = r15;
        r16 = r16 + 1;
        goto L20
    L22:
        int r17 = r7[r10];
        int r18 = r10;
    L23:
        if (r18 > r11) goto L25;
        int r19 = r18 + 1;
        int r20 = r7[r19];
        int r21 = r0 + (r20 - r17);
        r6[r18] = r21 - 1;
        r0 = r21 << 1;
        r18 = r19;
        r17 = r20;
        goto L23
    L25:
        int r110 = r10 + 1;
    L26:
        if (r110 > r11) goto L28;
        r7[r110] = ((r6[r110 - 1] + 1) << 1) - r7[r110];
        r110 = r110 + 1;
        goto L26
    }

    private boolean s(boolean r6) throws IOException {
        b r0 = this.i;
        if (r0 == null) goto L32;
        if (r6 == true) goto L6;
        r0.a();
    L6:
        int r1 = B(this.i);
        if (r1 != (-1)) goto L10;
        if (r6 == true) goto L10;
        return false;
    L10:
        int r2 = B(this.i);
        int r3 = B(this.i);
        if (r1 != 66) goto L26;
        if (r2 != 90) goto L26;
        if (r3 != 104) goto L26;
        int r7 = B(this.i);
        if (r7 < 49) goto L24;
        if (r7 > 57) goto L24;
        this.d = r7 - 48;
        this.o = 0;
        return true;
    L24:
        throw new IOException("BZip2 block size is invalid");
    L26:
        if (r6 == false) goto L28;
        String r8 = "Stream is not in the BZip2 format";
    L30:
        throw new IOException(r8);
    L28:
        r8 = "Garbage after a valid BZip2 stream";
        goto L30
    L32:
        throw new IOException("No InputStream");
    }

    private void u() throws IOException {
        b r0 = this.i;
    L3:
        char r1 = e(r0);
        char r2 = e(r0);
        char r3 = e(r0);
        char r4 = e(r0);
        char r5 = e(r0);
        char r6 = e(r0);
        if (r1 != 23) goto L19;
        if (r2 != 'r') goto L19;
        if (r3 != 'E') goto L19;
        if (r4 != '8') goto L19;
        if (r5 != 'P') goto L19;
        if (r6 != 144) goto L19;
        if (i() == false) goto L3;
        return;
    L19:
        boolean r8 = false;
        if (r1 == '1') goto L22;
    L38:
        this.k = 0;
        throw new IOException("bad block header");
    L22:
        if (r2 != 'A') goto L38;
        if (r3 != 'Y') goto L38;
        if (r4 != '&') goto L38;
        if (r5 != 'S') goto L38;
        if (r6 != 'Y') goto L38;
        this.l = d(r0);
        if (g(r0, 1) != 1) goto L33;
        r8 = true;
    L33:
        this.f = r8;
        if (this.y != null) goto L36;
        this.y = new C2740a(this.d);
    L36:
        m();
        this.g.b();
        this.k = 1;
    }

    private void v() {
        C2740a r0 = this.y;
        boolean[] r1 = r0.a;
        byte[] r2 = r0.b;
        int r3 = 0;
        int r4 = 0;
    L4:
        if (r3 >= 256) goto L9;
        if (r1[r3] == false) goto L8;
        r2[r4] = (byte) r3;
        r4 = r4 + 1;
    L8:
        r3 = r3 + 1;
        goto L4
    L9:
        this.h = r4;
    }

    private int w() throws IOException {
        switch(this.k) {
            case 0: goto L20;
            case 1: goto L19;
            case 2: goto L17;
            case 3: goto L15;
            case 4: goto L13;
            case 5: goto L11;
            case 6: goto L9;
            case 7: goto L7;
            default: goto L5;
        };
    L20:
        return -1;
    L5:
        throw new IllegalStateException();
    L7:
        return R();
    L9:
        return Q();
    L11:
        throw new IllegalStateException();
    L13:
        return a0();
    L15:
        return W();
    L17:
        throw new IllegalStateException();
    L19:
        return K();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        b r0 = this.i;
        if (r0 != null) goto L11;
        return;
    L11:
        r0.close();     // Catch: Throwable -> L7
        this.y = null;
        this.i = null;
        return;
    L7:
        th = move-exception;
        this.y = null;
        this.i = null;
        throw th;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.i == null) goto L11;
        int r0 = w();
        if (r0 >= 0) goto L7;
        int r1 = -1;
    L8:
        a(r1);
        return r0;
    L7:
        r1 = 1;
        goto L8
    L11:
        throw new IOException("stream closed");
    }

    @Override // java.io.InputStream
    public int read(byte[] r4, int r5, int r6) throws IOException {
        if (r5 < 0) goto L28;
        if (r6 < 0) goto L26;
        int r0 = r5 + r6;
        if (r0 > r4.length) goto L24;
        if (this.i == null) goto L22;
        if (r6 != 0) goto L12;
        return 0;
    L12:
        int r7 = r5;
    L13:
        if (r7 >= r0) goto L17;
        int r1 = w();
        if (r1 < 0) goto L17;
        r4[r7] = (byte) r1;
        a(1);
        r7 = r7 + 1;
    L17:
        if (r7 != r5) goto L20;
        return -1;
    L20:
        return r7 - r5;
    L22:
        throw new IOException("stream closed");
    L24:
        throw new IndexOutOfBoundsException("offs(" + r5 + ") + len(" + r6 + ") > dest.length(" + r4.length + ").");
    L26:
        throw new IndexOutOfBoundsException("len(" + r6 + ") < 0.");
    L28:
        throw new IndexOutOfBoundsException("offs(" + r5 + ") < 0.");
    }
}
