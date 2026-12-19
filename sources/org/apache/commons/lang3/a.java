package org.apache.commons.lang3;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    public static final Object[] a = null;
    public static final Class<?>[] b = null;
    public static final String[] c = null;
    public static final long[] d = null;
    public static final Long[] e = null;
    public static final int[] f = null;
    public static final Integer[] g = null;
    public static final short[] h = null;
    public static final Short[] i = null;
    public static final byte[] j = null;
    public static final Byte[] k = null;
    public static final double[] l = null;
    public static final Double[] m = null;
    public static final float[] n = null;
    public static final Float[] o = null;
    public static final boolean[] p = null;
    public static final Boolean[] q = null;
    public static final char[] r = null;
    public static final Character[] s = null;

    static {
        a = new Object[0];
        b = new Class[0];
        c = new String[0];
        d = new long[0];
        e = new Long[0];
        f = new int[0];
        g = new Integer[0];
        h = new short[0];
        i = new Short[0];
        j = new byte[0];
        k = new Byte[0];
        l = new double[0];
        m = new Double[0];
        n = new float[0];
        o = new Float[0];
        p = new boolean[0];
        q = new Boolean[0];
        r = new char[0];
        s = new Character[0];
    }

    public static <T> T[] a(T[] r1, T r2) {
        if (r1 == null) goto L4;
        Class<?> r0 = r1.getClass();
    L6:
        T[] r3 = (T[]) ((Object[]) b(r1, r0));
        r3[r3.length - 1] = r2;
        return r3;
    L4:
        if (r2 == null) goto L9;
        r0 = r2.getClass();
        goto L6
    L9:
        throw new IllegalArgumentException("Arguments cannot both be null");
    }

    private static Object b(Object r2, Class<?> r3) {
        if (r2 == null) goto L6;
        int r4 = Array.getLength(r2);
        Object r0 = Array.newInstance(r2.getClass().getComponentType(), r4 + 1);
        System.arraycopy(r2, 0, r0, 0, r4);
        return r0;
    L6:
        return Array.newInstance(r3, 1);
    }

    public static Boolean[] c(boolean[] r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if (r3.length == 0) goto L8;
        Boolean[] r0 = new Boolean[r3.length];
        int r1 = 0;
    L11:
        if (r1 >= r3.length) goto L17;
        if (r3[r1] == false) goto L15;
        Boolean r2 = Boolean.TRUE;
    L16:
        r0[r1] = r2;
        r1 = r1 + 1;
        goto L11
    L15:
        r2 = Boolean.FALSE;
        goto L16
    L17:
        return r0;
    L8:
        return q;
    }

    public static Byte[] d(byte[] r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if (r3.length == 0) goto L8;
        Byte[] r0 = new Byte[r3.length];
        int r1 = 0;
    L11:
        if (r1 >= r3.length) goto L13;
        r0[r1] = Byte.valueOf(r3[r1]);
        r1 = r1 + 1;
        goto L11
    L13:
        return r0;
    L8:
        return k;
    }

    public static Character[] e(char[] r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if (r3.length == 0) goto L8;
        Character[] r0 = new Character[r3.length];
        int r1 = 0;
    L11:
        if (r1 >= r3.length) goto L13;
        r0[r1] = Character.valueOf(r3[r1]);
        r1 = r1 + 1;
        goto L11
    L13:
        return r0;
    L8:
        return s;
    }

    public static Double[] f(double[] r4) {
        if (r4 != null) goto L6;
        return null;
    L6:
        if (r4.length == 0) goto L8;
        Double[] r0 = new Double[r4.length];
        int r1 = 0;
    L11:
        if (r1 >= r4.length) goto L13;
        r0[r1] = Double.valueOf(r4[r1]);
        r1 = r1 + 1;
        goto L11
    L13:
        return r0;
    L8:
        return m;
    }

    public static Float[] g(float[] r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if (r3.length == 0) goto L8;
        Float[] r0 = new Float[r3.length];
        int r1 = 0;
    L11:
        if (r1 >= r3.length) goto L13;
        r0[r1] = Float.valueOf(r3[r1]);
        r1 = r1 + 1;
        goto L11
    L13:
        return r0;
    L8:
        return o;
    }

    public static Integer[] h(int[] r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if (r3.length == 0) goto L8;
        Integer[] r0 = new Integer[r3.length];
        int r1 = 0;
    L11:
        if (r1 >= r3.length) goto L13;
        r0[r1] = Integer.valueOf(r3[r1]);
        r1 = r1 + 1;
        goto L11
    L13:
        return r0;
    L8:
        return g;
    }

    public static Long[] i(long[] r4) {
        if (r4 != null) goto L6;
        return null;
    L6:
        if (r4.length == 0) goto L8;
        Long[] r0 = new Long[r4.length];
        int r1 = 0;
    L11:
        if (r1 >= r4.length) goto L13;
        r0[r1] = Long.valueOf(r4[r1]);
        r1 = r1 + 1;
        goto L11
    L13:
        return r0;
    L8:
        return e;
    }

    public static Short[] j(short[] r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if (r3.length == 0) goto L8;
        Short[] r0 = new Short[r3.length];
        int r1 = 0;
    L11:
        if (r1 >= r3.length) goto L13;
        r0[r1] = Short.valueOf(r3[r1]);
        r1 = r1 + 1;
        goto L11
    L13:
        return r0;
    L8:
        return i;
    }
}
