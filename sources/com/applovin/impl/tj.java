package com.applovin.impl;

import java.util.Arrays;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public interface tj {

    public static class a implements tj {
        private final Random a;
        private final int[] b;
        private final int[] c;

        public a(int r2) {
            this(r2, new Random());
        }

        private a(int r1, Random r2) {
            this(a(r1, r2), r2);
        }

        private a(int[] r3, Random r4) {
            this.b = r3;
            this.a = r4;
            this.c = new int[r3.length];
            int r5 = 0;
        L4:
            if (r5 >= r3.length) goto L6;
            this.c[r3[r5]] = r5;
            r5 = r5 + 1;
            goto L4
        }

        private static int[] a(int r5, Random r6) {
            int[] r0 = new int[r5];
            int r1 = 0;
        L3:
            if (r1 >= r5) goto L5;
            int r2 = r1 + 1;
            int r3 = r6.nextInt(r2);
            r0[r1] = r0[r3];
            r0[r3] = r1;
            r1 = r2;
            goto L3
        L5:
            return r0;
        }

        @Override // com.applovin.impl.tj
        public int a() {
            return this.b.length;
        }

        @Override // com.applovin.impl.tj
        public int a(int r3) {
            int r4 = this.c[r3] + 1;
            int[] r0 = this.b;
            if (r4 < r0.length) goto L7;
            return -1;
        L7:
            return r0[r4];
        }

        @Override // com.applovin.impl.tj
        public tj a(int r7, int r8) {
            int r0 = r8 - r7;
            int[] r1 = new int[this.b.length - r0];
            int r2 = 0;
            int r3 = 0;
        L3:
            int[] r4 = this.b;
            if (r2 >= r4.length) goto L15;
            int r5 = r4[r2];
            if (r5 < r7) goto L9;
            if (r5 >= r8) goto L9;
            r3 = r3 + 1;
        L13:
            r2 = r2 + 1;
        L9:
            int r6 = r2 - r3;
            if (r5 < r7) goto L12;
            r5 = r5 - r0;
        L12:
            r1[r6] = r5;
            goto L13
        L15:
            return new a(r1, new Random(this.a.nextLong()));
        }

        @Override // com.applovin.impl.tj
        public int b() {
            int[] r0 = this.b;
            if (r0.length > 0) goto L7;
            return -1;
        L7:
            return r0[0];
        }

        @Override // com.applovin.impl.tj
        public int b(int r2) {
            int r3 = this.c[r2] - 1;
            if (r3 >= 0) goto L5;
            return -1;
        L5:
            return this.b[r3];
        }

        @Override // com.applovin.impl.tj
        public tj b(int r9, int r10) {
            int[] r0 = new int[r10];
            int[] r1 = new int[r10];
            int r2 = 0;
            int r3 = 0;
        L3:
            if (r3 >= r10) goto L5;
            r0[r3] = this.a.nextInt(this.b.length + 1);
            int r5 = r3 + 1;
            int r4 = this.a.nextInt(r5);
            r1[r3] = r1[r4];
            r1[r4] = r3 + r9;
            r3 = r5;
            goto L3
        L5:
            Arrays.sort(r0);
            int[] r6 = new int[this.b.length + r10];
            int r7 = 0;
            int r8 = 0;
        L6:
            int[] r11 = this.b;
            if (r2 >= (r11.length + r10)) goto L18;
            if (r7 < r10) goto L10;
        L12:
            int r12 = r8 + 1;
            int r13 = r11[r8];
            r6[r2] = r13;
            if (r13 < r9) goto L15;
            r6[r2] = r13 + r10;
        L15:
            r8 = r12;
        L16:
            r2 = r2 + 1;
            goto L6
        L10:
            if (r8 != r0[r7]) goto L12;
            int r14 = r7 + 1;
            r6[r2] = r1[r7];
            r7 = r14;
            goto L16
        L18:
            return new a(r6, new Random(this.a.nextLong()));
        }

        @Override // com.applovin.impl.tj
        public int c() {
            int[] r0 = this.b;
            if (r0.length > 0) goto L7;
            return -1;
        L7:
            return r0[r0.length - 1];
        }

        @Override // com.applovin.impl.tj
        public tj d() {
            return new a(0, new Random(this.a.nextLong()));
        }
    }

    int a();

    int a(int r1);

    tj a(int r1, int r2);

    int b();

    int b(int r1);

    tj b(int r1, int r2);

    int c();

    tj d();
}
