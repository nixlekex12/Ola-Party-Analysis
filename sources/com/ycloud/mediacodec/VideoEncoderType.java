package com.ycloud.mediacodec;

/* JADX INFO: loaded from: classes4.dex */
public final enum VideoEncoderType extends Enum<VideoEncoderType> {
    private static final /* synthetic */ VideoEncoderType[] $VALUES = null;
    public static final VideoEncoderType HARD_ENCODER_H264 = null;
    public static final VideoEncoderType HARD_ENCODER_H265 = null;
    public static final VideoEncoderType SOFT_ENCODER_H265 = null;
    public static final VideoEncoderType SOFT_ENCODER_X264 = null;

    static {
        VideoEncoderType r0 = new VideoEncoderType("SOFT_ENCODER_X264", 0);
        SOFT_ENCODER_X264 = r0;
        VideoEncoderType r1 = new VideoEncoderType("HARD_ENCODER_H264", 1);
        HARD_ENCODER_H264 = r1;
        VideoEncoderType r3 = new VideoEncoderType("SOFT_ENCODER_H265", 2);
        SOFT_ENCODER_H265 = r3;
        VideoEncoderType r5 = new VideoEncoderType("HARD_ENCODER_H265", 3);
        HARD_ENCODER_H265 = r5;
        $VALUES = new VideoEncoderType[]{r0, r1, r3, r5};
    }

    private VideoEncoderType(String r1, int r2) {
        super(r1, r2);
    }

    public static VideoEncoderType valueOf(String r1) {
        return (VideoEncoderType) Enum.valueOf(VideoEncoderType.class, r1);
    }

    public static VideoEncoderType[] values() {
        return (VideoEncoderType[]) $VALUES.clone();
    }
}
