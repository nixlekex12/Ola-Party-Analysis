package com.duowan.sword.utils;

import android.os.StatFs;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    public static long a(String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L6;
        return 0;
    L6:
        StatFs r0 = new StatFs(r5);
        return r0.getBlockSizeLong() * r0.getAvailableBlocksLong();
    }

    public static long b(String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L6;
        return 0;
    L6:
        StatFs r0 = new StatFs(r5);
        return r0.getBlockSizeLong() * r0.getBlockCountLong();
    }

    public static final boolean c(File r3) {
        boolean r0 = true;
        if (r3 != null) goto L6;
        return true;
    L6:
        if (r3.exists() == false) goto L10;
        r0 = r3.delete();
        if (r0 == true) goto L10;
        Log.e("FileUtil", "Failed to delete file, try to delete when exit. path: " + r3.getPath());
        r3.deleteOnExit();
    L10:
        return r0;
    }
}
