package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class rCZ {
    private int Jd;
    private int Mxy;
    private String NB;
    private boolean Wyp;
    private int icD;
    private int pvs;
    private String sUS;
    private int so;
    private boolean vG;
    private int yiw;

    public rCZ(JSONObject r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        this.vG = r4.optBoolean("is_playable");
        boolean r1 = false;
        this.Jd = r4.optInt("playable_type", 0);
        this.NB = r4.optString("playable_style");
        JSONObject r5 = r4.optJSONObject("playable");
        if (r5 == null) goto L12;
        this.sUS = r5.optString("playable_url", "");
        this.yiw = r5.optInt("playable_orientation", 0);
        this.icD = r5.optInt("new_style", 0);
        this.pvs = r5.optInt("close_2_app", 0);
        int r0 = icD(this.Jd);
        this.so = r5.optInt("playable_webview_timeout", r0);
        this.Mxy = r5.optInt("playable_js_timeout", r0);
        if (r5.optInt("playable_backup_enable", 0) != 1) goto L10;
        r1 = true;
    L10:
        this.Wyp = r1;
        return;
    }

    public static long IP(cR r2) {
        rCZ r3 = vA(r2);
        if (r3 != null) goto L7;
        return 5;
    L7:
        return r3.pvs();
    }

    public static String Jd(cR r0) {
        rCZ r1 = vA(r0);
        if (r1 != null) goto L7;
        return null;
    L7:
        return r1.NB;
    }

    public static long Ju(cR r4) {
        return Math.max(IP(r4), bNS(r4));
    }

    public static boolean Mxy(cR r2) {
        com.bykv.vk.openvk.component.video.api.vG.icD r3 = r2.od();
        if (r3 != null) goto L6;
        return false;
    L6:
        if (r3.uc() != 1) goto L8;
        return true;
    L8:
        return false;
    }

    public static String NB(cR r0) {
        rCZ r1 = vA(r0);
        if (r1 != null) goto L7;
        return null;
    L7:
        return r1.sUS;
    }

    public static int Wyp(cR r0) {
        rCZ r1 = vA(r0);
        if (r1 != null) goto L7;
        return 0;
    L7:
        return r1.yiw;
    }

    public static long bNS(cR r2) {
        rCZ r3 = vA(r2);
        if (r3 != null) goto L7;
        return 5;
    L7:
        return r3.icD();
    }

    private static int cR(cR r0) {
        rCZ r1 = vA(r0);
        if (r1 != null) goto L7;
        return 0;
    L7:
        return r1.Jd;
    }

    private static int icD(int r1) {
        if (r1 != 1) goto L6;
        return 10;
    L6:
        return 5;
    }

    public static boolean icD(cR r2) {
        rCZ r0 = vA(r2);
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r0.vG == true) goto L8;
    L11:
        return false;
    L8:
        if (TextUtils.isEmpty(sUS(r2)) == true) goto L11;
        return true;
    }

    public static boolean kj(cR r1) {
        if (icD(r1) == true) goto L5;
        return false;
    L5:
        if (cR(r1) != 0) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean mnm(cR r0) {
        rCZ r1 = vA(r0);
        if (r1 != null) goto L5;
        return false;
    L5:
        if (r1.vG() == false) goto L10;
        return true;
    L10:
        return false;
    }

    public static int pvs(int r0) {
        return r0 + 10;
    }

    public static int pvs(cR r2) {
        rCZ r3 = r2.bNS();
        if (r3 != null) goto L5;
        return 0;
    L5:
        int r4 = r3.pvs;
        if (r4 >= 0) goto L8;
    L11:
        return 0;
    L8:
        if (r4 > 100) goto L11;
        return r4;
    }

    public static boolean qh(cR r1) {
        if (icD(r1) == true) goto L5;
        return false;
    L5:
        if (cR(r1) != 1) goto L9;
        return true;
    L9:
        return false;
    }

    public static String sUS(cR r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        rCZ r1 = r3.bNS();
        if (r1 == null) goto L13;
        if (r1.vG == false) goto L13;
        String r2 = r1.sUS;
        if (TextUtils.isEmpty(r2) == true) goto L13;
        return r2;
    L13:
        if (r3.mnm() != 20) goto L17;
        return r3.CjQ();
    L17:
        if (r3.od() != null) goto L19;
        return null;
    L19:
        return r3.od().kj();
    }

    public static boolean so(cR r2) {
        if (r2 != null) goto L5;
    L7:
        int r3 = 0;
    L9:
        if (r3 == 1) goto L11;
        return true;
    L11:
        return false;
    L5:
        if (r2.od() == null) goto L7;
        r3 = r2.od().uc();
        goto L9
    }

    private static rCZ vA(cR r0) {
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.bNS();
    }

    public static boolean vG(cR r2) {
        rCZ r3 = r2.bNS();
        if (r3 != null) goto L6;
        return false;
    L6:
        if (r3.vG == true) goto L8;
    L10:
        return false;
    L8:
        if (r3.icD != 1) goto L10;
        return true;
    }

    public static boolean yiw(cR r0) {
        return true;
    }

    public int icD() {
        return this.Mxy;
    }

    public int pvs() {
        return this.so;
    }

    public void pvs(JSONObject r5) {
        r5.put("is_playable", this.vG);     // Catch: JSONException -> L5
    L8:
        if (TextUtils.isEmpty(this.sUS) == true) goto L33;
        JSONObject r1 = new JSONObject();
        r1.put("playable_url", this.sUS);     // Catch: Exception -> L16
        r1.put("playable_orientation", this.yiw);     // Catch: Exception -> L16
        r1.put("new_style", this.icD);     // Catch: Exception -> L16
        r1.put("close_2_app", this.pvs);     // Catch: Exception -> L16
        r1.put("playable_webview_timeout", this.so);     // Catch: Exception -> L16
        r1.put("playable_js_timeout", this.Mxy);     // Catch: Exception -> L16
        if (this.Wyp == false) goto L13;
        int r3 = 1;
    L14:
        r1.put("playable_backup_enable", r3);     // Catch: Exception -> L16
        r5.put("playable", r1);     // Catch: Exception -> L16
        goto L33
    L13:
        r3 = 0;
    L16:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("PlayableModel", e.getMessage());
    L33:
        r5.put("playable_type", this.Jd);     // Catch: JSONException -> L20
    L31:
        r5.put("playable_style", this.NB);     // Catch: JSONException -> L24
        return;
    L24:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("PlayableModel", e.getMessage());
        return;
    L20:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("PlayableModel", e.getMessage());
    L5:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("PlayableModel", e.getMessage());
        goto L8
    }

    public boolean vG() {
        return this.Wyp;
    }
}
