package com.bytedance.adsdk.ugeno.core;

import android.text.TextUtils;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class sUS {
    private JSONObject Jd;
    private JSONObject icD;
    private JSONObject pvs;
    private String vG;

    public static class pvs {
        private List<pvs> Jd;
        private pvs NB;
        private String icD;
        private String pvs;
        private String sUS;
        private JSONObject vG;

        public pvs() {
        }

        static /* synthetic */ String icD(pvs r0, String r1) {
            r0.icD = r1;
            return r1;
        }

        static /* synthetic */ JSONObject icD(pvs r0) {
            return r0.vG;
        }

        static /* synthetic */ pvs pvs(pvs r0, pvs r1) {
            r0.NB = r1;
            return r1;
        }

        static /* synthetic */ String pvs(pvs r0, String r1) {
            r0.pvs = r1;
            return r1;
        }

        static /* synthetic */ JSONObject pvs(pvs r0, JSONObject r1) {
            r0.vG = r1;
            return r1;
        }

        static /* synthetic */ String vG(pvs r0, String r1) {
            r0.sUS = r1;
            return r1;
        }

        public JSONObject Jd() {
            return this.vG;
        }

        public List<pvs> NB() {
            return this.Jd;
        }

        public String icD() {
            return this.sUS;
        }

        public String pvs() {
            return this.pvs;
        }

        public void pvs(pvs r2) {
            if (this.Jd != null) goto L5;
            this.Jd = new ArrayList();
        L5:
            this.Jd.add(r2);
        }

        public String toString() {
            return "UGNode{id='" + this.pvs + "', name='" + this.icD + "'}";
        }

        public String vG() {
            return this.icD;
        }
    }

    public sUS(JSONObject r2, JSONObject r3) {
        if (r2 == null) goto L9;
        this.pvs = r2.optJSONObject("main_template");
        this.icD = r2.optJSONObject("sub_templates");
        JSONObject r4 = r2.optJSONObject("template_info");
        if (r4 == null) goto L7;
        this.vG = r4.optString(HianalyticsBaseData.SDK_VERSION);
    L7:
        this.Jd = r3;
        return;
    }

    private pvs pvs(JSONObject r10, pvs r11) {
        if (r10 != null) goto L5;
        return null;
    L5:
        String r2 = r10.optString("name");
        String r4 = r10.optString("id");
        JSONObject r5 = new JSONObject();
        Iterator<String> r6 = r10.keys();
    L7:
        if (r6.hasNext() == false) goto L13;
        String r7 = r6.next();
        if (TextUtils.equals(r7, "children") == true) goto L7;
        r5.put(r7, r10.opt(r7));     // Catch: JSONException -> L12
        goto L7
    L13:
        pvs r8 = new pvs();
        pvs.pvs(r8, r4);
        pvs.icD(r8, r2);
        pvs.pvs(r8, r5);
        pvs.pvs(r8, r11);
        pvs.vG(r8, this.vG);
        JSONArray r12 = r10.optJSONArray("children");
        if (r12 != null) goto L16;
    L31:
        return r8;
    L16:
        if (r12.length() <= 0) goto L31;
        int r13 = 0;
    L20:
        if (r13 >= r12.length()) goto L31;
        JSONObject r3 = r12.optJSONObject(r13);
        String r9 = r3.optString("name");
        String r14 = com.bytedance.adsdk.ugeno.pvs.vG.pvs(r3.optString("id"), this.Jd);
        if (TextUtils.equals(r9, "Template") == false) goto L27;
        JSONObject r15 = this.icD;
        if (r15 == null) goto L26;
        r3 = r15.optJSONObject(r14);
        goto L27
    L26:
        pvs r16 = null;
    L28:
        if (r16 == null) goto L30;
        r8.pvs(r16);
    L30:
        r13 = r13 + 1;
    L27:
        r16 = pvs(r3, r8);
        goto L28
    }

    public static boolean pvs(pvs r0) {
        if (r0 != null) goto L4;
        return false;
    L4:
        if (pvs.icD(r0) == null) goto L9;
        return true;
    L9:
        return false;
    }

    public String icD() {
        return this.vG;
    }

    public pvs pvs() {
        return pvs(this.pvs, null);
    }

    public List<pvs> vG() {
        if (this.icD != null) goto L5;
        return null;
    L5:
        ArrayList r0 = new ArrayList();
        Iterator<String> r2 = this.icD.keys();
    L7:
        if (r2.hasNext() == false) goto L11;
        String r3 = r2.next();
        pvs r4 = pvs(this.icD.optJSONObject(r3), null);
        if (r4 == null) goto L7;
        r0.add(r4);
        goto L7
    L11:
        return r0;
    }
}
