package com.xiaomi.push;

import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class g {
    private static final HashMap<String, String> a = null;

    static {
        HashMap<String, String> r0 = new HashMap();
        a = r0;
        r0.put("FFD8FF", "jpg");
        r0.put("89504E47", "png");
        r0.put("47494638", "gif");
        r0.put("474946", "gif");
        r0.put("424D", "bmp");
    }

    public static long a(File r5) {
        long r0 = 0;
        File[] r6 = r5.listFiles();     // Catch: Exception -> L11
        int r2 = 0;
    L4:
        if (r2 >= r6.length) goto L13;
        if (r6[r2].isDirectory() == false) goto L9;
        long r3 = a(r6[r2]);     // Catch: Exception -> L11
    L10:
        r0 = r0 + r3;
        r2 = r2 + 1;
        goto L4
    L9:
        r3 = r6[r2].length();     // Catch: Exception -> L11
    L13:
        return r0;
    L11:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        goto L13
    }
}
