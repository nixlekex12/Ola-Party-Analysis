package com.huawei.secure.android.common.util;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
public class ZipUtil {
    public ZipUtil() {
    }

    @SuppressLint({"NewApi"})
    private static List<File> a(File r17, File r18, long r19, boolean r21) {
        ZipFile r3 = null;
        FileOutputStream r4 = null;
        r4 = null;
        r3 = null;
        if (r17 == null) goto L80;
        if (r18 == null) goto L80;
        boolean r5 = true;
        ArrayList r6 = new ArrayList();
        boolean r7 = false;
        ZipFile r8 = new ZipFile(r17);     // Catch: Throwable -> L68 IOException -> L70
        Enumeration<? extends ZipEntry> r0 = r8.entries();     // Catch: Throwable -> L64 IOException -> L66
        int r9 = 0;
    L10:
        if (r0.hasMoreElements() == false) goto L60;
        ZipEntry r10 = r0.nextElement();     // Catch: IllegalArgumentException -> L58 Throwable -> L64 IOException -> L66
        String r11 = r10.getName();     // Catch: Throwable -> L64 IOException -> L66
        if (TextUtils.isEmpty(r11) == true) goto L10;
        String r12 = Normalizer.normalize(r11, Normalizer.Form.NFKC);     // Catch: Throwable -> L64 IOException -> L66
        if (e(r12) == true) goto L17;
        File r13 = new File(r18, r12.replaceAll("\\\\", "/"));     // Catch: Throwable -> L64 IOException -> L66
        if (r21 == true) goto L21;
    L25:
        r6.add(r13);     // Catch: Throwable -> L64 IOException -> L66
        if (r10.isDirectory() == true) goto L28;
        if (b(r13) == false) goto L29;
        BufferedInputStream r14 = new BufferedInputStream(r8.getInputStream(r10));     // Catch: Throwable -> L54
        FileOutputStream r15 = new FileOutputStream(r13);     // Catch: Throwable -> L52
        BufferedOutputStream r16 = new BufferedOutputStream(r15);     // Catch: Throwable -> L49
        byte[] r110 = new byte[Segment.SHARE_MINIMUM];     // Catch: Throwable -> L47
    L39:
        int r111 = r14.read(r110);     // Catch: Throwable -> L47
        if (r111 == (-1)) goto L46;
        r9 = r9 + r111;     // Catch: Throwable -> L47
        if (r9 > r19) goto L43;
        r16.write(r110, 0, r111);     // Catch: Throwable -> L47
        goto L39
    L43:
        Log.e("ZipUtil", "unzipFileNew: over than top size");     // Catch: Throwable -> L47
        r5 = false;
    L46:
        IOUtil.closeSecure(r14);     // Catch: Throwable -> L64 IOException -> L66
        IOUtil.closeSecure(r16);     // Catch: Throwable -> L64 IOException -> L66
        IOUtil.closeSecure(r15);     // Catch: Throwable -> L64 IOException -> L66
    L47:
        th = th;
    L51:
        r4 = r15;
    L56:
        IOUtil.closeSecure(r14);     // Catch: Throwable -> L64 IOException -> L66
        IOUtil.closeSecure(r16);     // Catch: Throwable -> L64 IOException -> L66
        IOUtil.closeSecure(r4);     // Catch: Throwable -> L64 IOException -> L66
        throw th;     // Catch: Throwable -> L64 IOException -> L66
    L49:
        th = th;
        r16 = null;
    L52:
        th = th;
        r16 = null;
    L54:
        th = th;
        r14 = null;
        r16 = null;
    L29:
        IOUtil.closeSecure(r8);
        a(r6);
        return null;
    L28:
        if (a(r13) == true) goto L10;
    L21:
        if (r13.exists() == false) goto L25;
        if (r13.isFile() == false) goto L25;
        e(r13);     // Catch: Throwable -> L64 IOException -> L66
        goto L25
    L17:
        Log.e("ZipUtil", "zipPath is a invalid path: " + d(r12));     // Catch: Throwable -> L64 IOException -> L66
    L61:
        IOUtil.closeSecure(r8);
        if (r7 == true) goto L73;
    L63:
        a(r6);
    L73:
        return r6;
    L58:
        Log.e("ZipUtil", "entries.nextElement IllegalArgumentException");     // Catch: Throwable -> L64 IOException -> L66
        goto L10
    L60:
        r7 = r5;
    L66:
        e = e;
        r3 = r8;
    L91:
        Log.e("ZipUtil", "unzip new IOException : " + e.getMessage());     // Catch: Throwable -> L74
        IOUtil.closeSecure(r3);
    L74:
        th = th;
        r5 = false;
    L76:
        IOUtil.closeSecure(r3);
        if (r5 == true) goto L79;
        a(r6);
    L79:
        throw th;
    L64:
        th = th;
        r3 = r8;
        goto L76
    L70:
        e = e;
    L68:
        th = th;
    L80:
        return null;
    }

