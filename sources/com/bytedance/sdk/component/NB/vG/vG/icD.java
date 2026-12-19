package com.bytedance.sdk.component.NB.vG.vG;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public class icD {
    public static void pvs(Closeable r0) {
        if (r0 != null) goto L9;
        return;
    L9:
        r0.close();     // Catch: RuntimeException -> L5 Exception -> L8
        return;
    L5:
        e = move-exception;
        throw e;
    }
}
