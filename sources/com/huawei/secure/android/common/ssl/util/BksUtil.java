package com.huawei.secure.android.common.ssl.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.common.PackageConstants;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
public class BksUtil {
    private static final Uri f = null;
    private static final String[] p = null;

    static {
        f = Uri.parse("content://com.huawei.hwid");
        p = new String[]{"B92825C2BD5D6D6D1E7F39EECD17843B7D9016F611136B75441BC6F4D3F00F05", "E49D5C2C0E11B3B1B96CA56C6DE2A14EC7DAB5CCC3B5F300D03E5B4DBA44F539"};
    }

    private BksUtil() {
    }

    private static int a(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return -1;
    L5:
        File r0 = new File(r3);
        if (r0.exists() == false) goto L10;
        g.e("BksUtil", "The directory  has already exists");
        return 1;
    L10:
        if (r0.mkdirs() == false) goto L13;
        g.a("BksUtil", "create directory  success");
        return 0;
    L13:
        g.b("BksUtil", "create directory  failed");
        return -1;
    }

    private static String a(Context r3) {
        if (Build.VERSION.SDK_INT < 24) goto L5;
        StringBuilder r0 = new StringBuilder();
        Context r4 = androidx.core.content.e.a(r3);
    L6:
        r0.append(r4.getFilesDir());
        r0.append(File.separator);
        r0.append("aegis");
        return r0.toString();
    L5:
        r0 = new StringBuilder();
        r4 = r3.getApplicationContext();
        goto L6
    }

