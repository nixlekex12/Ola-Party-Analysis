package com.apm.insight.c;

import com.apm.insight.c;
import com.apm.insight.i;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static void a() {
        File r0 = new File(i.g().getFilesDir(), "apminsight/crashCommand");
        if (r0.exists() == true) goto L5;
        return;
    L5:
        File[] r1 = r0.listFiles();
        if (r1 != null) goto L8;
        return;
    L8:
        int r2 = r1.length;
        int r3 = 0;
    L9:
        if (r3 >= r2) goto L20;
        File r4 = r1[r3];
        String[] r5 = r4.getName().split("_");     // Catch: Throwable -> L16
        if (r5[0].equals(String.valueOf(0)) == false) goto L14;
        a(r5);     // Catch: Throwable -> L16
    L14:
        r4.delete();     // Catch: Throwable -> L16
    L19:
        r3 = r3 + 1;
    L16:
        th = move-exception;
        c.a().a("NPTH_CATCH", th);
        r4.delete();     // Catch: Throwable -> L21
        goto L19
    }

    private static void a(String... r0) {
    }
}
