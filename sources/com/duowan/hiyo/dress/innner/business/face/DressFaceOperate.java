package com.duowan.hiyo.dress.innner.business.face;

/* JADX INFO: loaded from: classes2.dex */
public final enum DressFaceOperate extends Enum<DressFaceOperate> {
    private static final /* synthetic */ DressFaceOperate[] $VALUES = null;
    public static final DressFaceOperate BACK = null;
    public static final DressFaceOperate NONE = null;
    public static final DressFaceOperate RECOVER = null;
    public static final DressFaceOperate RESET_LAST_SAVE = null;
    public static final DressFaceOperate RESET_ORIGIN = null;

    private static final /* synthetic */ DressFaceOperate[] $values() {
        return new DressFaceOperate[]{NONE, BACK, RECOVER, RESET_LAST_SAVE, RESET_ORIGIN};
    }

    static {
        NONE = new DressFaceOperate("NONE", 0);
        BACK = new DressFaceOperate("BACK", 1);
        RECOVER = new DressFaceOperate("RECOVER", 2);
        RESET_LAST_SAVE = new DressFaceOperate("RESET_LAST_SAVE", 3);
        RESET_ORIGIN = new DressFaceOperate("RESET_ORIGIN", 4);
        $VALUES = $values();
    }

    private DressFaceOperate(String r1, int r2) {
        super(r1, r2);
    }

    public static DressFaceOperate valueOf(String r1) {
        return (DressFaceOperate) Enum.valueOf(DressFaceOperate.class, r1);
    }

    public static DressFaceOperate[] values() {
        return (DressFaceOperate[]) $VALUES.clone();
    }
}
