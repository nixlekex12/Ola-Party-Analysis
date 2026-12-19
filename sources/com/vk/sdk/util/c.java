package com.vk.sdk.util;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import androidx.annotation.Nullable;
import com.huawei.hms.framework.common.ContainerUtils;
import com.inmobi.commons.core.configs.AdConfig;
import com.vk.sdk.api.VKParameters;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    static {
    }

    @Nullable
    public static Map<String, String> a(@Nullable String r7) {
        if (r7 != null) goto L5;
        return null;
    L5:
        String[] r8 = r7.split(ContainerUtils.FIELD_DELIMITER);
        HashMap r0 = new HashMap(r8.length);
        int r1 = r8.length;
        int r3 = 0;
    L6:
        if (r3 >= r1) goto L8;
        String[] r4 = r8[r3].split(ContainerUtils.KEY_VALUE_DELIMITER);
        r0.put(r4[0], r4[1]);
        r3 = r3 + 1;
        goto L6
    L8:
        return r0;
    }

    public static String b(Context r2) {
        PackageManager r0 = r2.getApplicationContext().getPackageManager();     // Catch: Exception -> L8
        ApplicationInfo r3 = r0.getApplicationInfo(r2.getPackageName(), 0);     // Catch: Exception -> L8
        if (r3 == null) goto L5;
        CharSequence r4 = r0.getApplicationLabel(r3);     // Catch: Exception -> L8
    L6:
        return (String) r4;
    L5:
        r4 = "(unknown)";
    L8:
        return null;
    }

    public static String[] c(Context r6, String r7) {
        if (r6 != null) goto L14;
    L12:
        return null;
    L14:
        if (r6.getPackageManager() == null) goto L12;
        Signature[] r8 = r6.getPackageManager().getPackageInfo(r7, 64).signatures;     // Catch: Exception -> L13
        String[] r9 = new String[r8.length];     // Catch: Exception -> L13
        int r1 = r8.length;     // Catch: Exception -> L13
        int r2 = 0;
        int r3 = 0;
    L8:
        if (r2 >= r1) goto L11;
        Signature r4 = r8[r2];     // Catch: Exception -> L13
        MessageDigest r5 = MessageDigest.getInstance("SHA");     // Catch: Exception -> L13
        r5.update(r4.toByteArray());     // Catch: Exception -> L13
        int r10 = r3 + 1;     // Catch: Exception -> L13
        r9[r3] = j(r5.digest());     // Catch: Exception -> L13
        r2 = r2 + 1;
        r3 = r10;
        goto L8
    L11:
        return r9;
    }

    public static String d(String r3) {
        if (r3 != null) goto L4;
        return "";
    L4:
        if (r3.length() == 0) goto L22;
        int r0 = r3.indexOf("//");
        if (r0 != (-1)) goto L9;
        int r1 = 0;
    L10:
        int r2 = r3.indexOf(47, r1);
        if (r2 >= 0) goto L14;
        r2 = r3.length();
    L14:
        int r4 = r3.indexOf(58, r1);
        if (r4 <= 0) goto L19;
        if (r4 >= r2) goto L19;
        r2 = r4;
    L19:
        return r3.substring(r1, r2);
    L9:
        r1 = r0 + 2;
        goto L10
    L22:
        return "";
    }

    public static boolean e(Context r1, String r2) {
        r1.getPackageManager().getPackageInfo(r2, 1);     // Catch: PackageManager.NameNotFoundException -> L5
        return true;
    L5:
        return false;
    }

    public static boolean f(Context r1, String r2) {
        if (r1.getPackageManager().queryIntentActivities(new Intent(r2), 65536).size() <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static Map<String, Object> g(Object... r5) {
        int r0 = r5.length % 2;
        LinkedHashMap r1 = new LinkedHashMap(r5.length / 2);
        int r2 = 0;
    L3:
        int r3 = r2 + 1;
        if (r3 >= r5.length) goto L14;
        Object r4 = r5[r2];
        if (r4 == null) goto L13;
        Object r6 = r5[r3];
        if (r6 == null) goto L13;
        if ((r4 instanceof String) == false) goto L13;
        r1.put((String) r4, r6);
    L13:
        r2 = r2 + 2;
        goto L3
    L14:
        return r1;
    }

    public static String h(String r6) {
        MessageDigest r0 = MessageDigest.getInstance("MD5");     // Catch: NoSuchAlgorithmException -> L11
        r0.update(r6.getBytes());     // Catch: NoSuchAlgorithmException -> L11
        byte[] r7 = r0.digest();     // Catch: NoSuchAlgorithmException -> L11
        StringBuilder r1 = new StringBuilder();     // Catch: NoSuchAlgorithmException -> L11
        int r2 = r7.length;     // Catch: NoSuchAlgorithmException -> L11
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L9;
        String r4 = Integer.toHexString(r7[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);     // Catch: NoSuchAlgorithmException -> L11
    L6:
        if (r4.length() >= 2) goto L8;
        r4 = "0" + r4;     // Catch: NoSuchAlgorithmException -> L11
        goto L6
    L8:
        r1.append(r4);     // Catch: NoSuchAlgorithmException -> L11
        r3 = r3 + 1;     // Catch: NoSuchAlgorithmException -> L11
        goto L3
    L9:
        return r1.toString();
    L11:
        return "";
    }

    public static VKParameters i(Object... r1) {
        return new VKParameters(g(r1));
    }

    private static String j(byte[] r4) {
        return String.format("%0" + (r4.length << 1) + "X", new Object[]{new BigInteger(1, r4)});
    }
}
