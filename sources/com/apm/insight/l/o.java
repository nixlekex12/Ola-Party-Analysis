package com.apm.insight.l;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class o {
    private static String a;
    private static File b;
    private static File c;
    private static File d;

    static {
    }

    public static File a() {
        File r0 = c;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return d(com.apm.insight.i.g());
    }

    public static File a(@NonNull Context r2) {
        return new File(j(r2), "apminsight/CrashLogJava");
    }

    public static File a(@NonNull Context r3, String r4) {
        return new File(j(r3) + "/apminsight/CrashCommonLog/" + r4);
    }

    public static File a(File r2) {
        return new File(r2, "flog.txt");
    }

    public static File a(File r2, String r3) {
        return new File(r2, r2.getName() + r3);
    }

    public static String a(String r2) {
        return "dart_" + r2;
    }

    public static File b(@NonNull Context r2) {
        return new File(j(r2), "apminsight/CrashLogSimple");
    }

    public static File b(File r2) {
        return new File(r2, "tombstone.txt");
    }

    public static File b(String r2) {
        return new File(a(com.apm.insight.i.g(), r2), "fds.txt");
    }

    public static String b() {
        return "anr_" + com.apm.insight.i.e();
    }

    public static File c(@NonNull Context r2) {
        return new File(j(r2), "apminsight/RuntimeContext");
    }

    public static File c(File r2) {
        return new File(r2, "header.bin");
    }

    public static File c(String r2) {
        return new File(a(com.apm.insight.i.g(), r2), "threads.txt");
    }

    public static String c() {
        return String.format("ensure_%s", new Object[]{com.apm.insight.i.e()});
    }

    public static File d(@NonNull Context r2) {
        if (c != null) goto L8;
        if (r2 != null) goto L6;
        r2 = com.apm.insight.i.g();
    L6:
        c = new File(j(r2), "apminsight/CrashLogNative");
    L8:
        return c;
    }

    public static File d(File r2) {
        return new File(a(com.apm.insight.i.g(), r2.getName()), "maps.txt");
    }

    public static File d(String r2) {
        return new File(a(com.apm.insight.i.g(), r2), "meminfo.txt");
    }

    public static File e(@NonNull Context r3) {
        if (d != null) goto L6;
        d = new File(j(r3) + "/apminsight/CrashCommonLog/" + com.apm.insight.i.f());
    L6:
        return d;
    }

    public static File e(File r2) {
        return new File(r2, "callback.json");
    }

    public static File e(String r2) {
        return new File(a(com.apm.insight.i.g(), r2), "pthreads.txt");
    }

    public static File f(Context r2) {
        return new File(j(r2), "apminsight/CrashCommonLog");
    }

    public static File f(File r2) {
        return new File(r2, "upload.json");
    }

    public static File f(String r2) {
        return new File(a(com.apm.insight.i.g(), r2), "rountines.txt");
    }

    public static File g(Context r2) {
        return new File(j(r2), "apminsight/issueCrashTimes");
    }

    public static File g(File r2) {
        return new File(r2, "javastack.txt");
    }

    public static File g(String r2) {
        return new File(a(com.apm.insight.i.g(), r2), "leakd_threads.txt");
    }

    public static File h(Context r3) {
        return new File(j(r3) + "/apminsight/issueCrashTimes/current.times");
    }

    public static File h(File r2) {
        return new File(a(com.apm.insight.i.g(), r2.getName()), "logcat.txt");
    }

    public static File i(@NonNull Context r2) {
        return new File(j(r2), "apminsight/alogCrash");
    }

    public static File i(File r2) {
        return new File(a(com.apm.insight.i.g(), r2.getName()), "fds.txt");
    }

    public static File j(File r2) {
        return new File(a(com.apm.insight.i.g(), r2.getName()), "threads.txt");
    }

    public static String j(@NonNull Context r1) {
        if (TextUtils.isEmpty(a) == false) goto L9;
        a = r1.getFilesDir().getAbsolutePath();     // Catch: Exception -> L6
    L6:
        e = move-exception;
        a = "/sdcard/";
        e.printStackTrace();
    L9:
        return a;
    }

    public static File k(File r2) {
        return new File(a(com.apm.insight.i.g(), r2.getName()), "meminfo.txt");
    }

    public static File l(File r2) {
        return new File(a(com.apm.insight.i.g(), r2.getName()), "pthreads.txt");
    }

    public static File m(File r2) {
        return new File(a(com.apm.insight.i.g(), r2.getName()), "rountines.txt");
    }

    public static File n(File r2) {
        return new File(a(com.apm.insight.i.g(), r2.getName()), "leakd_threads.txt");
    }

    public static File o(File r2) {
        return new File(r2, "abortmsg.txt");
    }
}
