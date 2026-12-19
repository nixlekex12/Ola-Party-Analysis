package com.chinanetcenter.wcs.android.entity;

/* JADX INFO: loaded from: classes2.dex */
public final enum ImageMode extends Enum<ImageMode> {
    private static final /* synthetic */ ImageMode[] $VALUES = null;
    public static final ImageMode MODE1 = null;
    public static final ImageMode MODE2 = null;
    public static final ImageMode MODE3 = null;
    private String value;

    static {
        ImageMode r0 = new ImageMode("MODE1", 0, "1");
        MODE1 = r0;
        ImageMode r1 = new ImageMode("MODE2", 1, "2");
        MODE2 = r1;
        ImageMode r3 = new ImageMode("MODE3", 2, "3");
        MODE3 = r3;
        $VALUES = new ImageMode[]{r0, r1, r3};
    }

    private ImageMode(String r1, int r2, String r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ImageMode valueOf(String r1) {
        return (ImageMode) Enum.valueOf(ImageMode.class, r1);
    }

    public static ImageMode[] values() {
        return (ImageMode[]) $VALUES.clone();
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String r1) {
        this.value = r1;
    }
}
