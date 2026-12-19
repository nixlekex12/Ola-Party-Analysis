package com.bytedance.adsdk.ugeno.pvs;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class vG {
    public static String pvs(String r3, JSONObject r4) {
        if (TextUtils.isEmpty(r3) == true) goto L22;
        if (r4 == null) goto L25;
        if (r3.startsWith("${") == true) goto L9;
        return r3;
    L9:
        if (r3.endsWith("}") == false) goto L24;
        com.bytedance.adsdk.pvs.icD.pvs r0 = com.bytedance.adsdk.pvs.icD.pvs.pvs(r3.substring(2, r3.length() - 1));     // Catch: Throwable -> L20
        Object r1 = r0.pvs(r4);     // Catch: Throwable -> L20
        if ((r1 instanceof String) == false) goto L15;
        return (String) r0.pvs(r4);
    L15:
        if ((r1 instanceof com.bytedance.adsdk.pvs.icD.pvs.pvs) == false) goto L19;
        return String.valueOf(Jd.pvs((com.bytedance.adsdk.pvs.icD.pvs.pvs) r1));
    L19:
        return String.valueOf(r1);
    L24:
        return r3;
    L26:
        return r3;
    L25:
        return r3;
    L22:
        return r3;
    }
}
