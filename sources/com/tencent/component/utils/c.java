package com.tencent.component.utils;

import java.io.Closeable;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static void a(Closeable r0) {
        if (r0 == null) goto L8;
        r0.close();     // Catch: Throwable -> L5
        return;
    L9:
        return;
    }
}
