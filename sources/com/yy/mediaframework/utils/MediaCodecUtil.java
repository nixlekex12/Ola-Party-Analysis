package com.yy.mediaframework.utils;

import android.annotation.TargetApi;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import com.yy.mediaframework.base.VideoEncoderType;

/* JADX INFO: loaded from: classes9.dex */
@TargetApi(18)
public class MediaCodecUtil {
    private static final byte[] SYNC_FLAG = null;
    private static MediaCodecUtil mInstance;
    private int mCorlorFormatH264;
    private int mCorlorFormatH265;
    private boolean mH264Support;
    private boolean mH265Support;

    static {
        SYNC_FLAG = new byte[1];
    }

    private MediaCodecUtil() {
        selectColorFormat();
    }

    public static String colorFormatToName(int r1) {
        if (r1 != 39) goto L5;
        return "COLOR_FormatYUV420PackedSemiPlanar";
    L5:
        if (r1 != 2130708361) goto L7;
        return "COLOR_FormatSurface";
    L7:
        if (r1 == 2135033992) goto L13;
        switch(r1) {
            case 19: goto L12;
            case 20: goto L11;
            case 21: goto L10;
            default: goto L9;
        };
    L9:
        return "unknown";
    L10:
        return "COLOR_FormatYUV420SemiPlanar";
    L11:
        return "COLOR_FormatYUV420PackedPlanar";
    L12:
        return "COLOR_FormatYUV420Planar";
    L13:
        return "COLOR_FormatYUV420Flexible";
    }

    public static MediaCodecUtil instance() {
        if (mInstance != null) goto L15;
        byte[] r0 = SYNC_FLAG;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (mInstance != null) goto L9;
        mInstance = new MediaCodecUtil();     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return mInstance;
    }

    public static boolean isSemiPlanar(int r1) {
        if (r1 != 21) goto L5;
        return true;
    L5:
        if (r1 == 39) goto L10;
        return false;
    L10:
        return true;
    }

    private void printSupportedFormat(MediaCodecInfo.CodecCapabilities r5) {
        YMFLog.info(this, "[Encoder ]", "support encoder input color format: ");
        int r1 = 0;
    L4:
        if (r1 >= r5.colorFormats.length) goto L6;
        YMFLog.info(this, "[Encoder ]", r1 + ":" + r5.colorFormats[r1]);
        r1 = r1 + 1;
        goto L4
    }

    private void selectColorFormat() {
        int r0 = MediaCodecList.getCodecCount();
        int r2 = 0;
        boolean r3 = false;
        boolean r4 = false;
    L3:
        if (r2 >= r0) goto L37;
        MediaCodecInfo r5 = MediaCodecList.getCodecInfoAt(r2);
        if (r5.isEncoder() == false) goto L36;
        if (r5.getName().startsWith("OMX.google") == true) goto L36;
        String[] r6 = r5.getSupportedTypes();
        int r7 = 0;
    L10:
        if (r6 == null) goto L36;
        if (r7 >= r6.length) goto L36;
        if (r6[r7].startsWith("video") == false) goto L35;
        if (r6[r7].equals("video/avc") == false) goto L25;
        if (r3 == true) goto L25;
        this.mH264Support = true;
        if (r5.getName().contains("hisi") == false) goto L22;
        this.mCorlorFormatH264 = selectSupportColorFormatByHisi(r5.getCapabilitiesForType(r6[r7]));
        StringBuilder r8 = new StringBuilder();
        r8.append(r6[r7]);
        r8.append("hisi select color format:");
    L23:
        r8.append(colorFormatToName(this.mCorlorFormatH264));
        r8.append(":");
        r8.append(this.mCorlorFormatH264);
        YMFLog.info(this, "[Encoder ]", r8.toString());
        r3 = true;
        goto L35
    L22:
        this.mCorlorFormatH264 = selectSupportColorFormat(r5.getCapabilitiesForType(r6[r7]));
        r8 = new StringBuilder();
        r8.append(r6[r7]);
        r8.append("select color format:");
    L25:
        if (r6[r7].equals("video/hevc") == false) goto L32;
        if (r4 == true) goto L32;
        this.mH265Support = true;
        if (r5.getName().contains("hisi") == false) goto L30;
        this.mCorlorFormatH265 = selectSupportColorFormatByHisi(r5.getCapabilitiesForType(r6[r7]));
        StringBuilder r9 = new StringBuilder();
        r9.append(r6[r7]);
        r9.append("hisi select color format:");
    L31:
        r9.append(colorFormatToName(this.mCorlorFormatH265));
        r9.append(":");
        r9.append(this.mCorlorFormatH265);
        YMFLog.info(this, "[Encoder ]", r9.toString());
        r4 = true;
        goto L35
    L30:
        this.mCorlorFormatH265 = selectSupportColorFormat(r5.getCapabilitiesForType(r6[r7]));
        r9 = new StringBuilder();
        r9.append(r6[r7]);
        r9.append(" select color format:");
    L32:
        if (r3 == false) goto L35;
        if (r4 == false) goto L35;
        return;
    L35:
        r7 = r7 + 1;
    L36:
        r2 = r2 + 1;
        goto L3
    }

