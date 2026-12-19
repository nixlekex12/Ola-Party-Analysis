package com.yy.hiyo.game.framework.download;

/* JADX INFO: loaded from: classes8.dex */
public final enum PreDownloadError extends Enum<PreDownloadError> {
    private static final /* synthetic */ PreDownloadError[] $VALUES = null;
    public static final PreDownloadError MD5_NOT_EQUALS = null;
    public static final PreDownloadError MOVE_FILE_ERROR = null;
    public static final PreDownloadError PATCH_FILE_ERROR = null;
    private final int code;

    private static final /* synthetic */ PreDownloadError[] $values() {
        return new PreDownloadError[]{MD5_NOT_EQUALS, MOVE_FILE_ERROR, PATCH_FILE_ERROR};
    }

    static {
        MD5_NOT_EQUALS = new PreDownloadError("MD5_NOT_EQUALS", 0, 1);
        MOVE_FILE_ERROR = new PreDownloadError("MOVE_FILE_ERROR", 1, 2);
        PATCH_FILE_ERROR = new PreDownloadError("PATCH_FILE_ERROR", 2, 3);
        $VALUES = $values();
    }

    private PreDownloadError(String r1, int r2, int r3) {
        super(r1, r2);
        this.code = r3;
    }

    public static PreDownloadError valueOf(String r1) {
        return (PreDownloadError) Enum.valueOf(PreDownloadError.class, r1);
    }

    public static PreDownloadError[] values() {
        return (PreDownloadError[]) $VALUES.clone();
    }

    public final int getCode() {
        return this.code;
    }
}
