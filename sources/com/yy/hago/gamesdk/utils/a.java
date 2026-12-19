package com.yy.hago.gamesdk.utils;

import android.util.Log;
import com.yy.hago.gamesdk.interfaces.e;
import com.yy.hago.gamesdk.interfaces.f;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import okio.Segment;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static final AtomicInteger a = null;

    static {
        a = new AtomicInteger(0);
    }

    public static byte a(File r14) {
        byte r0 = 7;
        if (r14 != null) goto L5;
    L43:
        return 7;
    L5:
        if (r14.exists() == false) goto L43;
        byte r3 = 0;
        if (r14.isDirectory() == false) goto L18;
        File[] r1 = r14.listFiles();
        if (r1 == null) goto L18;
        int r4 = r1.length;
        int r5 = 0;
        byte r6 = 0;
    L12:
        if (r5 >= r4) goto L20;
        if (r6 == a(r1[r5])) goto L17;
        r6 = 6;
    L17:
        r5 = r5 + 1;
    L20:
        if (r14.delete() == true) goto L40;
        e r2 = com.yy.hago.gamesdk.a.d();
        f r7 = com.yy.hago.gamesdk.a.e();
        File r8 = new File(r14.getAbsolutePath() + System.currentTimeMillis());
        boolean r9 = r14.renameTo(r8);
        if (r9 == false) goto L25;
        boolean r13 = r8.delete();
    L26:
        if (r13 == false) goto L28;
        r0 = 0;
    L28:
        if (r7 == null) goto L37;
        String r10 = "lianyun_file/delete/" + r14.getAbsolutePath();
        long r11 = System.currentTimeMillis();
        if (r13 == false) goto L33;
        String r12 = "2";
    L36:
        r7.a(r10, r11, r12, null);
        goto L37
    L33:
        if (r9 == false) goto L35;
        r12 = "1";
        goto L36
    L35:
        r12 = "0";
    L37:
        if (r2 == null) goto L39;
        r2.e("FileUtils", "rename delete result!!!, src:" + r14.getAbsolutePath() + " ,dst:" + r8.getAbsolutePath() + ", rename:" + r9 + ", deleted:" + r13);
    L39:
        r3 = r0;
        goto L40
    L25:
        r13 = false;
    L40:
        if (r3 == r6) goto L42;
        return 6;
    L42:
        return r3;
    L18:
        r6 = 0;
        goto L20
    }

    public static boolean b(String r16, String r17, boolean r18) {
        File r4 = new File(r16);
        e r5 = com.yy.hago.gamesdk.a.d();
        ZipFile r7 = null;
        BufferedInputStream r8 = null;
        r8 = null;
        r8 = null;
        File r9 = new File(r17);     // Catch: Throwable -> L50 Exception -> L52
        a(r9);     // Catch: Throwable -> L50 Exception -> L52
        r9.mkdirs();     // Catch: Throwable -> L50 Exception -> L52
        String r10 = r9.getAbsolutePath() + "-tmp";     // Catch: Throwable -> L50 Exception -> L52
        File r11 = new File(r10);     // Catch: Throwable -> L50 Exception -> L52
        if (r11.exists() == false) goto L6;
        a(r11);     // Catch: Throwable -> L50 Exception -> L52
    L6:
        r11.mkdirs();     // Catch: Throwable -> L50 Exception -> L52
        if (r5 == null) goto L9;
        r5.i("FileUtils", "unZip zipPath: " + r16 + " descDirTmp: " + r10 + " descDir: " + r17);     // Catch: Throwable -> L50 Exception -> L52
    L9:
        ZipFile r12 = new ZipFile(r4);     // Catch: Throwable -> L50 Exception -> L52
        Enumeration<? extends ZipEntry> r0 = r12.entries();     // Catch: Exception -> L48 Throwable -> L57
        BufferedOutputStream r13 = null;
    L100:
    L46:
        e = e;
    L54:
        if (r8 != null) goto L89;
    L61:
        if (r13 != null) goto L85;
    L66:
        if (r5 == null) goto L77;
        r5.e("FileUtils", "unZip zipFilePath: " + r16 + e);     // Catch: Throwable -> L57
    L77:
        if (r12 != null) goto L92;
    L82:
        if (r18 == false) goto L84;
        r4.delete();
    L84:
        return false;
    L92:
        r12.close();     // Catch: IOException -> L80
    L80:
        e = move-exception;
        e.printStackTrace();
        goto L82
    L85:
        r13.close();     // Catch: Throwable -> L57 IOException -> L64
    L64:
        if (r5 == null) goto L66;
        r5.e("FileUtils", "unZip close bos zipFilePath: " + r16 + e);     // Catch: Throwable -> L57
        goto L66
    L89:
        r8.close();     // Catch: Throwable -> L57 IOException -> L59
    L59:
        if (r5 == null) goto L61;
        r5.e("FileUtils", "unZip close bis zipFilePath: " + r16 + e);     // Catch: Throwable -> L57
        goto L61
    L13:
        if (r0.hasMoreElements() == false) goto L35;
        ZipEntry r14 = r0.nextElement();     // Catch: Exception -> L46 Throwable -> L57
        String r15 = r14.getName();     // Catch: Exception -> L46 Throwable -> L57
        if (r15 == null) goto L100;
        if (r15.contains("../") == true) goto L100;
        BufferedInputStream r19 = new BufferedInputStream(r12.getInputStream(r14));     // Catch: Exception -> L46 Throwable -> L57
        String r20 = (r10 + "/" + r15).replaceAll("\\*", "/");     // Catch: Exception -> L33 Throwable -> L57
        new File(r20.substring(0, r20.lastIndexOf(47))).mkdirs();     // Catch: Exception -> L33 Throwable -> L57
        if (new File(r20).isDirectory() == false) goto L23;
    L22:
        r8 = r19;
        goto L100
    L23:
        BufferedOutputStream r21 = new BufferedOutputStream(new FileOutputStream(r20));     // Catch: Exception -> L33 Throwable -> L57
        byte[] r110 = new byte[Segment.SIZE];     // Catch: Exception -> L31 Throwable -> L57
    L26:
        int r111 = r19.read(r110);     // Catch: Exception -> L31 Throwable -> L57
        if (r111 <= 0) goto L29;
        r21.write(r110, 0, r111);     // Catch: Exception -> L31 Throwable -> L57
        goto L26
    L29:
        r19.close();     // Catch: Exception -> L31 Throwable -> L57
        r21.flush();     // Catch: Exception -> L31 Throwable -> L57
        r21.close();     // Catch: Exception -> L31 Throwable -> L57
        r13 = r21;
    L31:
        e = e;
        r13 = r21;
    L34:
        r8 = r19;
    L33:
        e = e;
        goto L34
    L35:
        boolean r2 = r11.renameTo(r9);     // Catch: Exception -> L46 Throwable -> L57
        if (r2 == true) goto L87;
        if (r5 == null) goto L87;
        r5.e("FileUtils", "warning unZip rename failed pathFile:" + r11.getAbsolutePath() + ", descFile: " + r9.getAbsolutePath());     // Catch: Exception -> L46 Throwable -> L57
    L87:
        r12.close();     // Catch: IOException -> L41
    L43:
        if (r18 == false) goto L45;
        r4.delete();
    L45:
        return r2;
    L41:
        e = move-exception;
        e.printStackTrace();
    L48:
        e = e;
        r13 = null;
        goto L54
    L57:
        th = move-exception;
        Throwable r1 = th;
        r7 = r12;
    L69:
        if (r7 != null) goto L94;
    L74:
        if (r18 == false) goto L114;
        r4.delete();
        throw r1;
    L114:
        throw r1;
    L94:
        r7.close();     // Catch: IOException -> L72
    L72:
        e = move-exception;
        e.printStackTrace();
    L52:
        e = e;
        r12 = null;
        r13 = null;
    L50:
        th = move-exception;
        r1 = th;
        goto L69
    }

    public static boolean c(File r5, byte[] r6, boolean r7, boolean r8) throws IOException {
        if (r6 == null) goto L39;
        if (r5 == null) goto L39;
        if (r5.exists() == false) goto L46;
    L17:
        FileOutputStream r2 = null;
        FileOutputStream r4 = new FileOutputStream(r5, r7);     // Catch: Throwable -> L32
        r4.write(r6, 0, r6.length);     // Catch: Throwable -> L30
        r4.flush();     // Catch: Throwable -> L30
        if (r8 == false) goto L40;
        FileDescriptor r9 = r4.getFD();     // Catch: Throwable -> L30
        if (r9 == null) goto L40;
        r9.sync();     // Catch: Throwable -> L30
    L40:
        r4.close();     // Catch: Exception -> L27
    L29:
        return true;
    L27:
        e = move-exception;
        Log.e("FileUtil", "File close error", e);
    L30:
        th = th;
        r2 = r4;
    L33:
        if (r2 != null) goto L42;
    L38:
        throw th;
    L42:
        r2.close();     // Catch: Exception -> L36
    L36:
        e = move-exception;
        Log.e("FileUtil", "File close error", e);
    L32:
        th = th;
        goto L33
    L46:
        File r3 = r5.getParentFile();     // Catch: Exception -> L15
        if (r3 != null) goto L11;
    L13:
        r5.createNewFile();     // Catch: Exception -> L15
        goto L17
    L11:
        if (r3.exists() == true) goto L13;
        r3.mkdirs();     // Catch: Exception -> L15
    L15:
        e = move-exception;
        Log.e("FileUtil", "Empty Catch on createNewFile", e);
    L39:
        return false;
    }
}
