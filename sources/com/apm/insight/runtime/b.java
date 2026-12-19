package com.apm.insight.runtime;

import com.inmobi.commons.core.configs.CrashConfig;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private static long a = -30000;
    private static File b;

    static {
    }

    public static String a(long r7, String r9) {
        return com.apm.insight.l.i.c(new File(com.apm.insight.l.o.j(com.apm.insight.i.g()), "apminsight/TrackInfo/" + ((r7 - (r7 % 86400000)) / 86400000) + "/" + r9));
    L4:
        th = move-exception;
        return th.getMessage();
    }

    public static void a() {
        File r0 = new File(com.apm.insight.l.o.j(com.apm.insight.i.g()), "apminsight/TrackInfo/");
        String[] r1 = r0.list();
        if (r1 != null) goto L6;
        return;
    L6:
        if (r1.length <= 5) goto L11;
        Arrays.sort(r1);
        int r2 = 0;
    L9:
        if (r2 >= (r1.length - 5)) goto L13;
        com.apm.insight.l.i.a(new File(r0, r1[r2]));
        r2 = r2 + 1;
        goto L9
    L13:
        return;
    }

    public static void a(long r5) {
        if ((r5 - a) >= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) goto L5;
        return;
    L5:
        a = r5;
        com.apm.insight.l.i.a(b(), String.valueOf(System.currentTimeMillis()), false);     // Catch: IOException -> L8
        return;
    }

    private static File b() {
        if (b != null) goto L6;
        long r0 = System.currentTimeMillis();
        b = new File(com.apm.insight.l.o.j(com.apm.insight.i.g()), "apminsight/TrackInfo/" + ((r0 - (r0 % 86400000)) / 86400000) + "/" + com.apm.insight.i.f());
    L6:
        return b;
    }
}
