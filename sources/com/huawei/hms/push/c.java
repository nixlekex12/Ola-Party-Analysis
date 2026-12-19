package com.huawei.hms.push;

import android.os.Bundle;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    public static byte[] a(Bundle r2, String r3) {
        byte[] r4 = r2.getByteArray(r3);     // Catch: Exception -> L7
        if (r4 == null) goto L6;
        return r4;
    L6:
        return new byte[0];
    L7:
        e = move-exception;
        HMSLog.i("BundleUtil", "getByteArray exception" + e.getMessage());
        return new byte[0];
    }

    public static String b(Bundle r1, String r2) {
        return r1.getString(r2);
    L4:
        e = move-exception;
        HMSLog.i("BundleUtil", "getString exception" + e.getMessage());
        return null;
    }

    public static String c(Bundle r2, String r3) {
        String r4 = r2.getString(r3);     // Catch: Exception -> L7
        if (r4 != null) goto L6;
        return "";
    L6:
        return r4;
    L7:
        e = move-exception;
        HMSLog.i("BundleUtil", "getString exception" + e.getMessage());
        return "";
    }
}
