package com.yy.base.utils;

import android.text.TextUtils;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class r1 {
    @Nullable
    public static Throwable a(Throwable r3) {
        if ((r3 instanceof Error) == false) goto L15;
        String r0 = r3.getMessage();
        if (r0 == null) goto L15;
        if (TextUtils.isEmpty(r0) == true) goto L15;
        if (r0.contains("Unity version") == false) goto L15;
        if (r0.contains("FATAL EXCEPTION [") == false) goto L15;
        return r3.getCause();
    L15:
        return null;
    }

    public static void b(String r2, Throwable r3) {
        if ((r3 instanceof RuntimeException) == false) goto L5;
        com.yy.base.a.c("ThrowUtils", r2, new Object[0]);
        throw ((RuntimeException) r3);
    L5:
        if (TextUtils.isEmpty(r2) == false) goto L9;
        throw new RuntimeException(r2, r3);
    L9:
        throw new RuntimeException(r3);
    }

    public static void c(Throwable r1) throws RuntimeException {
        if ((r1 instanceof RuntimeException) == false) goto L7;
        throw ((RuntimeException) r1);
    L7:
        throw new RuntimeException(r1);
    }
}
