package com.bytedance.sdk.component.yiw.Jd;

import android.content.Context;
import com.bytedance.sdk.component.yiw.vG.so;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public class Jd {
    private static String pvs(int r1) {
        return "tnc_config".concat(String.valueOf(r1));
    }

    public static String pvs(Context r2, int r3, int r4) {
        if (r3 == 1) goto L15;
    L10:
        String r5 = "";
    L12:
        if ((r5 instanceof String) == true) goto L14;
        return "";
    L14:
        return String.valueOf(r5);
    L15:
        if (so.pvs().pvs(r4).Jd() == null) goto L10;
        r5 = so.pvs().pvs(r4).Jd().pvs(r2, pvs(r4), "");     // Catch: Exception -> L9
        goto L12
    }

    public static void pvs(Context r2, int r3, String r4, int r5) {
        LinkedHashMap r0 = new LinkedHashMap();     // Catch: Exception -> L10
        if (r3 != 1) goto L7;
        r0.put(pvs(r5), r4);     // Catch: Exception -> L10
    L7:
        if (so.pvs().pvs(r5).Jd() == null) goto L13;
        so.pvs().pvs(r5).Jd().pvs(r2, r0);     // Catch: Exception -> L10
        return;
    L13:
        return;
    }
}
