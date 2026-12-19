package org.greenrobot.essentials.io;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import okio.Segment;

/* JADX INFO: loaded from: classes12.dex */
public class a {
    public static int a(InputStream r5, OutputStream r6) throws IOException {
        byte[] r0 = new byte[Segment.SIZE];
        int r2 = 0;
    L3:
        int r3 = r5.read(r0);
        if (r3 == (-1)) goto L5;
        r6.write(r0, 0, r3);
        r2 = r2 + r3;
        goto L3
    L5:
        return r2;
    }

    public static void b(Closeable r0) {
        if (r0 == null) goto L8;
        r0.close();     // Catch: IOException -> L5
        return;
    L9:
        return;
    }
}
