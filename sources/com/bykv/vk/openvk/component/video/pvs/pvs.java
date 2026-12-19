package com.bykv.vk.openvk.component.video.pvs;

import android.content.Context;
import android.os.Build;
import com.bykv.vk.openvk.component.video.api.pvs.icD;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pvs {
    public static int Jd = 10;
    private static icD NB = null;
    public static int icD = 10;
    public static int pvs = 10;
    public static int vG = 10;

    static {
    }

    public static int Jd() {
        return vG;
    }

    public static int NB() {
        return Jd;
    }

    public static int icD() {
        return pvs;
    }

    public static void pvs() {
        icD r0 = NB;
        if (r0 == null) goto L6;
        r0.Jd();
        return;
    }

    public static void pvs(Context r1) {
        com.bykv.vk.openvk.component.video.api.sUS.pvs.pvs(r1);
        if (Build.VERSION.SDK_INT >= 23) goto L6;
        com.bykv.vk.openvk.component.video.pvs.icD.sUS.pvs.pvs();
        return;
    }

    public static void pvs(icD r0) {
        NB = r0;
    }

    public static void pvs(JSONObject r2) {
        if (r2 != null) goto L19;
        return;
    L19:
        pvs = r2.optInt("splash", 10);     // Catch: Throwable -> L16
        icD = r2.optInt("reward", 10);     // Catch: Throwable -> L16
        vG = r2.optInt("brand", 10);     // Catch: Throwable -> L16
        int r3 = r2.optInt("other", 10);     // Catch: Throwable -> L16
        Jd = r3;     // Catch: Throwable -> L16
        if (pvs >= 0) goto L8;
        pvs = 10;     // Catch: Throwable -> L16
    L8:
        if (icD >= 0) goto L11;
        icD = 10;     // Catch: Throwable -> L16
    L11:
        if (vG >= 0) goto L13;
        vG = 10;     // Catch: Throwable -> L16
    L13:
        if (r3 >= 0) goto L21;
        Jd = 10;     // Catch: Throwable -> L16
        return;
    L21:
        return;
    L16:
        th = move-exception;
        th.getMessage();
    }

    public static int vG() {
        return icD;
    }
}
