package com.huawei.hms.hatool;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ApplySharedPref"})
public class g0 {
    public static long a(Context r1, String r2, String r3, long r4) {
        if (r1 != null) goto L4;
    L12:
        y.f("hmsSdk", "context is null or spName empty or spkey is empty");
        return r4;
    L4:
        if (TextUtils.isEmpty(r2) == true) goto L12;
        if (TextUtils.isEmpty(r3) == true) goto L12;
        SharedPreferences r5 = b(r1, r2);
        if (r5 != null) goto L11;
        return r4;
    L11:
        return r5.getLong(r3, r4);
    }

    public static String a(Context r1, String r2, String r3, String r4) {
        if (r1 != null) goto L4;
    L12:
        y.f("hmsSdk", "context is null or spName empty or spkey is empty");
        return r4;
    L4:
        if (TextUtils.isEmpty(r2) == true) goto L12;
        if (TextUtils.isEmpty(r3) == true) goto L12;
        SharedPreferences r5 = b(r1, r2);
        if (r5 != null) goto L11;
        return r4;
    L11:
        return r5.getString(r3, r4);
    }

    public static Map<String, ?> a(Context r0, String r1) {
        return b(r0, r1).getAll();
    }

    public static void a(Context r4, String r5, String... r6) {
        if (r4 != null) goto L5;
    L23:
        String r7 = "clearData(): parameter error.context,spname";
    L9:
        y.f("hmsSdk", r7);
        return;
    L5:
        if (TextUtils.isEmpty(r5) == true) goto L23;
        if (r6 != null) goto L11;
        r7 = "clearData(): No data need to be deleted,keys is null";
        goto L9
    L11:
        SharedPreferences r8 = b(r4, r5);
        if (r8 == null) goto L22;
        SharedPreferences.Editor r9 = r8.edit();
        if (r6.length != 0) goto L16;
        r9.clear();
        r9.commit();
        return;
    L16:
        int r0 = r6.length;
        int r1 = 0;
    L17:
        if (r1 >= r0) goto L28;
        String r2 = r6[r1];
        if (r8.contains(r2) == false) goto L21;
        r9.remove(r2);
        r9.commit();
    L21:
        r1 = r1 + 1;
        goto L17
    L28:
        return;
    }

    public static SharedPreferences b(Context r1, String r2) {
        return r1.getSharedPreferences(c(r1, r2), 0);
    }

    public static void b(Context r1, String r2, String r3, long r4) {
        if (r1 != null) goto L4;
    L12:
        y.f("hmsSdk", "context is null or spName empty or spkey is empty");
        return;
    L4:
        if (TextUtils.isEmpty(r2) == true) goto L12;
        if (TextUtils.isEmpty(r3) == true) goto L12;
        SharedPreferences r5 = b(r1, r2);
        if (r5 == null) goto L14;
        SharedPreferences.Editor r6 = r5.edit();
        r6.putLong(r3, r4);
        r6.commit();
        return;
    }

    public static void b(Context r1, String r2, String r3, String r4) {
        if (r1 != null) goto L4;
    L12:
        y.e("hmsSdk", "context is null or spName empty or spkey is empty");
        return;
    L4:
        if (TextUtils.isEmpty(r2) == true) goto L12;
        if (TextUtils.isEmpty(r3) == true) goto L12;
        SharedPreferences r5 = b(r1, r2);
        if (r5 == null) goto L14;
        SharedPreferences.Editor r6 = r5.edit();
        r6.putString(r3, r4);
        r6.commit();
        return;
    }

    public static String c(Context r4, String r5) {
        String r6 = r4.getPackageName();
        String r0 = c.n("_hms_config_tag", "oper");
        if (TextUtils.isEmpty(r0) == false) goto L7;
        return "hms_" + r5 + "_" + r6;
    L7:
        return "hms_" + r5 + "_" + r6 + "_" + r0;
    }
}
