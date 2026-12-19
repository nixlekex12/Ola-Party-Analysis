package com.tp.adx.sdk.util;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import com.tradplus.ads.base.util.PrivacyDataInfo;
import java.io.File;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class FileUtil {
    public FileUtil() {
    }

    public static File a(File r3) {
        File r0 = new File(r3, UUID.randomUUID() + "");
        if (r0.exists() == false) goto L6;
        r0.delete();
    L6:
        if (r0.mkdirs() == false) goto L8;
        r0.delete();
        return r3.getAbsoluteFile();
    L8:
        return null;
    }

    public static boolean a(Context r3) {
        if (r3 != null) goto L11;
        return false;
    L11:
        if (r3.getPackageManager().checkPermission("android.permission.WRITE_EXTERNAL_STORAGE", r3.getPackageName()) != 0) goto L13;
        return true;
    L13:
        return false;
    L8:
        e = move-exception;
        e.printStackTrace();
        return false;
    }

    public static File getFileSaveFile(Context r8) {
        File r1 = null;
        if (PrivacyDataInfo.getInstance().getOSVersion() >= 18) goto L32;
    L11:
        File r0 = null;
    L12:
        if (r0 == null) goto L14;
    L28:
        r1 = r0;
    L29:
        if (r1 == null) goto L31;
        return r1;
    L31:
        return new File(r8.getFilesDir().getAbsoluteFile().getAbsolutePath());
    L14:
        if (a(r8) == false) goto L28;
        r0 = a(new File(Environment.getExternalStorageDirectory().getPath() + File.separator + r8.getPackageName()));
        long r3 = 0;
        if ("mounted".equals(Environment.getExternalStorageState()) == false) goto L23;
        StatFs r5 = new StatFs(Environment.getExternalStorageDirectory().getPath());     // Catch: Error -> L19 Exception -> L20
        r3 = ((long) r5.getAvailableBlocks()) * r5.getBlockSize();
        goto L23
    L20:
        e = move-exception;
        e.printStackTrace();
    L23:
        if (r3 <= 31457280) goto L25;
        boolean r2 = true;
    L26:
        if (r2 == true) goto L28;
    L25:
        r2 = false;
        goto L26
    L32:
        File r4 = r8.getExternalFilesDir(null);     // Catch: Throwable -> L9
        if (r4 == null) goto L11;
        r0 = a(r4);     // Catch: Throwable -> L9
        if (r0 == null) goto L12;
        return r0;
    L9:
        th = move-exception;
        th.printStackTrace();
        goto L11
    }

    public static String hashKeyForDisk(String r0) {
        return CMData.getS256(r0);
    }
}
