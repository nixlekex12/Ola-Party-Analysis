package com.bytedance.sdk.openadsdk.core.ugen;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.qh;
import com.bytedance.sdk.openadsdk.core.so;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class vG {
    private static String pvs = "";

    static {
    }

    public static String pvs() {
        return pvs;
    }

    public static JSONObject pvs(cR r7, com.bytedance.sdk.openadsdk.core.ugen.Jd.vG r8) {
        r8.pvs();
        String r1 = "";
        pvs = "";
        JSONObject r3 = null;
        cR.pvs r4 = r7.gSd();     // Catch: Throwable -> L25
        if (r7.gSd() == null) goto L7;
        r1 = r4.mnm();     // Catch: Throwable -> L25
    L7:
        if (TextUtils.isEmpty(r1) == false) goto L14;
        if (TextUtils.isEmpty(r4.bNS()) == true) goto L14;
        if (TextUtils.isEmpty(r4.NB()) == true) goto L14;
        r1 = com.bytedance.sdk.openadsdk.core.ugen.pvs.icD.pvs().pvs("ad", r4.NB(), r4.bNS());     // Catch: Throwable -> L25
    L14:
        if (TextUtils.isEmpty(r1) == false) goto L30;
        String r9 = "local data is null id is " + r4.NB() + " md5 is " + r4.bNS();     // Catch: Throwable -> L25
        pvs = r9;     // Catch: Throwable -> L25
        r8.pvs(3, r9, "net");     // Catch: Throwable -> L25
        return null;
    L30:
        JSONObject r10 = new JSONObject(r1);     // Catch: JSONException -> L18 Throwable -> L25
        pvs = "getTemplate success";     // Catch: JSONException -> L28 Throwable -> L21
        r8.pvs("local");     // Catch: JSONException -> L28 Throwable -> L21
        return r10;
    L21:
        th = move-exception;
        r3 = r10;
        th = th;
    L26:
        String r11 = "get template error " + th.getMessage();
        pvs = r11;
        r8.pvs(2, r11, "local");
        return r3;
    L19:
        String r2 = "parse json exception data is ".concat(String.valueOf(r1));     // Catch: Throwable -> L21
        pvs = r2;     // Catch: Throwable -> L21
        r8.pvs(2, r2, "local");     // Catch: Throwable -> L21
        return null;
    L18:
        r10 = null;
    L25:
        th = th;
        goto L26
    }

    public static JSONObject pvs(cR r3, String r4) {
        JSONObject r0 = r3.wjr();
        r0.put("show_dislike", r3.yhq());     // Catch: Throwable -> L7
        r0.put("language", qh.pvs());     // Catch: Throwable -> L7
        if ("open_ad".equals(r4) == false) goto L9;
        JSONObject r5 = new JSONObject();     // Catch: Throwable -> L7
        String r6 = so.icD().NB();     // Catch: Throwable -> L7
        int r1 = so.icD().sUS();     // Catch: Throwable -> L7
        r5.put("app_name", r6);     // Catch: Throwable -> L7
        r5.put("app_icon_id", "@".concat(String.valueOf(r1)));     // Catch: Throwable -> L7
        r0.put("open_app_info", r5);     // Catch: Throwable -> L7
    L9:
        return r0;
    L7:
        th = move-exception;
        Ju.pvs("UgenUtils", new Object[]{"parseUGenDataInfo excaption", th.getMessage()});
        goto L9
    }

    public static boolean pvs(cR r2) {
        if (r2 != null) goto L6;
        return false;
    L6:
        if (r2.dyT() != 7) goto L9;
        return true;
    L9:
        return false;
    }
}
