package com.snapchat.kit.sdk.creative.api;

/* JADX INFO: loaded from: classes4.dex */
public final enum SnapCreativeKitSendError extends Enum<SnapCreativeKitSendError> {
    private static final /* synthetic */ SnapCreativeKitSendError[] $VALUES = null;
    public static final SnapCreativeKitSendError GENERIC_ERROR = null;
    public static final SnapCreativeKitSendError SNAPCHAT_CANNOT_SHARE_CONTENT = null;
    public static final SnapCreativeKitSendError SNAPCHAT_NOT_INSTALLED = null;
    private int mCode;

    static {
        SnapCreativeKitSendError r0 = new SnapCreativeKitSendError("GENERIC_ERROR", 0, 1);
        GENERIC_ERROR = r0;
        SnapCreativeKitSendError r1 = new SnapCreativeKitSendError("SNAPCHAT_NOT_INSTALLED", 1, 2);
        SNAPCHAT_NOT_INSTALLED = r1;
        SnapCreativeKitSendError r4 = new SnapCreativeKitSendError("SNAPCHAT_CANNOT_SHARE_CONTENT", 2, 3);
        SNAPCHAT_CANNOT_SHARE_CONTENT = r4;
        $VALUES = new SnapCreativeKitSendError[]{r0, r1, r4};
    }

    private SnapCreativeKitSendError(String r1, int r2, int r3) {
        super(r1, r2);
        this.mCode = r3;
    }

    public static SnapCreativeKitSendError valueOf(String r1) {
        return (SnapCreativeKitSendError) Enum.valueOf(SnapCreativeKitSendError.class, r1);
    }

    public static SnapCreativeKitSendError[] values() {
        return (SnapCreativeKitSendError[]) $VALUES.clone();
    }
}
