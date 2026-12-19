package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.cR;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Mxy {
    private static int pvs(String r5) {
        r5.hashCode();
        byte r4 = -1;
        switch(r5.hashCode()) {
            case -1695837674: goto L22;
            case -1364000502: goto L18;
            case -1263194568: goto L14;
            case -764631662: goto L10;
            case 1844104722: goto L6;
            default: goto L25;
        };
    L25:
        switch(r4) {
            case 0: goto L34;
            case 1: goto L32;
            case 2: goto L31;
            case 3: goto L29;
            case 4: goto L28;
            default: goto L26;
        };
    L26:
        return 5;
    L28:
        return 2;
    L29:
        return 8;
    L31:
        return 3;
    L32:
        return 7;
    L34:
        return 1;
    L6:
        if (r5.equals("interaction") == false) goto L25;
        r4 = 4;
        goto L25
    L10:
        if (r5.equals("fullscreen_interstitial_ad") == false) goto L25;
        r4 = 3;
        goto L25
    L14:
        if (r5.equals("open_ad") == false) goto L25;
        r4 = 2;
        goto L25
    L18:
        if (r5.equals("rewarded_video") == false) goto L25;
        r4 = 1;
        goto L25
    L22:
        if (r5.equals("banner_ad") == false) goto L25;
        r4 = 0;
        goto L25
    }

    public static void pvs(String r4, int r5, String r6, String r7, String r8, cR r9) {
        if (TextUtils.isEmpty(r6) == false) goto L5;
        r6 = com.bytedance.sdk.openadsdk.core.yiw.pvs(r5);
    L5:
        JSONObject r0 = new JSONObject();
        r0.put("render_source", r4);     // Catch: Exception -> L17
        cR.pvs r1 = r9.gSd();     // Catch: Exception -> L17
        if (r1 == null) goto L18;
        r0.put("tpl_id", r1.NB());     // Catch: Exception -> L17
        if ("Web".equals(r4) == false) goto L18;
        if (r1.Ju() == false) goto L15;
        String r10 = "v3";
    L14:
        r0.put("engine_version", r10);     // Catch: Exception -> L17
        goto L18
    L15:
        r10 = "v1";
    L18:
        com.bytedance.sdk.openadsdk.Wyp.pvs.Jd r11 = com.bytedance.sdk.openadsdk.Wyp.pvs.Jd.icD().pvs(pvs(r7)).vG(r8);
        if (r9 == null) goto L21;
        String r12 = r9.Yjw();
    L22:
        com.bytedance.sdk.openadsdk.Wyp.pvs.Jd r13 = r11.NB(r12).icD(r5).icD(r0.toString()).sUS(r6);
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs().pvs(r13);
        return;
    L21:
        r12 = "";
        goto L22
    }
}
