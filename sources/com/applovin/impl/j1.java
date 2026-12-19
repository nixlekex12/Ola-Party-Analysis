package com.applovin.impl;

import android.util.Pair;
import com.applovin.exoplayer2.common.base.Function;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
abstract class j1 {
    private static final byte[] a = null;

    private static final class a {
        public final int a;
        public int b;
        public int c;
        public long d;
        private final boolean e;
        private final yg f;
        private final yg g;
        private int h;
        private int i;

        public a(yg r1, yg r2, boolean r3) {
            this.g = r1;
            this.f = r2;
            this.e = r3;
            r2.f(12);
            this.a = r2.A();
            r1.f(12);
            this.i = r1.A();
            boolean r4 = true;
            if (r1.j() == 1) goto L6;
            r4 = false;
        L6:
            l8.a(r4, "first_chunk must be 1");
            this.b = -1;
        }

        public boolean a() {
            int r0 = this.b + 1;
            this.b = r0;
            if (r0 != this.a) goto L7;
            return false;
        L7:
            if (this.e == false) goto L9;
            long r2 = this.f.B();
        L10:
            this.d = r2;
            if (this.b != this.h) goto L17;
            this.c = this.g.A();
            this.g.g(4);
            int r1 = this.i - 1;
            this.i = r1;
            if (r1 <= 0) goto L15;
            int r3 = this.g.A() - 1;
        L16:
            this.h = r3;
            goto L17
        L15:
            r3 = -1;
        L17:
            return true;
        L9:
            r2 = this.f.y();
            goto L10
        }
    }

    private interface b {
        int a();

        int b();

        int c();
    }

    private static final class c {
        public final no[] a;
        public d9 b;
        public int c;
        public int d;

        public c(int r1) {
            this.a = new no[r1];
            this.d = 0;
        }
    }

    static final class d implements b {
        private final int a;
        private final int b;
        private final yg c;

        public d(i1.b r4, d9 r5) {
            yg r6 = r4.b;
            this.c = r6;
            r6.f(12);
            int r0 = r6.A();
            if ("audio/raw".equals(r5.m) == false) goto L9;
            int r7 = yp.b(r5.B, r5.z);
            if (r0 != 0) goto L7;
        L8:
            kc.d("AtomParsers", "Audio sample size mismatch. stsd sample size: " + r7 + ", stsz sample size: " + r0);
            r0 = r7;
            goto L9
        L7:
            if ((r0 % r7) != 0) goto L8;
        L9:
            if (r0 != 0) goto L11;
            r0 = -1;
        L11:
            this.a = r0;
            this.b = r6.A();
        }

        @Override // com.applovin.impl.j1.b
        public int a() {
            return this.a;
        }

        @Override // com.applovin.impl.j1.b
        public int b() {
            return this.b;
        }

        @Override // com.applovin.impl.j1.b
        public int c() {
            int r0 = this.a;
            if (r0 == (-1)) goto L5;
            return r0;
        L5:
            return this.c.A();
        }
    }

    static final class e implements b {
        private final yg a;
        private final int b;
        private final int c;
        private int d;
        private int e;

        public e(i1.b r2) {
            yg r3 = r2.b;
            this.a = r3;
            r3.f(12);
            this.c = r3.A() & 255;
            this.b = r3.A();
        }

        @Override // com.applovin.impl.j1.b
        public int a() {
            return -1;
        }

        @Override // com.applovin.impl.j1.b
        public int b() {
            return this.b;
        }

        @Override // com.applovin.impl.j1.b
        public int c() {
            int r0 = this.c;
            if (r0 != 8) goto L7;
            return this.a.w();
        L7:
            if (r0 == 16) goto L9;
            int r1 = this.d;
            this.d = r1 + 1;
            if ((r1 % 2) != 0) goto L15;
            int r2 = this.a.w();
            this.e = r2;
            return (r2 & 240) >> 4;
        L15:
            return this.e & 15;
        L9:
            return this.a.C();
        }
    }

    private static final class f {
        private final int a;
        private final long b;
        private final int c;

        public f(int r1, long r2, int r4) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
        }

        static /* synthetic */ long a(f r2) {
            return r2.b;
        }

        static /* synthetic */ int b(f r0) {
            return r0.a;
        }

