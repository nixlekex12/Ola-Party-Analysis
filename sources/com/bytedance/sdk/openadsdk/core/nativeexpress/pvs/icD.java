package com.bytedance.sdk.openadsdk.core.nativeexpress.pvs;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.bNS;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.zM;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class icD {
    private static String icD(cR.pvs r2) {
        if (r2 == null) goto L8;
        String r0 = r2.so();
        if (TextUtils.isEmpty(r0) == false) goto L10;
        com.bytedance.sdk.component.adexpress.pvs.vG.icD r3 = com.bytedance.sdk.component.adexpress.pvs.icD.icD.vG(r2.NB());
        if (r3 != null) goto L12;
        return r0;
    L12:
        return r3.NB();
    L10:
        return r0;
    L8:
        return "";
    }

    private static String pvs(cR.pvs r0) {
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0.Mxy();
    }

    public static String pvs(cR r3, String r4) {
        if (r3 != null) goto L5;
        return null;
    L5:
        List<bNS> r5 = r3.BSi();
        if (r5 != null) goto L8;
    L19:
        return null;
    L8:
        if (r5.size() <= 0) goto L19;
        Iterator<bNS> r6 = r5.iterator();
    L12:
        if (r6.hasNext() == false) goto L19;
        bNS r1 = r6.next();
        if (r1 == null) goto L12;
        if (TextUtils.equals(r4, r1.pvs()) == false) goto L12;
        return r1.yiw();
    }

    public static Map<String, String> pvs(cR r3) {
        HashMap r0 = null;
        if (r3 != null) goto L5;
        return null;
    L5:
        List<bNS> r4 = r3.BSi();
        if (r4 != null) goto L8;
    L16:
        return r0;
    L8:
        if (r4.size() <= 0) goto L16;
        r0 = new HashMap();
        Iterator<bNS> r5 = r4.iterator();
    L12:
        if (r5.hasNext() == false) goto L16;
        bNS r1 = r5.next();
        if (r1 == null) goto L12;
        r0.put(r1.pvs(), r1.yiw());
        goto L12
    }

    public static JSONObject pvs(float r5, float r6, boolean r7, @NonNull cR r8) {
        JSONObject r0 = new JSONObject();
        r0.put("platform", "android");     // Catch: Exception -> L23
        JSONObject r1 = new JSONObject();     // Catch: Exception -> L23
        r1.put("width", r5);     // Catch: Exception -> L23
        r1.put("height", r6);     // Catch: Exception -> L23
        if (r7 == false) goto L6;
        r1.put("isLandscape", true);     // Catch: Exception -> L23
    L6:
        r0.put("AdSize", r1);     // Catch: Exception -> L23
        if ((r8 instanceof zM) == true) goto L10;
    L21:
        r0.put("creative", pvs(false, r8));     // Catch: Exception -> L23
        r0.put("template_Plugin", icD(r8.gSd()));     // Catch: Exception -> L23
        r0.put("diff_template_Plugin", pvs(r8.gSd()));     // Catch: Exception -> L23
        return r0;
    L10:
        if (((zM) r8).aSt() == false) goto L21;
        JSONObject r9 = new JSONObject();     // Catch: Exception -> L23
        r0.put("choose_ui_data", r9);     // Catch: Exception -> L23
        com.bytedance.sdk.openadsdk.core.model.pvs.C0239pvs r2 = ((zM) r8).LmF();     // Catch: Exception -> L23
        JSONObject r3 = r2.icD();     // Catch: Exception -> L23
        if (TextUtils.isEmpty(r2.so()) == false) goto L14;
        r3.put(RemoteMessageConst.DATA, icD(r2));     // Catch: Exception -> L23
    L14:
        r9.put("tpl_info", r3);     // Catch: Exception -> L23
        JSONArray r10 = new JSONArray();     // Catch: Exception -> L23
        r0.put("creatives", r10);     // Catch: Exception -> L23
        Iterator<cR> r11 = ((zM) r8).XY().iterator();     // Catch: Exception -> L23
    L16:
        if (r11.hasNext() == false) goto L20;
        cR r4 = r11.next();     // Catch: Exception -> L23
        JSONObject r12 = pvs(false, r4);     // Catch: Exception -> L23
        if (r12 == null) goto L16;
        r12.put("template_Plugin", icD(r4.gSd()));     // Catch: Exception -> L23
        r12.put("diff_template_Plugin", pvs(r4.gSd()));     // Catch: Exception -> L23
        r10.put(r12);     // Catch: Exception -> L23
        goto L16
    L20:
        return r0;
    L23:
        return null;
    }

    public static JSONObject pvs(boolean r7, @NonNull cR r8) {
        JSONObject r9 = new JSONObject();
        r9.put("button_text", r8.Cwg());     // Catch: Exception -> L29
        if (r8.ea() != null) goto L7;
    L13:
        JSONArray r0 = new JSONArray();     // Catch: Exception -> L29
        if (r8.BSi() == null) goto L19;
        int r1 = 0;
    L17:
        if (r1 >= r8.BSi().size()) goto L19;
        bNS r2 = r8.BSi().get(r1);     // Catch: Exception -> L29
        JSONObject r3 = new JSONObject();     // Catch: Exception -> L29
        r3.put("height", r2.vG());     // Catch: Exception -> L29
        r3.put("width", r2.icD());     // Catch: Exception -> L29
        r3.put(RemoteMessageConst.Notification.URL, r2.pvs());     // Catch: Exception -> L29
        r0.put(r3);     // Catch: Exception -> L29
        r1 = r1 + 1;     // Catch: Exception -> L29
    L19:
        r9.put("image", r0);     // Catch: Exception -> L29
        r9.put("image_mode", r8.Ye());     // Catch: Exception -> L29
        r9.put("interaction_type", r8.jhZ());     // Catch: Exception -> L29
        r9.put("interaction_method", r8.vA());     // Catch: Exception -> L29
        r9.put("is_compliance_template", pvs());     // Catch: Exception -> L29
        r9.put("title", r8.qd());     // Catch: Exception -> L29
        r9.put("description", r8.rW());     // Catch: Exception -> L29
        r9.put("source", r8.OhP());     // Catch: Exception -> L29
        if (r8.Ca() == null) goto L22;
        r9.put("comment_num", r8.Ca().NB());     // Catch: Exception -> L29
        r9.put("score", r8.Ca().Jd());     // Catch: Exception -> L29
        r9.put("app_size", r8.Ca().sUS());     // Catch: Exception -> L29
        r9.put("app", r8.Ca().so());     // Catch: Exception -> L29
    L22:
        com.bykv.vk.openvk.component.video.api.vG.icD r4 = r8.od();     // Catch: Exception -> L29
        if (r4 == null) goto L26;
        JSONObject r5 = r4.cR();     // Catch: Exception -> L29
        r5.put("video_duration", r4.sUS() * ((double) r4.OT()));     // Catch: Exception -> L29
        r9.put("video", r5);     // Catch: Exception -> L29
    L26:
        if (r8.gSd() == null) goto L28;
        r9.put("dynamic_creative", r8.gSd().Wyp());     // Catch: Exception -> L29
    L28:
        return r9;
    L7:
        if (r8.ea() != null) goto L9;
    L12:
        Object r6 = "";
    L11:
        r9.put(RemoteMessageConst.Notification.ICON, r6);     // Catch: Exception -> L29
        goto L13
    L9:
        if (TextUtils.isEmpty(r8.ea().pvs()) == true) goto L12;
        r6 = r8.ea().pvs();     // Catch: Exception -> L29
    L29:
        return null;
    }

    public static boolean pvs() {
        return true;
    }
}
