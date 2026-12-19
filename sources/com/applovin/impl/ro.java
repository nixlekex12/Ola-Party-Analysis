package com.applovin.impl;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public interface ro {

    public static final class a {
        public final int a;
        public final byte[] b;
        public final int c;
        public final int d;

        public a(int r1, byte[] r2, int r3, int r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if (r5 != null) goto L8;
        L21:
            return false;
        L8:
            if (a.class != r5.getClass()) goto L21;
            a r6 = (a) r5;
            if (this.a == r6.a) goto L13;
        L19:
            return false;
        L13:
            if (this.c != r6.c) goto L19;
            if (this.d != r6.d) goto L19;
            if (Arrays.equals(this.b, r6.b) == false) goto L19;
            return true;
        }

        public int hashCode() {
            return (((((this.a * 31) + Arrays.hashCode(this.b)) * 31) + this.c) * 31) + this.d;
        }
    }

    int a(e5 r1, int r2, boolean r3);

    int a(e5 r1, int r2, boolean r3, int r4);

    void a(long r1, int r3, int r4, int r5, a r6);

    void a(d9 r1);

    void a(yg r1, int r2);

    void a(yg r1, int r2, int r3);
}
