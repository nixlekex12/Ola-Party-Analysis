package com.bumptech.glide.load;

/* JADX INFO: loaded from: classes.dex */
public final enum DecodeFormat extends Enum<DecodeFormat> {
    private static final /* synthetic */ DecodeFormat[] $VALUES = null;
    public static final DecodeFormat DEFAULT = null;
    public static final DecodeFormat PREFER_ARGB_8888 = null;
    public static final DecodeFormat PREFER_RGB_565 = null;

    static {
        DecodeFormat r0 = new DecodeFormat("PREFER_ARGB_8888", 0);
        PREFER_ARGB_8888 = r0;
        DecodeFormat r1 = new DecodeFormat("PREFER_RGB_565", 1);
        PREFER_RGB_565 = r1;
        $VALUES = new DecodeFormat[]{r0, r1};
        DEFAULT = r0;
    }

    private DecodeFormat(String r1, int r2) {
        super(r1, r2);
    }

    public static DecodeFormat valueOf(String r1) {
        return (DecodeFormat) Enum.valueOf(DecodeFormat.class, r1);
    }

    public static DecodeFormat[] values() {
        return (DecodeFormat[]) $VALUES.clone();
    }
}
