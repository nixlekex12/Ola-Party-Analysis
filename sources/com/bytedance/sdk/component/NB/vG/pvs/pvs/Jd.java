package com.bytedance.sdk.component.NB.vG.pvs.pvs;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
final class Jd {
    static final Charset icD = null;
    static final Charset pvs = null;

    static {
        pvs = Charset.forName("US-ASCII");
        icD = Charset.forName("UTF-8");
    }

    static void pvs(File r4) throws IOException {
        File[] r0 = r4.listFiles();
        if (r0 == null) goto L16;
        int r5 = r0.length;
        int r1 = 0;
    L5:
        if (r1 >= r5) goto L14;
        File r2 = r0[r1];
        if (r2.isDirectory() == false) goto L10;
        pvs(r2);
    L10:
        if (r2.delete() == false) goto L13;
        r1 = r1 + 1;
        goto L5
    L13:
        throw new IOException("failed to delete file: ".concat(String.valueOf(r2)));
    L14:
        return;
    L16:
        throw new IOException("not a readable directory: ".concat(String.valueOf(r4)));
    }
}
