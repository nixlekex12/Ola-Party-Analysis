package com.yy.mediaframework.encoder;

/* JADX INFO: loaded from: classes8.dex */
public class HevcParser {
    private long mHevcNALUnit;
    private long mNativeHevcParser;

    static {
        nativeHevcParserClassInit();
    }

    public HevcParser() {
        nativeCreateHevcParser();
    }

    public static String NaluTypeString(int r1) {
        if (r1 != 1) goto L5;
        return "HEVC_NALUTYPE_P";
    L5:
        if (r1 != 2) goto L7;
        return "HEVC_NALUTYPE_B";
    L7:
        if (r1 == 19) goto L17;
        switch(r1) {
            case 32: goto L15;
            case 33: goto L13;
            case 34: goto L11;
            default: goto L9;
        };
    L9:
        return "HEVC_NALUTYPE_UNSPEC";
    L11:
        return "HEVC_NALUTYPE_PPS";
    L13:
        return "HEVC_NALUTYPE_SPS";
    L15:
        return "HEVC_NALUTYPE_VPS";
    L17:
        return "HEVC_NALUTYPE_IDR";
    }

    private native void nativeCreateHevcParser();

    private native void nativeDestroyHevcParser();

    private static native void nativeHevcParserClassInit();

    private native int nativeParseFrameType(byte[] r1, int r2, int r3);

    public void destroy() {
        nativeDestroyHevcParser();
    }

    public int parseFrameType(byte[] r1, int r2, int r3) {
        return nativeParseFrameType(r1, r2, r3);
    }
}