    private static void a(FileInputStream r0, BufferedOutputStream r1, ZipInputStream r2, FileOutputStream r3) {
        IOUtil.closeSecure(r0);
        IOUtil.closeSecure(r1);
        IOUtil.closeSecure(r2);
        IOUtil.closeSecure(r3);
    }

    private static void a(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
        return;
    L5:
        if (e(r1) == false) goto L10;
        Log.e("ZipUtil", "IllegalArgumentException--path is not a standard path");
        throw new IllegalArgumentException("path is not a standard path");
    }

    private static boolean a(File r1) {
        if (r1 != null) goto L4;
    L11:
        return false;
    L4:
        if (r1.exists() == false) goto L9;
        if (r1.isDirectory() == false) goto L11;
    L10:
        return true;
    L9:
        if (r1.mkdirs() == false) goto L11;
        goto L10
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v9 */
    private static boolean a(String r12, long r13, int r15) {
        boolean r2 = false;
        ?? r3 = 0;
        r3 = 0;
        r3 = 0;
        ZipFile r4 = new ZipFile(r12);     // Catch: Throwable -> L23 IOException -> L25
        Enumeration<? extends ZipEntry> r14 = r4.entries();     // Catch: Throwable -> L19 IOException -> L21
        long r5 = 0;
        int r6 = 0;
    L6:
        if (r14.hasMoreElements() == false) goto L16;
        ZipEntry r7 = r14.nextElement();     // Catch: Throwable -> L19 IOException -> L21
        r5 = r5 + r7.getSize();     // Catch: Throwable -> L19 IOException -> L21
        r6 = r6 + 1;     // Catch: Throwable -> L19 IOException -> L21
        if (e(r7.getName()) == true) goto L14;
        if (r6 >= r15) goto L14;
        if (r5 > r13) goto L14;
        if (r7.getSize() != (-1)) goto L6;
    L14:
        LogsUtil.e("ZipUtil", "File name is invalid or too many files or too big");     // Catch: Throwable -> L19 IOException -> L21
        r3 = r6;
    L17:
        r4.close();     // Catch: IOException -> L30
    L37:
        return r2;
    L30:
        LogsUtil.e("ZipUtil", "close zipFile IOException ");
        goto L37
    L16:
        r2 = true;
        r3 = r6;
    L21:
        e = e;
        r3 = r4;
    L26:
        LogsUtil.e("ZipUtil", "not a valid zip file, IOException : " + e.getMessage());     // Catch: Throwable -> L23
        if (r3 == 0) goto L37;
        r3.close();     // Catch: IOException -> L30
    L19:
        th = th;
        r3 = r4;
    L32:
        if (r3 != 0) goto L44;
    L36:
        throw th;
    L44:
        r3.close();     // Catch: IOException -> L35
    L35:
        LogsUtil.e("ZipUtil", "close zipFile IOException ");
    L23:
        th = th;
    L25:
        e = e;
        goto L26
    L48:
        LogsUtil.e("ZipUtil", "close zipFile IOException ");
        goto L37
    }

    private static boolean a(String r3, String r4, long r5, int r7) throws SecurityCommonException {
        if (TextUtils.isEmpty(r3) == false) goto L5;
    L21:
        String r6 = "zip file is not valid";
    L19:
        LogsUtil.e("ZipUtil", r6);
        return false;
    L5:
        if (e(r3) == true) goto L21;
        if (TextUtils.isEmpty(r4) == false) goto L10;
    L18:
        r6 = "target directory is not valid";
        goto L19
    L10:
        if (e(r4) == true) goto L18;
        if (a(r3, r5, r7) == false) goto L16;
        return true;
    L16:
        LogsUtil.e("ZipUtil", "zip file contains valid chars or too many files");
        throw new SecurityCommonException("unsecure zipfile!");
    }

    private static boolean a(List<File> r2) {
        Iterator<File> r3 = r2.iterator();     // Catch: Exception -> L9
    L4:
        if (r3.hasNext() == false) goto L7;
        e(r3.next());     // Catch: Exception -> L9
        goto L4
    L7:
        return true;
    L9:
        e = move-exception;
        LogsUtil.e("ZipUtil", "unzip fail delete file failed" + e.getMessage());
        return false;
    }

    private static File b(String r1) {
        a(r1);
        return new File(r1);
    }

    private static boolean b(File r2) {
        if (r2 != null) goto L6;
        return false;
    L6:
        if (r2.exists() == false) goto L10;
        return r2.isFile();
    L10:
        if (a(r2.getParentFile()) == true) goto L16;
        return false;
    L16:
        return r2.createNewFile();
    L14:
        Log.e("ZipUtil", "createOrExistsFile IOException ");
        return false;
    }

    private static File c(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L6;
        return null;
    L6:
        return b(r1);
    }

    private static void c(File r1) {
        if (r1 != null) goto L5;
        return;
    L5:
        if (r1.delete() == true) goto L8;
        LogsUtil.e("ZipUtil", "delete file error");
        return;
    }

    private static String d(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return r2;
    L5:
        int r0 = r2.lastIndexOf(File.separator);
        if (r0 != (-1)) goto L9;
        return r2;
    L9:
        return r2.substring(r0 + 1);
    }

    private static void d(File r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        if (r1.exists() == false) goto L7;
        return;
    L7:
        if (r1.mkdirs() == true) goto L11;
        LogsUtil.e("ZipUtil", "mkdirs error , files exists or IOException.");
        return;
    }

    private static void e(File r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.isFile() == false) goto L9;
        c(r4);
        return;
    L9:
        if (r4.isDirectory() == false) goto L22;
        File[] r0 = r4.listFiles();
        if (r0 != null) goto L13;
    L19:
        c(r4);
        return;
    L13:
        if (r0.length == 0) goto L19;
        int r1 = r0.length;
        int r2 = 0;
    L16:
        if (r2 >= r1) goto L18;
        e(r0[r2]);
        r2 = r2 + 1;
        goto L16
    L18:
        c(r4);
        return;
    }

