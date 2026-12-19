package com.ycloud.api.common;

/* JADX INFO: loaded from: classes4.dex */
public final enum MediaType extends Enum<MediaType> {
    private static final /* synthetic */ MediaType[] $VALUES = null;
    public static final MediaType MEDIATYPE_AUDIO = null;
    public static final MediaType MEDIATYPE_UNKNOWN = null;
    public static final MediaType MEDIATYPE_VIDEO = null;

    static {
        MediaType r0 = new MediaType("MEDIATYPE_UNKNOWN", 0);
        MEDIATYPE_UNKNOWN = r0;
        MediaType r1 = new MediaType("MEDIATYPE_AUDIO", 1);
        MEDIATYPE_AUDIO = r1;
        MediaType r3 = new MediaType("MEDIATYPE_VIDEO", 2);
        MEDIATYPE_VIDEO = r3;
        $VALUES = new MediaType[]{r0, r1, r3};
    }

    private MediaType(String r1, int r2) {
        super(r1, r2);
    }

    public static MediaType valueOf(String r1) {
        return (MediaType) Enum.valueOf(MediaType.class, r1);
    }

    public static MediaType[] values() {
        return (MediaType[]) $VALUES.clone();
    }
}
