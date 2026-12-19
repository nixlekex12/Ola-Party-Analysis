package com.xiaomi.push;

import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class i {
    public static long a() {
        if (b() == false) goto L5;
        return 0;
    L5:
        File r0 = Environment.getExternalStorageDirectory();
        if (r0 != null) goto L8;
    L13:
        return 0;
    L8:
        if (TextUtils.isEmpty(r0.getPath()) == true) goto L13;
        StatFs r3 = new StatFs(r0.getPath());     // Catch: Throwable -> L14
        return r3.getBlockSize() * (((long) r3.getAvailableBlocks()) - 4);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m581a() {
        return Environment.getExternalStorageState().equals("removed");
    L4:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        return true;
    }

    public static boolean b() {
        return true ^ Environment.getExternalStorageState().equals("mounted");
    L6:
        e = move-exception;
        Log.e("XMPush-", "check SDCard is busy: " + e);
        return true;
    }

    public static boolean c() {
        if (a() > 102400) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean d() {
        if (b() == false) goto L5;
    L9:
        return false;
    L5:
        if (c() == true) goto L9;
        if (m581a() == true) goto L9;
        return true;
    }
}
