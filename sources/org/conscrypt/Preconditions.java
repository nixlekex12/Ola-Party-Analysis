package org.conscrypt;

/* JADX INFO: loaded from: classes12.dex */
final class Preconditions {
    private Preconditions() {
    }

    private static String badPositionIndex(int r4, int r5, String r6) {
        if (r4 < 0) goto L5;
        if (r5 < 0) goto L10;
        return String.format("%s (%s) must not be greater than size (%s)", new Object[]{r6, Integer.valueOf(r4), Integer.valueOf(r5)});
    L10:
        throw new IllegalArgumentException("negative size: " + r5);
    L5:
        return String.format("%s (%s) must not be negative", new Object[]{r6, Integer.valueOf(r4)});
    }

    private static String badPositionIndexes(int r1, int r2, int r3) {
        if (r1 < 0) goto L13;
        if (r1 > r3) goto L13;
        if (r2 < 0) goto L11;
        if (r2 > r3) goto L11;
        return String.format("end index (%s) must not be less than start index (%s)", new Object[]{Integer.valueOf(r2), Integer.valueOf(r1)});
    L11:
        return badPositionIndex(r2, r3, "end index");
    L13:
        return badPositionIndex(r1, r3, "start index");
    }

    static void checkArgument(boolean r0, String r1) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(r1);
    }

    static void checkArgument(boolean r2, String r3, Object r4) {
        if (r2 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(String.format(r3, new Object[]{r4}));
    }

    static <T> T checkNotNull(T r0, String r1) {
        if (r0 == null) goto L5;
        return r0;
    L5:
        throw new NullPointerException(r1);
    }

    static void checkPositionIndexes(int r1, int r2, int r3) {
        if (r1 < 0) goto L7;
        if (r2 < r1) goto L7;
        if (r2 > r3) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(badPositionIndexes(r1, r2, r3));
    }
}
