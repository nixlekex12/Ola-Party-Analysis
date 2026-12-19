package com.vk.sdk.api;

/* JADX INFO: loaded from: classes4.dex */
final enum VKApiConst$VKProgressType extends Enum<VKApiConst$VKProgressType> {
    private static final /* synthetic */ VKApiConst$VKProgressType[] $VALUES = null;
    public static final VKApiConst$VKProgressType VKProgressTypeDownload = null;
    public static final VKApiConst$VKProgressType VKProgressTypeUpload = null;

    static {
        VKApiConst$VKProgressType r0 = new VKApiConst$VKProgressType("VKProgressTypeUpload", 0);
        VKProgressTypeUpload = r0;
        VKApiConst$VKProgressType r1 = new VKApiConst$VKProgressType("VKProgressTypeDownload", 1);
        VKProgressTypeDownload = r1;
        $VALUES = new VKApiConst$VKProgressType[]{r0, r1};
    }

    private VKApiConst$VKProgressType(String r1, int r2) {
        super(r1, r2);
    }

    public static VKApiConst$VKProgressType valueOf(String r1) {
        return (VKApiConst$VKProgressType) Enum.valueOf(VKApiConst$VKProgressType.class, r1);
    }

    public static VKApiConst$VKProgressType[] values() {
        return (VKApiConst$VKProgressType[]) $VALUES.clone();
    }
}
