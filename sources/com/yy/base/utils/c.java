package com.yy.base.utils;

import android.os.Environment;
import android.os.StatFs;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
class c {
    private static Map<String, String> a;

    static {
        HashMap r0 = new HashMap();
        a = r0;
        r0.put(".zip", "application/zip");
        a.put(".bmp", "image/bmp");
        a.put(".gif", "image/gif");
        a.put(".jpe", "image/jpeg");
        a.put(".jpeg", "image/jpeg");
        a.put(".jpg", "image/jpeg");
        a.put(".png", "image/png");
        a.put(".speex", "audio/speex");
        a.put(".spx", "audio/speex");
        a.put(".aud", "audio/speex");
    }

    c() {
    }

    public static boolean a() {
        if (e() == true) goto L5;
        return false;
    L5:
        StatFs r2 = new StatFs(Environment.getExternalStorageDirectory().getPath());
        if (((((long) r2.getAvailableBlocks()) * r2.getBlockSize()) / 1024) >= 10) goto L8;
        return false;
    L8:
        return true;
    }

    public static void b(String r1, boolean r2) {
        d(r1);
        if (r2 == false) goto L14;
        File r3 = new File(r1 + "/.nomedia");
    L9:
        e = move-exception;
        Log.e("BasicFileUtils", "Empty Catch on createDir", e);
        return;
    L6:
        if (r3.exists() == true) goto L15;
        r3.createNewFile();     // Catch: IOException -> L9
        return;
    L15:
        return;
    }

    public static File c(String r2, String r3) {
        if (f() == false) goto L15;
        b(r2, true);
        File r4 = new File(r2 + File.separator + r3);
        if (r4.exists() == true) goto L11;
        if (r4.createNewFile() == true) goto L11;
        return null;
    L11:
        return r4;
    L17:
        return null;
    L15:
        return null;
    }

    public static void d(String r1) {
        File r0 = new File(r1);
        if (r0.exists() == true) goto L6;
        r0.mkdirs();
        return;
    }

    public static boolean e() {
        return Environment.getExternalStorageState().equalsIgnoreCase("mounted");
    }

    public static boolean f() {
        return a();
    }
}
