package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.google.android.gms.appset.AppSet;

/* JADX INFO: loaded from: classes2.dex */
public class Jd {
    private static int Jd = 0;
    private static volatile String icD = "";
    private static volatile String pvs = "";
    private static String vG;

    static {
    }

    public static String Jd() {
        if (TextUtils.isEmpty(vG) == false) goto L6;
        vG = com.bytedance.sdk.openadsdk.core.mnm.pvs().getPackageManager().getInstallerPackageName(jlb.NB());
    L6:
        if (vG != null) goto L9;
        vG = "";
    L9:
        return vG;
    }

    public static String icD() {
        if (Jd != 0) goto L5;
        pvs();
        return pvs;
    L5:
        return pvs;
    }

    static /* synthetic */ String icD(String r0) {
        icD = r0;
        return r0;
    }

    static /* synthetic */ int pvs(int r0) {
        Jd = r0;
        return r0;
    }

    static /* synthetic */ String pvs(String r0) {
        pvs = r0;
        return r0;
    }

    public static void pvs() {
        AppSet.getClient(com.bytedance.sdk.openadsdk.core.mnm.pvs()).getAppSetIdInfo().addOnSuccessListener(new AppSetIdAndScope$1());     // Catch: Throwable -> L4
        return;
    L4:
        Jd = 2;
    }

    public static String vG() {
        if (Jd != 0) goto L5;
        pvs();
        return icD;
    L5:
        return icD;
    }
}