    private static String a(byte[] r6) {
        if (r6 != null) goto L4;
        return "";
    L4:
        if (r6.length == 0) goto L19;
        StringBuilder r0 = new StringBuilder();
        int r1 = r6.length;
        int r2 = 0;
    L7:
        if (r2 >= r1) goto L13;
        String r3 = Integer.toHexString(r6[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        if (r3.length() != 1) goto L11;
        r0.append('0');
    L11:
        r0.append(r3);
        r2 = r2 + 1;
        goto L7
    L13:
        return r0.toString();
    L19:
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    private static void a(InputStream r6, Context r7) {
        if (r6 == null) goto L30;
        if (r7 == null) goto L40;
        String r8 = a(r7);
        if (new File(r8).exists() == true) goto L9;
        a(r8);
    L9:
        File r1 = new File(r8, "hmsrootcas.bks");
        if (r1.exists() == false) goto L12;
        r1.delete();
    L12:
        ?? r9 = 0;
        FileOutputStream r10 = null;
        g.c("BksUtil", "write output stream ");     // Catch: IOException -> L31 Throwable -> L27
        FileOutputStream r2 = new FileOutputStream(r1);     // Catch: IOException -> L31 Throwable -> L27
        r9 = 2048(0x800, float:2.87E-42);
        byte[] r3 = new byte[2048];     // Catch: Throwable -> L21 IOException -> L23
    L16:
        int r4 = r6.read(r3, 0, 2048);     // Catch: Throwable -> L21 IOException -> L23
        if (r4 == (-1)) goto L20;
        r2.write(r3, 0, r4);     // Catch: Throwable -> L21 IOException -> L23
    L20:
        f.a(r2);
    L32:
        return;
    L23:
        r10 = r2;
    L21:
        th = th;
        r9 = r2;
    L28:
        f.a(r9);
        throw th;
    L27:
        th = th;
    L24:
        g.b("BksUtil", " IOException");     // Catch: Throwable -> L27
        f.a(r10);
        r9 = r10;
        goto L32
    L40:
        return;
    }

    private static boolean a(int r1) {
        if (r1 < 40002300) goto L5;
        return true;
    L5:
        return false;
    }

    private static byte[] a(Context r3, String r4) {
        if (r3 != null) goto L5;
    L20:
        Log.e("BksUtil", "packageName is null or context is null");
        return new byte[0];
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L20;
        PackageManager r5 = r3.getPackageManager();     // Catch: Exception -> L13 PackageManager.NameNotFoundException -> L15
        if (r5 == null) goto L19;
        PackageInfo r6 = r5.getPackageInfo(r4, 64);     // Catch: Exception -> L13 PackageManager.NameNotFoundException -> L15
        if (r6 == null) goto L19;
        return r6.signatures[0].toByteArray();
    L19:
        return new byte[0];
    L15:
        e = e;
        StringBuilder r7 = new StringBuilder();
        String r2 = "PackageManager.NameNotFoundException : ";
    L17:
        r7.append(r2);
        r7.append(e.getMessage());
        Log.e("BksUtil", r7.toString());
    L13:
        e = e;
        r7 = new StringBuilder();
        r2 = "get pm exception : ";
        goto L17
    }

    private static String b(Context r1) {
        return a(r1) + File.separator + "hmsrootcas.bks";
    }

    private static String b(byte[] r2) {
        if (r2 != null) goto L9;
        return "";
    L9:
        MessageDigest r1 = MessageDigest.getInstance("SHA-256");     // Catch: NoSuchAlgorithmException -> L7
        r1.update(r2);     // Catch: NoSuchAlgorithmException -> L7
        return a(r1.digest());
    L7:
        g.b("BksUtil", "inputstraem exception");
        return "";
    }

    private static boolean b(Context r0, String r1) {
        return "E49D5C2C0E11B3B1B96CA56C6DE2A14EC7DAB5CCC3B5F300D03E5B4DBA44F539".equalsIgnoreCase(c(a(r0, r1)));
    }

    private static boolean b(String r10) {
        if (TextUtils.isEmpty(r10) == false) goto L5;
        return false;
    L5:
        g.c("BksUtil", "hms version code is : " + r10);
        String[] r11 = r10.split("\\.");
        String[] r0 = "4.0.2.300".split("\\.");
        int r3 = r11.length;
        int r4 = r0.length;
        int r5 = Math.max(r3, r4);
        int r6 = 0;
    L7:
        if (r6 >= r5) goto L26;
        if (r6 < r3) goto L27;
        int r8 = 0;
    L13:
        if (r6 >= r4) goto L20;
        int r9 = Integer.parseInt(r0[r6]);     // Catch: Exception -> L10
    L21:
        if (r8 < r9) goto L22;
        if (r8 > r9) goto L24;
        r6 = r6 + 1;
        goto L7
    L24:
        return true;
    L22:
        return false;
    L20:
        r9 = 0;
        goto L21
    L27:
        r8 = Integer.parseInt(r11[r6]);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        g.b("BksUtil", " exception : " + e.getMessage());
        if (r6 < r4) goto L32;
        return true;
    L32:
        return false;
    L26:
        return true;
    }

    private static String c(byte[] r3) {
        if (r3 != null) goto L5;
        return "";
    L5:
        if (r3.length == 0) goto L15;
        return a(MessageDigest.getInstance("SHA-256").digest(r3));
    L9:
        e = move-exception;
        Log.e("BksUtil", "NoSuchAlgorithmException" + e.getMessage());
        return "";
    L15:
        return "";
    }

    private static boolean c(Context r1) {
        return new File(a(r1) + File.separator + "hmsrootcas.bks").exists();
    }

    private static boolean c(Context r5, String r6) {
        byte[] r7 = a(r5, r6);
        String[] r8 = p;
        int r0 = r8.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L9;
        if (r8[r2].equalsIgnoreCase(c(r7)) == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public static synchronized InputStream getBksFromTss(Context r7) {
        monitor-enter(BksUtil.class);
        g.c("BksUtil", "get bks from tss begin");     // Catch: Throwable -> L57
        if (r7 == null) goto L7;
        c.a(r7);     // Catch: Throwable -> L57
    L7:
        Context r8 = c.a();     // Catch: Throwable -> L57
        ByteArrayInputStream r1 = null;
        if (r8 != null) goto L13;
        g.b("BksUtil", "context is null");     // Catch: Throwable -> L57
        monitor-exit(BksUtil.class);
        return null;
    L13:
        if (b(h.a("com.huawei.hwid")) == true) goto L20;
        if (b(h.a(PackageConstants.SERVICES_PACKAGE_ALL_SCENE)) == true) goto L20;
        g.b("BksUtil", "hms version code is too low : " + h.a("com.huawei.hwid"));     // Catch: Throwable -> L57
        monitor-exit(BksUtil.class);
        return null;
    L20:
        if (c(r8, "com.huawei.hwid") == false) goto L22;
    L26:
        ByteArrayOutputStream r2 = new ByteArrayOutputStream();     // Catch: Throwable -> L57
        InputStream r3 = r8.getContentResolver().openInputStream(Uri.withAppendedPath(f, "files/hmsrootcas.bks"));     // Catch: Throwable -> L46 Exception -> L48
    L62:
        byte[] r4 = new byte[Segment.SHARE_MINIMUM];     // Catch: Exception -> L60 Throwable -> L54
    L30:
        int r5 = r3.read(r4);     // Catch: Exception -> L60 Throwable -> L54
        if (r5 <= (-1)) goto L33;
        r2.write(r4, 0, r5);     // Catch: Exception -> L60 Throwable -> L54
        goto L30
    L33:
        r2.flush();     // Catch: Exception -> L60 Throwable -> L54
        ByteArrayInputStream r6 = new ByteArrayInputStream(r2.toByteArray());     // Catch: Exception -> L60 Throwable -> L54
        String r9 = i.a("bks_hash", "", r8);     // Catch: Throwable -> L43 Exception -> L45
        String r10 = b(r2.toByteArray());     // Catch: Throwable -> L43 Exception -> L45
        if (c(r8) == true) goto L37;
    L40:
        g.c("BksUtil", "update bks and sp");     // Catch: Throwable -> L43 Exception -> L45
        a(r6, r8);     // Catch: Throwable -> L43 Exception -> L45
        i.b("bks_hash", r10, r8);     // Catch: Throwable -> L43 Exception -> L45
    L41:
        f.a(r3);     // Catch: Throwable -> L57
        f.a(r2);     // Catch: Throwable -> L57
        f.a(r6);     // Catch: Throwable -> L57
    L51:
        InputStream r11 = getFilesBksIS(r8);     // Catch: Throwable -> L57
        monitor-exit(BksUtil.class);
        return r11;
    L37:
        if (r9.equals(r10) == false) goto L40;
        g.c("BksUtil", "bks not update");     // Catch: Throwable -> L43 Exception -> L45
    L45:
        r1 = r6;
    L43:
        th = th;
        r1 = r6;
    L55:
        f.a(r3);     // Catch: Throwable -> L57
        f.a(r2);     // Catch: Throwable -> L57
        f.a(r1);     // Catch: Throwable -> L57
        throw th;     // Catch: Throwable -> L57
    L54:
        th = th;
    L49:
        g.b("BksUtil", "Get bks from HMS_VERSION_CODE exception : No content provider");     // Catch: Throwable -> L54
        f.a(r3);     // Catch: Throwable -> L57
        f.a(r2);     // Catch: Throwable -> L57
        f.a(r1);     // Catch: Throwable -> L57
    L48:
        r3 = null;
    L46:
        th = th;
        r3 = null;
        goto L55
    L22:
        if (b(r8, PackageConstants.SERVICES_PACKAGE_ALL_SCENE) == true) goto L26;
        g.b("BksUtil", "hms sign error");     // Catch: Throwable -> L57
        monitor-exit(BksUtil.class);
        return null;
    L57:
        th = move-exception;
        throw th;
    }

    public static InputStream getFilesBksIS(Context r2) {
        if (c(r2) == false) goto L12;
        g.c("BksUtil", "getFilesBksIS ");
        return new FileInputStream(b(r2));
    L7:
        g.b("BksUtil", "FileNotFoundExceptio: ");
        return null;
    L12:
        return null;
    }
}
