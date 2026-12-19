package com.apm.insight.h;

import com.apm.insight.i;
import com.apm.insight.runtime.p;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private static HashMap<String, String> a;

    public static String a() {
        return i.g().getFilesDir() + "/apminsight/selflib/";
    }

    public static String a(String r2) {
        return i.g().getFilesDir() + "/apminsight/selflib/lib" + r2 + ".so";
    }

    static /* synthetic */ void b() {
        d();
    }

    public static void b(final String r2) {
        p.b().a(new AnonymousClass1(r2));
    }

    static /* synthetic */ HashMap c() {
        return a;
    }

    static /* synthetic */ boolean c(String r0) {
        return f(r0);
    }

    static /* synthetic */ String d(String r0) {
        return e(r0);
    }

    private static void d() {
        if (a == null) goto L5;
        return;
    L5:
        a = new HashMap();
        File r0 = new File(i.g().getFilesDir(), "/apminsight/selflib/");
        String[] r1 = r0.list();
        if (r1 != null) goto L8;
        return;
    L8:
        int r2 = r1.length;
        int r4 = 0;
    L9:
        if (r4 >= r2) goto L21;
        String r5 = r1[r4];
        if (r5.endsWith(".ver") == false) goto L18;
        String r6 = r5.substring(0, r5.length() - 4);
        a.put(r6, com.apm.insight.l.i.c(r0.getAbsolutePath() + "/" + r5));     // Catch: Throwable -> L15
    L20:
        r4 = r4 + 1;
    L15:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
        goto L20
    L18:
        if (r5.endsWith(".so") == true) goto L20;
        com.apm.insight.l.i.a(new File(r0, r5));
        goto L20
    }

    private static String e(String r2) {
        return i.g().getFilesDir() + "/apminsight/selflib/" + r2 + ".ver";
    }

    private static boolean f(String r2) {
        if ("1.3.8.nourl-alpha.19".equals(a.get(r2)) == true) goto L6;
        return false;
    L6:
        if (new File(a(r2)).exists() == true) goto L8;
        return false;
    L8:
        return true;
    }
}
