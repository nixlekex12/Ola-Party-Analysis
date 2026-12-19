package com.iab.omid.library.bytedance2.adsession;

/* JADX INFO: loaded from: classes4.dex */
public final enum FriendlyObstructionPurpose extends Enum<FriendlyObstructionPurpose> {
    private static final /* synthetic */ FriendlyObstructionPurpose[] $VALUES = null;
    public static final FriendlyObstructionPurpose CLOSE_AD = null;
    public static final FriendlyObstructionPurpose NOT_VISIBLE = null;
    public static final FriendlyObstructionPurpose OTHER = null;
    public static final FriendlyObstructionPurpose VIDEO_CONTROLS = null;

    static {
        FriendlyObstructionPurpose r0 = new FriendlyObstructionPurpose("VIDEO_CONTROLS", 0);
        VIDEO_CONTROLS = r0;
        FriendlyObstructionPurpose r1 = new FriendlyObstructionPurpose("CLOSE_AD", 1);
        CLOSE_AD = r1;
        FriendlyObstructionPurpose r3 = new FriendlyObstructionPurpose("NOT_VISIBLE", 2);
        NOT_VISIBLE = r3;
        FriendlyObstructionPurpose r5 = new FriendlyObstructionPurpose("OTHER", 3);
        OTHER = r5;
        $VALUES = new FriendlyObstructionPurpose[]{r0, r1, r3, r5};
    }

    private FriendlyObstructionPurpose(String r1, int r2) {
        super(r1, r2);
    }

    public static FriendlyObstructionPurpose valueOf(String r1) {
        return (FriendlyObstructionPurpose) Enum.valueOf(FriendlyObstructionPurpose.class, r1);
    }

    public static FriendlyObstructionPurpose[] values() {
        return (FriendlyObstructionPurpose[]) $VALUES.clone();
    }
}
