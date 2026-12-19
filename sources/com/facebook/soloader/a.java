package com.facebook.soloader;

import android.annotation.TargetApi;
import android.os.Trace;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@DoNotOptimize
@TargetApi(18)
class a {
    public static void a(String r3, @Nullable String r4, String r5) {
        String r0 = r3 + r4 + r5;
        if (r0.length() <= 127) goto L6;
        if (r4 == null) goto L6;
        r0 = r3 + r4.substring(0, (127 - r3.length()) - r5.length()) + r5;
    L6:
        Trace.beginSection(r0);
    }

    public static void b() {
        Trace.endSection();
    }
}
