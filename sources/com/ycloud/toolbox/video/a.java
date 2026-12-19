package com.ycloud.toolbox.video;

import android.annotation.TargetApi;
import android.media.MediaFormat;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(16)
public class a {
    public static int a(MediaFormat r2) {
        if (r2 != null) goto L5;
        return 0;
    L5:
        String r3 = r2.getString("mime");
        if (r3 != null) goto L11;
        if (r3.isEmpty() == false) goto L11;
        return 0;
    L11:
        if (r3.equals("video/avc") == false) goto L15;
        return 6;
    L15:
        if (r3.equals("video/hevc") == false) goto L18;
        return 7;
    L18:
        return 0;
    }
}
