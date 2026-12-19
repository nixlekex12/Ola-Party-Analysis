package com.ycloud.svplayer;

import android.annotation.TargetApi;
import com.ycloud.api.config.h;
import com.ycloud.common.d;
import com.ycloud.toolbox.log.c;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(16)
public class DecoderFactory {
    public static final String TAG = "DecoderFactory";
    static boolean mUseMediacodec;
    static boolean mUseNativeWindow;

    static {
        d.d().e();
        mUseNativeWindow = h.K;
    }

    public DecoderFactory() {
    }

    public static ICodec createDecoderByType(String r1, MediaDecoder.CodecType r2) throws IOException {
        if (r2.equals(MediaDecoder.CodecType.VIDEO) == false) goto L12;
        boolean r3 = "video/hevc".equals(r1);
        if (mUseMediacodec == false) goto L10;
        if (r3 == true) goto L10;
        return new MediaCodecWrapper(r1);
    L10:
        return new FfmpegCodecWrapper(null, mUseNativeWindow, null);
    L12:
        return new MediaCodecWrapper(r1);
    }

    public static void setDecodeMode(boolean r3) {
        c.l(TAG, "setDecodeMode:" + r3);
        mUseMediacodec = r3;
    }
}
