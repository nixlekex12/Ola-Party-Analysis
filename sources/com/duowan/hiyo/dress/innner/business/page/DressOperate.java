package com.duowan.hiyo.dress.innner.business.page;

/* JADX INFO: loaded from: classes2.dex */
public final enum DressOperate extends Enum<DressOperate> {
    private static final /* synthetic */ DressOperate[] $VALUES = null;
    public static final DressOperate BACK = null;
    public static final DressOperate BUY_SUCCESS_TAKEOFF_CANCEL = null;
    public static final DressOperate CHANGE_GENDER = null;
    public static final DressOperate RECOVER = null;
    public static final DressOperate RESET_LAST_SAVE = null;
    public static final DressOperate RESET_ORIGIN = null;
    public static final DressOperate SAVE = null;
    public static final DressOperate SAVE_FAIL_TAKEOFF = null;
    public static final DressOperate TAKE_OFF = null;
    public static final DressOperate WEAR = null;

    private static final /* synthetic */ DressOperate[] $values() {
        return new DressOperate[]{WEAR, TAKE_OFF, BACK, RECOVER, SAVE, CHANGE_GENDER, RESET_ORIGIN, RESET_LAST_SAVE, SAVE_FAIL_TAKEOFF, BUY_SUCCESS_TAKEOFF_CANCEL};
    }

    static {
        WEAR = new DressOperate("WEAR", 0);
        TAKE_OFF = new DressOperate("TAKE_OFF", 1);
        BACK = new DressOperate("BACK", 2);
        RECOVER = new DressOperate("RECOVER", 3);
        SAVE = new DressOperate("SAVE", 4);
        CHANGE_GENDER = new DressOperate("CHANGE_GENDER", 5);
        RESET_ORIGIN = new DressOperate("RESET_ORIGIN", 6);
        RESET_LAST_SAVE = new DressOperate("RESET_LAST_SAVE", 7);
        SAVE_FAIL_TAKEOFF = new DressOperate("SAVE_FAIL_TAKEOFF", 8);
        BUY_SUCCESS_TAKEOFF_CANCEL = new DressOperate("BUY_SUCCESS_TAKEOFF_CANCEL", 9);
        $VALUES = $values();
    }

    private DressOperate(String r1, int r2) {
        super(r1, r2);
    }

    public static DressOperate valueOf(String r1) {
        return (DressOperate) Enum.valueOf(DressOperate.class, r1);
    }

    public static DressOperate[] values() {
        return (DressOperate[]) $VALUES.clone();
    }
}
