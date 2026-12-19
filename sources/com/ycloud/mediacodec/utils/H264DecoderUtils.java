package com.ycloud.mediacodec.utils;

import com.ycloud.mediacodec.OMXDecoderRank;

/* JADX INFO: loaded from: classes4.dex */
public class H264DecoderUtils {
    private static String mCodecName;

    static {
        OMXDecoderRank.DecoderInfo r0 = OMXDecoderRank.instance().getBestDecoder();
        if (r0 == null) goto L6;
        mCodecName = r0.name();
        return;
    }

    public H264DecoderUtils() {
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
}
