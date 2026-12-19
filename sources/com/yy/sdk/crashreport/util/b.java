package com.yy.sdk.crashreport.util;

import androidx.annotation.Nullable;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class b {
    public static void a(Closeable r0) {
        if (r0 == null) goto L10;
        r0.close();     // Catch: IOException -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
        return;
    }

    public static void b(@Nullable File r4) throws IOException {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.exists() == true) goto L7;
        return;
    L7:
        if (r4.isDirectory() == false) goto L15;
        File[] r0 = r4.listFiles();
        if (r0 != null) goto L12;
        r4.delete();
        return;
    L12:
        int r1 = r0.length;
        int r2 = 0;
    L13:
        if (r2 >= r1) goto L15;
        b(r0[r2]);
        r2 = r2 + 1;
    L15:
        r4.delete();
    }
}
