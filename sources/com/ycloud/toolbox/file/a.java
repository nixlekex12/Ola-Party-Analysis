package com.ycloud.toolbox.file;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.ycloud.toolbox.log.c;
import com.ycloud.toolbox.sys.b;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static String a = "FileUtils";
    public static final String[] b = null;
    public static final String[] c = null;
    public static final String[] d = null;
    public static final String[] e = null;
    public static final String[] f = null;
    public static final String[] g = null;
    private static final HashSet<String> h = null;
    private static final HashSet<String> i = null;
    private static final HashSet<String> j = null;
    private static final HashSet<String> k = null;
    private static final HashSet<String> l = null;
    private static final HashSet<String> m = null;
    public static int n;
    public static int o;
    public static final String[] p = null;

    static {
        String[] r4 = {"bmp", "jpg", "jpeg", "png"};
        b = r4;
        String[] r7 = {"mp4", "ts"};
        c = r7;
        String[] r0 = {"png", "jpg", "jpeg", "bmp", "gif"};
        d = r0;
        String[] r3 = {"mp4", "ts", "mp3", "wav"};
        e = r3;
        String[] r1 = {"mp3", "wav"};
        f = r1;
        String[] r2 = {"mov", "mp4", "3gp"};
        g = r2;
        h = new HashSet(Arrays.asList(r4));
        i = new HashSet(Arrays.asList(r7));
        j = new HashSet(Arrays.asList(r0));
        k = new HashSet(Arrays.asList(r3));
        l = new HashSet(Arrays.asList(r1));
        m = new HashSet(Arrays.asList(r2));
        n = 0;
        o = 1;
        p = new String[]{"/sdcard/", "/mnt/extSdCard", "/storage/sdcard1", "/storage/external_storage/sda1", "/storage/ext_sd", "/mnt/sdcard/sdcard1", "/mnt/sdcard2", "/mnt/D", "/mnt/sdcard/extern_sd", "/mnt/sdcard/extStorages/SdCard", "/mnt/sdcard/external-sd", "/mnt/sdcard/sdcard2", "/mnt/extern-sd", "/mnt/ext_sdcard", "/mnt/external1"};
    }

    public static boolean a(String r4) {
        int r0 = r4.lastIndexOf("/");
        if (r0 >= 0) goto L7;
        c.e(a, "checkDirAvailable path is invalid:" + r4);
        return false;
    L7:
        return c(new File(r4.substring(0, r0)));
    }

    public static boolean b(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
        return false;
    L5:
        if (new File(r1).isFile() == false) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean c(File r4) {
        if (r4 != null) goto L4;
        return false;
    L4:
        if (r4.exists() == true) goto L6;
        return false;
    L6:
        if (r4.canRead() == true) goto L8;
        return false;
    L8:
        if (r4.canWrite() == true) goto L10;
        return false;
    L10:
        if (r4.isDirectory() == false) goto L12;
        return true;
    L12:
        if (r4.isFile() == true) goto L14;
        return false;
    L14:
        if (r4.length() <= 0) goto L24;
        return true;
    L24:
        return false;
    }

    public static boolean d(String r5) {
        if (TextUtils.isEmpty(r5) == true) goto L16;
        File r0 = new File(r5);
        if (r0.exists() == false) goto L16;
        if (r0.canRead() == false) goto L16;
        if (r0.isDirectory() == false) goto L11;
        return true;
    L11:
        if (r0.isFile() == false) goto L16;
        if (r0.length() <= 0) goto L16;
        return true;
    L16:
        c.e(a, "File " + r5 + " not Exist! ");
        return false;
    }

    public static void e(String r5, String r6) {
        File r0 = new File(r5);
        FileInputStream r7 = null;
        FileChannel r8 = null;
        r8 = null;
        r7 = null;
        FileInputStream r1 = new FileInputStream(r0);     // Catch: Throwable -> L33 IOException -> L36
        FileChannel r2 = r1.getChannel();     // Catch: Throwable -> L27 IOException -> L30
    L63:
        File r3 = new File(r6);     // Catch: Throwable -> L23 IOException -> L25
        if (r3.exists() == false) goto L8;
    L11:
        FileOutputStream r4 = new FileOutputStream(new File(r6));     // Catch: Throwable -> L23 IOException -> L25
        r8 = r4.getChannel();     // Catch: Throwable -> L19 IOException -> L21
        ByteBuffer r9 = ByteBuffer.allocate(2048);     // Catch: Throwable -> L19 IOException -> L21
    L13:
        r9.clear();     // Catch: Throwable -> L19 IOException -> L21
        if (r2.read(r9) <= 0) goto L15;
        r9.flip();     // Catch: Throwable -> L19 IOException -> L21
        r8.write(r9);     // Catch: Throwable -> L19 IOException -> L21
    L15:
        r1.close();     // Catch: IOException -> L42
        r2.close();     // Catch: IOException -> L42
        r4.close();     // Catch: IOException -> L42
        r8.close();     // Catch: IOException -> L42
    L53:
        return;
    L21:
        e = move-exception;
        FileChannel r10 = r8;
        r7 = r1;
        IOException r11 = e;
    L56:
        r11.printStackTrace();     // Catch: Throwable -> L45
        r7.close();     // Catch: IOException -> L42
        r2.close();     // Catch: IOException -> L42
        r4.close();     // Catch: IOException -> L42
        r10.close();     // Catch: IOException -> L42
    L45:
        Throwable th = th;
    L51:
        r7.close();     // Catch: IOException -> L48
        r2.close();     // Catch: IOException -> L48
        r4.close();     // Catch: IOException -> L48
        r10.close();     // Catch: IOException -> L48
    L50:
        throw th;
    L48:
        e = move-exception;
        e.printStackTrace();
    L19:
        th = move-exception;
        r10 = r8;
        r7 = r1;
        th = th;
        goto L51
    L8:
        if (r3.isDirectory() == false) goto L10;
        r3.mkdirs();     // Catch: Throwable -> L23 IOException -> L25
        goto L11
    L10:
        r3.getParentFile().mkdirs();     // Catch: Throwable -> L23 IOException -> L25
        r3.createNewFile();     // Catch: Throwable -> L23 IOException -> L25
    L25:
        e = e;
        r4 = null;
    L32:
        r7 = r1;
    L38:
        r11 = e;
        r10 = r4;
    L23:
        th = th;
        r4 = null;
    L29:
        r7 = r1;
    L35:
        th = th;
        r10 = r4;
    L30:
        e = e;
        r2 = null;
        r4 = null;
    L27:
        th = th;
        r2 = null;
        r4 = null;
        goto L29
    L42:
        e = move-exception;
        e.printStackTrace();
        return;
    L36:
        e = e;
        r2 = null;
        r4 = null;
    L33:
        th = th;
        r2 = null;
        r4 = null;
        goto L35
    }

    public static boolean f(String r1) {
        File r0 = new File(r1);
        if (r0.exists() == false) goto L7;
        return true;
    L7:
        return r0.mkdirs();
    }

    public static boolean g(String r4) {
        if (r4 != null) goto L4;
        c.e(a, " createFile Error, path is null");
    L4:
        File r0 = new File(r4);
        if (r0.exists() == false) goto L13;
        return true;
    L13:
        return r0.createNewFile();
    L8:
        e = move-exception;
        c.l(a, r4 + " createFile Error");
        e.printStackTrace();
        return false;
    }

    public static void h(String r3) {
        File r0 = new File(r3);
        if (r0.isDirectory() == false) goto L8;
        File[] r4 = r0.listFiles();
        int r1 = 0;
    L6:
        if (r1 >= r4.length) goto L8;
        h(r4[r1].getAbsolutePath());
        r1 = r1 + 1;
    L8:
        r0.delete();
    }

    public static boolean i(File r3) {
        if (r3 == null) goto L5;
        File r1 = new File(r3.getParent() + File.separator + System.currentTimeMillis());
        r3.renameTo(r1);
        return r1.delete();
    L5:
        return false;
    }

    public static boolean j() {
        String r0 = Environment.getExternalStorageState();
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.equalsIgnoreCase("mounted");
    }

    public static String k(Context r4) {
        if ("mounted".equals(Environment.getExternalStorageState()) == false) goto L5;
    L10:
        File r0 = r4.getExternalFilesDir(Environment.DIRECTORY_MOVIES);
        if (r0 != null) goto L13;
        r0 = r4.getExternalCacheDir();
    L13:
        if (r0 != null) goto L28;
        int r1 = 0;
    L15:
        String[] r2 = p;
        if (r1 >= r2.length) goto L23;
        File r3 = new File(r2[r1]);
        if (r3.exists() == false) goto L22;
        if (r3.canWrite() == false) goto L22;
        r0 = r3;
    L22:
        r1 = r1 + 1;
        goto L15
    L23:
        if (r0 == null) goto L28;
        String r5 = r4.getPackageName();
        File r6 = new File(r0.getPath(), "Android/data/" + r5);
        if (r6.exists() == true) goto L27;
        r6.mkdir();
    L27:
        r0 = r6;
    L28:
        if (r0 != null) goto L31;
        return null;
    L31:
        return r0.getAbsolutePath();
    L5:
        if (o() == false) goto L10;
        r0 = r4.getFilesDir();
        if (r0 != null) goto L13;
        r0 = r4.getCacheDir();
        goto L13
    }

    public static String l() {
        if (Environment.getExternalStorageState().equalsIgnoreCase("mounted") == false) goto L5;
        File r0 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES), "");
    L10:
        if (r0.exists() == true) goto L16;
        if (r0.mkdirs() == true) goto L16;
        return null;
    L16:
        return r0.getPath();
    L5:
        com.ycloud.toolbox.sys.c r1 = com.ycloud.toolbox.sys.c.c();
        r1.d();
        b r2 = r1.a();
        if (r2 == null) goto L8;
        r0 = new File(r2.a() + "/Movies/");
        goto L10
    L8:
        r0 = new File("/mnt/sdcard2/Movies/");
        goto L10
    }

    public static String m() {
        return Environment.getExternalStorageDirectory().getPath();
    }

    public static boolean n() {
        return true;
    }

    public static boolean o() {
        if (n() == false) goto L7;
        return Environment.isExternalStorageRemovable();
    L7:
        return "removed".equals(Environment.getExternalStorageState());
    }

    public static int p(String r4, byte[] r5) {
        FileOutputStream r1 = new FileOutputStream(r4);     // Catch: IOException -> L5 FileNotFoundException -> L7
        r1.write(r5);     // Catch: IOException -> L5 FileNotFoundException -> L7
        r1.flush();     // Catch: IOException -> L5 FileNotFoundException -> L7
        r1.close();     // Catch: IOException -> L5 FileNotFoundException -> L7
        return 0;
    L7:
        e = move-exception;
        c.e(a, String.format(Locale.getDefault(), "%s not found: %s", new Object[]{r4, e.toString()}));
        return -1;
    L5:
        e = move-exception;
        c.e(a, "IOException: " + e.getMessage());
        return -1;
    }
}
