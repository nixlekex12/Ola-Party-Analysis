package com.yy.videoplayer.utils;

/* JADX INFO: loaded from: classes10.dex */
public final enum VideoEntities$CodecItem$CodecId extends Enum<VideoEntities$CodecItem$CodecId> {
    private static final /* synthetic */ VideoEntities$CodecItem$CodecId[] $VALUES = null;
    public static final VideoEntities$CodecItem$CodecId HARD_ENCODER_H264 = null;
    public static final VideoEntities$CodecItem$CodecId HARD_ENCODER_H265 = null;
    public static final VideoEntities$CodecItem$CodecId SOFT_ENCODER_X264 = null;

    static {
        VideoEntities$CodecItem$CodecId r0 = new VideoEntities$CodecItem$CodecId("SOFT_ENCODER_X264", 0);
        SOFT_ENCODER_X264 = r0;
        VideoEntities$CodecItem$CodecId r1 = new VideoEntities$CodecItem$CodecId("HARD_ENCODER_H264", 1);
        HARD_ENCODER_H264 = r1;
        VideoEntities$CodecItem$CodecId r3 = new VideoEntities$CodecItem$CodecId("HARD_ENCODER_H265", 2);
        HARD_ENCODER_H265 = r3;
        $VALUES = new VideoEntities$CodecItem$CodecId[]{r0, r1, r3};
    }

    private VideoEntities$CodecItem$CodecId(String r1, int r2) {
        super(r1, r2);
    }

    public static VideoEntities$CodecItem$CodecId valueOf(String r1) {
        return (VideoEntities$CodecItem$CodecId) Enum.valueOf(VideoEntities$CodecItem$CodecId.class, r1);
    }

    public static VideoEntities$CodecItem$CodecId[] values() {
        return (VideoEntities$CodecItem$CodecId[]) $VALUES.clone();
    }
}
