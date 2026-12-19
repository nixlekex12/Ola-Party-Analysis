package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public final enum VideoCodecMimeType extends Enum<VideoCodecMimeType> {
    public static final /* synthetic */ VideoCodecMimeType[] $VALUES = null;
    public static final VideoCodecMimeType AV1 = null;
    public static final VideoCodecMimeType H264 = null;
    public static final VideoCodecMimeType H265 = null;
    public static final VideoCodecMimeType VP8 = null;
    public static final VideoCodecMimeType VP9 = null;
    public final String mimeType;

    static {
        VideoCodecMimeType r0 = new VideoCodecMimeType("VP8", 0, "video/x-vnd.on2.vp8");
        VP8 = r0;
        VideoCodecMimeType r1 = new VideoCodecMimeType("VP9", 1, "video/x-vnd.on2.vp9");
        VP9 = r1;
        VideoCodecMimeType r3 = new VideoCodecMimeType("AV1", 2, "video/av01");
        AV1 = r3;
        VideoCodecMimeType r5 = new VideoCodecMimeType("H264", 3, "video/avc");
        H264 = r5;
        VideoCodecMimeType r7 = new VideoCodecMimeType("H265", 4, "video/hevc");
        H265 = r7;
        $VALUES = new VideoCodecMimeType[]{r0, r1, r3, r5, r7};
    }

    public VideoCodecMimeType(String r1, int r2, String r3) {
        super(r1, r2);
        this.mimeType = r3;
    }

    public static VideoCodecMimeType fromSdpCodecName(String r1) {
        if (r1.equals("AV1") == false) goto L6;
        return AV1;
    L6:
        return valueOf(r1);
    }

    public static VideoCodecMimeType valueOf(String r1) {
        return (VideoCodecMimeType) Enum.valueOf(VideoCodecMimeType.class, r1);
    }

    public static VideoCodecMimeType[] values() {
        return (VideoCodecMimeType[]) $VALUES.clone();
    }

    public String mimeType() {
        return this.mimeType;
    }

    public String toSdpCodecName() {
        if (this != AV1) goto L6;
        return "AV1";
    L6:
        return name();
    }
}
