package com.ycloud.mediacodec.engine;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import com.ycloud.mediacodec.InvalidOutputFormatException;
import com.ycloud.mediacodec.utils.AvcCsdUtils;
import com.ycloud.mediacodec.utils.AvcSpsUtils;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(16)
class MediaFormatValidator {
    MediaFormatValidator() {
    }

    public static void validateAudioOutputFormat(MediaFormat r3) {
        String r4 = r3.getString("mime");
        if ("audio/mp4a-latm".equals(r4) == false) goto L6;
        return;
    L6:
        throw new InvalidOutputFormatException("Audio codecs other than AAC is not supported, actual mime type: " + r4);
    }

    public static void validateVideoOutputFormat(MediaFormat r3) {
        String r0 = r3.getString("mime");
        if ("video/avc".equals(r0) == false) goto L7;
        AvcSpsUtils.getProfileIdc(AvcCsdUtils.getSpsBuffer(r3));
        return;
    L7:
        throw new InvalidOutputFormatException("Video codecs other than AVC is not supported, actual mime type: " + r0);
    }
}