        static /* synthetic */ int c(f r0) {
            return r0.c;
        }
    }

    static {
        a = yp.c("OpusHead");
    }

    private static int a(int r1) {
        if (r1 != 1936684398) goto L7;
        return 1;
    L7:
        if (r1 != 1986618469) goto L11;
        return 2;
    L11:
        if (r1 != 1952807028) goto L13;
        return 3;
    L13:
        if (r1 != 1935832172) goto L15;
        return 3;
    L15:
        if (r1 != 1937072756) goto L17;
        return 3;
    L17:
        if (r1 != 1668047728) goto L20;
        return 3;
    L20:
        if (r1 != 1835365473) goto L23;
        return 5;
    L23:
        return -1;
    }

    private static int a(yg r4, int r5, int r6) {
        int r0 = r4.d();
    L4:
        if ((r0 - r5) >= r6) goto L13;
        r4.f(r0);
        int r1 = r4.j();
        if (r1 <= 0) goto L8;
        boolean r2 = true;
    L9:
        l8.a(r2, "childAtomSize must be positive");
        if (r4.j() == 1702061171) goto L11;
        r0 = r0 + r1;
        goto L4
    L11:
        return r0;
    L8:
        r2 = false;
        goto L9
    L13:
        return -1;
    }

    private static Pair a(i1.a r8) {
        i1.b r9 = r8.e(1701606260);
        if (r9 != null) goto L6;
        return null;
    L6:
        yg r10 = r9.b;
        r10.f(8);
        int r0 = i1.c(r10.j());
        int r1 = r10.A();
        long[] r2 = new long[r1];
        long[] r3 = new long[r1];
        int r4 = 0;
    L7:
        if (r4 >= r1) goto L22;
        if (r0 != 1) goto L11;
        long r6 = r10.B();
    L12:
        r2[r4] = r6;
        if (r0 != 1) goto L15;
        long r7 = r10.s();
    L16:
        r3[r4] = r7;
        if (r10.u() != 1) goto L20;
        r10.g(2);
        r4 = r4 + 1;
        goto L7
    L20:
        throw new IllegalArgumentException("Unsupported media rate.");
    L15:
        r7 = r10.j();
        goto L16
    L11:
        r6 = r10.y();
        goto L12
    L22:
        return Pair.create(r2, r3);
    }

    public static Pair a(i1.b r7) {
        yg r8 = r7.b;
        r8.f(8);
        we r1 = null;
        we r2 = null;
    L4:
        if (r8.a() < 8) goto L13;
        int r3 = r8.d();
        int r4 = r8.j();
        int r5 = r8.j();
        if (r5 != 1835365473) goto L9;
        r8.f(r3);
        r1 = e(r8, r3 + r4);
    L11:
        r8.f(r3 + r4);
        goto L4
    L9:
        if (r5 != 1936553057) goto L11;
        r8.f(r3);
        r2 = d(r8, r3 + r4);
        goto L11
    L13:
        return Pair.create(r1, r2);
    }

    private static Pair a(yg r4, int r5) {
        r4.f(r5 + 12);
        r4.g(1);
        b(r4);
        r4.g(2);
        int r2 = r4.w();
        if ((r2 & TJ.FLAG_FORCESSE3) == 0) goto L6;
        r4.g(2);
    L6:
        if ((r2 & 64) == 0) goto L9;
        r4.g(r4.C());
    L9:
        if ((r2 & 32) == 0) goto L11;
        r4.g(2);
    L11:
        r4.g(1);
        b(r4);
        String r1 = df.a(r4.w());
        if ("audio/mpeg".equals(r1) == true) goto L21;
        if ("audio/vnd.dts".equals(r1) == true) goto L21;
        if ("audio/vnd.dts.hd".equals(r1) == true) goto L21;
        r4.g(12);
        r4.g(1);
        int r6 = b(r4);
        byte[] r0 = new byte[r6];
        r4.a(r0, 0, r6);
        return Pair.create(r1, r0);
    L21:
        return Pair.create(r1, null);
    }

    private static c a(yg r18, int r19, int r20, String r21, w6 r22, boolean r23) {
        r18.f(12);
        int r12 = r18.j();
        c r13 = new c(r12);
        int r15 = 0;
    L3:
        if (r15 >= r12) goto L112;
        int r9 = r18.d();
        int r16 = r18.j();
        if (r16 <= 0) goto L7;
        boolean r0 = true;
    L8:
        l8.a(r0, "childAtomSize must be positive");
        int r1 = r18.j();
        if (r1 != 1635148593) goto L11;
    L110:
        int r17 = r9;
        a(r18, r1, r17, r16, r19, r20, r22, r13, r15);
    L111:
        r18.f(r17 + r16);
        r15 = r15 + 1;
        goto L3
    L11:
        if (r1 == 1635148595) goto L110;
        if (r1 == 1701733238) goto L110;
        if (r1 == 1831958048) goto L110;
        if (r1 == 1836070006) goto L110;
        if (r1 == 1752589105) goto L110;
        if (r1 == 1751479857) goto L110;
        if (r1 == 1932670515) goto L110;
        if (r1 == 1211250227) goto L110;
        if (r1 == 1987063864) goto L110;
        if (r1 == 1987063865) goto L110;
        if (r1 == 1635135537) goto L110;
        if (r1 == 1685479798) goto L110;
        if (r1 == 1685479729) goto L110;
        if (r1 == 1685481573) goto L110;
        if (r1 == 1685481521) goto L110;
        if (r1 != 1836069985) goto L44;
    L109:
        r17 = r9;
        a(r18, r1, r9, r16, r19, r21, r23, r22, r13, r15);
        goto L111
    L44:
        if (r1 == 1701733217) goto L109;
        if (r1 == 1633889587) goto L109;
        if (r1 == 1700998451) goto L109;
        if (r1 == 1633889588) goto L109;
        if (r1 == 1685353315) goto L109;
        if (r1 == 1685353317) goto L109;
        if (r1 == 1685353320) goto L109;
        if (r1 == 1685353324) goto L109;
        if (r1 == 1685353336) goto L109;
        if (r1 == 1935764850) goto L109;
        if (r1 == 1935767394) goto L109;
        if (r1 == 1819304813) goto L109;
        if (r1 == 1936684916) goto L109;
        if (r1 == 1953984371) goto L109;
        if (r1 == 778924082) goto L109;
        if (r1 == 778924083) goto L109;
        if (r1 == 1835557169) goto L109;
        if (r1 == 1835560241) goto L109;
        if (r1 == 1634492771) goto L109;
        if (r1 == 1634492791) goto L109;
        if (r1 == 1970037111) goto L109;
        if (r1 == 1332770163) goto L109;
        if (r1 == 1716281667) goto L109;
        if (r1 != 1414810956) goto L93;
    L107:
        a(r18, r1, r9, r16, r19, r21, r13);
    L108:
        r17 = r9;
        goto L111
    L93:
        if (r1 == 1954034535) goto L107;
        if (r1 == 2004251764) goto L107;
        if (r1 == 1937010800) goto L107;
        if (r1 == 1664495672) goto L107;
        if (r1 != 1835365492) goto L105;
        a(r18, r1, r9, r19, r13);
        goto L108
    L105:
        if (r1 != 1667329389) goto L108;
        r13.b = new d9.b().h(r19).f("application/x-camera-motion").a();
        goto L108
    L7:
        r0 = false;
        goto L8
    L112:
        return r13;
    }

    private static mo a(i1.a r18, i1.b r19, long r20, w6 r22, boolean r23, boolean r24) {
        i1.a r1 = (i1.a) a1.a(r18.d(1835297121));
        int r5 = a(c(((i1.b) a1.a(r1.e(1751411826))).b));
        if (r5 != (-1)) goto L5;
        return null;
    L5:
        f r3 = f(((i1.b) a1.a(r18.e(1953196132))).b);
        long r6 = -9223372036854775807L;
        if (r20 != (-9223372036854775807L)) goto L8;
        long r10 = f.a(r3);
    L9:
        long r8 = e(r19.b);
        if (r10 == (-9223372036854775807L)) goto L13;
        r6 = yp.c(r10, 1000000, r8);
    L13:
        long r11 = r6;
        i1.a r4 = (i1.a) a1.a(((i1.a) a1.a(r1.d(1835626086))).d(1937007212));
        Pair r2 = d(((i1.b) a1.a(r1.e(1835296868))).b);
        c r7 = a(((i1.b) a1.a(r4.e(1937011556))).b, f.b(r3), f.c(r3), (String) r2.second, r22, r24);
        if (r23 == true) goto L20;
        i1.a r0 = r18.d(1701082227);
        if (r0 == null) goto L20;
        Pair r9 = a(r0);
        if (r9 == null) goto L20;
        long[] r12 = (long[]) r9.first;
        long[] r17 = (long[]) r9.second;
        long[] r16 = r12;
    L22:
        if (r7.b != null) goto L25;
        return null;
    L25:
        return new mo(f.b(r3), r5, ((Long) r2.first).longValue(), r8, r11, r7.b, r7.d, r7.a, r7.c, r16, r17);
    L20:
        r16 = null;
        r17 = null;
        goto L22
    L8:
        r10 = r20;
        goto L9
    }

    private static no a(yg r11, int r12, int r13, String r14) {
        int r0 = r12 + 8;
    L3:
        byte[] r2 = null;
        if ((r0 - r12) >= r13) goto L22;
        r11.f(r0);
        int r1 = r11.j();
        if (r11.j() == 1952804451) goto L7;
        r0 = r0 + r1;
        goto L3
    L7:
        int r15 = i1.c(r11.j());
        r11.g(1);
        if (r15 != 0) goto L10;
        r11.g(1);
        int r8 = 0;
        int r9 = 0;
    L12:
        if (r11.w() != 1) goto L14;
        boolean r4 = true;
    L15:
        int r6 = r11.w();
        byte[] r7 = new byte[16];
        r11.a(r7, 0, 16);
        if (r4 == false) goto L20;
        if (r6 != 0) goto L20;
        int r16 = r11.w();
        r2 = new byte[r16];
        r11.a(r2, 0, r16);
    L20:
        return new no(r4, r14, r6, r7, r8, r9, r2);
    L14:
        r4 = false;
        goto L15
    L10:
        int r17 = r11.w();
        int r3 = (r17 & 240) >> 4;
        r9 = r17 & 15;
        r8 = r3;
        goto L12
    L22:
        return null;
    }

    private static so a(mo r38, i1.a r39, x9 r40) {
        i1.b r3 = r39.e(1937011578);
        if (r3 == null) goto L5;
        b r5 = new d(r3, r38.f);
    L8:
        int r4 = r5.b();
        if (r4 == 0) goto L11;
        i1.b r7 = r39.e(1937007471);
        if (r7 != null) goto L15;
        r7 = (i1.b) a1.a(r39.e(1668232756));
        boolean r9 = true;
    L16:
        yg r8 = r7.b;
        yg r10 = ((i1.b) a1.a(r39.e(1937011555))).b;
        yg r11 = ((i1.b) a1.a(r39.e(1937011827))).b;
        i1.b r12 = r39.e(1937011571);
        if (r12 == null) goto L19;
        yg r13 = r12.b;
    L20:
        i1.b r0 = r39.e(1668576371);
        if (r0 == null) goto L23;
        yg r1 = r0.b;
    L24:
        a r14 = new a(r10, r8, r9);
        r11.f(12);
        int r15 = r11.A() - 1;
        int r16 = r11.A();
        int r17 = r11.A();
        if (r1 == null) goto L27;
        r1.f(12);
        int r18 = r1.A();
    L29:
        if (r13 == null) goto L34;
        r13.f(12);
        int r19 = r13.A();
        if (r19 <= 0) goto L33;
        int r110 = r13.A() - 1;
    L36:
        int r6 = r5.a();
        String r20 = r38.f.m;
        if (r6 != (-1)) goto L39;
    L48:
        boolean r21 = false;
    L49:
        if (r21 == false) goto L55;
        int r2 = r14.a;
        long[] r22 = new long[r2];
        int[] r23 = new int[r2];
    L52:
        if (r14.a() == false) goto L54;
        int r24 = r14.b;
        r22[r24] = r14.d;
        r23[r24] = r14.c;
        goto L52
    L54:
        q8.b r25 = q8.a(r6, r22, r23, r17);
        long[] r26 = r25.a;
        int[] r27 = r25.b;
        int r28 = r25.c;
        long[] r29 = r25.d;
        int[] r111 = r25.e;
        long r112 = r25.f;
        mo r113 = r38;
        int r30 = r4;
        long[] r31 = r26;
        int[] r32 = r27;
        int r33 = r28;
        int[] r114 = r111;
        long r115 = r112;
        long[] r116 = r29;
    L114:
        long r34 = yp.c(r115, 1000000, r113.c);
        long[] r35 = r113.h;
        if (r35 != null) goto L119;
        yp.a(r116, 1000000, r113.c);
        return new so(r38, r31, r32, r33, r116, r114, r34);
    L119:
        if (r35.length == 1) goto L121;
    L136:
        int r210 = r30;
    L137:
        int r310 = r33;
    L138:
        long[] r36 = r113.h;
        if (r36.length != 1) goto L149;
        if (r36[0] != 0) goto L149;
        long r37 = ((long[]) a1.a(r113.i))[0];
        int r41 = 0;
    L144:
        if (r41 >= r116.length) goto L147;
        r116[r41] = yp.c(r116[r41] - r37, 1000000, r113.c);
        r41 = r41 + 1;
        goto L144
    L147:
        return new so(r38, r31, r32, r310, r116, r114, yp.c(r115 - r37, 1000000, r113.c));
    L149:
        if (r113.b != 1) goto L151;
        boolean r117 = true;
    L152:
        int[] r42 = new int[r36.length];
        int[] r43 = new int[r36.length];
        long[] r44 = (long[]) a1.a(r113.i);
        int r45 = 0;
        int r46 = 0;
        boolean r47 = false;
        int r48 = 0;
    L153:
        long[] r49 = r113.h;
        if (r45 >= r49.length) goto L170;
        long[] r118 = r31;
        int[] r119 = r32;
        long r50 = r44[r45];
        if (r50 == (-1)) goto L168;
        long r211 = r49[r45];
        boolean r410 = r47;
        int r51 = r48;
        long r52 = yp.c(r211, r113.c, r113.d);
        r42[r45] = yp.b(r116, r50, true, true);
        boolean r53 = r117;
        r43[r45] = yp.a(r116, r50 + r52, r53, false);
    L158:
        int r54 = r42[r45];
        int r55 = r43[r45];
        if (r54 >= r55) goto L163;
        if ((r114[r54] & 1) != 0) goto L163;
        r42[r45] = r54 + 1;
    L163:
        r46 = r46 + (r55 - r54);
        if (r51 == r54) goto L166;
        boolean r56 = true;
    L167:
        boolean r57 = r410 | r56;
    L169:
        r45 = r45 + 1;
        r47 = r57;
        r117 = r53;
        r31 = r118;
        r48 = r55;
        r32 = r119;
        goto L153
    L166:
        r56 = false;
        goto L167
    L168:
        int r58 = r48;
        r53 = r117;
        r57 = r47;
        r55 = r58;
        goto L169
    L170:
        long[] r120 = r31;
        int[] r121 = r32;
        boolean r411 = r47;
        int r59 = 0;
        if (r46 == r210) goto L173;
        boolean r60 = true;
    L174:
        boolean r61 = r411 | r60;
        if (r61 == false) goto L177;
        long[] r62 = new long[r46];
    L178:
        if (r61 == false) goto L180;
        int[] r63 = new int[r46];
    L181:
        if (r61 == false) goto L183;
        int r64 = 0;
    L184:
        if (r61 == false) goto L186;
        int[] r65 = new int[r46];
    L187:
        long[] r66 = new long[r46];
        int r412 = r64;
        int[] r311 = r121;
        long r67 = 0;
        int r122 = 0;
    L189:
        if (r59 >= r113.h.length) goto L205;
        long r123 = r113.i[r59];
        int r68 = r42[r59];
        int[] r124 = r42;
        int r69 = r43[r59];
        int[] r212 = r43;
        if (r61 == false) goto L193;
        int r70 = r69 - r68;
        System.arraycopy(r120, r68, r62, r122, r70);
        int[] r125 = r311;
        System.arraycopy(r125, r68, r63, r122, r70);
        System.arraycopy(r114, r68, r65, r122, r70);
    L194:
        int r71 = r412;
    L195:
        int r312 = r59;
        int[] r213 = r65;
        if (r68 >= r69) goto L203;
        long[] r214 = r116;
        int[] r313 = r114;
        long r215 = r67;
        r66[r122] = yp.c(r67, 1000000, r113.d) + yp.c(Math.max(0, r116[r68] - r123), 1000000, r113.c);
        if (r61 == false) goto L202;
        if (r63[r122] <= r71) goto L202;
        r71 = r125[r68];
    L202:
        r122 = r122 + 1;
        r68 = r68 + 1;
        r114 = r313;
        r67 = r215;
        r116 = r214;
        r65 = r213;
        r59 = r312;
        goto L195
    L203:
        r412 = r71;
        r67 = r67 + r113.h[r312];
        r311 = r125;
        r43 = r212;
        r120 = r120;
        r65 = r213;
        r59 = r312 + 1;
        r42 = r124;
        goto L189
    L193:
        r125 = r311;
        goto L194
    L205:
        return new so(r38, r62, r63, r412, r66, r65, yp.c(r67, 1000000, r113.d));
    L186:
        r65 = r114;
        goto L187
    L183:
        r64 = r310;
        goto L184
    L180:
        r63 = r121;
        goto L181
    L177:
        r62 = r120;
        goto L178
    L173:
        r60 = false;
        goto L174
    L151:
        r117 = false;
        goto L152
    L121:
        if (r113.b != 1) goto L136;
        if (r116.length < 2) goto L136;
        long r216 = ((long[]) a1.a(r113.i))[0];
        long r217 = r216 + yp.c(r113.h[0], r113.c, r113.d);
        r210 = r30;
        if (a(r116, r115, r216, r217) == false) goto L137;
        long r126 = yp.c(r216 - r116[0], r113.f.A, r113.c);
        r310 = r33;
        long r72 = yp.c(r115 - r217, r113.f.A, r113.c);
        if (r126 != 0) goto L131;
        if (r72 == 0) goto L138;
    L131:
        if (r126 > 2147483647L) goto L138;
        if (r72 > 2147483647L) goto L138;
        r40.a = (int) r126;
        r40.b = (int) r72;
        yp.a(r116, 1000000, r113.c);
        return new so(r38, r31, r32, r310, r116, r114, yp.c(r113.h[0], 1000000, r113.d));
    L55:
        long[] r73 = new long[r4];
        int[] r74 = new int[r4];
        long[] r75 = new long[r4];
        int[] r76 = new int[r4];
        int r77 = r110;
        int r78 = 0;
        int r127 = 0;
        int r218 = 0;
        int r219 = 0;
        int r220 = 0;
        long r221 = 0;
        long r222 = 0;
        int r128 = r18;
        int r129 = r17;
        int r130 = r16;
        int r314 = r15;
        int r79 = r19;
    L56:
        int r315 = r314;
        if (r78 >= r4) goto L89;
        long r223 = r222;
        int r224 = r219;
        boolean r225 = true;
    L59:
        if (r224 != 0) goto L63;
        r225 = r14.a();
        if (r225 == false) goto L63;
        int r316 = r130;
        long r131 = r14.d;
        r224 = r14.c;
        r223 = r131;
        r130 = r316;
        r129 = r129;
        r4 = r4;
    L63:
        int r317 = r4;
        int r318 = r130;
        int r319 = r129;
        if (r225 == false) goto L65;
        if (r1 == null) goto L71;
    L67:
        if (r220 != 0) goto L70;
        if (r128 <= 0) goto L70;
        r220 = r1.A();
        r218 = r1.j();
        r128 = r128 - 1;
    L70:
        r220 = r220 - 1;
    L71:
        int r80 = r218;
        r73[r78] = r223;
        int r132 = r5.c();
        r74[r78] = r132;
        if (r132 <= r127) goto L74;
        r127 = r132;
    L74:
        r75[r78] = r221 + ((long) r80);
        if (r13 != null) goto L77;
        int r133 = 1;
    L78:
        r76[r78] = r133;
        if (r78 != r77) goto L83;
        r76[r78] = 1;
        r79 = r79 - 1;
        if (r79 <= 0) goto L83;
        r77 = ((yg) a1.a(r13)).A() - 1;
    L83:
        int r134 = r77;
        r221 = r221 + ((long) r319);
        int r81 = r318 - 1;
        if (r81 != 0) goto L87;
        if (r315 <= 0) goto L87;
        r81 = r11.A();
        int r82 = r11.j();
        int r135 = r315 - 1;
    L88:
        int r320 = r81;
        long r83 = r223 + ((long) r74[r78]);
        r219 = r224 - 1;
        r78 = r78 + 1;
        r222 = r83;
        r77 = r134;
        r129 = r82;
        r4 = r317;
        r218 = r80;
        r314 = r135;
        r130 = r320;
    L87:
        r82 = r319;
        r135 = r315;
        goto L88
    L77:
        r133 = 0;
        goto L78
    L65:
        kc.d("AtomParsers", "Unexpected end of chunk data");
        r73 = Arrays.copyOf(r73, r78);
        r74 = Arrays.copyOf(r74, r78);
        r75 = Arrays.copyOf(r75, r78);
        r76 = Arrays.copyOf(r76, r78);
        r4 = r78;
        int r84 = r224;
    L90:
        long r136 = r221 + ((long) r218);
        if (r1 == null) goto L97;
    L92:
        if (r128 <= 0) goto L97;
        if (r1.A() != 0) goto L95;
        r1.j();
        r128 = r128 - 1;
        goto L92
    L95:
        boolean r85 = false;
    L98:
        if (r79 != 0) goto L107;
        if (r318 != 0) goto L107;
        if (r84 != 0) goto L107;
        if (r315 != 0) goto L107;
        int r86 = r220;
        if (r86 != 0) goto L108;
        if (r85 == false) goto L108;
        r113 = r38;
    L113:
        r30 = r4;
        r31 = r73;
        r32 = r74;
        r33 = r127;
        r115 = r136;
        r116 = r75;
        r114 = r76;
    L108:
        StringBuilder r87 = new StringBuilder();
        r87.append("Inconsistent stbl box for track ");
        r113 = r38;
        r87.append(r113.a);
        r87.append(": remainingSynchronizationSamples ");
        r87.append(r79);
        r87.append(", remainingSamplesAtTimestampDelta ");
        r87.append(r318);
        r87.append(", remainingSamplesInChunk ");
        r87.append(r84);
        r87.append(", remainingTimestampDeltaChanges ");
        r87.append(r315);
        r87.append(", remainingSamplesAtTimestampOffset ");
        r87.append(r86);
        if (r85 == true) goto L111;
        String r88 = ", ctts invalid";
    L112:
        r87.append(r88);
        kc.d("AtomParsers", r87.toString());
        goto L113
    L111:
        r88 = "";
    L107:
        r86 = r220;
    L97:
        r85 = true;
        goto L98
    L89:
        r318 = r130;
        r84 = r219;
        goto L90
    L39:
        if ("audio/raw".equals(r20) == false) goto L41;
    L44:
        if (r15 != 0) goto L48;
        if (r18 != 0) goto L48;
        if (r19 != 0) goto L48;
        r21 = true;
        goto L49
    L41:
        if ("audio/g711-mlaw".equals(r20) == true) goto L44;
        if ("audio/g711-alaw".equals(r20) == false) goto L48;
    L33:
        r13 = null;
    L35:
        r110 = -1;
        goto L36
    L34:
        r19 = 0;
        goto L35
    L27:
        r18 = 0;
        goto L29
    L23:
        r1 = null;
        goto L24
    L19:
        r13 = null;
        goto L20
    L15:
        r9 = false;
        goto L16
    L11:
        return new so(r38, new long[0], new int[0], 0, new long[0], new int[0], 0);
    L5:
        i1.b r89 = r39.e(1937013298);
        if (r89 == null) goto L207;
        r5 = new e(r89);
        goto L8
    L207:
        throw ah.a("Track has no sample table size information", null);
    }

    public static List a(i1.a r11, x9 r12, long r13, w6 r15, boolean r16, boolean r17, Function r18) {
        ArrayList r1 = new ArrayList();
        int r2 = 0;
    L4:
        if (r2 >= r11.d.size()) goto L13;
        i1.a r3 = (i1.a) r11.d.get(r2);
        if (r3.a != 1953653099) goto L12;
        mo r4 = (mo) r18.apply(a(r3, (i1.b) a1.a(r11.e(1836476516)), r13, r15, r16, r17));
        if (r4 == null) goto L12;
        r1.add(a(r4, (i1.a) a1.a(((i1.a) a1.a(((i1.a) a1.a(r3.d(1835297121))).d(1835626086))).d(1937007212)), r12));
    L12:
        r2 = r2 + 1;
        goto L4
    L13:
        return r1;
    }

    public static void a(yg r3) {
        int r0 = r3.d();
        r3.g(4);
        if (r3.j() == 1751411826) goto L5;
        r0 = r0 + 4;
    L5:
        r3.f(r0);
    }

    private static void a(yg r20, int r21, int r22, int r23, int r24, int r25, w6 r26, c r27, int r28) {
        yg r0 = r20;
        int r1 = r22;
        int r2 = r23;
        w6 r3 = r26;
        r0.f(r1 + 16);
        r0.g(16);
        int r5 = r20.C();
        int r6 = r20.C();
        r0.g(50);
        int r7 = r20.d();
        int r10 = r21;
        if (r10 != 1701733238) goto L12;
        Pair r9 = d(r0, r1, r2);
        if (r9 == null) goto L11;
        r10 = ((Integer) r9.first).intValue();
        if (r3 != null) goto L9;
        r3 = null;
    L10:
        r27.a[r28] = (no) r9.second;
        goto L11
    L9:
        r3 = r3.a(((no) r9.second).b);
    L11:
        r0.f(r7);
    L12:
        String r11 = "video/3gpp";
        if (r10 != 1831958048) goto L16;
        String r12 = "video/mpeg";
    L19:
        int r13 = -1;
        float r14 = 1.0f;
        String r15 = null;
        List r16 = null;
        byte[] r17 = null;
        p3 r18 = null;
        boolean r19 = false;
    L21:
        if ((r7 - r1) >= r2) goto L135;
        r0.f(r7);
        int r8 = r20.d();
        String r29 = r11;
        int r110 = r20.j();
        if (r110 != 0) goto L27;
        w6 r210 = r3;
        if ((r20.d() - r1) == r2) goto L136;
    L28:
        if (r110 <= 0) goto L30;
        boolean r4 = true;
    L31:
        l8.a(r4, "childAtomSize must be positive");
        int r30 = r20.j();
        if (r30 != 1635148611) goto L42;
        if (r12 != null) goto L36;
        boolean r31 = true;
    L37:
        l8.a(r31, null);
        r0.f(r8 + 8);
        v1 r32 = v1.b(r20);
        r16 = r32.a;
        r27.c = r32.b;
        if (r19 == true) goto L40;
        r14 = r32.e;
    L40:
        r15 = r32.f;
        String r33 = "video/avc";
    L48:
        r12 = r33;
    L134:
        r7 = r7 + r110;
        r0 = r20;
        r1 = r22;
        r2 = r23;
        r11 = r29;
        r3 = r210;
        goto L21
    L36:
        r31 = false;
        goto L37
    L42:
        if (r30 != 1752589123) goto L51;
        if (r12 != null) goto L46;
        boolean r34 = true;
    L47:
        l8.a(r34, null);
        r0.f(r8 + 8);
        ka r35 = ka.a(r20);
        r16 = r35.a;
        r27.c = r35.b;
        r15 = r35.c;
        r33 = "video/hevc";
        goto L48
    L46:
        r34 = false;
        goto L47
    L51:
        if (r30 != 1685480259) goto L53;
    L131:
        v6 r36 = v6.a(r20);
        if (r36 == null) goto L134;
        r15 = r36.c;
        r12 = "video/dolby-vision";
        goto L134
    L53:
        if (r30 == 1685485123) goto L131;
        if (r30 != 1987076931) goto L66;
        if (r12 != null) goto L60;
        boolean r37 = true;
    L61:
        l8.a(r37, null);
        if (r10 != 1987063864) goto L64;
        r33 = "video/x-vnd.on2.vp8";
        goto L48
    L64:
        r33 = "video/x-vnd.on2.vp9";
        goto L48
    L60:
        r37 = false;
        goto L61
    L66:
        if (r30 != 1635135811) goto L73;
        if (r12 != null) goto L70;
        boolean r38 = true;
    L71:
        l8.a(r38, null);
        r12 = "video/av01";
        goto L134
    L70:
        r38 = false;
        goto L71
    L73:
        if (r30 != 1681012275) goto L79;
        if (r12 != null) goto L76;
        boolean r39 = true;
    L77:
        l8.a(r39, null);
        r12 = r29;
        goto L134
    L76:
        r39 = false;
        goto L77
    L79:
        if (r30 != 1702061171) goto L88;
        if (r12 != null) goto L82;
        boolean r40 = true;
    L83:
        l8.a(r40, null);
        Pair r41 = a(r0, r8);
        String r42 = (String) r41.first;
        byte[] r43 = (byte[]) r41.second;
        if (r43 == null) goto L86;
        r16 = ab.a(r43);
    L86:
        r12 = r42;
        goto L134
    L82:
        r40 = false;
        goto L83
    L88:
        if (r30 != 1885434736) goto L91;
        r14 = c(r0, r8);
        r19 = true;
        goto L134
    L91:
        if (r30 != 1937126244) goto L94;
        r17 = c(r0, r8, r110);
        goto L134
    L94:
        if (r30 != 1936995172) goto L110;
        int r44 = r20.w();
        r0.g(3);
        if (r44 != 0) goto L134;
        int r45 = r20.w();
        if (r45 != 0) goto L100;
        r13 = 0;
        goto L134
    L100:
        if (r45 != 1) goto L102;
        r13 = 1;
        goto L134
    L102:
        if (r45 == 2) goto L106;
        if (r45 != 3) goto L134;
        r13 = 3;
        goto L134
    L106:
        r13 = 2;
        goto L134
    L110:
        if (r30 != 1668246642) goto L134;
        int r46 = r20.j();
        if (r46 != 1852009592) goto L114;
        boolean r47 = true;
    L115:
        if (r47 == false) goto L117;
    L120:
        int r48 = r20.C();
        int r49 = r20.C();
        r0.g(2);
        if (r47 == true) goto L123;
    L125:
        boolean r50 = false;
    L126:
        int r51 = p3.a(r48);
        if (r50 == false) goto L129;
        int r52 = 1;
    L130:
        r18 = new p3(r51, r52, p3.b(r49), null);
        goto L134
    L129:
        r52 = 2;
        goto L130
    L123:
        if ((r20.w() & TJ.FLAG_FORCESSE3) == 0) goto L125;
        r50 = true;
        goto L126
    L117:
        if (r46 == 1852009571) goto L120;
        kc.d("AtomParsers", "Unsupported color type: " + i1.a(r46));
        goto L134
    L114:
        r47 = false;
        goto L115
    L30:
        r4 = false;
    L136:
        if (r12 != null) goto L138;
        return;
    L138:
        r27.b = new d9.b().h(r24).f(r12).a(r15).q(r5).g(r6).b(r14).m(r25).a(r17).p(r13).a(r16).a(r210).a(r18).a();
        return;
    L27:
        r210 = r3;
        goto L28
    L135:
        r210 = r3;
        goto L136
    L16:
        if (r10 != 1211250227) goto L18;
        r12 = "video/3gpp";
        goto L19
    L18:
        r12 = null;
        goto L19
    }

    private static void a(yg r4, int r5, int r6, int r7, int r8, String r9, c r10) {
        r4.f(r6 + 16);
        String r11 = "application/ttml+xml";
        ab r0 = null;
        long r1 = Long.MAX_VALUE;
        if (r5 != 1414810956) goto L6;
    L17:
        r10.b = new d9.b().h(r8).f(r11).e(r9).a(r1).a(r0).a();
        return;
    L6:
        if (r5 != 1954034535) goto L9;
        int r12 = r7 - 16;
        byte[] r13 = new byte[r12];
        r4.a(r13, 0, r12);
        r0 = ab.a(r13);
        r11 = "application/x-quicktime-tx3g";
        goto L17
    L9:
        if (r5 != 2004251764) goto L12;
        r11 = "application/x-mp4-vtt";
        goto L17
    L12:
        if (r5 != 1937010800) goto L15;
        r1 = 0;
        goto L17
    L15:
        if (r5 != 1664495672) goto L20;
        r10.d = 1;
        r11 = "application/x-mp4-cea-608";
        goto L17
    L20:
        throw new IllegalStateException();
    }

    private static void a(yg r20, int r21, int r22, int r23, int r24, String r25, boolean r26, w6 r27, c r28, int r29) {
        int r1 = r22;
        int r2 = r23;
        r20.f(r1 + 16);
        if (r26 == false) goto L5;
        int r9 = r20.C();
        r20.g(6);
    L6:
        boolean r12 = true;
        if (r9 == 0) goto L13;
        if (r9 == 1) goto L13;
        if (r9 != 2) goto L12;
        r20.g(16);
        int r7 = (int) Math.round(r20.h());
        int r10 = r20.A();
        r20.g(20);
    L17:
        int r11 = r20.d();
        int r15 = r21;
        if (r15 != 1701733217) goto L28;
        Pair r13 = d(r20, r1, r2);
        if (r13 == null) goto L26;
        r15 = ((Integer) r13.first).intValue();
        if (r27 != null) goto L24;
        w6 r14 = null;
    L25:
        r28.a[r29] = (no) r13.second;
    L27:
        r20.f(r11);
    L29:
        String r17 = "audio/raw";
        if (r15 != 1633889587) goto L34;
        String r5 = "audio/ac3";
    L32:
        r17 = r5;
        int r6 = -1;
    L97:
        String r16 = r17;
        String r18 = null;
        List r19 = null;
    L99:
        if ((r11 - r1) >= r2) goto L153;
        r20.f(r11);
        int r110 = r20.j();
        if (r110 > 0) goto L104;
        r12 = false;
    L104:
        l8.a(r12, "childAtomSize must be positive");
        int r8 = r20.j();
        if (r8 != 1835557187) goto L111;
        int r30 = r110 - 13;
        byte[] r111 = new byte[r30];
        r20.f(r11 + 13);
        r20.a(r111, 0, r30);
        List r3 = ab.a(r111);
    L107:
        r19 = r3;
    L108:
        r12 = true;
    L151:
        r11 = r11 + r110;
        r1 = r22;
        r2 = r23;
        goto L99
    L111:
        if (r8 == 1702061171) goto L139;
        if (r26 == false) goto L117;
        if (r8 == 2002876005) goto L139;
    L117:
        if (r8 != 1684103987) goto L121;
        r20.f(r11 + 8);
        d9 r4 = k.a(r20, Integer.toString(r24), r25, r14);
    L119:
        r28.b = r4;
        goto L108
    L121:
        if (r8 != 1684366131) goto L124;
        r20.f(r11 + 8);
        r4 = k.b(r20, Integer.toString(r24), r25, r14);
        goto L119
    L124:
        if (r8 != 1684103988) goto L127;
        r20.f(r11 + 8);
        r4 = n.a(r20, Integer.toString(r24), r25, r14);
        goto L119
    L127:
        if (r8 != 1684305011) goto L130;
        r4 = new d9.b().h(r24).f(r16).c(r10).n(r7).a(r14).e(r25).a();
        goto L119
    L130:
        if (r8 != 1682927731) goto L133;
        int r31 = r110 - 8;
        byte[] r32 = a;
        byte[] r112 = Arrays.copyOf(r32, r32.length + r31);
        r20.f(r11 + 8);
        r20.a(r112, r32.length, r31);
        r3 = rg.a(r112);
        goto L107
    L133:
        if (r8 != 1684425825) goto L136;
        byte[] r33 = new byte[r110 - 8];
        r33[0] = 102;
        r12 = true;
        r33[1] = 76;
        r33[2] = 97;
        r33[3] = 67;
        r20.f(r11 + 12);
        r20.a(r33, 4, r110 - 12);
        r19 = ab.a(r33);
        goto L151
    L136:
        r12 = true;
        if (r8 != 1634492771) goto L151;
        int r34 = r110 - 12;
        byte[] r35 = new byte[r34];
        r20.f(r11 + 12);
        r20.a(r35, 0, r34);
        Pair r36 = m3.a(r35);
        int r37 = ((Integer) r36.first).intValue();
        int r38 = ((Integer) r36.second).intValue();
        r19 = ab.a(r35);
        r7 = r37;
        r10 = r38;
    L139:
        r12 = true;
        if (r8 != 1702061171) goto L142;
        int r39 = r11;
    L144:
        if (r39 == (-1)) goto L151;
        Pair r40 = a(r20, r39);
        r16 = (String) r40.first;
        byte[] r41 = (byte[]) r40.second;
        if (r41 == null) goto L151;
        if ("audio/mp4a-latm".equals(r16) == false) goto L150;
        com.applovin.impl.a.b r42 = com.applovin.impl.a.a(r41);
        r7 = r42.a;
        r10 = r42.b;
        r18 = r42.c;
    L150:
        r19 = ab.a(r41);
        goto L151
    L142:
        r39 = a(r20, r11, r110);
        goto L144
    L153:
        if (r28.b != null) goto L163;
        if (r16 == null) goto L164;
        r28.b = new d9.b().h(r24).f(r16).a(r18).c(r10).n(r7).j(r6).a(r19).a(r14).e(r25).a();
        return;
    L164:
        return;
    L163:
        return;
    L34:
        if (r15 != 1700998451) goto L37;
        r5 = "audio/eac3";
        goto L32
    L37:
        if (r15 != 1633889588) goto L40;
        r5 = "audio/ac4";
        goto L32
    L40:
        if (r15 != 1685353315) goto L43;
        r5 = "audio/vnd.dts";
        goto L32
    L43:
        if (r15 != 1685353320) goto L45;
    L95:
        r5 = "audio/vnd.dts.hd";
        goto L32
    L45:
        if (r15 == 1685353324) goto L95;
        if (r15 != 1685353317) goto L51;
        r5 = "audio/vnd.dts.hd;profile=lbr";
        goto L32
    L51:
        if (r15 != 1685353336) goto L54;
        r5 = "audio/vnd.dts.uhd;profile=p2";
        goto L32
    L54:
        if (r15 != 1935764850) goto L57;
        r5 = "audio/3gpp";
        goto L32
    L57:
        if (r15 != 1935767394) goto L60;
        r5 = "audio/amr-wb";
        goto L32
    L60:
        if (r15 != 1819304813) goto L62;
    L94:
        r6 = 2;
        goto L97
    L62:
        if (r15 == 1936684916) goto L94;
        if (r15 != 1953984371) goto L68;
        r6 = 268435456;
        goto L97
    L68:
        if (r15 != 778924082) goto L70;
    L93:
        r5 = "audio/mpeg";
        goto L32
    L70:
        if (r15 == 778924083) goto L93;
        if (r15 != 1835557169) goto L76;
        r5 = "audio/mha1";
        goto L32
    L76:
        if (r15 != 1835560241) goto L78;
        r5 = "audio/mhm1";
        goto L32
    L78:
        if (r15 != 1634492771) goto L81;
        r5 = "audio/alac";
        goto L32
    L81:
        if (r15 != 1634492791) goto L84;
        r5 = "audio/g711-alaw";
        goto L32
    L84:
        if (r15 != 1970037111) goto L87;
        r5 = "audio/g711-mlaw";
        goto L32
    L87:
        if (r15 != 1332770163) goto L90;
        r5 = "audio/opus";
        goto L32
    L90:
        if (r15 != 1716281667) goto L92;
        r5 = "audio/flac";
        goto L32
    L92:
        r6 = -1;
        r17 = null;
        goto L97
    L24:
        r14 = r27.a(((no) r13.second).b);
        goto L25
    L26:
        r14 = r27;
        goto L27
    L28:
        r14 = r27;
        goto L29
    L12:
        return;
    L13:
        int r113 = r20.C();
        r20.g(6);
        r7 = r20.x();
        if (r9 != 1) goto L16;
        r20.g(16);
    L16:
        r10 = r113;
        goto L17
    L5:
        r20.g(8);
        r9 = 0;
        goto L6
    }

    private static void a(yg r0, int r1, int r2, int r3, c r4) {
        r0.f(r2 + 16);
        if (r1 != 1835365492) goto L8;
        r0.t();
        String r5 = r0.t();
        if (r5 == null) goto L9;
        r4.b = new d9.b().h(r3).f(r5).a();
        return;
    L9:
        return;
    }

    private static boolean a(long[] r7, long r8, long r10, long r12) {
        int r0 = r7.length - 1;
        int r4 = yp.a(4, 0, r0);
        int r1 = yp.a(r7.length - 4, 0, r0);
        if (r7[0] <= r10) goto L5;
    L11:
        return false;
    L5:
        if (r10 >= r7[r4]) goto L11;
        if (r7[r1] >= r12) goto L11;
        if (r12 > r8) goto L11;
        return true;
    }

    private static int b(yg r3) {
        int r0 = r3.w();
        int r1 = r0 & 127;
    L4:
        if ((r0 & TJ.FLAG_FORCESSE3) != 128) goto L6;
        r0 = r3.w();
        r1 = (r1 << 7) | (r0 & 127);
        goto L4
    L6:
        return r1;
    }

    static Pair b(yg r11, int r12, int r13) {
        int r0 = r12 + 8;
        boolean r3 = false;
        String r4 = null;
        Integer r6 = null;
        int r5 = -1;
        int r7 = 0;
    L4:
        if ((r0 - r12) >= r13) goto L16;
        r11.f(r0);
        int r8 = r11.j();
        int r9 = r11.j();
        if (r9 != 1718775137) goto L9;
        r6 = Integer.valueOf(r11.j());
    L14:
        r0 = r0 + r8;
        goto L4
    L9:
        if (r9 != 1935894637) goto L12;
        r11.g(4);
        r4 = r11.c(4);
        goto L14
    L12:
        if (r9 != 1935894633) goto L14;
        r5 = r0;
        r7 = r8;
        goto L14
    L16:
        if ("cenc".equals(r4) == true) goto L26;
        if ("cbc1".equals(r4) == true) goto L26;
        if ("cens".equals(r4) == true) goto L26;
        if ("cbcs".equals(r4) == true) goto L26;
        return null;
    L26:
        if (r6 == null) goto L28;
        boolean r14 = true;
    L29:
        l8.a(r14, "frma atom is mandatory");
        if (r5 == (-1)) goto L32;
        boolean r15 = true;
    L33:
        l8.a(r15, "schi atom is mandatory");
        no r16 = a(r11, r5, r7, r4);
        if (r16 == null) goto L36;
        r3 = true;
    L36:
        l8.a(r3, "tenc atom is mandatory");
        return Pair.create(r6, (no) yp.a(r16));
    L32:
        r15 = false;
        goto L33
    L28:
        r14 = false;
        goto L29
    }

    public static we b(i1.a r10) {
        i1.b r0 = r10.e(1751411826);
        i1.b r1 = r10.e(1801812339);
        i1.b r11 = r10.e(1768715124);
        if (r0 == null) goto L34;
        if (r1 == null) goto L35;
        if (r11 != null) goto L7;
        return null;
    L7:
        if (c(r0.b) != 1835299937) goto L37;
        yg r2 = r1.b;
        r2.f(12);
        int r3 = r2.j();
        String[] r4 = new String[r3];
        int r5 = 0;
    L11:
        if (r5 >= r3) goto L13;
        int r6 = r2.j();
        r2.g(4);
        r4[r5] = r2.c(r6 - 8);
        r5 = r5 + 1;
        goto L11
    L13:
        yg r12 = r11.b;
        r12.f(8);
        ArrayList r7 = new ArrayList();
    L15:
        if (r12.a() <= 8) goto L25;
        int r8 = r12.d();
        int r9 = r12.j();
        int r13 = r12.j() - 1;
        if (r13 < 0) goto L22;
        if (r13 >= r3) goto L22;
        ad r14 = cf.a(r12, r8 + r9, r4[r13]);
        if (r14 == null) goto L23;
        r7.add(r14);
    L23:
        r12.f(r8 + r9);
    L22:
        kc.d("AtomParsers", "Skipped metadata with unknown key index: " + r13);
        goto L23
    L25:
        if (r7.isEmpty() == false) goto L28;
        return null;
    L28:
        return new we(r7);
    L37:
        return null;
    L35:
        return null;
    L34:
        return null;
    }

    private static we b(yg r2, int r3) {
        r2.g(8);
        ArrayList r0 = new ArrayList();
    L4:
        if (r2.d() >= r3) goto L9;
        we.b r1 = cf.b(r2);
        if (r1 == null) goto L4;
        r0.add(r1);
        goto L4
    L9:
        if (r0.isEmpty() == false) goto L12;
        return null;
    L12:
        return new we(r0);
    }

    private static float c(yg r0, int r1) {
        r0.f(r1 + 8);
        return r0.A() / r0.A();
    }

    private static int c(yg r1) {
        r1.f(16);
        return r1.j();
    }

    private static byte[] c(yg r4, int r5, int r6) {
        int r0 = r5 + 8;
    L4:
        if ((r0 - r5) >= r6) goto L10;
        r4.f(r0);
        int r1 = r4.j();
        if (r4.j() == 1886547818) goto L8;
        r0 = r0 + r1;
        goto L4
    L8:
        return Arrays.copyOfRange(r4.c(), r0, r1 + r0);
    L10:
        return null;
    }

    private static Pair d(yg r4) {
        int r0 = 8;
        r4.f(8);
        int r1 = i1.c(r4.j());
        if (r1 != 0) goto L5;
        int r2 = 8;
    L6:
        r4.g(r2);
        long r3 = r4.y();
        if (r1 != 0) goto L9;
        r0 = 4;
    L9:
        r4.g(r0);
        int r5 = r4.C();
        return Pair.create(Long.valueOf(r3), "" + ((char) (((r5 >> 10) & 31) + 96)) + ((char) (((r5 >> 5) & 31) + 96)) + ((char) ((r5 & 31) + 96)));
    L5:
        r2 = 16;
        goto L6
    }

    private static Pair d(yg r4, int r5, int r6) {
        int r0 = r4.d();
    L4:
        if ((r0 - r5) >= r6) goto L15;
        r4.f(r0);
        int r1 = r4.j();
        if (r1 <= 0) goto L8;
        boolean r2 = true;
    L9:
        l8.a(r2, "childAtomSize must be positive");
        if (r4.j() != 1936289382) goto L14;
        Pair r3 = b(r4, r0, r1);
        if (r3 == null) goto L14;
        return r3;
    L14:
        r0 = r0 + r1;
        goto L4
    L8:
        r2 = false;
        goto L9
    L15:
        return null;
    }

    private static we d(yg r6, int r7) {
        r6.g(12);
    L4:
        if (r6.d() >= r7) goto L21;
        int r1 = r6.d();
        int r3 = r6.j();
        if (r6.j() == 1935766900) goto L8;
        r6.f(r1 + r3);
        goto L4
    L8:
        if (r3 >= 14) goto L10;
        return null;
    L10:
        r6.g(5);
        int r8 = r6.w();
        if (r8 != 12) goto L13;
    L15:
        if (r8 != 12) goto L17;
        float r9 = 240.0f;
    L18:
        r6.g(1);
        return new we(new we.b[]{new hk(r9, r6.w())});
    L17:
        r9 = 120.0f;
        goto L18
    L13:
        if (r8 == 13) goto L15;
        return null;
    L21:
        return null;
    }

    private static long e(yg r2) {
        int r0 = 8;
        r2.f(8);
        if (i1.c(r2.j()) == 0) goto L6;
        r0 = 16;
    L6:
        r2.g(r0);
        return r2.y();
    }

    private static we e(yg r4, int r5) {
        r4.g(8);
        a(r4);
    L4:
        if (r4.d() >= r5) goto L10;
        int r0 = r4.d();
        int r1 = r4.j();
        if (r4.j() == 1768715124) goto L7;
        r4.f(r0 + r1);
        goto L4
    L7:
        r4.f(r0);
        return b(r4, r0 + r1);
    L10:
        return null;
    }

    private static f f(yg r12) {
        int r0 = 8;
        r12.f(8);
        int r1 = i1.c(r12.j());
        if (r1 != 0) goto L5;
        int r3 = 8;
    L6:
        r12.g(r3);
        int r4 = r12.j();
        r12.g(4);
        int r5 = r12.d();
        if (r1 != 0) goto L9;
        r0 = 4;
    L9:
        int r6 = 0;
        int r7 = 0;
    L10:
        long r8 = -9223372036854775807L;
        if (r7 >= r0) goto L22;
        if (r12.c()[r5 + r7] != (-1)) goto L14;
        r7 = r7 + 1;
        goto L10
    L14:
        if (r1 != 0) goto L16;
        long r2 = r12.y();
    L18:
        if (r2 == 0) goto L23;
        r8 = r2;
    L23:
        r12.g(16);
        int r9 = r12.j();
        int r10 = r12.j();
        r12.g(4);
        int r11 = r12.j();
        int r13 = r12.j();
        if (r9 != 0) goto L29;
        if (r10 != 65536) goto L29;
        if (r11 != (-65536)) goto L29;
        if (r13 != 0) goto L29;
        r6 = 90;
    L40:
        return new f(r4, r8, r6);
    L29:
        if (r9 != 0) goto L34;
        if (r10 != (-65536)) goto L34;
        if (r11 != 65536) goto L34;
        if (r13 != 0) goto L34;
        r6 = 270;
    L34:
        if (r9 != (-65536)) goto L40;
        if (r10 != 0) goto L40;
        if (r11 != 0) goto L40;
        if (r13 != (-65536)) goto L40;
        r6 = 180;
        goto L40
    L16:
        r2 = r12.B();
        goto L18
    L22:
        r12.g(r0);
        goto L23
    L5:
        r3 = 16;
        goto L6
    }
}
