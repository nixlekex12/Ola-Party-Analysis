package com.bytedance.sdk.component.adexpress.dynamic.vG;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class so {
    private boolean IP;
    private float Jd;
    private String Ju;
    private NB Mxy;
    private float NB;
    private List<so> Wyp;
    private Map<String, String> bNS;
    private float icD;
    private List<List<so>> kj;
    private Map<Integer, String> mnm;
    private String pvs;
    private so qh;
    private float sUS;
    private float so;
    private float vG;
    private float yiw;

    public so() {
        this.bNS = new HashMap();
        this.mnm = new HashMap();
    }

    public int IP() {
        sUS r0 = this.Mxy.NB();
        return r0.sq() + r0.ea();
    }

    public float Jd() {
        return this.Jd;
    }

    public void Jd(float r1) {
        this.vG = r1;
    }

    public int Ju() {
        sUS r0 = this.Mxy.NB();
        return r0.ZsW() + r0.CjQ();
    }

    public float Mxy() {
        return this.yiw;
    }

    public float NB() {
        return this.NB;
    }

    public void NB(float r1) {
        this.sUS = r1;
    }

    public boolean OT() {
        return TextUtils.equals(this.Mxy.NB().Gp(), "flex");
    }

    public NB Wyp() {
        return this.Mxy;
    }

    public boolean ZhG() {
        if (this.Mxy.NB().MY() >= 0) goto L5;
        return true;
    L5:
        if (this.Mxy.NB().rcB() >= 0) goto L7;
        return true;
    L7:
        if (this.Mxy.NB().tCd() >= 0) goto L9;
        return true;
    L9:
        if (this.Mxy.NB().Wby() < 0) goto L17;
        return false;
    L17:
        return true;
    }

    public float bNS() {
        sUS r0 = this.Mxy.NB();
        return ((Ju() + r0.bNS()) + r0.mnm()) + (r0.kj() * 2.0f);
    }

    public boolean cR() {
        List<so> r0 = this.Wyp;
        if (r0 != null) goto L5;
        return true;
    L5:
        if (r0.size() <= 0) goto L11;
        return false;
    L11:
        return true;
    }

    public Map<Integer, String> icD() {
        return this.mnm;
    }

    public void icD(float r1) {
        this.NB = r1;
    }

    public void icD(String r1) {
        this.pvs = r1;
    }

    public void icD(List<List<so>> r1) {
        this.kj = r1;
    }

    public so kj() {
        return this.qh;
    }

    public float mnm() {
        sUS r0 = this.Mxy.NB();
        return ((IP() + r0.vA()) + r0.IP()) + (r0.kj() * 2.0f);
    }

    public String ny() {
        return this.Mxy.NB().ny();
    }

    public String pvs() {
        return this.Ju;
    }

    public String pvs(int r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append(this.Mxy.icD());
        r0.append(":");
        r0.append(this.pvs);
        if (this.Mxy.NB() == null) goto L5;
        r0.append(":");
        r0.append(this.Mxy.NB().Oa());
    L5:
        r0.append(":");
        r0.append(r4);
        return r0.toString();
    }

    public void pvs(float r1) {
        this.Jd = r1;
    }

    public void pvs(NB r1) {
        this.Mxy = r1;
    }

    public void pvs(so r1) {
        this.qh = r1;
    }

    public void pvs(String r1) {
        this.Ju = r1;
    }

    public void pvs(String r2, String r3) {
        this.bNS.put(r2, r3);
    }

    public void pvs(List<so> r1) {
        this.Wyp = r1;
    }

    public void pvs(JSONArray r6) {
        if (r6 != null) goto L13;
        return;
    L13:
        if (r6.length() == 0) goto L16;
        int r0 = 0;
    L8:
        if (r0 >= r6.length()) goto L18;
        JSONObject r1 = r6.optJSONObject(r0);     // Catch: Throwable -> L12
        this.mnm.put(Integer.valueOf(r1.optInt("id")), r1.optString("value"));     // Catch: Throwable -> L12
        r0 = r0 + 1;
        goto L8
    L18:
        return;
    L16:
        return;
    }

    public void pvs(boolean r1) {
        this.IP = r1;
    }

    public List<so> qh() {
        return this.Wyp;
    }

    public void rCZ() {
        List<List<so>> r0 = this.kj;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() <= 0) goto L25;
        ArrayList r1 = new ArrayList();
        Iterator<List<so>> r2 = this.kj.iterator();
    L9:
        if (r2.hasNext() == false) goto L15;
        List<so> r3 = r2.next();
        if (r3 == null) goto L9;
        if (r3.size() <= 0) goto L9;
        r1.add(r3);
        goto L9
    L15:
        this.kj = r1;
        return;
    }

    public float sUS() {
        return this.icD;
    }

    public void sUS(float r1) {
        this.yiw = r1;
    }

    public float so() {
        return this.sUS;
    }

    public String toString() {
        return "DynamicLayoutUnit{id='" + this.pvs + "', x=" + this.icD + ", y=" + this.vG + ", width=" + this.sUS + ", height=" + this.yiw + ", remainWidth=" + this.so + ", rootBrick=" + this.Mxy + ", childrenBrickUnits=" + this.Wyp + '}';
    }

    public Map<String, String> uc() {
        return this.bNS;
    }

    public List<List<so>> vA() {
        return this.kj;
    }

    public String vG() {
        return this.pvs;
    }

    public void vG(float r1) {
        this.icD = r1;
    }

    public void vG(String r2) {
        this.Mxy.NB().sUS(r2);
    }

    public float yiw() {
        return this.vG;
    }

    public void yiw(float r1) {
        this.so = r1;
    }

    public boolean zM() {
        return this.IP;
    }
}
