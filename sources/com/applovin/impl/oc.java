package com.applovin.impl;

import android.util.Pair;

/* JADX INFO: loaded from: classes.dex */
public abstract class oc extends wo {
    private a c;

    public static final class a {
        private final int a;
        private final String[] b;
        private final int[] c;
        private final qo[] d;
        private final int[] e;
        private final int[][][] f;
        private final qo g;

        a(String[] r1, int[] r2, qo[] r3, int[] r4, int[][][] r5, qo r6) {
            this.b = r1;
            this.c = r2;
            this.d = r3;
            this.f = r5;
            this.e = r4;
            this.g = r6;
            this.a = r2.length;
        }

        public int a() {
            return this.a;
        }

        public int a(int r2) {
            return this.c[r2];
        }

        public qo b(int r2) {
            return this.d[r2];
        }
    }

    public oc() {
    }

    private static int a(mi[] r10, po r11, int[] r12, boolean r13) {
        int r0 = r10.length;
        int r3 = 0;
        int r4 = 0;
        boolean r5 = true;
    L4:
        if (r3 >= r10.length) goto L20;
        mi r6 = r10[r3];
        int r7 = 0;
        int r8 = 0;
    L7:
        if (r7 >= r11.a) goto L10;
        r8 = Math.max(r8, a00.d(r6.a(r11.a(r7))));
        r7 = r7 + 1;
        goto L7
    L10:
        if (r12[r3] != 0) goto L12;
        boolean r9 = true;
    L13:
        if (r8 > r4) goto L18;
        if (r8 != r4) goto L19;
        if (r13 == false) goto L19;
        if (r5 == true) goto L19;
        if (r9 == true) goto L18;
    L19:
        r3 = r3 + 1;
    L18:
        r0 = r3;
        r5 = r9;
        r4 = r8;
        goto L19
    L12:
        r9 = false;
        goto L13
    L20:
        return r0;
    }

    private static int[] a(mi r3, po r4) {
        int[] r0 = new int[r4.a];
        int r1 = 0;
    L4:
        if (r1 >= r4.a) goto L6;
        r0[r1] = r3.a(r4.a(r1));
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    private static int[] a(mi[] r4) {
        int r0 = r4.length;
        int[] r1 = new int[r0];
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r1[r2] = r4[r2].m();
        r2 = r2 + 1;
        goto L3
    L5:
        return r1;
    }

    protected abstract Pair a(a r1, int[][][] r2, int[] r3, wd.a r4, go r5);

    @Override // com.applovin.impl.wo
    public final xo a(mi[] r15, qo r16, wd.a r17, go r18) {
        int[] r2 = new int[r15.length + 1];
        int r4 = r15.length + 1;
        po[][] r5 = new po[r4][];
        int[][][] r6 = new int[r15.length + 1][][];
        int r7 = 0;
        int r8 = 0;
    L3:
        if (r8 >= r4) goto L5;
        int r9 = r16.a;
        r5[r8] = new po[r9];
        r6[r8] = new int[r9][];
        r8 = r8 + 1;
        goto L3
    L5:
        int[] r10 = a(r15);
        int r11 = 0;
    L7:
        if (r11 >= r16.a) goto L17;
        po r12 = r16.a(r11);
        if (df.e(r12.a(0).m) != 5) goto L11;
        boolean r13 = true;
    L12:
        int r14 = a(r15, r12, r2, r13);
        if (r14 != r15.length) goto L15;
        int[] r19 = new int[r12.a];
    L16:
        int r110 = r2[r14];
        r5[r14][r110] = r12;
        r6[r14][r110] = r19;
        r2[r14] = r110 + 1;
        r11 = r11 + 1;
        goto L7
    L15:
        r19 = a(r15[r14], r12);
        goto L16
    L11:
        r13 = false;
        goto L12
    L17:
        qo[] r111 = new qo[r15.length];
        String[] r20 = new String[r15.length];
        int[] r21 = new int[r15.length];
    L19:
        if (r7 >= r15.length) goto L21;
        int r1 = r2[r7];
        r111[r7] = new qo((po[]) yp.a(r5[r7], r1));
        r6[r7] = (int[][]) yp.a(r6[r7], r1);
        r20[r7] = r15[r7].getName();
        r21[r7] = r15[r7].e();
        r7 = r7 + 1;
        goto L19
    L21:
        int r3 = r2[r15.length];
        a r0 = new a(r20, r21, r111, r10, r6, new qo((po[]) yp.a(r5[r15.length], r3)));
        Pair r22 = a(r0, r6, r10, r17, r18);
        return new xo((ni[]) r22.first, (f8[]) r22.second, r0);
    }

    @Override // com.applovin.impl.wo
    public final void a(Object r1) {
        this.c = (a) r1;
    }
}
