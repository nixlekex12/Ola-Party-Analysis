package com.yy.appbase.ui.dialog;

/* JADX INFO: loaded from: classes5.dex */
public final enum Gender extends Enum<Gender> {
    private static final /* synthetic */ Gender[] $VALUES = null;
    public static final Gender FEMALE = null;
    public static final Gender MALE = null;
    public static final Gender NONE = null;

    private static final /* synthetic */ Gender[] $values() {
        return new Gender[]{NONE, MALE, FEMALE};
    }

    static {
        NONE = new Gender("NONE", 0);
        MALE = new Gender("MALE", 1);
        FEMALE = new Gender("FEMALE", 2);
        $VALUES = $values();
    }

    private Gender(String r1, int r2) {
        super(r1, r2);
    }

    public static Gender valueOf(String r1) {
        return (Gender) Enum.valueOf(Gender.class, r1);
    }

    public static Gender[] values() {
        return (Gender[]) $VALUES.clone();
    }
}