    private static boolean e(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L7;
        Log.e("ZipUtil", "isContainInvalidStr: name is null");
        return true;
    L7:
        if (r2.contains("../") == false) goto L9;
        return true;
    L9:
        if (r2.contains("..\\") == false) goto L11;
        return true;
    L11:
        if (r2.contains("..") == false) goto L13;
        return true;
    L13:
        if (r2.contains("./") == false) goto L15;
        return true;
    L15:
        if (r2.contains(".\\.\\") == false) goto L17;
        return true;
    L17:
        if (r2.contains("%00") == true) goto L26;
        return false;
    L26:
        return true;
    }

    @Deprecated
    public static boolean unZip(String r17, String r18, long r19, int r21, boolean r22) throws SecurityCommonException {
        String r0 = r18;
        boolean r3 = false;
        r3 = false;
        r3 = false;
        if (a(r17, r18, r19, r21) == true) goto L5;
        return false;
    L5:
        String r2 = File.separator;
        if (r0.endsWith(r2) == true) goto L8;
    L10:
        boolean r4 = true;
        int r5 = 4096;
        byte[] r6 = new byte[4096];
        ArrayList r7 = new ArrayList();
        FileInputStream r8 = null;
        BufferedOutputStream r9 = null;
        r8 = null;
        FileInputStream r10 = new FileInputStream(r17);     // Catch: Throwable -> L76 IOException -> L78
    L103:
        ZipInputStream r11 = new ZipInputStream(new BufferedInputStream(r10));     // Catch: Throwable -> L70 IOException -> L73
        FileOutputStream r12 = null;
        int r13 = 0;
    L93:
        ZipEntry r14 = r11.getNextEntry();     // Catch: Throwable -> L50 IOException -> L67
        if (r14 == null) goto L63;
        String r15 = r14.getName().replaceAll("\\\\", "/");     // Catch: Throwable -> L50 IOException -> L67
        File r16 = new File(r0, r15);     // Catch: Throwable -> L50 IOException -> L67
        String r110 = Normalizer.normalize(r15, Normalizer.Form.NFKC);     // Catch: Throwable -> L50 IOException -> L67
        if (e(r110) == true) goto L18;
        if (r22 == false) goto L26;
        if (r16.exists() == false) goto L26;
        if (r16.isFile() == false) goto L26;
        e(r16);     // Catch: Throwable -> L50 IOException -> L67
    L26:
        if (r14.isDirectory() == false) goto L28;
        d(r16);     // Catch: Throwable -> L50 IOException -> L67
        r7.add(r16);     // Catch: Throwable -> L50 IOException -> L67
    L89:
        r11.closeEntry();     // Catch: Throwable -> L50 IOException -> L52
        r5 = 4096;
    L52:
        e = e;
        FileOutputStream r111 = r12;
        BufferedOutputStream r112 = r9;
        FileOutputStream r20 = r111;
    L58:
        FileOutputStream r113 = r20;
    L75:
        r8 = r10;
    L95:
        LogsUtil.e("ZipUtil", "Unzip IOException : " + e.getMessage());     // Catch: Throwable -> L86
        r10 = r8;
        r9 = r112;
        r12 = r113;
    L82:
        a(r10, r9, r11, r12);
        if (r3 == true) goto L85;
        a(r7);
    L85:
        return r3;
    L86:
        th = th;
    L87:
        a(r8, r112, r11, r113);
        throw th;
    L28:
        File r114 = r16.getParentFile();     // Catch: Throwable -> L50 IOException -> L67
        if (r114 != null) goto L31;
    L33:
        r113 = new FileOutputStream(r16);     // Catch: Throwable -> L50 IOException -> L67
        r112 = new BufferedOutputStream(r113);     // Catch: Throwable -> L59 IOException -> L61
    L97:
        int r23 = r11.read(r6, r3 ? 1 : 0, r5);     // Catch: Throwable -> L54 IOException -> L56
    L37:
        if (r23 == (-1)) goto L46;
        r13 = r13 + r23;
        if (r13 > r19) goto L91;
        r3 = false;
        r112.write(r6, 0, r23);     // Catch: Throwable -> L54 IOException -> L56
        r5 = 4096;
        goto L97
    L91:
        Log.e("ZipUtil", "unzip  over than top size");     // Catch: IOException -> L42 Throwable -> L54
        r4 = false;
        r3 = false;
    L42:
        e = e;
        r20 = r113;
        r3 = false;
    L46:
        r7.add(r16);     // Catch: Throwable -> L54 IOException -> L56
        r112.flush();     // Catch: Throwable -> L54 IOException -> L56
        IOUtil.closeSecure(r112);     // Catch: Throwable -> L54 IOException -> L56
        IOUtil.closeSecure(r113);     // Catch: Throwable -> L54 IOException -> L56
        r9 = r112;
        r12 = r113;
    L54:
        th = th;
    L72:
        r8 = r10;
    L56:
        e = e;
        r20 = r113;
        goto L58
    L61:
        e = e;
    L69:
        r112 = r9;
    L59:
        th = th;
    L66:
        r112 = r9;
        goto L72
    L31:
        if (r114.exists() == true) goto L33;
        d(r114);     // Catch: Throwable -> L50 IOException -> L67
        goto L33
    L18:
        Log.e("ZipUtil", "zipPath is a invalid path: " + d(r110));     // Catch: Throwable -> L50 IOException -> L67
        r4 = false;
    L63:
        IOUtil.closeSecure(r11);     // Catch: Throwable -> L50 IOException -> L67
        IOUtil.closeSecure(r10);     // Catch: Throwable -> L50 IOException -> L67
        r3 = r4;
        goto L82
    L67:
        e = e;
        r113 = r12;
    L50:
        th = th;
        r113 = r12;
        goto L66
    L73:
        e = e;
        r11 = null;
        r112 = null;
        r113 = null;
    L70:
        th = th;
        r11 = null;
        r112 = null;
        r113 = null;
    L78:
        e = e;
        r11 = null;
        r112 = null;
        r113 = null;
    L76:
        th = th;
        r11 = null;
        r112 = null;
        r113 = null;
        goto L87
    L8:
        if (r18.length() <= r2.length()) goto L10;
        r0 = r0.substring(0, r18.length() - r2.length());
        goto L10
    }

    @Deprecated
    public static boolean unZip(String r6, String r7, boolean r8) throws SecurityCommonException {
        return unZip(r6, r7, 104857600, 100, r8);
    }

    public static List<File> unZipNew(String r2, String r3, long r4, int r6, boolean r7) throws SecurityCommonException {
        if (a(r2, r3, r4, r6) == true) goto L6;
        return null;
    L6:
        String r8 = File.separator;
        if (r3.endsWith(r8) == false) goto L12;
        if (r3.length() <= r8.length()) goto L12;
        r3 = r3.substring(0, r3.length() - r8.length());
    L12:
        return a(c(r2), c(r3), r4, r7);
    }

    public static List<File> unZipNew(String r6, String r7, boolean r8) throws SecurityCommonException {
        return unZipNew(r6, r7, 104857600, 100, r8);
    }
}
