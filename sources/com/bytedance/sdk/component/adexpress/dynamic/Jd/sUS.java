package com.bytedance.sdk.component.adexpress.dynamic.Jd;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.icD.Ju;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class sUS {
    private static HashMap<String, String> yiw;
    private pvs Jd;
    private vG NB;
    private JSONObject icD;
    private JSONObject pvs;
    private com.bytedance.sdk.component.adexpress.dynamic.vG.Jd sUS;
    private com.bytedance.sdk.component.adexpress.dynamic.vG.vG vG;

    static class pvs {
        float icD;
        float pvs;
        boolean vG;

        public pvs() {
        }

        public static pvs pvs(JSONObject r3) {
            pvs r0 = new pvs();
            if (r3 == null) goto L5;
            r0.pvs = (float) r3.optDouble("width");
            r0.icD = (float) r3.optDouble("height");
            r0.vG = r3.optBoolean("isLandscape");
        L5:
            return r0;
        }
    }

    static {
        HashMap<String, String> r0 = new HashMap();
        yiw = r0;
        r0.put("subtitle", "description");
        yiw.put("source", "source|app.app_name");
        yiw.put("screenshot", "dynamic_creative.screenshot");
    }

    public sUS(JSONObject r1, JSONObject r2, JSONObject r3, JSONObject r4) {
        this.pvs = r1;
        this.icD = r2;
        this.vG = new com.bytedance.sdk.component.adexpress.dynamic.vG.vG(r2);
        this.Jd = pvs.pvs(r3);
        this.sUS = com.bytedance.sdk.component.adexpress.dynamic.vG.Jd.pvs(r4);
    }

    private void icD(com.bytedance.sdk.component.adexpress.dynamic.vG.so r11) {
        if (r11 != null) goto L4;
        return;
    L4:
        com.bytedance.sdk.component.adexpress.dynamic.vG.vG r0 = this.vG;
        if (r0 != null) goto L7;
        return;
    L7:
        Object r1 = r0.pvs("image.0.url");
        if (r1 != null) goto L10;
        return;
    L10:
        String r2 = String.valueOf(r1);
        if (TextUtils.isEmpty(r2) == false) goto L13;
        return;
    L13:
        Object r3 = this.vG.pvs("title");
        if (r3 != null) goto L16;
        return;
    L16:
        String r4 = String.valueOf(r3);
        if (TextUtils.isEmpty(r4) == false) goto L19;
        return;
    L19:
        Object r5 = this.vG.pvs("description");
        if (r5 != null) goto L22;
        return;
    L22:
        String r6 = String.valueOf(r5);
        if (TextUtils.isEmpty(r6) == false) goto L25;
        return;
    L25:
        Object r7 = this.vG.pvs(RemoteMessageConst.Notification.ICON);
        if (r7 != null) goto L28;
        return;
    L28:
        String r8 = String.valueOf(r7);
        if (TextUtils.isEmpty(r8) == false) goto L31;
        return;
    L31:
        Object r9 = this.vG.pvs("app.app_name");
        Object r10 = this.vG.pvs("source");
        if (r9 != null) goto L35;
        if (r10 != null) goto L35;
        return;
    L35:
        if (r9 != null) goto L38;
        r9 = r10;
    L38:
        String r12 = String.valueOf(r9);
        if (TextUtils.isEmpty(r12) == false) goto L41;
        return;
    L41:
        r11.pvs("imageUrl", r2);
        r11.pvs("title", r4);
        r11.pvs("description", r6);
        r11.pvs(RemoteMessageConst.Notification.ICON, r8);
        r11.pvs("app_name", r12);
        r11.pvs(true);
    }

    private String pvs() {
        com.bytedance.sdk.component.adexpress.dynamic.vG.vG r0 = this.vG;
        if (r0 != null) goto L7;
        return "";
    L7:
        return String.valueOf(r0.pvs("adx_name"));
    }

    private String pvs(String r6) {
        if (TextUtils.isEmpty(r6) == false) goto L5;
        return "";
    L5:
        String[] r7 = r6.split("\\|");
        int r0 = r7.length;
        int r2 = 0;
    L6:
        if (r2 >= r0) goto L13;
        String r3 = r7[r2];
        if (this.vG.icD(r3) == false) goto L12;
        String r4 = String.valueOf(this.vG.pvs(r3));
        if (TextUtils.isEmpty(r4) == true) goto L12;
        return r4;
    L12:
        r2 = r2 + 1;
        goto L6
    L13:
        return "";
    }

    private void pvs(com.bytedance.sdk.component.adexpress.dynamic.vG.NB r6, int r7) {
        if (r7 != 5) goto L5;
    L25:
        r6.pvs("video");
        String r0 = Mxy.pvs("video");
        r6.NB().uc(r0);
        String r8 = Mxy.pvs("video", "clickArea");
        if (TextUtils.isEmpty(r8) == true) goto L28;
        r6.NB().bNS(r8);
        r6.yiw().bNS(r8);
    L28:
        r6.yiw().uc(r0);
        r6.icD(r0);
        r6.NB().wr();
        return;
    L5:
        if (r7 == 15) goto L25;
        if (r7 == 50) goto L25;
        if (r7 == 154) goto L25;
        r6.pvs("image");
        String r1 = Mxy.pvs("image");
        com.bytedance.sdk.component.adexpress.dynamic.vG.sUS r2 = r6.NB();
        r2.uc(r1);
        r6.yiw().uc(r1);
        String r9 = Mxy.pvs("image", "clickArea");
        if (TextUtils.isEmpty(r9) == true) goto L13;
        r2.bNS(r9);
        r6.yiw().bNS(r9);
    L13:
        JSONObject r10 = r2.xa();
        if (r10 == null) goto L16;
        r2.ny(r10.optString("imageLottieTosPath"));
        r2.kj(r10.optBoolean("animationsLoop"));
        r2.dX(r10.optInt("lottieAppNameMaxLength"));
        r2.Gp(r10.optInt("lottieAdDescMaxLength"));
        r2.CvL(r10.optInt("lottieAdTitleMaxLength"));
    L16:
        r6.icD(r1);
        if (r1 == null) goto L23;
        int r11 = r1.lastIndexOf(".");
        if (r11 <= 0) goto L23;
        String r12 = r1.substring(0, r11);
        JSONObject r3 = new JSONObject();
        r3.put("width", pvs(r12 + ".width"));     // Catch: JSONException -> L30
        r3.put("height", pvs(r12 + ".height"));     // Catch: JSONException -> L30
    L22:
        r6.vG(r3.toString());
    L23:
        r2.MA();
    }

    private void pvs(com.bytedance.sdk.component.adexpress.dynamic.vG.sUS r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        String r0 = r7.ae();
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L17;
        String r1 = com.bytedance.sdk.component.adexpress.Jd.yiw.vG(com.bytedance.sdk.component.adexpress.Jd.pvs());
        if ("zh".equals(r1) == false) goto L10;
        r1 = "cn";
    L10:
        if (TextUtils.isEmpty(r1) == true) goto L17;
        if (r7.sUS() == null) goto L17;
        String r2 = r7.sUS().optString(r1);
        if (TextUtils.isEmpty(r2) == true) goto L17;
        r0 = r2;
    L17:
        if (TextUtils.isEmpty(r0) == false) goto L19;
        return;
    L19:
        int r3 = r0.indexOf("{{");
        int r4 = r0.indexOf("}}");
        if (r3 < 0) goto L29;
        if (r4 < 0) goto L29;
        if (r4 < r3) goto L29;
        String r5 = pvs(r0.substring(r3 + 2, r4));
        StringBuilder r6 = new StringBuilder(r0.substring(0, r3));
        if (TextUtils.isEmpty(r5) == true) goto L27;
        r6.append(r5);
    L27:
        r6.append(r0.substring(r4 + 2));
        r7.kj(r6.toString());
        return;
    L29:
        r7.kj(r0);
    }

    private void pvs(com.bytedance.sdk.component.adexpress.dynamic.vG.so r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().vG() == null) goto L7;
        int r0 = com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().vG().bNS();
    L8:
        int r1 = com.bytedance.sdk.component.adexpress.Jd.yiw.icD(com.bytedance.sdk.component.adexpress.Jd.pvs(), r0);
        pvs r2 = this.Jd;
        if (r2.vG == false) goto L11;
        float r3 = r2.pvs;
    L12:
        float r5 = this.Jd.icD;
        r4.NB(r3);
        if (r5 != 0.0f) goto L16;
        r4.Wyp().NB().Wyp("auto");
        r4.sUS(0.0f);
        return;
    L16:
        int r6 = com.bytedance.sdk.component.adexpress.Jd.yiw.icD(com.bytedance.sdk.component.adexpress.Jd.pvs(), com.bytedance.sdk.component.adexpress.Jd.yiw.icD(com.bytedance.sdk.component.adexpress.Jd.pvs()));
        pvs r7 = this.Jd;
        if (r7.vG == false) goto L19;
        float r8 = r7.icD;
    L20:
        r4.sUS(r8);
        r4.Wyp().NB().Wyp("fixed");
        return;
    L19:
        r8 = Math.min(r7.icD, r6);
        goto L20
    L11:
        r3 = Math.min(r2.pvs, r1);
        goto L12
    L7:
        r0 = com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs());
        goto L8
    }

    public com.bytedance.sdk.component.adexpress.dynamic.vG.so pvs(double r13, int r15, double r16, String r18, Ju r19) {
        this.vG.pvs();
        JSONObject r2 = new JSONObject(this.sUS.icD);     // Catch: JSONException -> L5
    L6:
        com.bytedance.sdk.component.adexpress.dynamic.vG.so r3 = pvs(Jd.pvs(this.pvs, r2), null);
        pvs(r3);
        NB r11 = new NB(r13, r15, r16, r18, r19);
        NB.pvs r4 = new NB.pvs();
        pvs r5 = this.Jd;
        r4.pvs = r5.pvs;
        r4.icD = r5.icD;
        r4.vG = 0.0f;
        r11.pvs(r4);
        r11.pvs(r3, 0.0f, 0.0f);
        r11.pvs();
        com.bytedance.sdk.component.adexpress.dynamic.vG.icD r6 = r11.pvs;
        if (r6.Jd != 65536.0f) goto L10;
        return null;
    L10:
        return r6.sUS;
    L5:
        r2 = null;
        goto L6
    }

    public com.bytedance.sdk.component.adexpress.dynamic.vG.so pvs(JSONObject r7) {
        String r0 = r7.optString("type");
        String r1 = r7.optString("id");
        JSONObject r2 = r7.optJSONObject("values");
        Mxy.pvs(r0, r2);
        JSONObject r8 = Mxy.pvs(r0, Mxy.pvs(r7.optJSONArray("sceneValues")), r2);
        com.bytedance.sdk.component.adexpress.dynamic.vG.so r3 = new com.bytedance.sdk.component.adexpress.dynamic.vG.so();
        if (TextUtils.isEmpty(r1) == false) goto L5;
        r1 = String.valueOf(r3.hashCode());
    L5:
        r3.icD(r1);
        if (r2 == null) goto L53;
        icD(r3);
        r3.vG((float) r2.optDouble("x"));
        r3.Jd((float) r2.optDouble("y"));
        r3.NB((float) r2.optDouble("width"));
        r3.sUS((float) r2.optDouble("height"));
        r3.yiw(r2.optInt("remainWidth"));
        com.bytedance.sdk.component.adexpress.dynamic.vG.NB r4 = new com.bytedance.sdk.component.adexpress.dynamic.vG.NB();
        r4.pvs(r0);
        r4.icD(r2.optString(RemoteMessageConst.DATA));
        r4.vG(r2.optString("dataExtraInfo"));
        com.bytedance.sdk.component.adexpress.dynamic.vG.sUS r5 = com.bytedance.sdk.component.adexpress.dynamic.vG.sUS.pvs(r2);
        r4.pvs(r5);
        com.bytedance.sdk.component.adexpress.dynamic.vG.sUS r9 = com.bytedance.sdk.component.adexpress.dynamic.vG.sUS.pvs(r8);
        if (r9 != null) goto L10;
        r4.icD(r5);
    L11:
        pvs(r5);
        pvs(r9);
        if (TextUtils.equals(r0, "video-image-budget") == false) goto L16;
        JSONObject r10 = this.icD;
        if (r10 == null) goto L16;
        pvs(r4, r10.optInt("image_mode"));
    L16:
        String r11 = r4.icD();
        com.bytedance.sdk.component.adexpress.dynamic.vG.sUS r6 = r4.NB();
        if (yiw.containsKey(r11) == false) goto L22;
        if (r6.OyE() == true) goto L22;
        r6.uc(yiw.get(r11));
    L22:
        if (r6.OyE() == false) goto L24;
        String r12 = r4.vG();
    L26:
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L45;
        if (TextUtils.equals(r11, "star") == false) goto L30;
    L31:
        r12 = pvs("dynamic_creative.score_exact_i18n|");
    L33:
        if (TextUtils.equals(r11, "score-count") == false) goto L35;
    L38:
        r12 = pvs("dynamic_creative.comment_num_i18n|");
    L40:
        if ("root".equals(r11) == false) goto L45;
        if (r5.nS() == false) goto L45;
        r12 = pvs("image.0.url");
        goto L45
    L35:
        if (TextUtils.equals(r11, "score-count-type-1") == true) goto L38;
        if (TextUtils.equals(r11, "score-count-type-2") == false) goto L40;
    L30:
        if (TextUtils.equals(r11, "text_star") == false) goto L33;
    L45:
        if (TextUtils.isEmpty(pvs()) == false) goto L47;
    L51:
        r4.icD(r12);
    L52:
        r3.pvs(r4);
        goto L53
    L47:
        if (TextUtils.equals("logo-union", r0) == false) goto L49;
    L50:
        r4.icD(r12 + "adx:" + pvs());
        goto L52
    L49:
        if (TextUtils.equals("logo", r0) == false) goto L51;
    L24:
        r12 = pvs(r4.vG());
        goto L26
    L10:
        r4.icD(r9);
    L53:
        return r3;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.vG.so pvs(JSONObject r13, com.bytedance.sdk.component.adexpress.dynamic.vG.so r14) {
        if (r13 != null) goto L5;
        return null;
    L5:
        String r1 = r13.optString("type");
        if (TextUtils.equals(r1, "custom-component-vessel") == false) goto L12;
        int r2 = r13.optInt("componentId");
        if (this.sUS == null) goto L12;
        vG r3 = new vG();
        this.NB = r3;
        JSONObject r4 = r3.pvs(this.sUS.pvs, r2, r13);
        if (r4 == null) goto L12;
        r13 = r4;
    L12:
        com.bytedance.sdk.component.adexpress.dynamic.vG.so r5 = pvs(r13);
        r5.pvs(r14);
        JSONArray r15 = r13.optJSONArray("children");
        if (r15 != null) goto L16;
        r5.pvs(null);
        return r5;
    L16:
        ArrayList r16 = new ArrayList();
        ArrayList r0 = new ArrayList();
        int r6 = 0;
    L18:
        if (r6 >= r15.length()) goto L40;
        JSONArray r7 = r15.optJSONArray(r6);
        if (r7 == null) goto L38;
        ArrayList r8 = new ArrayList();
        if (TextUtils.equals(r1, "tag-group") == false) goto L24;
        int r9 = r5.Wyp().NB().Ye();
    L25:
        int r10 = 0;
    L26:
        if (r10 >= r9) goto L37;
        com.bytedance.sdk.component.adexpress.dynamic.vG.so r11 = pvs(r7.optJSONObject(r10), r5);
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L36;
        if ("skip-with-time".equals(r5.Wyp().icD()) == false) goto L36;
        if ("transparent".equals(r5.ny()) == true) goto L36;
        if (TextUtils.isEmpty(r5.ny()) == true) goto L36;
        r11.vG(r5.ny());
    L36:
        r16.add(r11);
        r8.add(r11);
        r10 = r10 + 1;
        goto L26
    L37:
        r0.add(r8);
        goto L38
    L24:
        r9 = r7.length();
    L38:
        r6 = r6 + 1;
        goto L18
    L40:
        if (r16.size() <= 0) goto L43;
        r5.pvs(r16);
    L43:
        if (r0.size() <= 0) goto L45;
        r5.icD(r0);
    L45:
        return r5;
    }
}
