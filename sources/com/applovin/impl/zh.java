package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
final class zh {
    public final a a;
    public final a b;
    public final int c;
    public final boolean d;

    public static final class a {
        private final b[] a;

        public a(b... r1) {
            this.a = r1;
        }

        public int a() {
            return this.a.length;
        }

        public b a(int r2) {
            return this.a[r2];
        }
    }

    public static final class b {
        public final int a;
        public final int b;
        public final float[] c;
        public final float[] d;

        public b(int r7, float[] r8, float[] r9, int r10) {
            this.a = r7;
            if ((((long) r8.length) * 2) != (((long) r9.length) * 3)) goto L5;
            boolean r11 = true;
        L6:
            a1.a(r11);
            this.c = r8;
            this.d = r9;
            this.b = r10;
            return;
        L5:
            r11 = false;
            goto L6
        }

        public int a() {
            return this.c.length / 3;
        }
    }

    public zh(a r1, int r2) {
        this(r1, r1, r2);
    }

    public zh(a r1, a r2, int r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        if (r1 != r2) goto L5;
        boolean r4 = true;
    L6:
        this.d = r4;
        return;
    L5:
        r4 = false;
        goto L6
    }

    public static zh a(float r31, int r32, int r33, float r34, float r35, int r36) {
        int r1 = r32;
        int r2 = r33;
        if (r31 <= 0.0f) goto L5;
        boolean r8 = true;
    L6:
        a1.a(r8);
        if (r1 < 1) goto L9;
        boolean r9 = true;
    L10:
        a1.a(r9);
        if (r2 < 1) goto L13;
        boolean r10 = true;
    L14:
        a1.a(r10);
        if (r34 > 0.0f) goto L17;
    L19:
        boolean r11 = false;
    L20:
        a1.a(r11);
        if (r35 > 0.0f) goto L23;
    L25:
        boolean r5 = false;
    L26:
        a1.a(r5);
        float r3 = (float) Math.toRadians(r34);
        float r4 = (float) Math.toRadians(r35);
        float r6 = r3 / r1;
        float r12 = r4 / r2;
        int r13 = r2 + 1;
        int r14 = ((r13 * 2) + 2) * r1;
        float[] r15 = new float[r14 * 3];
        float[] r16 = new float[r14 * 2];
        int r17 = 0;
        int r18 = 0;
        int r19 = 0;
    L27:
        if (r17 >= r1) goto L50;
        float r110 = r3 / 2.0f;
        float r7 = (r17 * r6) - r110;
        int r20 = r17 + 1;
        float r111 = (r20 * r6) - r110;
        int r21 = 0;
    L29:
        if (r21 >= r13) goto L48;
        float r37 = r7;
        int r112 = r20;
        int r22 = 0;
        int r23 = 2;
    L31:
        if (r22 >= r23) goto L47;
        if (r22 != 0) goto L34;
        float r24 = r37;
    L35:
        float r25 = r21 * r12;
        float r26 = r12;
        int r27 = r21;
        double r28 = r31;
        float r29 = r6;
        int r210 = r22;
        double r30 = (r25 + 3.1415927f) - (r4 / 2.0f);
        double r38 = r24;
        float[] r211 = r16;
        float r212 = r111;
        r15[r18] = -((float) ((Math.sin(r30) * r28) * Math.cos(r38)));
        float r113 = r3;
        float r213 = r4;
        r15[r18 + 1] = (float) (r28 * Math.sin(r38));
        int r39 = r18 + 3;
        r15[r18 + 2] = (float) ((r28 * Math.cos(r30)) * Math.cos(r38));
        r211[r19] = r25 / r213;
        int r40 = r19 + 2;
        r211[r19 + 1] = ((r17 + r210) * r29) / r113;
        if (r27 != 0) goto L40;
        if (r210 != 0) goto L40;
        int r41 = r33;
        int r42 = r27;
        int r43 = r210;
    L44:
        System.arraycopy(r15, r18, r15, r39, 3);
        r18 = r18 + 6;
        float[] r44 = r211;
        r23 = 2;
        System.arraycopy(r44, r19, r44, r40, 2);
        r19 = r19 + 4;
    L46:
        int r45 = r43 + 1;
        r16 = r44;
        r3 = r113;
        r13 = r13;
        r12 = r26;
        r6 = r29;
        r111 = r212;
        r22 = r45;
        r2 = r41;
        r21 = r42;
        r4 = r213;
    L40:
        r41 = r33;
        r42 = r27;
        r43 = r210;
        if (r42 == r41) goto L43;
    L45:
        r44 = r211;
        r23 = 2;
        r19 = r40;
        r18 = r39;
        goto L46
    L43:
        if (r43 != 1) goto L45;
    L34:
        r24 = r111;
        goto L35
    L47:
        float r214 = r4;
        int r46 = r21;
        int r47 = r2;
        int r48 = r46 + 1;
        r20 = r112;
        r4 = r214;
        r111 = r111;
        r7 = r37;
        r2 = r47;
        r21 = r48;
        goto L29
    L48:
        r1 = r32;
        r17 = r20;
        goto L27
    L50:
        return new zh(new a(new b[]{new b(0, r15, r16, 1)}), r36);
    L23:
        if (r35 > 360.0f) goto L25;
        r5 = true;
        goto L26
    L17:
        if (r34 > 180.0f) goto L19;
        r11 = true;
        goto L20
    L13:
        r10 = false;
        goto L14
    L9:
        r9 = false;
        goto L10
    L5:
        r8 = false;
        goto L6
    }

    public static zh a(int r6) {
        return a(50.0f, 36, 72, 180.0f, 360.0f, r6);
    }
}
