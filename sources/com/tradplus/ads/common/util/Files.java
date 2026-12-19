package com.tradplus.ads.common.util;

import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class Files {
    public Files() {
    }

    public static File createDirectory(String r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        File r1 = new File(r2);
        if (r1.exists() == false) goto L10;
        if (r1.isDirectory() == false) goto L10;
    L13:
        return r1;
    L10:
        if (r1.mkdirs() == true) goto L12;
    L14:
        return null;
    L12:
        if (r1.isDirectory() == false) goto L14;
        goto L13
    }

    public static int intLength(File r4) {
        if (r4 != null) goto L5;
        return 0;
    L5:
        long r0 = r4.length();
        if (r0 < 2147483647L) goto L8;
        return Integer.MAX_VALUE;
    L8:
        return (int) r0;
    }
}
