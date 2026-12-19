package com.yy.mediaframework.utils;

import android.os.Environment;
import android.os.StatFs;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class BasicFileUtils {
    private static Map<String, String> FILE_MIMES = null;
    private static String TAG = "BasicFileUtils";

    static {
        HashMap r0 = new HashMap();
        FILE_MIMES = r0;
        r0.put(".zip", "application/zip");
        FILE_MIMES.put(".bmp", "image/bmp");
        FILE_MIMES.put(".gif", "image/gif");
        FILE_MIMES.put(".jpe", "image/jpeg");
        FILE_MIMES.put(".jpeg", "image/jpeg");
        FILE_MIMES.put(".jpg", "image/jpeg");
        FILE_MIMES.put(".png", "image/png");
        FILE_MIMES.put(".speex", "audio/speex");
        FILE_MIMES.put(".spx", "audio/speex");
        FILE_MIMES.put(".aud", "audio/speex");
    }

    public BasicFileUtils() {
    }

    public static boolean availableMemInSDcard() {
        if (externalStorageExist() == true) goto L5;
        return false;
    L5:
        StatFs r2 = new StatFs(Environment.getExternalStorageDirectory().getPath());
        if (((((long) r2.getAvailableBlocks()) * r2.getBlockSize()) / 1024) < 10) goto L9;
        return true;
    L9:
        return false;
    }

    public static void copyFile(File r3, File r4) throws IOException {
        if (r4.exists() == false) goto L5;
        r4.delete();
    L5:
        r4.createNewFile();
        FileInputStream r0 = new FileInputStream(r3);
        int r5 = r0.available();
        if (r5 != 0) goto L8;
        r5 = 4096;
    L10:
        FileOutputStream r1 = new FileOutputStream(r4);
        byte[] r6 = new byte[r5];
    L11:
        int r7 = r0.read(r6);
        if (r7 == (-1)) goto L13;
        r1.write(r6, 0, r7);
        goto L11
    L13:
        r0.close();
        r1.flush();
        r1.close();
        return;
    L8:
        if (r5 < 1048576) goto L10;
        r5 = 1048576;
        goto L10
    }

    public static boolean copyFile(String r3, String r4) {
        copyFile(new File(r3), new File(r4));     // Catch: Exception -> L5
        return true;
    L5:
        e = move-exception;
        YMFLog.error(null, "[Util    ]", "copy file exception:%s", new Object[]{e.toString()});
        return false;
    }

    public static void createDir(String r2, boolean r3) {
        ensureDirExists(r2);
        if (r3 == true) goto L10;
        return;
    L10:
        new File(r2 + "/.nomedia").createNewFile();     // Catch: IOException -> L7
        return;
    L7:
        e = move-exception;
        YMFLog.error(null, "[Util    ]", "Create new file exception:" + e.toString());
    }

    public static File createFileOnSD(String r2, String r3) {
        if (isSDCardMounted() == false) goto L15;
        createDir(r2, true);
        String r4 = r2 + File.separator + r3;
        File r5 = new File(r4);
    L11:
        YMFLog.error(null, "[Util    ]", "create file exception: " + r4);
        return null;
    L6:
        if (r5.exists() == true) goto L16;
        if (r5.createNewFile() == true) goto L16;
        return null;
    L16:
        return r5;
    L15:
        return null;
    }

    public static void ensureDirExists(String r1) {
        File r0 = new File(r1);
        if (r0.exists() == true) goto L6;
        r0.mkdirs();
        return;
    }

    public static boolean externalStorageExist() {
        String r0 = Environment.getExternalStorageState();
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.equalsIgnoreCase("mounted");
    }

    public static String getDirOfFilePath(String r3) {
        if (StringUtils.isNullOrEmpty(r3) == false) goto L5;
        return null;
    L5:
        int r0 = r3.lastIndexOf(File.separatorChar);
        if (r0 != (-1)) goto L9;
        return null;
    L9:
        return r3.substring(0, r0);
    }

    public static String getFileExt(String r2) {
        int r0 = r2.lastIndexOf(".");
        if (r0 != (-1)) goto L6;
        return "";
    L6:
        return r2.toLowerCase().substring(r0);
    }

    public static String getFileMime(String r1) {
        String r2 = FILE_MIMES.get(getFileExt(r1));
        if (r2 == null) goto L5;
        return r2;
    L5:
        return "*/*";
    }

    public static String getFileName(String r1) {
        if (r1 == null) goto L7;
        int r0 = r1.lastIndexOf("/") + 1;
        if (r0 > 0) goto L6;
        return null;
    L6:
        return r1.substring(r0);
    L7:
        return null;
    }

    public static boolean isFileExisted(String r6) {
        if (StringUtils.isNullOrEmpty(r6) == false) goto L13;
        return false;
    L13:
        File r0 = new File(r6);     // Catch: Exception -> L12
        if (r0.exists() == false) goto L15;
        if (r0.length() <= 0) goto L16;
        return true;
    L16:
        return false;
    L15:
        return false;
    L17:
        return false;
    }

    public static boolean isSDCardMounted() {
        return availableMemInSDcard();
    }

    public static void removeDir(String r4) {
        File r0 = new File(r4);
        if (r0.isDirectory() == false) goto L11;
        File[] r5 = r0.listFiles();
        if (r5 == null) goto L11;
        if (r5.length <= 0) goto L11;
        int r1 = r5.length;
        int r2 = 0;
    L9:
        if (r2 >= r1) goto L11;
        r5[r2].delete();
        r2 = r2 + 1;
    L11:
        r0.delete();
    }

    public static void removeFile(String r1) {
        if (StringUtils.isNullOrEmpty(r1) == true) goto L6;
        new File(r1).delete();
        return;
    }

    public static void renameFile(String r3, String r4) {
        new File(r3).renameTo(new File(r4));     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        YMFLog.error(null, "[Util    ]", "renameFile fail, oldFile:%s, exception:%s", new Object[]{r3, e.toString()});
    }

    public static void rm(File r3) {
        if (r3.exists() == true) goto L5;
        return;
    L5:
        if (r3.isDirectory() == false) goto L9;
        File[] r4 = (File[]) FP.ref(r3.listFiles());
        int r0 = r4.length;
        int r1 = 0;
    L7:
        if (r1 >= r0) goto L13;
        rm(r4[r1]);
        r1 = r1 + 1;
        goto L7
    L13:
        return;
    L9:
        r3.delete();
    }

    public static void rm(String r1) {
        rm(new File(r1));
    }
}
