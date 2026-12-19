package com.yy.hiyo.wallet.base.floatplay;

/* JADX INFO: loaded from: classes9.dex */
public final enum FromSource extends Enum<FromSource> {
    private static final /* synthetic */ FromSource[] $VALUES = null;
    public static final FromSource ACT_PANEL = null;
    public static final FromSource CHALLENGE_TAB = null;
    public static final FromSource H5_URL = null;
    public static final FromSource NONE = null;
    public static final FromSource OFFICEAL = null;

    private static final /* synthetic */ FromSource[] $values() {
        return new FromSource[]{NONE, OFFICEAL, CHALLENGE_TAB, H5_URL, ACT_PANEL};
    }

    static {
        NONE = new FromSource("NONE", 0);
        OFFICEAL = new FromSource("OFFICEAL", 1);
        CHALLENGE_TAB = new FromSource("CHALLENGE_TAB", 2);
        H5_URL = new FromSource("H5_URL", 3);
        ACT_PANEL = new FromSource("ACT_PANEL", 4);
        $VALUES = $values();
    }

    private FromSource(String r1, int r2) {
        super(r1, r2);
    }

    public static FromSource valueOf(String r1) {
        return (FromSource) Enum.valueOf(FromSource.class, r1);
    }

    public static FromSource[] values() {
        return (FromSource[]) $VALUES.clone();
    }
}
