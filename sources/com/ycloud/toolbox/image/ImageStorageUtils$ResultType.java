package com.ycloud.toolbox.image;

/* JADX INFO: loaded from: classes5.dex */
public final enum ImageStorageUtils$ResultType extends Enum<ImageStorageUtils$ResultType> {
    private static final /* synthetic */ ImageStorageUtils$ResultType[] $VALUES = null;
    public static final ImageStorageUtils$ResultType RESULT_FAILED = null;
    public static final ImageStorageUtils$ResultType RESULT_SUCCESS = null;

    static {
        ImageStorageUtils$ResultType r0 = new ImageStorageUtils$ResultType("RESULT_SUCCESS", 0);
        RESULT_SUCCESS = r0;
        ImageStorageUtils$ResultType r1 = new ImageStorageUtils$ResultType("RESULT_FAILED", 1);
        RESULT_FAILED = r1;
        $VALUES = new ImageStorageUtils$ResultType[]{r0, r1};
    }

    private ImageStorageUtils$ResultType(String r1, int r2) {
        super(r1, r2);
    }

    public static ImageStorageUtils$ResultType valueOf(String r1) {
        return (ImageStorageUtils$ResultType) Enum.valueOf(ImageStorageUtils$ResultType.class, r1);
    }

    public static ImageStorageUtils$ResultType[] values() {
        return (ImageStorageUtils$ResultType[]) $VALUES.clone();
    }
}
