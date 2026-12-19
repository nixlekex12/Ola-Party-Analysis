package com.tencent.monet.process.common;

import androidx.annotation.Keep;
import com.tencent.monet.e.b;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class MonetNativeLog {
    private static final String CHAR_SET_NAME = "UTF-8";
    private static final String DEFAULT_TAG = "Monet";

    public MonetNativeLog() {
    }

    @Keep
    public static void onPrintLog(int r4, byte[] r5, int r6, byte[] r7, int r8) {
        b.a(r4, new String(r5, 0, r6, CHAR_SET_NAME), new String(r7, 0, r8, CHAR_SET_NAME));     // Catch: Throwable -> L5 OutOfMemoryError -> L7
    L13:
        return;
    L7:
        e = move-exception;
        String r9 = e.toString();
    L9:
        b.c(DEFAULT_TAG, r9);
        return;
    L5:
        th = move-exception;
        r9 = th.toString();
        goto L9
    }
}
