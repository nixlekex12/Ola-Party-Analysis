package com.tp.adx.sdk.util;

/* JADX INFO: loaded from: classes4.dex */
public final enum CreativeOrientation extends Enum<CreativeOrientation> {
    public static final CreativeOrientation DEVICE = null;
    public static final CreativeOrientation LANDSCAPE = null;
    public static final CreativeOrientation PORTRAIT = null;
    public static final CreativeOrientation UNDEFINED = null;
    public static final /* synthetic */ CreativeOrientation[] a = null;

    static {
        CreativeOrientation r0 = new CreativeOrientation("PORTRAIT", 0);
        PORTRAIT = r0;
        CreativeOrientation r1 = new CreativeOrientation("LANDSCAPE", 1);
        LANDSCAPE = r1;
        CreativeOrientation r3 = new CreativeOrientation("DEVICE", 2);
        DEVICE = r3;
        CreativeOrientation r5 = new CreativeOrientation("UNDEFINED", 3);
        UNDEFINED = r5;
        a = new CreativeOrientation[]{r0, r1, r3, r5};
    }

    public CreativeOrientation(String r1, int r2) {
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
        return (CreativeOrientation[]) a.clone();
    }
}
