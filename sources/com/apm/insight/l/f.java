package com.apm.insight.l;

import androidx.annotation.NonNull;
import com.apm.insight.nativecrash.NativeImpl;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class f {
    @NonNull
    public static File a(String r5, int r6, int r7) {
        File r0 = new File(o.a(com.apm.insight.i.g(), r5), "logcat.txt");
        if (r0.exists() == true) goto L5;
    L7:
        r0.getParentFile().mkdirs();
        r0.createNewFile();     // Catch: IOException -> L11
    L9:
        NativeImpl.a(r0.getAbsolutePath(), String.valueOf(r6), String.valueOf(r7));
        return r0;
    L5:
        if (r0.length() <= 0) goto L7;
        return r0;
    }

    public static void a() {
        int r0 = com.apm.insight.i.i().getLogcatDumpCount();     // Catch: Throwable -> L6
        int r1 = com.apm.insight.i.i().getLogcatLevel();     // Catch: Throwable -> L6
        a(com.apm.insight.i.f(), r0, r1);     // Catch: Throwable -> L6
        if (com.apm.insight.i.u() == false) goto L9;
        b();     // Catch: Throwable -> L6
        d();     // Catch: Throwable -> L6
        c();     // Catch: Throwable -> L6
        e();     // Catch: Throwable -> L6
        return;
    L9:
        return;
    }

    @NonNull
    public static File b() {
        File r0 = new File(o.e(com.apm.insight.i.g()), "maps.txt");
        if (r0.exists() == false) goto L5;
        return r0;
    L5:
        r0.getParentFile().mkdirs();
        r0.createNewFile();     // Catch: IOException -> L9
    L7:
        NativeImpl.f(r0.getAbsolutePath());
        return r0;
    }

    @NonNull
    public static File c() {
        File r0 = new File(o.e(com.apm.insight.i.g()), "meminfo.txt");
        if (r0.exists() == false) goto L5;
        return r0;
    L5:
        r0.getParentFile().mkdirs();
        r0.createNewFile();     // Catch: IOException -> L9
    L7:
        NativeImpl.d(r0.getAbsolutePath());
        return r0;
    }

    public static File d() {
        File r0 = new File(o.e(com.apm.insight.i.g()), "fds.txt");
        if (r0.exists() == false) goto L5;
        return r0;
    L5:
        r0.getParentFile().mkdirs();
        r0.createNewFile();     // Catch: IOException -> L9
    L7:
        NativeImpl.e(r0.getAbsolutePath());
        return r0;
    }

    public static File e() {
        File r0 = new File(o.e(com.apm.insight.i.g()), "threads.txt");
        if (r0.exists() == false) goto L5;
        return r0;
    L5:
        r0.getParentFile().mkdirs();
        r0.createNewFile();     // Catch: IOException -> L9
    L7:
        NativeImpl.g(r0.getAbsolutePath());
        return r0;
    }

    public static File f() {
        File r0 = new File(o.e(com.apm.insight.i.g()), "anr_trace.txt");
        if (r0.exists() == false) goto L6;
        return r0;
    L6:
        if (com.apm.insight.runtime.a.f() == true) goto L8;
        return r0;
    L8:
        File r1 = new File("/data/anr/traces.txt");
        if (r1.exists() == true) goto L11;
        return r0;
    L11:
        BufferedReader r2 = null;
        r0.getParentFile().mkdirs();     // Catch: Throwable -> L29 IOException -> L33
        BufferedReader r3 = new BufferedReader(new FileReader(r1));     // Catch: Throwable -> L29 IOException -> L33
        BufferedWriter r4 = new BufferedWriter(new FileWriter(r0));     // Catch: Throwable -> L24 IOException -> L27
        int r5 = 0;
    L40:
        String r6 = r3.readLine();     // Catch: Throwable -> L22 IOException -> L37
        if (r6 == null) goto L21;
        r4.write(r6);     // Catch: Throwable -> L22 IOException -> L37
        r4.write(10);     // Catch: Throwable -> L22 IOException -> L37
        r5 = r5 + r6.length();
        if (r5 < 1048576) goto L40;
    L21:
        k.a(r3);
    L35:
        k.a(r4);
        return r0;
    L22:
        th = th;
    L26:
        r2 = r3;
    L31:
        k.a(r2);
        k.a(r4);
        throw th;
    L28:
        r2 = r3;
    L34:
        k.a(r2);
        goto L35
    L27:
        r4 = null;
    L24:
        th = th;
        r4 = null;
        goto L26
    L33:
        r4 = null;
    L29:
        th = th;
        r4 = null;
        goto L31
    }
}
