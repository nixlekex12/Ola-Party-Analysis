package kshark.internal.aosp;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class b {

    @NotNull
    public static final a i = null;
    private static final int j = 0;
    private static final int k = 0;
    private static final int l = 0;
    private static final boolean m = false;

    @NotNull
    private final byte[] a;

    @NotNull
    private final kshark.internal.aosp.a b;
    private final int c;
    private int d;

    @Nullable
    private byte[] e;
    private int f;

    @NotNull
    private final int[] g;

    @NotNull
    private final int[] h;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ int a(a r0, byte[] r1, int r2, byte[] r3, int r4, int r5, int r6, int r7, kshark.internal.aosp.a r8) {
            return r0.f(r1, r2, r3, r4, r5, r6, r7, r8);
        }

        public static final /* synthetic */ int b(a r0, byte[] r1, int r2, byte[] r3, int r4, int r5, int r6, int r7, kshark.internal.aosp.a r8) {
            return r0.g(r1, r2, r3, r4, r5, r6, r7, r8);
        }

        private final void c(byte[] r17, int r18, int r19, int r20, int r21, kshark.internal.aosp.a r22) {
            int r0 = r20;
            b.a();
            if (r0 != r18) goto L5;
            r0 = r0 + 1;
        L5:
            byte[] r10 = new byte[r21];
            int r11 = r0;
        L6:
            if (r11 >= r19) goto L35;
            int r1 = r11 * r21;
            int r12 = 0;
            int r2 = 0;
        L8:
            if (r2 >= r21) goto L10;
            r10[r2] = r17[r1 + r2];
            r2 = r2 + 1;
            goto L8
        L10:
            b.a();
            int r13 = r18;
            int r14 = r11;
        L12:
            if (r13 >= r14) goto L17;
            int r15 = (r13 + r14) >>> 1;
            if (r22.a(r21, r10, 0, r17, r15) < 0) goto L15;
            r13 = r15 + 1;
            goto L12
        L15:
            r14 = r15;
            goto L12
        L17:
            b.a();
            int r3 = r11 - r13;
            if (r3 != 1) goto L20;
            int r4 = r13 * r21;
            int r5 = (r13 + 1) * r21;
            int r6 = 0;
        L29:
            if (r6 >= r21) goto L31;
            r17[r5 + r6] = r17[r4 + r6];
            r6 = r6 + 1;
        L31:
            int r16 = r13 * r21;
        L32:
            if (r12 >= r21) goto L34;
            r17[r16 + r12] = r10[r12];
            r12 = r12 + 1;
            goto L32
        L34:
            r11 = r11 + 1;
            goto L6
        L20:
            if (r3 == 2) goto L22;
            System.arraycopy(r17, r13 * r21, r17, (r13 + 1) * r21, r3 * r21);
            goto L31
        L22:
            int r7 = r13 * r21;
            int r8 = (r13 + 1) * r21;
            int r9 = (r13 + 2) * r21;
            int r23 = 0;
        L23:
            if (r23 >= r21) goto L25;
            r17[r9 + r23] = r17[r8 + r23];
            r23 = r23 + 1;
            goto L23
        L25:
            int r24 = 0;
        L26:
            if (r24 >= r21) goto L31;
            r17[r8 + r24] = r17[r7 + r24];
            r24 = r24 + 1;
            goto L26
        }

        private final void d(int r4, int r5, int r6) {
            if (r5 < 0) goto L9;
            if (r6 > r4) goto L9;
            if (r5 > r6) goto L7;
            return;
        L7:
            throw new IllegalArgumentException("start > end: " + r5 + " > " + r6);
        L9:
            throw new ArrayIndexOutOfBoundsException("start < 0 || end > len. start=" + r5 + ", end=" + r6 + ", len=" + r4);
        }

        private final int e(byte[] r9, int r10, int r11, int r12, kshark.internal.aosp.a r13) {
            b.a();
            int r0 = r10 + 1;
            if (r0 != r11) goto L5;
            return 1;
        L5:
            int r1 = r13.a(r12, r9, r0, r9, r10);
            int r2 = r0 + 1;
            if (r1 >= 0) goto L12;
        L7:
            if (r2 >= r11) goto L11;
            if (r13.a(r12, r9, r2, r9, r2 - 1) >= 0) goto L11;
            r2 = r2 + 1;
        L11:
            i(r9, r10, r2, r12);
        L17:
            return r2 - r10;
        L12:
            if (r2 >= r11) goto L17;
            if (r13.a(r12, r9, r2, r9, r2 - 1) < 0) goto L17;
            r2 = r2 + 1;
            goto L12
        }

        private final int f(byte[] r18, int r19, byte[] r20, int r21, int r22, int r23, int r24, kshark.internal.aosp.a r25) {
            b.a();
            int r9 = r21 + r23;
            if (r25.a(r24, r18, r19, r20, r9) <= 0) goto L16;
            int r3 = r22 - r23;
            int r2 = 1;
            r2 = 0;
        L5:
            if (r2 >= r3) goto L12;
            if (r25.a(r24, r18, r19, r20, r9 + r2) <= 0) goto L12;
            int r5 = (r2 * 2) + 1;
            if (r5 <= 0) goto L10;
            r2 = r5;
            goto L5
        L10:
            r2 = r3;
        L12:
            if (r2 > r3) goto L15;
            r3 = r2;
        L15:
            int r6 = r2 + r23;
            int r4 = r3 + r23;
        L29:
            if (b.a() == true) goto L31;
        L31:
            int r7 = r6 + 1;
        L32:
            if (r7 >= r4) goto L37;
            int r0 = ((r4 - r7) >>> 1) + r7;
            if (r25.a(r24, r18, r19, r20, r21 + r0) > 0) goto L35;
            r4 = r0;
            goto L32
        L35:
            r7 = r0 + 1;
            goto L32
        L37:
            b.a();
            return r4;
        L16:
            int r8 = r23 + 1;
            int r10 = 1;
            r10 = 0;
        L17:
            if (r10 >= r8) goto L24;
            if (r25.a(r24, r18, r19, r20, r9 - r10) > 0) goto L24;
            int r11 = (r10 * 2) + 1;
            if (r11 <= 0) goto L22;
            r10 = r11;
            goto L17
        L22:
            r10 = r8;
        L24:
            if (r10 > r8) goto L27;
            r8 = r10;
        L27:
            int r12 = r23 - r8;
            r4 = r23 - r10;
            r6 = r12;
            goto L29
        }

        private final int g(byte[] r18, int r19, byte[] r20, int r21, int r22, int r23, int r24, kshark.internal.aosp.a r25) {
            b.a();
            int r9 = r21 + r23;
            if (r25.a(r24, r18, r19, r20, r9) >= 0) goto L16;
            int r3 = r23 + 1;
            int r2 = 1;
            r2 = 0;
        L5:
            if (r2 >= r3) goto L12;
            if (r25.a(r24, r18, r19, r20, r9 - r2) >= 0) goto L12;
            int r5 = (r2 * 2) + 1;
            if (r5 <= 0) goto L10;
            r2 = r5;
            goto L5
        L10:
            r2 = r3;
        L12:
            if (r2 > r3) goto L15;
            r3 = r2;
        L15:
            int r4 = r23 - r3;
            int r1 = r23 - r2;
        L29:
            if (b.a() == true) goto L31;
        L31:
            int r6 = r4 + 1;
        L32:
            if (r6 >= r1) goto L37;
            int r0 = ((r1 - r6) >>> 1) + r6;
            if (r25.a(r24, r18, r19, r20, r21 + r0) < 0) goto L35;
            r6 = r0 + 1;
            goto L32
        L35:
            r1 = r0;
            goto L32
        L37:
            b.a();
            return r1;
        L16:
            int r7 = r22 - r23;
            int r8 = 1;
            r8 = 0;
        L17:
            if (r8 >= r7) goto L24;
            if (r25.a(r24, r18, r19, r20, r9 + r8) < 0) goto L24;
            int r10 = (r8 * 2) + 1;
            if (r10 <= 0) goto L22;
            r8 = r10;
            goto L17
        L22:
            r8 = r7;
        L24:
            if (r8 > r7) goto L27;
            r7 = r8;
        L27:
            r4 = r8 + r23;
            r1 = r23 + r7;
            goto L29
        }

        private final int h(int r3) {
            b.a();
            int r0 = 0;
        L4:
            if (r3 < b.b()) goto L7;
            r0 = r0 | (r3 & 1);
            r3 = r3 >> 1;
            goto L4
        L7:
            return r3 + r0;
        }

        private final void i(byte[] r8, int r9, int r10, int r11) {
        L2:
            r10 = r10 - 1;
            if (r9 >= r10) goto L8;
            int r0 = r9 * r11;
            int r1 = r10 * r11;
            int r2 = 0;
        L5:
            if (r2 >= r11) goto L7;
            int r3 = r0 + r2;
            byte r4 = r8[r3];
            int r5 = r1 + r2;
            r8[r3] = r8[r5];
            r8[r5] = r4;
            r2 = r2 + 1;
            goto L5
        L7:
            r9 = r9 + 1;
            goto L2
        }

        public final void j(@NotNull byte[] r18, int r19, int r20, int r21, @NotNull kshark.internal.aosp.a r22) {
            Intrinsics.checkNotNullParameter(r18, "a");
            Intrinsics.checkNotNullParameter(r22, "c");
            d(r18.length / r21, r19, r20);
            int r0 = r20 - r19;
            if (r0 >= 2) goto L6;
            return;
        L6:
            if (r0 >= b.b()) goto L9;
            c(r18, r19, r20, r19 + e(r18, r19, r20, r21, r22), r21, r22);
            return;
        L9:
            b r12 = new b(r18, r22, r21, null);
            int r13 = h(r0);
            int r15 = r0;
            int r14 = r19;
        L10:
            int r1 = e(r18, r14, r20, r21, r22);
            if (r1 >= r13) goto L16;
            if (r15 > r13) goto L14;
            int r16 = r15;
        L15:
            int r2 = r14;
            c(r18, r2, r14 + r16, r14 + r1, r21, r22);
            r1 = r16;
            goto L16
        L14:
            r16 = r13;
        L16:
            b.f(r12, r14, r1);
            b.d(r12);
            r14 = r14 + r1;
            r15 = r15 - r1;
            if (r15 != 0) goto L10;
            b.a();
            b.e(r12);
            if (b.a() == false) goto L24;
            b.c(r12);
            return;
        }
    }

    static {
        i = new a(null);
        j = 32;
        k = 7;
        l = 256;
    }

    private b(byte[] r2, kshark.internal.aosp.a r3, int r4) {
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = k;
        int r5 = r2.length / r4;
        int r6 = l;
        if (r5 >= (r6 * 2)) goto L5;
        r6 = r5 >>> 1;
    L5:
        this.e = new byte[r4 * r6];
        if (r5 >= 120) goto L9;
        int r7 = 5;
    L15:
        this.g = new int[r7];
        this.h = new int[r7];
        return;
    L9:
        if (r5 >= 1542) goto L12;
        r7 = 10;
        goto L15
    L12:
        if (r5 >= 119151) goto L14;
        r7 = 19;
        goto L15
    L14:
        r7 = 40;
        goto L15
    }

    public /* synthetic */ b(byte[] r1, kshark.internal.aosp.a r2, int r3, DefaultConstructorMarker r4) {
        this(r1, r2, r3);
    }

    public static final /* synthetic */ boolean a() {
        return m;
    }

    public static final /* synthetic */ int b() {
        return j;
    }

    public static final /* synthetic */ int c(b r0) {
        return r0.f;
    }

    public static final /* synthetic */ void d(b r0) {
        r0.i();
    }

    public static final /* synthetic */ void e(b r0) {
        r0.j();
    }

    public static final /* synthetic */ void f(b r0, int r1, int r2) {
        r0.m(r1, r2);
    }

    private final byte[] g(int r4) {
        byte[] r0 = this.e;
        Intrinsics.e(r0);
        int r1 = r0.length;
        int r2 = this.c;
        if (r1 >= (r4 * r2)) goto L9;
        int r3 = (r4 >> 1) | r4;
        int r5 = r3 | (r3 >> 2);
        int r6 = r5 | (r5 >> 4);
        int r7 = r6 | (r6 >> 8);
        int r8 = (r7 | (r7 >> 16)) + 1;
        if (r8 < 0) goto L8;
        r4 = Math.min(r8, (this.a.length / r2) >>> 1);
    L8:
        this.e = new byte[r4 * this.c];
    L9:
        byte[] r9 = this.e;
        Intrinsics.e(r9);
        return r9;
    }

    private final void h(int r25) {
        if (m == false) goto L7;
        int r3 = this.f;
        if (r25 == (r3 - 2)) goto L7;
        int r4 = r3 - 3;
    L7:
        int[] r5 = this.g;
        int r13 = r5[r25];
        int[] r6 = this.h;
        int r14 = r6[r25];
        int r7 = r25 + 1;
        int r15 = r5[r7];
        int r20 = r6[r7];
        r6[r25] = r14 + r20;
        int r8 = this.f;
        if (r25 != (r8 - 3)) goto L10;
        int r1 = r25 + 2;
        r5[r7] = r5[r1];
        r6[r7] = r6[r1];
    L10:
        this.f = r8 - 1;
        a r2 = i;
        byte[] r9 = this.a;
        int r10 = a.b(r2, r9, r15, r9, r13, r14, 0, this.c, this.b);
        int r16 = r13 + r10;
        int r17 = r14 - r10;
        if (r17 != 0) goto L13;
        return;
    L13:
        byte[] r11 = this.a;
        int r12 = a.a(r2, r11, (r16 + r17) - 1, r11, r15, r20, r20 - 1, this.c, this.b);
        if (r12 != 0) goto L16;
        return;
    L16:
        if (r17 > r12) goto L18;
        l(r16, r17, r15, r12);
        return;
    L18:
        k(r16, r17, r15, r12);
    }

    private final void i() {
    L2:
        int r0 = this.f;
        if (r0 <= 1) goto L19;
        int r1 = r0 - 2;
        if (r1 < 1) goto L9;
        int[] r2 = this.h;
        if (r2[r1 - 1] > (r2[r1] + r2[r1 + 1])) goto L9;
    L12:
        int[] r3 = this.h;
        if (r3[r1 - 1] >= r3[r1 + 1]) goto L18;
        r1 = r1 - 1;
    L18:
        h(r1);
    L9:
        if (r1 < 2) goto L15;
        int[] r4 = this.h;
        if (r4[r1 - 2] <= (r4[r1] + r4[r1 - 1])) goto L12;
    L15:
        int[] r5 = this.h;
        if (r5[r1] <= r5[r1 + 1]) goto L18;
        return;
    }

    private final void j() {
    L2:
        int r0 = this.f;
        if (r0 <= 1) goto L10;
        int r1 = r0 - 2;
        if (r1 <= 0) goto L9;
        int[] r2 = this.h;
        if (r2[r1 - 1] >= r2[r1 + 1]) goto L9;
        r1 = r1 - 1;
    L9:
        h(r1);
        goto L2
    }

    private final void k(int r22, int r23, int r24, int r25) {
        int r2 = r25;
        if (m == false) goto L7;
        if (r23 <= 0) goto L7;
        if (r2 <= 0) goto L7;
        int r3 = r22 + r23;
    L7:
        byte[] r13 = this.a;
        byte[] r14 = g(r2);
        int r15 = this.c;
        int r4 = r2 * r15;
        int r12 = 0;
        System.arraycopy(r13, r24 * r15, r14, 0, r4);
        int r11 = 1;
        int r5 = (r22 + r23) - 1;
        int r6 = r2 - 1;
        int r1 = (r24 + r2) - 1;
        int r7 = r1 * r15;
        int r8 = r5 * r15;
        int r9 = 0;
    L8:
        if (r9 >= r15) goto L10;
        r13[r7 + r9] = r13[r8 + r9];
        r9 = r9 + 1;
        goto L8
    L10:
        int r10 = r1 - 1;
        int r16 = r5 - 1;
        int r17 = r23 - 1;
        if (r17 != 0) goto L14;
        System.arraycopy(r14, 0, r13, (r10 - r6) * r15, r4);
        return;
    L14:
        if (r2 != 1) goto L19;
        int r18 = r10 - r17;
        System.arraycopy(r13, ((r16 - r17) + 1) * r15, r13, (r18 + 1) * r15, r17 * r15);
        int r19 = r18 * r15;
        int r20 = r6 * r15;
    L16:
        if (r12 >= r15) goto L18;
        r13[r19 + r12] = r14[r20 + r12];
        r12 = r12 + 1;
        goto L16
    L18:
        return;
    L19:
        kshark.internal.aosp.a r110 = this.b;
        int r21 = this.d;
    L20:
        int r111 = r6;
        int r112 = r17;
        int r113 = 0;
        int r114 = 0;
    L21:
        boolean r26 = m;
        int r115 = r21;
        if (r110.a(r15, r14, r111, r13, r16) >= 0) goto L30;
        int r27 = r10 * r15;
        int r28 = r16 * r15;
        int r29 = 0;
    L24:
        if (r29 >= r15) goto L26;
        r13[r27 + r29] = r13[r28 + r29];
        r29 = r29 + 1;
        goto L24
    L26:
        r10 = r10 - 1;
        r16 = r16 - 1;
        r113 = r113 + 1;
        r112 = r112 - 1;
        if (r112 == 0) goto L35;
        r114 = 0;
    L38:
        if ((r113 | r114) >= r115) goto L39;
        r21 = r115;
        goto L21
    L39:
        int r30 = r2;
        int r116 = r111;
        int r117 = r112;
        int r118 = r16;
        int r119 = r115;
        int r120 = r10;
    L40:
        boolean r31 = m;
        int r210 = r30;
        int r32 = r117 - a.b(i, r14, r116, r13, r22, r117, r117 - 1, r15, r110);
        if (r32 == 0) goto L46;
        int r33 = r120 - r32;
        r16 = r118 - r32;
        int r34 = r117 - r32;
        System.arraycopy(r13, (r16 + 1) * r15, r13, (r33 + 1) * r15, r32 * r15);
        if (r34 == 0) goto L44;
        r120 = r33;
        r117 = r34;
    L47:
        int r35 = r120 * r15;
        int r36 = r116 * r15;
        int r37 = 0;
    L48:
        if (r37 >= r15) goto L50;
        r13[r35 + r37] = r14[r36 + r37];
        r37 = r37 + 1;
        goto L48
    L50:
        r33 = r120 - 1;
        r111 = r116 - 1;
        int r121 = r210 - 1;
        if (r121 == r11) goto L52;
        kshark.internal.aosp.a r211 = r110;
        int r38 = 0;
        int r122 = r121 - a.a(i, r13, r16, r14, 0, r121, r121 - 1, r15, r211);
        if (r122 == 0) goto L60;
        r33 = r33 - r122;
        r111 = r111 - r122;
        int r39 = r121 - r122;
        System.arraycopy(r14, (r111 + 1) * r15, r13, (r33 + 1) * r15, r122 * r15);
        int r40 = 1;
        if (r39 <= 1) goto L57;
        r30 = r39;
    L61:
        r116 = r111;
        int r41 = r33 * r15;
        int r42 = r16 * r15;
        int r43 = 0;
    L62:
        if (r43 >= r15) goto L64;
        r13[r41 + r43] = r13[r42 + r43];
        r43 = r43 + 1;
        goto L62
    L64:
        r33 = r33 - 1;
        r118 = r16 - 1;
        r117 = r117 - 1;
        if (r117 == 0) goto L66;
        r119 = r119 - 1;
        int r44 = k;
        if (r32 < r44) goto L82;
        boolean r45 = true;
    L83:
        if (r122 < r44) goto L85;
        boolean r123 = true;
    L87:
        if ((r45 | r123) == false) goto L88;
        r120 = r33;
        r110 = r211;
        r11 = 1;
        goto L40
    L88:
        if (r119 >= 0) goto L90;
        int r124 = 0;
    L91:
        r10 = r33;
        r2 = r30;
        r6 = r116;
        r17 = r117;
        r110 = r211;
        r11 = 1;
        r21 = r124 + 2;
        r16 = r118;
        goto L20
    L90:
        r124 = r119;
        goto L91
    L85:
        r123 = false;
        goto L87
    L82:
        r45 = false;
        goto L83
    L66:
        r121 = r30;
        r16 = r118;
        r111 = r116;
    L58:
        r112 = r117;
    L67:
        if (r119 >= r40) goto L69;
        r119 = 1;
    L69:
        this.d = r119;
        if (r121 == 0) goto L78;
        if (r121 == r40) goto L73;
        boolean r46 = m;
        System.arraycopy(r14, r38, r13, (r33 - (r121 - 1)) * r15, r121 * r15);
        return;
    L73:
        boolean r47 = m;
        int r48 = r33 - r112;
        System.arraycopy(r13, ((r16 - r112) + r40) * r15, r13, (r48 + 1) * r15, r112 * r15);
        int r49 = r48 * r15;
        int r125 = r111 * r15;
        int r126 = 0;
    L74:
        if (r126 >= r15) goto L111;
        r13[r49 + r126] = r14[r125 + r126];
        r126 = r126 + 1;
        goto L74
    L111:
        return;
    L78:
        throw new IllegalArgumentException("Comparison method violates its general contract!");
    L57:
        r121 = r39;
        goto L58
    L60:
        r40 = 1;
        r30 = r121;
        goto L61
    L52:
        r119 = r119;
        r112 = r117;
        r38 = 0;
        r40 = 1;
        goto L67
    L44:
        r119 = r119;
        r111 = r116;
        r121 = r210;
        r38 = 0;
        r40 = 1;
        r112 = r34;
        goto L67
    L46:
        r16 = r118;
    L35:
        r119 = r115;
        r40 = 1;
        r121 = r2;
        r33 = r10;
        r38 = 0;
        goto L67
    L30:
        int r50 = r10 * r15;
        int r51 = r111 * r15;
        int r52 = 0;
    L31:
        if (r52 >= r15) goto L33;
        r13[r50 + r52] = r14[r51 + r52];
        r52 = r52 + 1;
        goto L31
    L33:
        r10 = r10 - 1;
        r111 = r111 - 1;
        r114 = r114 + 1;
        r2 = r2 - 1;
        if (r2 == r11) goto L35;
        r113 = 0;
        goto L38
    }

    private final void l(int r24, int r25, int r26, int r27) {
        int r1 = r25;
        if (m == false) goto L7;
        if (r1 <= 0) goto L7;
        if (r27 <= 0) goto L7;
        int r3 = r24 + r1;
    L7:
        byte[] r4 = this.a;
        int r13 = this.c;
        byte[] r14 = g(r1);
        int r5 = r24 * r13;
        int r6 = r1 * r13;
        int r15 = 0;
        System.arraycopy(r4, r5, r14, 0, r6);
        int r7 = r26 * r13;
        int r8 = 0;
    L8:
        if (r8 >= r13) goto L10;
        r4[r5 + r8] = r4[r7 + r8];
        r8 = r8 + 1;
        goto L8
    L10:
        int r12 = 1;
        int r9 = r24 + 1;
        int r2 = r26 + 1;
        int r10 = r27 - 1;
        if (r10 != 0) goto L14;
        System.arraycopy(r14, r13 * 0, r4, r9 * r13, r6);
        return;
    L14:
        if (r1 != 1) goto L19;
        System.arraycopy(r4, r2 * r13, r4, r9 * r13, r10 * r13);
        int r11 = (r9 + r10) * r13;
        int r16 = r13 * 0;
    L16:
        if (r15 >= r13) goto L18;
        r4[r11 + r15] = r14[r16 + r15];
        r15 = r15 + 1;
        goto L16
    L18:
        return;
    L19:
        kshark.internal.aosp.a r17 = this.b;
        int r18 = this.d;
        int r19 = 0;
    L20:
        int r110 = r9;
        int r111 = r19;
        int r112 = r10;
        int r113 = 0;
        int r20 = 0;
    L21:
        boolean r21 = m;
        if (r17.a(r13, r4, r2, r14, r111) >= 0) goto L30;
        int r22 = r110 * r13;
        int r23 = r2 * r13;
        int r28 = 0;
    L24:
        if (r28 >= r13) goto L26;
        r4[r22 + r28] = r4[r23 + r28];
        r28 = r28 + 1;
        goto L24
    L26:
        r110 = r110 + 1;
        r2 = r2 + 1;
        r20 = r20 + 1;
        r112 = r112 - 1;
        if (r112 == 0) goto L35;
        r113 = 0;
    L38:
        if ((r113 | r20) < r18) goto L21;
        int r114 = r112;
        int r115 = r111;
        int r116 = r110;
        int r117 = r18;
    L40:
        boolean r29 = m;
        kshark.internal.aosp.a r210 = r17;
        int r118 = 1;
        int r119 = a.b(i, r4, r2, r14, r115, r1, 0, r13, r210);
        if (r119 == 0) goto L46;
        System.arraycopy(r14, r115 * r13, r4, r116 * r13, r119 * r13);
        int r30 = r116 + r119;
        r111 = r115 + r119;
        r1 = r1 - r119;
        if (r1 <= 1) goto L44;
        r115 = r111;
        r116 = r30;
        goto L46
    L44:
        int r120 = r117;
        r112 = r114;
        r110 = r30;
    L64:
        if (r120 >= r118) goto L66;
        r120 = 1;
    L66:
        this.d = r120;
        if (r1 == 0) goto L75;
        if (r1 == r118) goto L70;
        boolean r31 = m;
        System.arraycopy(r14, r111 * r13, r4, r110 * r13, r1 * r13);
        return;
    L70:
        boolean r32 = m;
        System.arraycopy(r4, r2 * r13, r4, r110 * r13, r112 * r13);
        int r121 = (r110 + r112) * r13;
        int r122 = r111 * r13;
        int r123 = 0;
    L71:
        if (r123 >= r13) goto L107;
        r4[r121 + r123] = r14[r122 + r123];
        r123 = r123 + 1;
        goto L71
    L107:
        return;
    L75:
        throw new IllegalArgumentException("Comparison method violates its general contract!");
    L46:
        int r33 = r116 * r13;
        int r34 = r2 * r13;
        int r35 = 0;
    L47:
        if (r35 >= r13) goto L49;
        r4[r33 + r35] = r4[r34 + r35];
        r35 = r35 + 1;
        goto L47
    L49:
        r116 = r116 + 1;
        r2 = r2 + 1;
        r114 = r114 - 1;
        if (r114 == 0) goto L51;
        int r36 = a.a(i, r14, r115, r4, r2, r114, 0, r13, r210);
        if (r36 == 0) goto L58;
        System.arraycopy(r4, r2 * r13, r4, r116 * r13, r36 * r13);
        int r37 = r116 + r36;
        r2 = r2 + r36;
        int r38 = r114 - r36;
        if (r38 == 0) goto L56;
        r116 = r37;
        r114 = r38;
        goto L58
    L56:
        r120 = r117;
        r111 = r115;
        r110 = r37;
        r112 = r38;
    L58:
        int r39 = r116 * r13;
        int r40 = r115 * r13;
        int r41 = 0;
    L59:
        if (r41 >= r13) goto L61;
        r4[r39 + r41] = r14[r40 + r41];
        r41 = r41 + 1;
        goto L59
    L61:
        r116 = r116 + 1;
        r115 = r115 + 1;
        r1 = r1 - 1;
        if (r1 == 1) goto L51;
        r117 = r117 - 1;
        int r42 = k;
        if (r119 < r42) goto L79;
        boolean r124 = true;
    L80:
        if (r36 < r42) goto L82;
        boolean r43 = true;
    L84:
        if ((r43 | r124) == false) goto L85;
        r17 = r210;
        goto L40
    L85:
        if (r117 >= 0) goto L87;
        r117 = 0;
    L87:
        r18 = r117 + 2;
        r9 = r116;
        r19 = r115;
        r10 = r114;
        r17 = r210;
        r12 = 1;
        goto L20
    L82:
        r43 = false;
        goto L84
    L79:
        r124 = false;
    L51:
        r120 = r117;
        r110 = r116;
        r111 = r115;
        r112 = r114;
    L35:
        r120 = r18;
        r118 = 1;
        goto L64
    L30:
        int r44 = r110 * r13;
        int r45 = r111 * r13;
        int r46 = 0;
    L31:
        if (r46 >= r13) goto L33;
        r4[r44 + r46] = r14[r45 + r46];
        r46 = r46 + 1;
        goto L31
    L33:
        r110 = r110 + 1;
        r111 = r111 + 1;
        r113 = r113 + 1;
        r1 = r1 - 1;
        if (r1 == r12) goto L35;
        r20 = 0;
        goto L38
    }

    private final void m(int r3, int r4) {
        int[] r0 = this.g;
        int r1 = this.f;
        r0[r1] = r3;
        this.h[r1] = r4;
        this.f = r1 + 1;
    }
}