    private int selectSupportColorFormat(MediaCodecInfo.CodecCapabilities r5) {
        if (r5 != null) goto L5;
        return -1;
    L5:
        int r1 = 0;
        String r2 = "";
    L7:
        if (r1 >= r5.colorFormats.length) goto L9;
        r2 = r2 + r5.colorFormats[r1] + " ,";
        r1 = r1 + 1;
        goto L7
    L9:
        YMFLog.info(this, "[Encoder ]", "all color :" + r2);
        if (supportColorFormat(r5, 19) == false) goto L13;
        return 19;
    L13:
        if (supportColorFormat(r5, 20) == false) goto L16;
        return 20;
    L16:
        if (supportColorFormat(r5, 21) == false) goto L19;
        return 21;
    L19:
        if (supportColorFormat(r5, 39) == false) goto L21;
        return 39;
    L21:
        printSupportedFormat(r5);
        return -1;
    }

    private int selectSupportColorFormatByHisi(MediaCodecInfo.CodecCapabilities r5) {
        if (r5 != null) goto L5;
        return -1;
    L5:
        int r1 = 0;
        String r2 = "";
    L7:
        if (r1 >= r5.colorFormats.length) goto L9;
        r2 = r2 + r5.colorFormats[r1] + " ,";
        r1 = r1 + 1;
        goto L7
    L9:
        YMFLog.info(this, "[Encoder ]", "hisi all color :" + r2);
        if (supportColorFormat(r5, 21) == false) goto L13;
        return 21;
    L13:
        if (supportColorFormat(r5, 19) == false) goto L16;
        return 19;
    L16:
        if (supportColorFormat(r5, 20) == false) goto L19;
        return 20;
    L19:
        if (supportColorFormat(r5, 21) == false) goto L22;
        return 21;
    L22:
        if (supportColorFormat(r5, 39) == false) goto L24;
        return 39;
    L24:
        printSupportedFormat(r5);
        return -1;
    }

    private boolean supportColorFormat(MediaCodecInfo.CodecCapabilities r5, int r6) {
        int r1 = 0;
    L3:
        int[] r2 = r5.colorFormats;
        if (r1 >= r2.length) goto L10;
        if (r2[r1] == r6) goto L7;
        r1 = r1 + 1;
        goto L3
    L7:
        return true;
    L10:
        return false;
    }

    public int getColorFormat(VideoEncoderType r2) {
        if (r2.compareTo(VideoEncoderType.HARD_ENCODER_H264) != 0) goto L7;
        return this.mCorlorFormatH264;
    L7:
        if (r2.compareTo(VideoEncoderType.HARD_ENCODER_H265) == 0) goto L9;
        return -1;
    L9:
        return this.mCorlorFormatH265;
    }

    public int getColorFormat(String r2) {
        if ("video/avc".equals(r2) == false) goto L7;
        return this.mCorlorFormatH264;
    L7:
        if ("video/hevc".equals(r2) == true) goto L9;
        return -1;
    L9:
        return this.mCorlorFormatH265;
    }
}
