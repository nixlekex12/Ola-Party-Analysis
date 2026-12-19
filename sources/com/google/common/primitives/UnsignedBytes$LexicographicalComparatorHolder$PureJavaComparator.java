package com.google.common.primitives;

import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
final enum UnsignedBytes$LexicographicalComparatorHolder$PureJavaComparator extends Enum<UnsignedBytes$LexicographicalComparatorHolder$PureJavaComparator> implements Comparator<byte[]> {
    private static final /* synthetic */ UnsignedBytes$LexicographicalComparatorHolder$PureJavaComparator[] $VALUES = null;
    public static final UnsignedBytes$LexicographicalComparatorHolder$PureJavaComparator INSTANCE = null;

    private static /* synthetic */ UnsignedBytes$LexicographicalComparatorHolder$PureJavaComparator[] $values() {
        return new UnsignedBytes$LexicographicalComparatorHolder$PureJavaComparator[]{INSTANCE};
    }

    static {
        INSTANCE = new UnsignedBytes$LexicographicalComparatorHolder$PureJavaComparator("INSTANCE", 0);
        $VALUES = $values();
    }

    private UnsignedBytes$LexicographicalComparatorHolder$PureJavaComparator(String r1, int r2) {
        super(r1, r2);
    }

    public static UnsignedBytes$LexicographicalComparatorHolder$PureJavaComparator valueOf(String r1) {
        return (UnsignedBytes$LexicographicalComparatorHolder$PureJavaComparator) Enum.valueOf(UnsignedBytes$LexicographicalComparatorHolder$PureJavaComparator.class, r1);
    }

    public static UnsignedBytes$LexicographicalComparatorHolder$PureJavaComparator[] values() {
        return (UnsignedBytes$LexicographicalComparatorHolder$PureJavaComparator[]) $VALUES.clone();
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(byte[] r1, byte[] r2) {
        return compare2(r1, r2);
    }

    /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
    public int compare2(byte[] r5, byte[] r6) {
        int r0 = Math.min(r5.length, r6.length);
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L9;
        int r2 = f.b(r5[r1], r6[r1]);
        if (r2 != 0) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return r2;
    L9:
        return r5.length - r6.length;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "UnsignedBytes.lexicographicalComparator() (pure Java version)";
    }
}
