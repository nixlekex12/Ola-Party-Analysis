package com.bytedance.sdk.openadsdk.core.yiw;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    private boolean IP;
    private String Jd;
    private String Ju;
    private int Mxy;
    private String NB;
    private int Wyp;
    private String bNS;
    icD icD;
    private final Set<Wyp> kj;
    Jd pvs;
    private String qh;
    private String sUS;
    private double so;
    vG vG;
    private String yiw;

    public pvs() {
        this.pvs = new Jd(this);
        this.kj = new HashSet();
        this.Ju = "VAST_ACTION_BUTTON";
        this.IP = false;
    }

    private JSONArray mnm() {
        JSONArray r0 = new JSONArray();
        Iterator<Wyp> r1 = this.kj.iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        Wyp r2 = r1.next();
        if (r2 == null) goto L4;
        r0.put(r2.Jd());
        goto L4
    L8:
        return r0;
    }

    public static pvs pvs(JSONObject r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        pvs r0 = new pvs();
        r0.pvs.pvs(r3.optJSONObject("videoTrackers"));
        r0.icD = icD.pvs(r3.optJSONObject("vastIcon"));
        r0.vG = vG.icD(r3.optJSONObject("endCard"));
        r0.Jd = r3.optString("title");
        r0.NB = r3.optString("description");
        r0.sUS = r3.optString("clickThroughUrl");
        r0.yiw = r3.optString("videoUrl");
        r0.so = r3.optDouble("videDuration");
        r0.qh = r3.optString(RemoteMessageConst.Notification.TAG);
        r0.Mxy = r3.optInt("videoWidth");
        r0.Mxy = r3.optInt("videoHeight");
        r0.kj.addAll(Wyp.pvs(r3.optJSONArray("viewabilityVendor")));
        return r0;
    }

    public Set<Wyp> IP() {
        return this.kj;
    }

    public String Jd() {
        return this.Jd;
    }

    public void Jd(String r1) {
        this.yiw = r1;
    }

    public int Ju() {
        return this.Wyp;
    }

    public String Mxy() {
        String r0 = this.sUS;
        if (TextUtils.isEmpty(this.bNS) == true) goto L6;
        String r1 = this.bNS;
        this.bNS = null;
        return r1;
    L6:
        String r2 = this.Ju;
        r2.hashCode();
        if (r2.equals("VAST_ICON") == false) goto L9;
        icD r3 = this.icD;
        if (r3 != null) goto L19;
    L22:
        this.Ju = "VAST_ACTION_BUTTON";
        return r0;
    L19:
        if (TextUtils.isEmpty(r3.so) == true) goto L22;
        vG r4 = this.icD;
    L21:
        r0 = r4.so;
        goto L22
    L9:
        if (r2.equals("VAST_END_CARD") == false) goto L22;
        vG r5 = this.vG;
        if (r5 == null) goto L22;
        if (TextUtils.isEmpty(r5.so) == true) goto L22;
        r4 = this.vG;
        goto L21
    }

    public String NB() {
        return this.NB;
    }

    public void NB(String r1) {
        this.Ju = r1;
    }

    public JSONObject Wyp() throws JSONException {
        JSONObject r0 = new JSONObject();
        r0.put("videoTrackers", this.pvs.pvs());
        icD r1 = this.icD;
        if (r1 == null) goto L5;
        r0.put("vastIcon", r1.pvs());
    L5:
        vG r2 = this.vG;
        if (r2 == null) goto L8;
        r0.put("endCard", r2.pvs());
    L8:
        r0.put("title", this.Jd);
        r0.put("description", this.NB);
        r0.put("clickThroughUrl", this.sUS);
        r0.put("videoUrl", this.yiw);
        r0.put("videDuration", this.so);
        r0.put(RemoteMessageConst.Notification.TAG, this.qh);
        r0.put("videoWidth", this.Mxy);
        r0.put("videoHeight", this.Wyp);
        r0.put("viewabilityVendor", mnm());
        return r0;
    }

    public void bNS() {
        this.IP = true;
    }

    public icD icD() {
        return this.icD;
    }

    public void icD(int r1) {
        this.Wyp = r1;
    }

    public void icD(String r1) {
        this.NB = r1;
    }

    public int kj() {
        return this.Mxy;
    }

    public Jd pvs() {
        return this.pvs;
    }

    public void pvs(double r1) {
        this.so = r1;
    }

    public void pvs(int r1) {
        this.Mxy = r1;
    }

    public void pvs(cR r2) {
        this.pvs.pvs(r2);
        icD r0 = this.icD;
        if (r0 == null) goto L5;
        r0.pvs(r2);
    L5:
        vG r1 = this.vG;
        if (r1 == null) goto L9;
        r1.pvs(r2);
        return;
    }

    public void pvs(icD r2) {
        if (r2 == null) goto L4;
        r2.pvs(this.yiw);
    L4:
        this.icD = r2;
    }

    public void pvs(vG r2) {
        if (r2 == null) goto L4;
        r2.pvs(this.yiw);
    L4:
        this.vG = r2;
    }

    public void pvs(String r1) {
        this.Jd = r1;
    }

    public void pvs(Set<Wyp> r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.size() <= 0) goto L8;
        this.kj.addAll(r2);
        return;
    }

    public String qh() {
        return this.qh;
    }

    public String sUS() {
        return this.sUS;
    }

    public void sUS(String r2) {
        this.qh = r2;
        this.pvs.pvs(r2);
    }

    public double so() {
        return this.so;
    }

    public vG vG() {
        return this.vG;
    }

    public void vG(String r1) {
        this.sUS = r1;
    }

    public String yiw() {
        return this.yiw;
    }

    public void yiw(String r1) {
        this.bNS = r1;
    }
}
