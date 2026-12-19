package com.tradplus.ads.common;

/* JADX INFO: loaded from: classes4.dex */
public final enum CreativeOrientation extends Enum<CreativeOrientation> {
    private static final /* synthetic */ CreativeOrientation[] $VALUES = null;
    public static final CreativeOrientation DEVICE = null;
    public static final CreativeOrientation LANDSCAPE = null;
    public static final CreativeOrientation PORTRAIT = null;
    public static final CreativeOrientation UNDEFINED = null;

    private static /* synthetic */ CreativeOrientation[] $values() {
        return new CreativeOrientation[]{PORTRAIT, LANDSCAPE, DEVICE, UNDEFINED};
    }

    static {
        PORTRAIT = new CreativeOrientation("PORTRAIT", 0);
        LANDSCAPE = new CreativeOrientation("LANDSCAPE", 1);
        DEVICE = new CreativeOrientation("DEVICE", 2);
        UNDEFINED = new CreativeOrientation("UNDEFINED", 3);
        $VALUES = $values();
    }

    private CreativeOrientation(String r1, int r2) {
        super(r1, r2);
    }

    public static CreativeOrientation fromHeader(String r1) {
        if ("l".equalsIgnoreCase(r1) == false) goto L7;
        return LANDSCAPE;
    L7:
        if ("p".equalsIgnoreCase(r1) == false) goto L11;
        return PORTRAIT;
    L11:
        return DEVICE;
    }

    public static CreativeOrientation valueOf(String r1) {
        return (CreativeOrientation) Enum.valueOf(CreativeOrientation.class, r1);
    }

    public static CreativeOrientation[] values() {
        return (CreativeOrientation[]) $VALUES.clone();
    }
}
