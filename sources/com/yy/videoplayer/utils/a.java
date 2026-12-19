package com.yy.videoplayer.utils;

import android.os.Environment;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    private static Map<String, String> a;

    static {
        HashMap r0 = new HashMap();
        a = r0;
        r0.put(".zip", "application/zip");
        a.put(".bmp", "image/bmp");
        a.put(".gif", "image/gif");
        a.put(".jpe", "image/jpeg");
        a.put(".jpeg", "image/jpeg");
        a.put(".jpg", "image/jpeg");
        a.put(".png", "image/png");
        a.put(".speex", "audio/speex");
        a.put(".spx", "audio/speex");
        a.put(".aud", "audio/speex");
    }

    public static boolean a() {
        String r0 = Environment.getExternalStorageState();
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.equalsIgnoreCase("mounted");
    }
}
