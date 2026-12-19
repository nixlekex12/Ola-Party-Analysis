package com.ycloud.mediacodec;

/* JADX INFO: loaded from: classes4.dex */
public final enum VideoDecodeResultType extends Enum<VideoDecodeResultType> {
    private static final /* synthetic */ VideoDecodeResultType[] $VALUES = null;
    public static final VideoDecodeResultType DECODE_RESULT_FAILED = null;
    public static final VideoDecodeResultType DECODE_RESULT_PENDING = null;
    public static final VideoDecodeResultType DECODE_RESULT_SUCCESS = null;

    static {
        VideoDecodeResultType r0 = new VideoDecodeResultType("DECODE_RESULT_SUCCESS", 0);
        DECODE_RESULT_SUCCESS = r0;
        VideoDecodeResultType r1 = new VideoDecodeResultType("DECODE_RESULT_PENDING", 1);
        DECODE_RESULT_PENDING = r1;
        VideoDecodeResultType r3 = new VideoDecodeResultType("DECODE_RESULT_FAILED", 2);
        DECODE_RESULT_FAILED = r3;
        $VALUES = new VideoDecodeResultType[]{r0, r1, r3};
    }

    private VideoDecodeResultType(String r1, int r2) {
        super(r1, r2);
    }

    public static VideoDecodeResultType valueOf(String r1) {
        return (VideoDecodeResultType) Enum.valueOf(VideoDecodeResultType.class, r1);
    }

    public static VideoDecodeResultType[] values() {
        return (VideoDecodeResultType[]) $VALUES.clone();
    }
}
