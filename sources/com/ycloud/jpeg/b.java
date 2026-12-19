package com.ycloud.jpeg;

import com.ycloud.toolbox.log.c;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    public static class a {
    }

    public static com.ycloud.jpeg.a a(String r1) {
        return b(r1, null);
    }

    public static com.ycloud.jpeg.a b(String r4, a r5) {
        FileInputStream r0 = null;
        com.ycloud.jpeg.a r1 = null;
        r1 = null;
        FileInputStream r2 = new FileInputStream(r4);     // Catch: Throwable -> L9 Exception -> L11
        r1 = com.ycloud.jpeg.a.b(r2, false);     // Catch: Exception -> L7 Throwable -> L17
    L28:
        r2.close();     // Catch: IOException -> L22
    L16:
        return r1;
    L7:
        e = e;
    L13:
        c.e("YYJpegFactory", "Unable to decode stream: " + e);     // Catch: Throwable -> L17
        if (r2 == null) goto L16;
    L17:
        th = th;
        r0 = r2;
    L19:
        if (r0 != null) goto L26;
    L21:
        throw th;
    L26:
        r0.close();     // Catch: IOException -> L23
        goto L21
    L11:
        e = e;
        r2 = null;
    L9:
        th = th;
        goto L19
    }
}
