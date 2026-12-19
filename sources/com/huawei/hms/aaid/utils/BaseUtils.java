package com.huawei.hms.aaid.utils;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.opendevice.b;
import com.huawei.hms.opendevice.d;
import com.huawei.hms.opendevice.e;
import com.huawei.hms.opendevice.i;
import com.huawei.hms.opendevice.n;
import com.huawei.hms.opendevice.p;
import com.huawei.hms.support.log.HMSLog;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class BaseUtils {
    public BaseUtils() {
    }

    public static void clearSubjectIds(Context r1) {
        i.a(r1).removeKey("subjectId");
    }

    public static void delLocalToken(Context r0, String r1) {
        i.a(r0).c(r1);
    }

    public static void deleteAllTokenCache(Context r0) {
        i.a(r0).a();
    }

    public static void deleteCacheData(Context r0, String r1) {
        i.a(r0).removeKey(r1);
    }

    public static String getBaseUrl(Context r0, String r1, String r2, String r3, String r4) {
        return e.a(r0, r1, r2, r3, r4);
    }

    public static String getCacheData(Context r0, String r1, boolean r2) {
        i r3 = i.a(r0);
        if (r2 == false) goto L7;
        return r3.a(r1);
    L7:
        return r3.getString(r1);
    }

    public static String getLocalToken(Context r0, String r1) {
        return i.a(r0).b(r1);
    }

    public static boolean getProxyInit(Context r1) {
        return i.a(r1).getBoolean("_proxy_init");
    }

    public static String[] getSubjectIds(Context r1) {
        String r2 = i.a(r1).getString("subjectId");
        if (TextUtils.isEmpty(r2) == false) goto L7;
        return new String[0];
    L7:
        return r2.split(",");
    }

    public static void initSecret(Context r0) {
        b.a(r0);
    }

    public static boolean isMainProc(Context r3) {
        String r0 = p.a(r3);
        String r4 = r3.getApplicationInfo().processName;
        HMSLog.i("BaseUtils", "main process name: " + r4 + ", current process name: " + r0);
        return r4.equals(r0);
    }

    public static void reportAaidToken(Context r0, String r1) {
        n.a(r0, r1);
    }

    public static boolean saveCacheData(Context r0, String r1, String r2, boolean r3) {
        i r4 = i.a(r0);
        if (r3 == false) goto L7;
        return r4.a(r1, r2);
    L7:
        return r4.saveString(r1, r2);
    }

    public static void saveProxyInit(Context r1, boolean r2) {
        i.a(r1).saveBoolean("_proxy_init", r2);
    }

    public static void saveToken(Context r0, String r1, String r2) {
        i.a(r0).b(r1, r2);
    }

    public static String sendPostRequest(Context r0, String r1, String r2, Map<String, String> r3) {
        return d.a(r0, r1, r2, r3);
    }
}
