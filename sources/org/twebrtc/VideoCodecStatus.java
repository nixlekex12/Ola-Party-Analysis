package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public final enum VideoCodecStatus extends Enum<VideoCodecStatus> {
    public static final /* synthetic */ VideoCodecStatus[] $VALUES = null;
    public static final VideoCodecStatus ERROR = null;
    public static final VideoCodecStatus ERR_PARAMETER = null;
    public static final VideoCodecStatus ERR_REQUEST_SLI = null;
    public static final VideoCodecStatus ERR_SIZE = null;
    public static final VideoCodecStatus FALLBACK_SOFTWARE = null;
    public static final VideoCodecStatus LEVEL_EXCEEDED = null;
    public static final VideoCodecStatus MEMORY = null;
    public static final VideoCodecStatus NO_OUTPUT = null;
    public static final VideoCodecStatus OK = null;
    public static final VideoCodecStatus REQUEST_SLI = null;
    public static final VideoCodecStatus TARGET_BITRATE_OVERSHOOT = null;
    public static final VideoCodecStatus TIMEOUT = null;
    public static final VideoCodecStatus UNINITIALIZED = null;
    public final int number;

    static {
        VideoCodecStatus r0 = new VideoCodecStatus("TARGET_BITRATE_OVERSHOOT", 0, 5);
        TARGET_BITRATE_OVERSHOOT = r0;
        VideoCodecStatus r1 = new VideoCodecStatus("REQUEST_SLI", 1, 2);
        REQUEST_SLI = r1;
        VideoCodecStatus r4 = new VideoCodecStatus("NO_OUTPUT", 2, 1);
        NO_OUTPUT = r4;
        VideoCodecStatus r7 = new VideoCodecStatus("OK", 3, 0);
        OK = r7;
        VideoCodecStatus r8 = new VideoCodecStatus("ERROR", 4, -1);
        ERROR = r8;
        VideoCodecStatus r10 = new VideoCodecStatus("LEVEL_EXCEEDED", 5, -2);
        LEVEL_EXCEEDED = r10;
        VideoCodecStatus r12 = new VideoCodecStatus("MEMORY", 6, -3);
        MEMORY = r12;
        VideoCodecStatus r13 = new VideoCodecStatus("ERR_PARAMETER", 7, -4);
        ERR_PARAMETER = r13;
        VideoCodecStatus r3 = new VideoCodecStatus("ERR_SIZE", 8, -5);
        ERR_SIZE = r3;
        VideoCodecStatus r11 = new VideoCodecStatus("TIMEOUT", 9, -6);
        TIMEOUT = r11;
        VideoCodecStatus r9 = new VideoCodecStatus("UNINITIALIZED", 10, -7);
        UNINITIALIZED = r9;
        VideoCodecStatus r6 = new VideoCodecStatus("ERR_REQUEST_SLI", 11, -12);
        ERR_REQUEST_SLI = r6;
        VideoCodecStatus r5 = new VideoCodecStatus("FALLBACK_SOFTWARE", 12, -13);
        FALLBACK_SOFTWARE = r5;
        $VALUES = new VideoCodecStatus[]{r0, r1, r4, r7, r8, r10, r12, r13, r3, r11, r9, r6, r5};
    }

    public VideoCodecStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.number = r3;
    }

    @CalledByNative
    public static VideoCodecStatus fromNativeIndex(int r5) {
        VideoCodecStatus[] r0 = values();
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L9;
        VideoCodecStatus r3 = r0[r2];
        if (r3.getNumber() == r5) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r3;
    L9:
        throw new IllegalArgumentException("Unknown native videocodecstatus: " + r5);
    }

    public static VideoCodecStatus valueOf(String r1) {
        return (VideoCodecStatus) Enum.valueOf(VideoCodecStatus.class, r1);
    }

    public static VideoCodecStatus[] values() {
        return (VideoCodecStatus[]) $VALUES.clone();
    }

    @CalledByNative
    public int getNumber() {
        return this.number;
    }
}
