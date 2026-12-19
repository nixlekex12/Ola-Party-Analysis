package com.ycloud.datamanager;

/* JADX INFO: loaded from: classes4.dex */
public final enum MediaDataExtractor$MediaDataType extends Enum<MediaDataExtractor$MediaDataType> {
    private static final /* synthetic */ MediaDataExtractor$MediaDataType[] $VALUES = null;
    public static final MediaDataExtractor$MediaDataType MEDIA_DATA_TYPE_AUDIO = null;
    public static final MediaDataExtractor$MediaDataType MEDIA_DATA_TYPE_VIDEO = null;

    static {
        MediaDataExtractor$MediaDataType r0 = new MediaDataExtractor$MediaDataType("MEDIA_DATA_TYPE_VIDEO", 0);
        MEDIA_DATA_TYPE_VIDEO = r0;
        MediaDataExtractor$MediaDataType r1 = new MediaDataExtractor$MediaDataType("MEDIA_DATA_TYPE_AUDIO", 1);
        MEDIA_DATA_TYPE_AUDIO = r1;
        $VALUES = new MediaDataExtractor$MediaDataType[]{r0, r1};
    }

    private MediaDataExtractor$MediaDataType(String r1, int r2) {
        super(r1, r2);
    }

    public static MediaDataExtractor$MediaDataType valueOf(String r1) {
        return (MediaDataExtractor$MediaDataType) Enum.valueOf(MediaDataExtractor$MediaDataType.class, r1);
    }

    public static MediaDataExtractor$MediaDataType[] values() {
        return (MediaDataExtractor$MediaDataType[]) $VALUES.clone();
    }
}
