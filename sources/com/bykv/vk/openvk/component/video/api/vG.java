package com.bykv.vk.openvk.component.video.api;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.icD.pvs.qh;
import java.io.File;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class vG {
    private static boolean Jd = false;
    private static qh NB = null;
    private static Context icD = null;
    public static boolean pvs = false;
    private static int sUS = 1;
    private static String vG;

    static {
    }

    public static qh Jd() {
        if (NB != null) goto L6;
        qh.pvs r0 = new qh.pvs("v_config");
        TimeUnit r1 = TimeUnit.MILLISECONDS;
        NB = r0.pvs(10000, r1).icD(10000, r1).vG(10000, r1).pvs();
    L6:
        return NB;
    }

    public static boolean NB() {
        return pvs;
    }

    public static String icD() {
        if (TextUtils.isEmpty(vG) == false) goto L9;
        File r0 = new File(pvs().getFilesDir(), "ttad_dir");     // Catch: Throwable -> L10
        if (r0.exists() == true) goto L7;
        r0.mkdirs();     // Catch: Throwable -> L10
    L7:
        vG = r0.getAbsolutePath();     // Catch: Throwable -> L10
    L9:
        return vG;
    }

    public static Context pvs() {
        return icD;
    }

    public static void pvs(int r0) {
        sUS = r0;
    }

    public static void pvs(Context r0, String r1) {
        icD = r0;
        vG = r1;
    }

    public static void pvs(qh r0) {
        NB = r0;
    }

    public static void pvs(boolean r0) {
        Jd = r0;
    }

    public static int sUS() {
        return sUS;
    }

    public static boolean vG() {
        return Jd;
    }
}
