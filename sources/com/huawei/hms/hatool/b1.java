package com.huawei.hms.hatool;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.Pair;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes4.dex */
public class b1 extends f {
    public static String c() {
        String r1 = "";
        String r2 = (String) Class.forName("com.huawei.android.os.BuildEx").getMethod("getUDID", new Class[0]).invoke(null, new Object[0]);     // Catch: InvocationTargetException -> L22 IllegalArgumentException -> L23 IllegalAccessException -> L24 NoSuchMethodException -> L25 AndroidRuntimeException -> L26 ClassNotFoundException -> L27
        y.c("hmsSdk", "getUDID success");     // Catch: InvocationTargetException -> L8 IllegalArgumentException -> L9 IllegalAccessException -> L10 NoSuchMethodException -> L11 AndroidRuntimeException -> L12 ClassNotFoundException -> L13
    L32:
        return r2;
    L12:
        r1 = r2;
    L13:
        r1 = r2;
    L10:
        r1 = r2;
    L9:
        r1 = r2;
    L11:
        r1 = r2;
    L8:
        r1 = r2;
        goto L14
    L18:
        String r3 = "getUDID getudid failed, RuntimeException is AndroidRuntimeException";
    L20:
        y.f("hmsSdk", r3);
        return r1;
    L19:
        r3 = "getUDID method invoke failed";
    L16:
        r3 = "getUDID method invoke failed : Illegal AccessException";
    L15:
        r3 = "getUDID method invoke failed : Illegal ArgumentException";
    L17:
        r3 = "getUDID method invoke failed : NoSuchMethodException";
    L14:
        r3 = "getUDID method invoke failed : InvocationTargetException";
        goto L20
    }

    public static Pair<String, String> e(Context r3) {
        if (q0.a(r3, "android.permission.READ_PHONE_STATE") == false) goto L6;
        y.f("hmsSdk", "getMccAndMnc() Pair value is empty");
        return new Pair("", "");
    L6:
        TelephonyManager r4 = (TelephonyManager) r3.getSystemService("phone");
        if (r4 != null) goto L11;
        return new Pair("", "");
    L11:
        if (r4.getSimState() != 5) goto L13;
        String r5 = r4.getNetworkOperator();
        if (TextUtils.isEmpty(r5) == true) goto L26;
        if (TextUtils.equals(r5, "null") == true) goto L26;
        if (r5.length() <= 3) goto L24;
        return new Pair(r5.substring(0, 3), r5.substring(3));
    L24:
        return new Pair("", "");
    L26:
        return new Pair("", "");
    L13:
        return new Pair("", "");
    }
}
