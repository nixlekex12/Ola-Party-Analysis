package androidx.core.content.res;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes.dex */
final class f {
    public static int[] a(int[] r2, int r3, int r4) {
        if ((r3 + 1) <= r2.length) goto L5;
        int[] r0 = new int[c(r3)];
        System.arraycopy(r2, 0, r0, 0, r3);
        r2 = r0;
    L5:
        r2[r3] = r4;
        return r2;
    }

    public static <T> T[] b(T[] r2, int r3, T r4) {
        if ((r3 + 1) <= r2.length) goto L5;
        Object[] r0 = (Object[]) Array.newInstance(r2.getClass().getComponentType(), c(r3));
        System.arraycopy(r2, 0, r0, 0, r3);
        r2 = (T[]) r0;
    L5:
        r2[r3] = r4;
        return r2;
    }

    public static int c(int r1) {
        if (r1 > 4) goto L6;
        return 8;
    L6:
        return r1 * 2;
    }
}
