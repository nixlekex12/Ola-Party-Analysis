package com.ycloud.mediacodec;

/* JADX INFO: loaded from: classes4.dex */
public final enum VideoDecodeType extends Enum<VideoDecodeType> {
    private static final /* synthetic */ VideoDecodeType[] $VALUES = null;
    public static final VideoDecodeType FFMPEG_DECODE = null;
    public static final VideoDecodeType HARD_DECODE = null;

    static {
        VideoDecodeType r0 = new VideoDecodeType("FFMPEG_DECODE", 0);
        FFMPEG_DECODE = r0;
        VideoDecodeType r1 = new VideoDecodeType("HARD_DECODE", 1);
        HARD_DECODE = r1;
        $VALUES = new VideoDecodeType[]{r0, r1};
    }

    private VideoDecodeType(String r1, int r2) {
        super(r1, r2);
    }

    public static VideoDecodeType valueOf(String r1) {
        return (VideoDecodeType) Enum.valueOf(VideoDecodeType.class, r1);
    }

    public static VideoDecodeType[] values() {
        return (VideoDecodeType[]) $VALUES.clone();
    }
}
