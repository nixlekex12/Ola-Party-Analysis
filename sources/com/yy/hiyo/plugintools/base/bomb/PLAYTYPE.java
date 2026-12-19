package com.yy.hiyo.plugintools.base.bomb;

/* JADX INFO: loaded from: classes9.dex */
public final enum PLAYTYPE extends Enum<PLAYTYPE> {
    private static final /* synthetic */ PLAYTYPE[] $VALUES = null;
    public static final PLAYTYPE NUM = null;
    public static final PLAYTYPE WORD = null;
    private final int value;

    private static final /* synthetic */ PLAYTYPE[] $values() {
        return new PLAYTYPE[]{NUM, WORD};
    }

    static {
        NUM = new PLAYTYPE("NUM", 0, 1);
        WORD = new PLAYTYPE("WORD", 1, 2);
        $VALUES = $values();
    }

    private PLAYTYPE(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PLAYTYPE valueOf(String r1) {
        return (PLAYTYPE) Enum.valueOf(PLAYTYPE.class, r1);
    }

    public static PLAYTYPE[] values() {
        return (PLAYTYPE[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
