package com.yy.hiyo.user.base.profilecard;

/* JADX INFO: loaded from: classes9.dex */
public final enum OpenProfileFrom extends Enum<OpenProfileFrom> {
    private static final /* synthetic */ OpenProfileFrom[] $VALUES = null;
    public static final OpenProfileFrom FROM_INVITE = null;
    public static final OpenProfileFrom FROM_LINK_MIC = null;
    public static final OpenProfileFrom FROM_LUNMIC_ANCHOR = null;
    public static final OpenProfileFrom FROM_MICUP = null;
    public static final OpenProfileFrom FROM_ONLINE = null;
    public static final OpenProfileFrom FROM_OTHER = null;
    public static final OpenProfileFrom FROM_PARTY_ONLINE = null;
    public static final OpenProfileFrom FROM_PUBLICSCREEN = null;
    public static final OpenProfileFrom FROM_SEAT = null;
    private int value;

    static {
        OpenProfileFrom r0 = new OpenProfileFrom("FROM_OTHER", 0, 0);
        FROM_OTHER = r0;
        OpenProfileFrom r1 = new OpenProfileFrom("FROM_SEAT", 1, 1);
        FROM_SEAT = r1;
        OpenProfileFrom r3 = new OpenProfileFrom("FROM_MICUP", 2, 2);
        FROM_MICUP = r3;
        OpenProfileFrom r5 = new OpenProfileFrom("FROM_ONLINE", 3, 3);
        FROM_ONLINE = r5;
        OpenProfileFrom r7 = new OpenProfileFrom("FROM_PUBLICSCREEN", 4, 4);
        FROM_PUBLICSCREEN = r7;
        OpenProfileFrom r9 = new OpenProfileFrom("FROM_PARTY_ONLINE", 5, 5);
        FROM_PARTY_ONLINE = r9;
        OpenProfileFrom r11 = new OpenProfileFrom("FROM_INVITE", 6, 6);
        FROM_INVITE = r11;
        OpenProfileFrom r13 = new OpenProfileFrom("FROM_LINK_MIC", 7, 7);
        FROM_LINK_MIC = r13;
        OpenProfileFrom r15 = new OpenProfileFrom("FROM_LUNMIC_ANCHOR", 8, 8);
        FROM_LUNMIC_ANCHOR = r15;
        $VALUES = new OpenProfileFrom[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
    }

    private OpenProfileFrom(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static OpenProfileFrom of(int r0) {
        switch(r0) {
            case 1: goto L18;
            case 2: goto L16;
            case 3: goto L14;
            case 4: goto L12;
            case 5: goto L10;
            case 6: goto L8;
            case 7: goto L6;
            default: goto L4;
        };
    L4:
        return FROM_OTHER;
    L6:
        return FROM_LUNMIC_ANCHOR;
    L8:
        return FROM_LINK_MIC;
    L10:
        return FROM_PARTY_ONLINE;
    L12:
        return FROM_PUBLICSCREEN;
    L14:
        return FROM_ONLINE;
    L16:
        return FROM_MICUP;
    L18:
        return FROM_SEAT;
    }

    public static OpenProfileFrom valueOf(String r1) {
        return (OpenProfileFrom) Enum.valueOf(OpenProfileFrom.class, r1);
    }

    public static OpenProfileFrom[] values() {
        return (OpenProfileFrom[]) $VALUES.clone();
    }

    public int getValue() {
        return this.value;
    }
}
