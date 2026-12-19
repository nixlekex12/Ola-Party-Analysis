package com.bytedance.sdk.component.adexpress.pvs.icD;

import com.bytedance.sdk.component.utils.Ju;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class so {
    private static com.bytedance.sdk.component.adexpress.pvs.vG.pvs pvs;

    public static void Jd() {
        vG.icD(NB.so(), icD(), "temp_pkg_info.json");
        pvs = null;
    }

    public static synchronized com.bytedance.sdk.component.adexpress.pvs.vG.pvs icD() {
        monitor-enter(so.class);
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs r1 = pvs;     // Catch: Throwable -> L7
        monitor-exit(so.class);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public static boolean icD(com.bytedance.sdk.component.adexpress.pvs.vG.pvs r1) {
        return vG.vG(icD(), r1);
    }

    public static void pvs() {
        FileInputStream r0 = null;
        File r2 = new File(NB.so(), "temp_pkg_info.json");     // Catch: Throwable -> L19
        Long r1 = Long.valueOf(r2.length());     // Catch: Throwable -> L19
        if (r1.longValue() > 0) goto L6;
    L16:
        if (r0 == null) goto L45;
        r0.close();     // Catch: IOException -> L31
        return;
    L44:
        return;
    L45:
        return;
    L6:
        if (r2.exists() == false) goto L16;
        if (r2.isFile() == false) goto L16;
        byte[] r3 = new byte[r1.intValue()];     // Catch: Throwable -> L19
        FileInputStream r4 = new FileInputStream(r2);     // Catch: Throwable -> L19
        r4.read(r3);     // Catch: Throwable -> L14
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs r5 = com.bytedance.sdk.component.adexpress.pvs.vG.pvs.pvs(new JSONObject(new String(r3, "utf-8")));     // Catch: Throwable -> L14
        if (r5 == null) goto L13;
        pvs = r5;     // Catch: Throwable -> L14
        pvs.vG();     // Catch: Throwable -> L14
    L13:
        r0 = r4;
    L14:
        Throwable th = th;
    L40:
        Ju.pvs("Version", "version init error", th);     // Catch: Throwable -> L25
        if (r4 == null) goto L46;
        r4.close();     // Catch: IOException -> L29
        return;
    L47:
        return;
    L46:
        return;
    L25:
        th = move-exception;
        if (r4 != null) goto L38;
    L28:
        throw th;
    L38:
        r4.close();     // Catch: IOException -> L30
    L19:
        th = move-exception;
        r4 = null;
        th = th;
        goto L40
    }

    public static synchronized void pvs(com.bytedance.sdk.component.adexpress.pvs.vG.pvs r2) {
        monitor-enter(so.class);
        if (r2 != null) goto L14;
    L12:
        monitor-exit(so.class);
        return;
    L14:
    L9:
        th = move-exception;
        throw th;
    L6:
        if (r2.yiw() == false) goto L12;
        pvs = r2;     // Catch: Throwable -> L9
        goto L12
    }

    public static boolean pvs(String r1) {
        return vG.pvs(icD(), r1);
    }

    public static void vG() {
        vG.pvs(NB.so(), icD(), "temp_pkg_info.json");
    }
}
