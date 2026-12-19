package com.yy.mobile.perf.collect;

import android.app.Application;
import com.yy.mobile.perf.log.c;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes10.dex */
public class b {
    private static volatile boolean a;
    private static volatile boolean b;

    static {
    }

    public static boolean a() {
        if (b == true) goto L5;
        Application r0 = a.a;
        if (r0 != null) goto L16;
        return false;
    L16:
    L15:
        return false;
    L10:
        if ((r0.getApplicationInfo().flags & 2) == 0) goto L12;
        boolean r1 = true;
    L13:
        a = r1;     // Catch: Exception -> L15
        b = true;     // Catch: Exception -> L15
        return a;
    L12:
        r1 = false;
        goto L13
    L5:
        return a;
    }

    public static String b(File r6) {
        BufferedReader r4 = null;
        String r5 = null;
        r5 = null;
        r5 = null;
        BufferedReader r7 = null;
        BufferedReader r8 = new BufferedReader(new InputStreamReader(new FileInputStream(r6)));     // Catch: IOException -> L11 FileNotFoundException -> L18
    L31:
        String r9 = r8.readLine();     // Catch: IOException -> L9 FileNotFoundException -> L10
        if (r9 == null) goto L7;
        r5 = r9;
    L7:
        r8.close();     // Catch: IOException -> L9 FileNotFoundException -> L10
    L33:
        return r5;
    L10:
        String r10 = r5;
        r7 = r8;
    L19:
        if (r7 == null) goto L24;
        r7.close();     // Catch: Exception -> L22
    L22:
        e = move-exception;
        c.b("Utils", "error", new Object[]{e});
    L24:
        return r10;
    L9:
        r10 = r5;
        r4 = r8;
    L12:
        if (r4 == null) goto L24;
        r4.close();     // Catch: Exception -> L15
    L15:
        e = move-exception;
        c.b("Utils", "error", new Object[]{e});
    L18:
        r10 = null;
    L11:
        r10 = null;
        goto L12
    }
}
