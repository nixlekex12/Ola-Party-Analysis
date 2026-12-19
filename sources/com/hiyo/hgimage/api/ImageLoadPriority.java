package com.hiyo.hgimage.api;

/* JADX INFO: loaded from: classes.dex */
public final enum ImageLoadPriority extends Enum<ImageLoadPriority> {
    private static final /* synthetic */ ImageLoadPriority[] $VALUES = null;
    public static final ImageLoadPriority HIGH = null;
    public static final ImageLoadPriority IMMEDIATE = null;
    public static final ImageLoadPriority LOW = null;
    public static final ImageLoadPriority NORMAL = null;

    private static final /* synthetic */ ImageLoadPriority[] $values() {
        return new ImageLoadPriority[]{IMMEDIATE, HIGH, NORMAL, LOW};
    }

    static {
        IMMEDIATE = new ImageLoadPriority("IMMEDIATE", 0);
        HIGH = new ImageLoadPriority("HIGH", 1);
        NORMAL = new ImageLoadPriority("NORMAL", 2);
        LOW = new ImageLoadPriority("LOW", 3);
        $VALUES = $values();
    }

    private ImageLoadPriority(String r1, int r2) {
        super(r1, r2);
    }

    public static ImageLoadPriority valueOf(String r1) {
        return (ImageLoadPriority) Enum.valueOf(ImageLoadPriority.class, r1);
    }

    public static ImageLoadPriority[] values() {
        return (ImageLoadPriority[]) $VALUES.clone();
    }
}
