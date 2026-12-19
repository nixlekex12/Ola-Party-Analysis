package com.yy.appbase.ui.dialog;

/* JADX INFO: loaded from: classes5.dex */
public final enum GenderDialogType extends Enum<GenderDialogType> {
    private static final /* synthetic */ GenderDialogType[] $VALUES = null;
    public static final GenderDialogType ABTEST_TYPE = null;
    public static final GenderDialogType CLICK_ENTRANCE_TYPE = null;
    public static final GenderDialogType GENDER_TYPE = null;
    public static final GenderDialogType NULL_TYPE = null;
    public static final GenderDialogType PARTY_TYPE = null;

    private static final /* synthetic */ GenderDialogType[] $values() {
        return new GenderDialogType[]{NULL_TYPE, GENDER_TYPE, ABTEST_TYPE, CLICK_ENTRANCE_TYPE, PARTY_TYPE};
    }

    static {
        NULL_TYPE = new GenderDialogType("NULL_TYPE", 0);
        GENDER_TYPE = new GenderDialogType("GENDER_TYPE", 1);
        ABTEST_TYPE = new GenderDialogType("ABTEST_TYPE", 2);
        CLICK_ENTRANCE_TYPE = new GenderDialogType("CLICK_ENTRANCE_TYPE", 3);
        PARTY_TYPE = new GenderDialogType("PARTY_TYPE", 4);
        $VALUES = $values();
    }

    private GenderDialogType(String r1, int r2) {
        super(r1, r2);
    }

    public static GenderDialogType valueOf(String r1) {
        return (GenderDialogType) Enum.valueOf(GenderDialogType.class, r1);
    }

    public static GenderDialogType[] values() {
        return (GenderDialogType[]) $VALUES.clone();
    }
}
