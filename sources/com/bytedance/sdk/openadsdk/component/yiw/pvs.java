package com.bytedance.sdk.openadsdk.component.yiw;

import android.content.Context;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.component.sUS;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.so;
import com.bytedance.sdk.openadsdk.multipro.icD;
import com.bytedance.sdk.openadsdk.utils.Wyp;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    public static File icD(String r2) {
        String r0 = sUS.pvs(mnm.pvs()).icD();
        return pvs(mnm.pvs(), r0, r2);
    }

    public static String icD() {
        return com.bytedance.sdk.component.utils.sUS.pvs(mnm.pvs(), icD.vG(), sUS.pvs(mnm.pvs()).icD()).getAbsolutePath();
    }

    public static int pvs(cR r0, int r1) {
        return r1 - r0.nS();
    }

    public static File pvs(Context r1, String r2, String r3) {
        return com.bytedance.sdk.component.utils.sUS.pvs(r1, icD.vG(), r2, r3);
    }

    public static File pvs(String r3) {
        return new File(CacheDirFactory.getICacheDir(0).icD() + File.separator + r3);
    }

    public static String pvs() {
        return Wyp.pvs();
    }

    public static void pvs(Context r0) {
        sUS.pvs(r0).pvs();     // Catch: Throwable -> L4
        return;
    }

    public static void pvs(File r0) {
        if (r0 != null) goto L7;
        return;
    L7:
        com.bytedance.sdk.component.utils.sUS.icD(r0);     // Catch: Throwable -> L6
        return;
    }

    public static void pvs(JSONObject r5, int r6) {
        String r1 = so.icD().NB();     // Catch: Exception -> L7
        int r2 = so.icD().sUS();     // Catch: Exception -> L7
        JSONObject r7 = r5.getJSONObject("creative");     // Catch: Exception -> L7
        JSONObject r3 = new JSONObject();     // Catch: Exception -> L7
        r3.put("app_name", r1);     // Catch: Exception -> L7
        r3.put("app_icon_id", "@".concat(String.valueOf(r2)));     // Catch: Exception -> L7
        r7.put("open_app_info", r3);     // Catch: Exception -> L7
        if (r7.optJSONObject("video") != null) goto L12;
        JSONObject r4 = new JSONObject();     // Catch: Exception -> L7
        r4.put("video_duration", mnm.Jd().ny(String.valueOf(r6)));     // Catch: Exception -> L7
        r7.put("video", r4);     // Catch: Exception -> L7
        return;
    L12:
        return;
    L7:
        e = move-exception;
        Ju.pvs("TTAppOpenUtils", e.getMessage());
    }
}
