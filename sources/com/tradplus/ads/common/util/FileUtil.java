package com.tradplus.ads.common.util;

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

    private static long getAvailableExternalMemorySize() {
        if (hasSDCard() == true) goto L11;
    L9:
        return 0;
    L11:
        StatFs r3 = new StatFs(Environment.getExternalStorageDirectory().getPath());     // Catch: Exception -> L7 Error -> L10
        goto L9
    L6:
        return ((long) r3.getAvailableBlocks()) * r3.getBlockSize();
    L7:
        e = move-exception;
        e.printStackTrace();
        goto L9
    }

    public static File getFileSaveFile(Context r3) {
        File r1 = null;
        if (PrivacyDataInfo.getInstance().getOSVersion() >= 18) goto L22;
    L11:
        File r0 = null;
    L12:
        if (r0 == null) goto L14;
    L18:
        r1 = r0;
    L19:
        if (r1 == null) goto L21;
        return r1;
    L21:
        return new File(r3.getFilesDir().getAbsoluteFile().getAbsolutePath());
    L14:
        if (hasSDCardPermission(r3) == false) goto L18;
        r0 = getRandomFileDir(new File(Environment.getExternalStorageDirectory().getPath() + File.separator + r3.getPackageName()));
        if (hasEnoughSpace() == true) goto L18;
    L22:
        File r2 = r3.getExternalFilesDir(null);     // Catch: Throwable -> L9
        if (r2 == null) goto L11;
        r0 = getRandomFileDir(r2);     // Catch: Throwable -> L9
        if (r0 == null) goto L12;
        return r0;
    L9:
        th = move-exception;
        th.printStackTrace();
        goto L11
    }

    private static File getRandomFileDir(File r3) {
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

    private static boolean hasEnoughSpace() {
        if (getAvailableExternalMemorySize() <= 31457280) goto L5;
        return true;
    L5:
        return false;
    }

    private static boolean hasSDCard() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    private static boolean hasSDCardPermission(Context r3) {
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

    public static String hashKeyForDisk(String r0) {
        return CMData.getS256(r0);
    }
}
