package com.yy.mediaframework.filters;

/* JADX INFO: loaded from: classes8.dex */
public final enum LiveSessionType extends Enum<LiveSessionType> {
    private static final /* synthetic */ LiveSessionType[] $VALUES = null;
    public static final LiveSessionType LIVE_MODE_DUALCAMERA = null;
    public static final LiveSessionType LIVE_MODE_EXTERNAL = null;
    public static final LiveSessionType LIVE_MODE_NORMAL = null;
    public static final LiveSessionType LIVE_MODE_PALETTE4 = null;
    public static final LiveSessionType LIVE_MODE_PERIPHERALS = null;
    public static final LiveSessionType LIVE_MODE_SCREEN_RECORD = null;

    static {
        LiveSessionType r0 = new LiveSessionType("LIVE_MODE_NORMAL", 0);
        LIVE_MODE_NORMAL = r0;
        LiveSessionType r1 = new LiveSessionType("LIVE_MODE_SCREEN_RECORD", 1);
        LIVE_MODE_SCREEN_RECORD = r1;
        LiveSessionType r3 = new LiveSessionType("LIVE_MODE_DUALCAMERA", 2);
        LIVE_MODE_DUALCAMERA = r3;
        LiveSessionType r5 = new LiveSessionType("LIVE_MODE_PERIPHERALS", 3);
        LIVE_MODE_PERIPHERALS = r5;
        LiveSessionType r7 = new LiveSessionType("LIVE_MODE_PALETTE4", 4);
        LIVE_MODE_PALETTE4 = r7;
        LiveSessionType r9 = new LiveSessionType("LIVE_MODE_EXTERNAL", 5);
        LIVE_MODE_EXTERNAL = r9;
        $VALUES = new LiveSessionType[]{r0, r1, r3, r5, r7, r9};
    }

    private LiveSessionType(String r1, int r2) {
        super(r1, r2);
    }

    public static LiveSessionType valueOf(String r1) {
        return (LiveSessionType) Enum.valueOf(LiveSessionType.class, r1);
    }

    public static LiveSessionType[] values() {
        return (LiveSessionType[]) $VALUES.clone();
    }
}
