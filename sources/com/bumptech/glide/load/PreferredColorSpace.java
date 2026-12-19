package com.bumptech.glide.load;

/* JADX INFO: loaded from: classes.dex */
public final enum PreferredColorSpace extends Enum<PreferredColorSpace> {
    private static final /* synthetic */ PreferredColorSpace[] $VALUES = null;
    public static final PreferredColorSpace DISPLAY_P3 = null;
    public static final PreferredColorSpace SRGB = null;

    static {
        PreferredColorSpace r0 = new PreferredColorSpace("SRGB", 0);
        SRGB = r0;
        PreferredColorSpace r1 = new PreferredColorSpace("DISPLAY_P3", 1);
        DISPLAY_P3 = r1;
        $VALUES = new PreferredColorSpace[]{r0, r1};
    }

    private PreferredColorSpace(String r1, int r2) {
        super(r1, r2);
    }

    public static PreferredColorSpace valueOf(String r1) {
        return (PreferredColorSpace) Enum.valueOf(PreferredColorSpace.class, r1);
    }

    public static PreferredColorSpace[] values() {
        return (PreferredColorSpace[]) $VALUES.clone();
    }
}
