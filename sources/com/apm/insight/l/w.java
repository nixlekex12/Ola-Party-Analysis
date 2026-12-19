package com.apm.insight.l;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class w {
    public static long a(File r2) {
        return new StatFs(r2.getPath()).getTotalBytes();
    L4:
        return 0;
    }

    public static JSONObject a(Context r3) {
        JSONObject r4 = new JSONObject();
        r4.put("inner_free", b());     // Catch: Throwable -> L5
        r4.put("inner_total", c());     // Catch: Throwable -> L5
        r4.put("sdcard_free", f());     // Catch: Throwable -> L5
        r4.put("sdcard_total", g());     // Catch: Throwable -> L5
        r4.put("inner_free_real", d());     // Catch: Throwable -> L5
        r4.put("inner_total_real", e());     // Catch: Throwable -> L5
    L4:
        return r4;
    }

    public static boolean a() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    private static long b() {
        return b(Environment.getRootDirectory());
    L4:
        return 0;
    }

    public static long b(File r2) {
        return new StatFs(r2.getPath()).getFreeBytes();
    L4:
        return 0;
    }

    private static long c() {
        return a(Environment.getRootDirectory());
    L4:
        return 0;
    }

    private static long d() {
        return b(com.apm.insight.i.g().getFilesDir());
    L4:
        return 0;
    }

    private static long e() {
        return a(com.apm.insight.i.g().getFilesDir());
    L4:
        return 0;
    }

    private static long f() {
        if (a() == false) goto L6;
        return Environment.getExternalStorageDirectory().getFreeSpace();
    L6:
        return 0;
    L11:
        return 0;
    }

    private static long g() {
        if (a() == false) goto L6;
        return Environment.getExternalStorageDirectory().getTotalSpace();
    L6:
        return 0;
    L11:
        return 0;
    }
}
