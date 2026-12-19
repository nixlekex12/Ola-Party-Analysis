package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.content.pm.Signature;
import com.inmobi.commons.core.configs.AdConfig;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class vG {
    private static HashMap<String, ArrayList<String>> pvs;

    static {
        pvs = new HashMap();
    }

    private static Signature[] icD(Context r1, String r2) {
        return r1.getPackageManager().getPackageInfo(r2, 64).signatures;
    L4:
        e = move-exception;
        Ju.icD(e.toString());
        return null;
    }

    public static String pvs(Context r3) {
        StringBuilder r0 = new StringBuilder();
        ArrayList<String> r4 = pvs(r3, "SHA1");
        if (r4 == null) goto L14;
        if (r4.size() == 0) goto L14;
        int r1 = 0;
    L8:
        if (r1 >= r4.size()) goto L14;
        r0.append(r4.get(r1));
        if (r1 >= (r4.size() - 1)) goto L12;
        r0.append(",");
    L12:
        r1 = r1 + 1;
    L14:
        return r0.toString();
    }

    private static String pvs(Signature r7, String r8) {
        byte[] r9 = r7.toByteArray();
        MessageDigest r10 = MessageDigest.getInstance(r8);     // Catch: Exception -> L11
        if (r10 == null) goto L17;
        byte[] r11 = r10.digest(r9);     // Catch: Exception -> L11
        StringBuilder r12 = new StringBuilder();     // Catch: Exception -> L11
        int r1 = r11.length;     // Catch: Exception -> L11
        int r3 = 0;
    L7:
        if (r3 >= r1) goto L9;
        r12.append(Integer.toHexString((r11[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | 256).substring(1, 3).toUpperCase());     // Catch: Exception -> L11
        r12.append(":");     // Catch: Exception -> L11
        r3 = r3 + 1;     // Catch: Exception -> L11
        goto L7
    L9:
        return r12.substring(0, r12.length() - 1).toString();
    L17:
        return "error!";
    L11:
        e = move-exception;
        Ju.icD(e.toString());
        return "error!";
    }

    public static ArrayList<String> pvs(Context r9, String r10) {
        ArrayList<String> r3 = null;
        if (r9 == null) goto L30;
        if (r10 == null) goto L30;
        String r4 = r9.getPackageName();
        if (r4 != null) goto L10;
        return null;
    L10:
        if (pvs.get(r10) != null) goto L12;
        r3 = new ArrayList();
        Signature[] r11 = icD(r9, r4);     // Catch: Exception -> L27
        int r5 = r11.length;     // Catch: Exception -> L27
        int r6 = 0;
    L15:
        if (r6 >= r5) goto L29;
        Signature r7 = r11[r6];     // Catch: Exception -> L27
        String r8 = "error!";
        if ("MD5".equals(r10) == false) goto L20;
        r8 = pvs(r7, "MD5");     // Catch: Exception -> L27
    L25:
        r3.add(r8);     // Catch: Exception -> L27
        r6 = r6 + 1;
        goto L15
    L20:
        if ("SHA1".equals(r10) == false) goto L23;
        r8 = pvs(r7, "SHA1");     // Catch: Exception -> L27
        goto L25
    L23:
        if ("SHA256".equals(r10) == false) goto L25;
        r8 = pvs(r7, "SHA256");     // Catch: Exception -> L27
    L29:
        pvs.put(r10, r3);
    L27:
        e = move-exception;
        Ju.icD(e.toString());
        goto L29
    L12:
        return pvs.get(r10);
    L30:
        return r3;
    }
}
