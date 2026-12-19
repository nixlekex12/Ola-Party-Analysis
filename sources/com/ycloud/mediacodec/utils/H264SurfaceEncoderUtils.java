package com.ycloud.mediacodec.utils;

import android.media.MediaCodec;

/* JADX INFO: loaded from: classes4.dex */
public class H264SurfaceEncoderUtils {
    static String mCodecName;

    static {
        MediaCodec r0 = null;
        MediaCodec r1 = MediaCodec.createEncoderByType("video/avc");     // Catch: Throwable -> L11
        if (r1 != null) goto L19;
    L15:
        r0 = r1;
    L16:
        if (r0 == null) goto L23;
        r0.release();
        return;
    L23:
        return;
    L19:
        mCodecName = r1.getName();     // Catch: Throwable -> L10
        r1.release();     // Catch: Throwable -> L10
        if (isDisabledCodec(mCodecName) == false) goto L16;
        mCodecName = null;     // Catch: Throwable -> L11
    L12:
        if (r1 == null) goto L14;
        r1.release();
        r1 = null;
    L14:
        mCodecName = null;
    L11:
        r1 = null;
        goto L12
    }

    public H264SurfaceEncoderUtils() {
    }

    public static String getCodecName() {
        return mCodecName;
    }

    public static boolean isAvailable() {
        if (mCodecName == null) goto L5;
        return true;
    L5:
        return false;
    }

    private static boolean isDisabledCodec(String r2) {
        if (r2.startsWith("OMX.google.") == false) goto L6;
        return true;
    L6:
        if (r2.startsWith("OMX.PV.") == false) goto L9;
        return true;
    L9:
        if (r2.startsWith("OMX.ittiam") == false) goto L12;
        return true;
    L12:
        if (r2.endsWith(".sw.dec") == false) goto L15;
        return true;
    L15:
        return !r2.startsWith("OMX.");
    }
}
