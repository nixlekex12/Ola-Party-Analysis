package com.bytedance.sdk.open.tiktok.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SignatureUtils {
    public SignatureUtils() {
    }

    public static List<String> getMd5Signs(Context r3, String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L14;
        return null;
    L14:
        PackageInfo r5 = r3.getPackageManager().getPackageInfo(r4, 64);     // Catch: PackageManager.NameNotFoundException -> L13
        ArrayList r6 = new ArrayList();
        Signature[] r7 = r5.signatures;
        if (r7 == null) goto L12;
        int r0 = r7.length;
        int r1 = 0;
    L9:
        if (r1 >= r0) goto L11;
        r6.add(Md5Utils.hexDigest(r7[r1].toByteArray()));
        r1 = r1 + 1;
        goto L9
    L11:
        return r6;
    L12:
        return null;
    }

    public static String packageSignature(List<String> r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        if (r3.isEmpty() == true) goto L18;
        StringBuilder r0 = new StringBuilder();
        int r1 = 0;
    L7:
        if (r1 >= r3.size()) goto L12;
        if (r1 == 0) goto L10;
        r0.append(",");
    L10:
        r0.append(r3.get(r1));
        r1 = r1 + 1;
        goto L7
    L12:
        return r0.toString();
    L18:
        return null;
    }

    public static boolean validateSign(Context r2, String r3, String r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
    L19:
        return false;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L19;
        if (r2 == null) goto L19;
        List<String> r5 = getMd5Signs(r2, r3);
        if (r5 == null) goto L19;
        if (r5.size() <= 0) goto L19;
        Iterator<String> r6 = r5.iterator();
    L14:
        if (r6.hasNext() == false) goto L19;
        if (r4.equalsIgnoreCase(r6.next()) == false) goto L14;
        return true;
    }
}
