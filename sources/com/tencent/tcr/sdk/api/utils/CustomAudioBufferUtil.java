package com.tencent.tcr.sdk.api.utils;

/* JADX INFO: loaded from: classes4.dex */
public class CustomAudioBufferUtil {
    public CustomAudioBufferUtil() {
    }

    public static int getCustomAudioCaptureDataBufferSize(int r1, boolean r2) {
        if (r2 == true) goto L5;
        int r3 = 1;
    L7:
        return (r3 * 2) * (r1 / 100);
    L5:
        r3 = 2;
        goto L7
    }
}
