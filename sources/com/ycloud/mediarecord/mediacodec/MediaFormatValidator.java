package com.ycloud.mediarecord.mediacodec;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import com.ycloud.mediacodec.InvalidOutputFormatException;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(16)
public class MediaFormatValidator {
    private static String TAG = "MediaFormatValidator";

    static {
    }

    public MediaFormatValidator() {
    }

    public static void validateAudioOutputFormat(MediaFormat r3) {
        String r4 = r3.getString("mime");
        if ("audio/mp4a-latm".equals(r4) == false) goto L6;
        return;
    L6:
        throw new InvalidOutputFormatException("Audio codecs other than AAC is not supported, actual mime type: " + r4);
    }

    public static void validateVideoOutputFormat(MediaFormat r3) {
        String r4 = r3.getString("mime");
        if ("video/avc".equals(r4) == false) goto L6;
        return;
    L6:
        throw new InvalidOutputFormatException("Video codecs other than AVC is not supported, actual mime type: " + r4);
    }
}
