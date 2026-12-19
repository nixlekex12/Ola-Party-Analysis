package org.conscrypt;

/* JADX INFO: loaded from: classes12.dex */
final class ArrayUtils {
    private ArrayUtils() {
    }

    static void checkOffsetAndCount(int r3, int r4, int r5) {
        if ((r4 | r5) < 0) goto L9;
        if (r4 > r3) goto L9;
        if ((r3 - r4) < r5) goto L9;
        return;
    L9:
        throw new ArrayIndexOutOfBoundsException("length=" + r3 + "; regionStart=" + r4 + "; regionLength=" + r5);
    }
}
