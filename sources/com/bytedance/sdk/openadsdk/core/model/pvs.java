package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    private C0239pvs Jd;
    private long Mxy;
    private boolean NB;
    private boolean Wyp;
    private int icD;
    private int kj;
    private String pvs;
    private volatile boolean qh;
    private List<cR> sUS;
    private String so;
    private String vG;
    private List<so> yiw;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.model.pvs$pvs, reason: collision with other inner class name */
    public static class C0239pvs extends cR.pvs {
        private int pvs;

        public C0239pvs() {
        }

        public static C0239pvs pvs(JSONObject r3) {
            if (r3 != null) goto L5;
            return null;
        L5:
            C0239pvs r1 = new C0239pvs();
            r1.icD(r3.optString("id"));
            r1.vG(r3.optString("md5"));
            r1.Jd(r3.optString(RemoteMessageConst.Notification.URL));
            r1.NB(r3.optString(RemoteMessageConst.DATA));
            r1.sUS(r3.optString("diff_data"));
            r1.pvs(r3.optString("version"));
            r1.yiw(r3.optString("dynamic_creative"));
            r1.pvs(r3.optInt("count_down_time"));
            if (pvs(r1) == false) goto L8;
            return r1;
        L8:
            return null;
        }

        private static boolean pvs(C0239pvs r2) {
            if (r2 != null) goto L6;
            return false;
        L6:
            if (TextUtils.isEmpty(r2.NB()) == false) goto L9;
            return false;
        L9:
            if (TextUtils.isEmpty(r2.yiw()) == true) goto L12;
            return true;
        L12:
            return false;
        }

        public JSONObject icD() {
            JSONObject r0 = new JSONObject();     // Catch: Throwable -> L4
            r0.put("id", NB());     // Catch: Throwable -> L4
            r0.put("md5", sUS());     // Catch: Throwable -> L4
            r0.put(RemoteMessageConst.Notification.URL, yiw());     // Catch: Throwable -> L4
            r0.put(RemoteMessageConst.DATA, so());     // Catch: Throwable -> L4
            r0.put("diff_data", Mxy());     // Catch: Throwable -> L4
            r0.put("version", Jd());     // Catch: Throwable -> L4
            r0.put("dynamic_creative", Wyp());     // Catch: Throwable -> L4
            r0.put("count_down_time", pvs());     // Catch: Throwable -> L4
            return r0;
        L4:
            return null;
        }

        public int pvs() {
            return this.pvs;
        }

        public void pvs(int r1) {
            this.pvs = r1;
        }
    }

    public pvs() {
        this.sUS = new ArrayList();
        this.yiw = new ArrayList();
        this.qh = false;
    }

    public static pvs icD(JSONObject r8) {
        if (r8 != null) goto L23;
        return null;
    L23:
        pvs r1 = new pvs();     // Catch: Throwable -> L20
        JSONObject r2 = r8.optJSONObject("choose_ui_data");     // Catch: Throwable -> L20
        if (r2 == null) goto L8;
        r1.pvs(r2);     // Catch: Throwable -> L20
    L8:
        r1.icD(r8.optInt("multi_ad_style", 0));     // Catch: Throwable -> L20
        JSONArray r3 = r8.optJSONArray("creatives");     // Catch: Throwable -> L20
        if (r3 == null) goto L18;
        ArrayList r4 = new ArrayList();     // Catch: Throwable -> L20
        int r5 = 0;
    L12:
        if (r5 >= r3.length()) goto L17;
        cR r6 = com.bytedance.sdk.openadsdk.core.icD.pvs(r3.optJSONObject(r5));     // Catch: Throwable -> L20
        if (r6 == null) goto L16;
        r6.Mxy(r1.qh());     // Catch: Throwable -> L20
        r4.add(r6);     // Catch: Throwable -> L20
    L16:
        r5 = r5 + 1;     // Catch: Throwable -> L20
        goto L12
    L17:
        r1.pvs(r4);     // Catch: Throwable -> L20
    L18:
        r1.pvs(r8.optBoolean("is_choose_ad_original", false));     // Catch: Throwable -> L20
        return r1;
    L20:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("AdInfo", "fromJson: ", th);
        return null;
    }

    public static Map<String, cR> pvs(pvs r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        HashMap r1 = new HashMap();
        Iterator<cR> r5 = r4.vG().iterator();
    L7:
        if (r5.hasNext() == false) goto L12;
        cR r2 = r5.next();
        if (TextUtils.isEmpty(r2.tQ()) == true) goto L7;
        r1.put(r2.tQ(), r2);
        goto L7
    L12:
        if (r1.size() == 0) goto L14;
        return r1;
    L14:
        return null;
    }

    public boolean Jd() {
        List<cR> r0 = this.sUS;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.size() <= 0) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean Mxy() {
        return this.qh;
    }

    public cR NB() {
        if (this.sUS.size() > 0) goto L5;
        return null;
    L5:
        return this.sUS.get(0);
    }

    public void Wyp() {
        this.qh = false;
    }

    public int icD() {
        return this.icD;
    }

    public void icD(int r1) {
        this.kj = r1;
    }

    public void icD(String r1) {
        this.vG = r1;
    }

    @Nullable
    public JSONObject kj() {
        JSONObject r0 = new JSONObject();     // Catch: Throwable -> L18
        C0239pvs r1 = so();     // Catch: Throwable -> L18
        if (r1 == null) goto L7;
        JSONObject r2 = new JSONObject();     // Catch: Throwable -> L18
        JSONObject r3 = r1.icD();     // Catch: Throwable -> L18
        if (r3 == null) goto L7;
        r2.put("tpl_info", r3);     // Catch: Throwable -> L18
        r0.put("choose_ui_data", r2);     // Catch: Throwable -> L18
    L7:
        List<cR> r4 = this.sUS;     // Catch: Throwable -> L18
        if (r4 != null) goto L10;
    L16:
        r0.put("is_choose_ad_original", this.Wyp);     // Catch: Throwable -> L18
        r0.put("multi_ad_style", this.kj);     // Catch: Throwable -> L18
        return r0;
    L10:
        if (r4.size() <= 0) goto L16;
        JSONArray r5 = new JSONArray();     // Catch: Throwable -> L18
        int r6 = 0;
    L13:
        if (r6 >= this.sUS.size()) goto L15;
        r5.put(this.sUS.get(r6).wjr());     // Catch: Throwable -> L18
        r6 = r6 + 1;     // Catch: Throwable -> L18
        goto L13
    L15:
        r0.put("creatives", r5);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("AdInfo", "toJsonObj: ", th);
        return null;
    }

    public String pvs() {
        cR r0 = NB();
        if (r0 != null) goto L5;
        return "";
    L5:
        return r0.Yjw();
    }

    public void pvs(int r1) {
        this.icD = r1;
    }

    public void pvs(long r1) {
        this.Mxy = r1;
    }

    public void pvs(cR r2) {
        this.sUS.add(r2);
    }

    public void pvs(C0239pvs r2) {
        this.Jd = r2;
        if (r2 != null) goto L5;
        return;
    L5:
        com.bytedance.sdk.component.adexpress.pvs.icD.icD.pvs(cR.pvs.pvs(r2, ""));
    }

    public void pvs(so r2) {
        this.yiw.add(r2);
    }

    public void pvs(String r1) {
        this.pvs = r1;
    }

    public void pvs(List<cR> r1) {
        this.sUS = r1;
    }

    public void pvs(JSONObject r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        pvs(C0239pvs.pvs(r2.optJSONObject("tpl_info")));
    }

    public void pvs(boolean r1) {
        this.Wyp = r1;
    }

    public boolean qh() {
        if (this.kj != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean sUS() {
        if (so() != null) goto L5;
    L9:
        this.NB = false;
        pvs(null);
    L11:
        return this.NB;
    L5:
        if (vG() == null) goto L9;
        if (vG().size() <= 1) goto L9;
        this.NB = true;
        goto L11
    }

    public C0239pvs so() {
        return this.Jd;
    }

    public List<cR> vG() {
        return this.sUS;
    }

    public void vG(String r1) {
        this.so = r1;
    }

    public boolean yiw() {
        return this.Wyp;
    }
}
