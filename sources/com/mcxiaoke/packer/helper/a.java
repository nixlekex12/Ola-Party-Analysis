package com.mcxiaoke.packer.helper;

import android.content.Context;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static String a(Context r0) {
        return b(r0);
    L4:
        return "";
    }

    public static synchronized String b(Context r2) throws IOException {
        monitor-enter(a.class);
        String r3 = com.mcxiaoke.packer.common.a.c(new File(r2.getApplicationInfo().sourceDir));     // Catch: Throwable -> L7
        monitor-exit(a.class);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }
}
