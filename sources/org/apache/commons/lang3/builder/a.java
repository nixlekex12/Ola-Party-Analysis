package org.apache.commons.lang3.builder;

import java.util.Comparator;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    private int a;

    public a() {
    }

    public a a(byte r2, byte r3) {
        if (this.a == 0) goto L5;
        return this;
    L5:
        if (r2 >= r3) goto L7;
        int r4 = -1;
    L10:
        this.a = r4;
        return this;
    L7:
        if (r2 <= r3) goto L9;
        r4 = 1;
        goto L10
    L9:
        r4 = 0;
        goto L10
    }

    public a b(char r2, char r3) {
        if (this.a == 0) goto L5;
        return this;
    L5:
        if (r2 >= r3) goto L7;
        int r4 = -1;
    L10:
        this.a = r4;
        return this;
    L7:
        if (r2 <= r3) goto L9;
        r4 = 1;
        goto L10
    L9:
        r4 = 0;
        goto L10
    }

    public a c(double r2, double r4) {
        if (this.a == 0) goto L5;
        return this;
    L5:
        this.a = Double.compare(r2, r4);
        return this;
    }

    public a d(float r2, float r3) {
        if (this.a == 0) goto L5;
        return this;
    L5:
        this.a = Float.compare(r2, r3);
        return this;
    }

    public a e(int r2, int r3) {
        if (this.a == 0) goto L5;
        return this;
    L5:
        if (r2 >= r3) goto L7;
        int r4 = -1;
    L10:
        this.a = r4;
        return this;
    L7:
        if (r2 <= r3) goto L9;
        r4 = 1;
        goto L10
    L9:
        r4 = 0;
        goto L10
    }

    public a f(long r2, long r4) {
        if (this.a == 0) goto L6;
        return this;
    L6:
        if (r2 >= r4) goto L8;
        int r3 = -1;
    L11:
        this.a = r3;
        return this;
    L8:
        if (r2 <= r4) goto L10;
        r3 = 1;
        goto L11
    L10:
        r3 = 0;
        goto L11
    }

    public a g(Object r2, Object r3) {
        return h(r2, r3, null);
    }

    public a h(Object r2, Object r3, Comparator<?> r4) {
        if (this.a == 0) goto L5;
        return this;
    L5:
        if (r2 != r3) goto L7;
        return this;
    L7:
        if (r2 != null) goto L11;
        int r5 = -1;
    L9:
        this.a = r5;
        return this;
    L11:
        if (r3 != null) goto L14;
        r5 = 1;
        goto L9
    L14:
        if (r2.getClass().isArray() == true) goto L16;
        if (r4 != null) goto L42;
        int r6 = ((Comparable) r2).compareTo(r3);
    L43:
        this.a = r6;
    L44:
        return this;
    L42:
        r6 = r4.compare(r2, r3);
        goto L43
    L16:
        if ((r2 instanceof long[]) == false) goto L19;
        p((long[]) r2, (long[]) r3);
        goto L44
    L19:
        if ((r2 instanceof int[]) == false) goto L22;
        o((int[]) r2, (int[]) r3);
        goto L44
    L22:
        if ((r2 instanceof short[]) == false) goto L25;
        r((short[]) r2, (short[]) r3);
        goto L44
    L25:
        if ((r2 instanceof char[]) == false) goto L28;
        l((char[]) r2, (char[]) r3);
        goto L44
    L28:
        if ((r2 instanceof byte[]) == false) goto L31;
        k((byte[]) r2, (byte[]) r3);
        goto L44
    L31:
        if ((r2 instanceof double[]) == false) goto L34;
        m((double[]) r2, (double[]) r3);
        goto L44
    L34:
        if ((r2 instanceof float[]) == false) goto L37;
        n((float[]) r2, (float[]) r3);
        goto L44
    L37:
        if ((r2 instanceof boolean[]) == false) goto L39;
        s((boolean[]) r2, (boolean[]) r3);
        goto L44
    L39:
        q((Object[]) r2, (Object[]) r3, r4);
        goto L44
    }

    public a i(short r2, short r3) {
        if (this.a == 0) goto L5;
        return this;
    L5:
        if (r2 >= r3) goto L7;
        int r4 = -1;
    L10:
        this.a = r4;
        return this;
    L7:
        if (r2 <= r3) goto L9;
        r4 = 1;
        goto L10
    L9:
        r4 = 0;
        goto L10
    }

    public a j(boolean r2, boolean r3) {
        if (this.a == 0) goto L5;
        return this;
    L5:
        if (r2 != r3) goto L7;
        return this;
    L7:
        if (r2 == true) goto L9;
        int r4 = -1;
    L10:
        this.a = r4;
        return this;
    L9:
        r4 = 1;
        goto L10
    }

    public a k(byte[] r5, byte[] r6) {
        if (this.a == 0) goto L5;
        return this;
    L5:
        if (r5 != r6) goto L7;
        return this;
    L7:
        int r0 = -1;
        if (r5 != null) goto L12;
        this.a = -1;
        return this;
    L12:
        if (r6 != null) goto L16;
        this.a = 1;
        return this;
    L16:
        if (r5.length != r6.length) goto L18;
        int r1 = 0;
    L25:
        if (r1 >= r5.length) goto L29;
        if (this.a != 0) goto L29;
        a(r5[r1], r6[r1]);
        r1 = r1 + 1;
    L29:
        return this;
    L18:
        if (r5.length < r6.length) goto L21;
        r0 = 1;
    L21:
        this.a = r0;
        return this;
    }

    public a l(char[] r5, char[] r6) {
        if (this.a == 0) goto L5;
        return this;
    L5:
        if (r5 != r6) goto L7;
        return this;
    L7:
        int r0 = -1;
        if (r5 != null) goto L12;
        this.a = -1;
        return this;
    L12:
        if (r6 != null) goto L16;
        this.a = 1;
        return this;
    L16:
        if (r5.length != r6.length) goto L18;
        int r1 = 0;
    L25:
        if (r1 >= r5.length) goto L29;
        if (this.a != 0) goto L29;
        b(r5[r1], r6[r1]);
        r1 = r1 + 1;
    L29:
        return this;
    L18:
        if (r5.length < r6.length) goto L21;
        r0 = 1;
    L21:
        this.a = r0;
        return this;
    }

    public a m(double[] r6, double[] r7) {
        if (this.a == 0) goto L5;
        return this;
    L5:
        if (r6 != r7) goto L7;
        return this;
    L7:
        int r0 = -1;
        if (r6 != null) goto L12;
        this.a = -1;
        return this;
    L12:
        if (r7 != null) goto L16;
        this.a = 1;
        return this;
    L16:
        if (r6.length != r7.length) goto L18;
        int r1 = 0;
    L25:
        if (r1 >= r6.length) goto L29;
        if (this.a != 0) goto L29;
        c(r6[r1], r7[r1]);
        r1 = r1 + 1;
    L29:
        return this;
    L18:
        if (r6.length < r7.length) goto L21;
        r0 = 1;
    L21:
        this.a = r0;
        return this;
    }

    public a n(float[] r5, float[] r6) {
        if (this.a == 0) goto L5;
        return this;
    L5:
        if (r5 != r6) goto L7;
        return this;
    L7:
        int r0 = -1;
        if (r5 != null) goto L12;
        this.a = -1;
        return this;
    L12:
        if (r6 != null) goto L16;
        this.a = 1;
        return this;
    L16:
        if (r5.length != r6.length) goto L18;
        int r1 = 0;
    L25:
        if (r1 >= r5.length) goto L29;
        if (this.a != 0) goto L29;
        d(r5[r1], r6[r1]);
        r1 = r1 + 1;
    L29:
        return this;
    L18:
        if (r5.length < r6.length) goto L21;
        r0 = 1;
    L21:
        this.a = r0;
        return this;
    }

    public a o(int[] r5, int[] r6) {
        if (this.a == 0) goto L5;
        return this;
    L5:
        if (r5 != r6) goto L7;
        return this;
    L7:
        int r0 = -1;
        if (r5 != null) goto L12;
        this.a = -1;
        return this;
    L12:
        if (r6 != null) goto L16;
        this.a = 1;
        return this;
    L16:
        if (r5.length != r6.length) goto L18;
        int r1 = 0;
    L25:
        if (r1 >= r5.length) goto L29;
        if (this.a != 0) goto L29;
        e(r5[r1], r6[r1]);
        r1 = r1 + 1;
    L29:
        return this;
    L18:
        if (r5.length < r6.length) goto L21;
        r0 = 1;
    L21:
        this.a = r0;
        return this;
    }

    public a p(long[] r6, long[] r7) {
        if (this.a == 0) goto L5;
        return this;
    L5:
        if (r6 != r7) goto L7;
        return this;
    L7:
        int r0 = -1;
        if (r6 != null) goto L12;
        this.a = -1;
        return this;
    L12:
        if (r7 != null) goto L16;
        this.a = 1;
        return this;
    L16:
        if (r6.length != r7.length) goto L18;
        int r1 = 0;
    L25:
        if (r1 >= r6.length) goto L29;
        if (this.a != 0) goto L29;
        f(r6[r1], r7[r1]);
        r1 = r1 + 1;
    L29:
        return this;
    L18:
        if (r6.length < r7.length) goto L21;
        r0 = 1;
    L21:
        this.a = r0;
        return this;
    }

    public a q(Object[] r5, Object[] r6, Comparator<?> r7) {
        if (this.a == 0) goto L5;
        return this;
    L5:
        if (r5 != r6) goto L7;
        return this;
    L7:
        int r0 = -1;
        if (r5 != null) goto L12;
        this.a = -1;
        return this;
    L12:
        if (r6 != null) goto L16;
        this.a = 1;
        return this;
    L16:
        if (r5.length != r6.length) goto L18;
        int r1 = 0;
    L25:
        if (r1 >= r5.length) goto L29;
        if (this.a != 0) goto L29;
        h(r5[r1], r6[r1], r7);
        r1 = r1 + 1;
    L29:
        return this;
    L18:
        if (r5.length < r6.length) goto L21;
        r0 = 1;
    L21:
        this.a = r0;
        return this;
    }

    public a r(short[] r5, short[] r6) {
        if (this.a == 0) goto L5;
        return this;
    L5:
        if (r5 != r6) goto L7;
        return this;
    L7:
        int r0 = -1;
        if (r5 != null) goto L12;
        this.a = -1;
        return this;
    L12:
        if (r6 != null) goto L16;
        this.a = 1;
        return this;
    L16:
        if (r5.length != r6.length) goto L18;
        int r1 = 0;
    L25:
        if (r1 >= r5.length) goto L29;
        if (this.a != 0) goto L29;
        i(r5[r1], r6[r1]);
        r1 = r1 + 1;
    L29:
        return this;
    L18:
        if (r5.length < r6.length) goto L21;
        r0 = 1;
    L21:
        this.a = r0;
        return this;
    }

    public a s(boolean[] r5, boolean[] r6) {
        if (this.a == 0) goto L5;
        return this;
    L5:
        if (r5 != r6) goto L7;
        return this;
    L7:
        int r0 = -1;
        if (r5 != null) goto L12;
        this.a = -1;
        return this;
    L12:
        if (r6 != null) goto L16;
        this.a = 1;
        return this;
    L16:
        if (r5.length != r6.length) goto L18;
        int r1 = 0;
    L25:
        if (r1 >= r5.length) goto L29;
        if (this.a != 0) goto L29;
        j(r5[r1], r6[r1]);
        r1 = r1 + 1;
    L29:
        return this;
    L18:
        if (r5.length < r6.length) goto L21;
        r0 = 1;
    L21:
        this.a = r0;
        return this;
    }

    public int t() {
        return this.a;
    }
}
