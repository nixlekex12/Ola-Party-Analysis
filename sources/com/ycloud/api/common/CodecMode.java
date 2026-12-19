package com.ycloud.api.common;

/* JADX INFO: loaded from: classes4.dex */
public final enum CodecMode extends Enum<CodecMode> {
    private static final /* synthetic */ CodecMode[] $VALUES = null;
    public static final CodecMode AUTO = null;
    public static final CodecMode FFMPEG = null;
    public static final CodecMode MEDIACODEC = null;

    static {
        CodecMode r0 = new CodecMode("AUTO", 0);
        AUTO = r0;
        CodecMode r1 = new CodecMode("MEDIACODEC", 1);
        MEDIACODEC = r1;
        CodecMode r3 = new CodecMode("FFMPEG", 2);
        FFMPEG = r3;
        $VALUES = new CodecMode[]{r0, r1, r3};
    }

    private CodecMode(String r1, int r2) {
        super(r1, r2);
    }

    public static CodecMode valueOf(String r1) {
        return (CodecMode) Enum.valueOf(CodecMode.class, r1);
    }

    public static CodecMode[] values() {
        return (CodecMode[]) $VALUES.clone();
    }
}
