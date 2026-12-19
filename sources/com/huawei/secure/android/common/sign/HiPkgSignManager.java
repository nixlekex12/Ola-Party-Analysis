package com.huawei.secure.android.common.sign;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.content.pm.a;
import androidx.core.content.pm.c;
import androidx.core.content.pm.e;
import com.huawei.secure.android.common.util.LogsUtil;
import com.inmobi.commons.core.configs.AdConfig;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class HiPkgSignManager {
    public HiPkgSignManager() {
    }

    private static PackageInfo a(Context r1, String r2) {
        PackageManager r3 = r1.getPackageManager();     // Catch: Exception -> L6
        if (r3 == null) goto L12;
        return r3.getPackageArchiveInfo(r2, 64);
    L12:
        return null;
    L6:
        e = move-exception;
        LogsUtil.e("HiPkgSignManager", "Exception : " + e.getMessage(), true);
        return null;
    }

    private static String a(byte[] r6) {
        if (r6 != null) goto L5;
        return null;
    L5:
        int r0 = r6.length;
        StringBuffer r1 = new StringBuffer();
        int r2 = 0;
    L6:
        if (r2 >= r0) goto L13;
        byte r3 = r6[r2];
        if ((r3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >= 16) goto L10;
        String r4 = "0" + Integer.toHexString(r6[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    L11:
        r1.append(r4);
        r2 = r2 + 1;
        goto L6
    L10:
        r4 = Integer.toHexString(r3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        goto L11
    L13:
        return r1.toString().toUpperCase(Locale.ENGLISH);
    }

    private static List<String> a(Signature[] r4) {
        ArrayList r0 = new ArrayList();
        if (r4 != null) goto L5;
    L10:
        return r0;
    L5:
        if (r4.length == 0) goto L10;
        int r1 = r4.length;
        int r2 = 0;
    L8:
        if (r2 >= r1) goto L10;
        r0.add(b(r4[r2].toByteArray()));
        r2 = r2 + 1;
        goto L8
    }

    private static String b(byte[] r2) {
        return a(MessageDigest.getInstance("SHA-256").digest(r2));
    L4:
        e = move-exception;
        LogsUtil.e("HiPkgSignManager", "NoSuchAlgorithmException" + e.getMessage());
        return "";
    }

    public static boolean doCheckArchiveApk(Context r2, String r3, String r4, String r5) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(r3) == true) goto L19;
        if (r2 != null) goto L8;
        return false;
    L8:
        if (TextUtils.isEmpty(r5) == true) goto L24;
        PackageInfo r6 = a(r2, r4);
        if (r6 == null) goto L21;
        String r7 = b(r6.signatures[0].toByteArray());
        String r8 = r6.packageName;
        if (r3.equalsIgnoreCase(r7) == true) goto L15;
        return false;
    L15:
        if (r5.equals(r8) == false) goto L23;
        return true;
    L23:
        return false;
    L21:
        return false;
    L24:
        return false;
    L19:
        return false;
    }

    public static boolean doCheckInstalled(Context r1, String r2, String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(r2) == true) goto L12;
        if (r1 != null) goto L9;
        return false;
    L9:
        return r2.equalsIgnoreCase(getInstalledAppHash(r1, r3));
    L12:
        return false;
    }

    public static boolean doCheckInstalledV2V3(Context r3, List<String> r4, String r5) {
        if (TextUtils.isEmpty(r5) == true) goto L22;
        if (r4 == null) goto L22;
        if (r3 == null) goto L22;
        List<String> r6 = getInstalledAppHashV2V3(r3, r5);
        if (r6 != null) goto L10;
        return false;
    L10:
        ArrayList r7 = new ArrayList();
        Iterator<String> r8 = r4.iterator();
    L12:
        if (r8.hasNext() == false) goto L14;
        r7.add(r8.next().toUpperCase(Locale.ENGLISH));
        goto L12
    L14:
        Iterator<String> r9 = r6.iterator();
    L16:
        if (r9.hasNext() == false) goto L20;
        if (r7.contains(r9.next()) == true) goto L16;
        return false;
    L20:
        return true;
    L22:
        return false;
    }

    public static byte[] getInstalledAPPSignature(Context r4, String r5) {
        if (r4 != null) goto L5;
    L21:
        LogsUtil.e("HiPkgSignManager", "packageName is null or context is null");
        return new byte[0];
    L5:
        if (TextUtils.isEmpty(r5) == true) goto L21;
        PackageManager r6 = r4.getPackageManager();     // Catch: Exception -> L14 PackageManager.NameNotFoundException -> L16
        if (r6 == null) goto L20;
        PackageInfo r7 = r6.getPackageInfo(r5, 64);     // Catch: Exception -> L14 PackageManager.NameNotFoundException -> L16
        if (r7 == null) goto L20;
        return r7.signatures[0].toByteArray();
    L20:
        return new byte[0];
    L16:
        e = e;
        StringBuilder r8 = new StringBuilder();
        String r3 = "PackageManager.NameNotFoundException : ";
    L18:
        r8.append(r3);
        r8.append(e.getMessage());
        LogsUtil.e("HiPkgSignManager", r8.toString(), true);
    L14:
        e = e;
        r8 = new StringBuilder();
        r3 = "Exception : ";
        goto L18
    }

    public static String getInstalledAppHash(Context r0, String r1) {
        byte[] r2 = getInstalledAPPSignature(r0, r1);
        if (r2 != null) goto L5;
    L7:
        return "";
    L5:
        if (r2.length <= 0) goto L7;
        return b(r2);
    }

    public static List<String> getInstalledAppHashV2V3(Context r3, String r4) {
        PackageManager r5 = r3.getPackageManager();     // Catch: Throwable -> L29
        if (Build.VERSION.SDK_INT < 28) goto L17;
        PackageInfo r6 = r5.getPackageInfo(r4, 134217728);     // Catch: Throwable -> L29
        if (r6 == null) goto L16;
        SigningInfo r7 = r6.signingInfo;     // Catch: Throwable -> L29
        if (r7 == null) goto L16;
        if (c.a(r7) == false) goto L15;
        return a(a.a(r6.signingInfo));
    L15:
        return a(e.a(r6.signingInfo));
    L16:
        return null;
    L17:
        PackageInfo r8 = r5.getPackageInfo(r4, 64);     // Catch: Throwable -> L29
        if (r8 == null) goto L28;
        Signature[] r9 = r8.signatures;     // Catch: Throwable -> L29
        if (r9 == null) goto L28;
        if (r9.length == 0) goto L28;
        if (r9[0] == null) goto L28;
        return a(r9);
    L28:
        return null;
    }

    public static String getUnInstalledAPPPackageName(Context r2, String r3) {
        if (r2 != null) goto L5;
    L12:
        LogsUtil.e("HiPkgSignManager", "archiveFilePath is null or context is null");
        return "";
    L5:
        if (TextUtils.isEmpty(r3) == true) goto L12;
        PackageInfo r4 = a(r2, r3);
        if (r4 != null) goto L10;
        return "";
    L10:
        return r4.packageName;
    }

    public static byte[] getUnInstalledAPPSignature(Context r3, String r4) {
        if (r3 != null) goto L5;
    L16:
        LogsUtil.e("HiPkgSignManager", "archiveFilePath is null or context is null");
        return new byte[0];
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L16;
        PackageInfo r5 = a(r3, r4);
        if (r5 == null) goto L13;
        Signature r6 = r5.signatures[0];
        if (r6 == null) goto L15;
        return r6.toByteArray();
    L15:
        return new byte[0];
    L13:
        LogsUtil.e("HiPkgSignManager", "PackageInfo is null ");
        goto L15
    }

    public static String getUnInstalledAppHash(Context r0, String r1) {
        byte[] r2 = getUnInstalledAPPSignature(r0, r1);
        if (r2 != null) goto L5;
    L7:
        return "";
    L5:
        if (r2.length <= 0) goto L7;
        return b(r2);
    }
}
