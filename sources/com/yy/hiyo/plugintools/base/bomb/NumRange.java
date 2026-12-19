package com.yy.hiyo.plugintools.base.bomb;

/* JADX INFO: loaded from: classes9.dex */
public final enum NumRange extends Enum<NumRange> {
    private static final /* synthetic */ NumRange[] $VALUES = null;
    public static final NumRange INDEX0 = null;
    public static final NumRange INDEX1 = null;
    public static final NumRange INDEX2 = null;
    private final int value;

    private static final /* synthetic */ NumRange[] $values() {
        return new NumRange[]{INDEX0, INDEX1, INDEX2};
    }

    static {
        INDEX0 = new NumRange("INDEX0", 0, 0);
        INDEX1 = new NumRange("INDEX1", 1, 1);
        INDEX2 = new NumRange("INDEX2", 2, 2);
        $VALUES = $values();
    }

    private NumRange(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static NumRange valueOf(String r1) {
        return (NumRange) Enum.valueOf(NumRange.class, r1);
    }

    public static NumRange[] values() {
        return (NumRange[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
