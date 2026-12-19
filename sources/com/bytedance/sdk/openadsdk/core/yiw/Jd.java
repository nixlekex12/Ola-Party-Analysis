package com.bytedance.sdk.openadsdk.core.yiw;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.cR;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Jd {
    private final AtomicBoolean IP;
    public List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> Jd;
    private final pvs Ju;
    public List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> Mxy;
    public List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> NB;
    public List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> Wyp;
    private final AtomicBoolean bNS;
    private boolean cR;
    public List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> icD;
    public List<com.bytedance.sdk.openadsdk.core.yiw.icD.pvs> kj;
    private long mnm;
    public List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> pvs;
    public List<com.bytedance.sdk.openadsdk.core.yiw.icD.icD> qh;
    private String rCZ;
    public List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> sUS;
    public List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> so;
    private boolean uc;
    private cR vA;
    public List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> vG;
    public List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> yiw;
    private boolean zM;

    public Jd(pvs r3) {
        this.pvs = new ArrayList();
        this.icD = new ArrayList();
        this.vG = new ArrayList();
        this.Jd = new ArrayList();
        this.NB = new ArrayList();
        this.sUS = new ArrayList();
        this.yiw = new ArrayList();
        this.so = new ArrayList();
        this.Mxy = new ArrayList();
        this.Wyp = new ArrayList();
        this.qh = new ArrayList();
        this.kj = new ArrayList();
        this.IP = new AtomicBoolean(false);
        this.bNS = new AtomicBoolean(false);
        this.Ju = r3;
    }

    private JSONArray icD() throws JSONException {
        JSONArray r0 = new JSONArray();
        Iterator<com.bytedance.sdk.openadsdk.core.yiw.icD.icD> r1 = this.qh.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r0.put(r1.next().icD());
        goto L4
    L6:
        return r0;
    }

    private void icD(String r4) {
        JSONObject r0 = new JSONObject();     // Catch: Throwable -> L4
        r0.put("event", r4);     // Catch: Throwable -> L4
        com.bytedance.sdk.openadsdk.icD.vG.icD(this.vA, this.rCZ, "vast_play_track", r0);     // Catch: Throwable -> L4
        return;
    }

    private void pvs(long r7, List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> r9, com.bytedance.sdk.openadsdk.core.yiw.pvs.pvs r10) {
        pvs(r7, r9, r10, null);
    }

    private void pvs(long r8, List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> r10, com.bytedance.sdk.openadsdk.core.yiw.pvs.pvs r11, com.bytedance.sdk.openadsdk.core.yiw.icD.vG.icD r12) {
        pvs r0 = this.Ju;
        if (r0 == null) goto L5;
        String r1 = r0.yiw();
    L6:
        com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(r10, r11, r8, r1, r12);
        return;
    L5:
        r1 = null;
        goto L6
    }

    private void pvs(final sUS r3, final int r4) {
        com.bytedance.sdk.component.utils.so.icD().post(new AnonymousClass1(this, r3, r4));
    }

    private JSONArray vG() throws JSONException {
        JSONArray r0 = new JSONArray();
        Iterator<com.bytedance.sdk.openadsdk.core.yiw.icD.pvs> r1 = this.kj.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r0.put(r1.next().pvs());
        goto L4
    L6:
        return r0;
    }

    public void Jd(long r7) {
        pvs(r7, this.NB, null, new com.bytedance.sdk.openadsdk.core.yiw.icD.vG.icD("video_progress", this.vA, 1.0f));
    }

    public void Jd(List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> r2) {
        this.NB.addAll(r2);
    }

    public void Mxy(long r3) {
        pvs(r3, this.Wyp, null);
    }

    public void Mxy(List<com.bytedance.sdk.openadsdk.core.yiw.icD.pvs> r2) {
        this.kj.addAll(r2);
        Collections.sort(this.kj);
    }

    public void NB(long r4) {
        if (this.bNS.compareAndSet(false, true) == false) goto L6;
        pvs(r4, this.sUS, null);
        return;
    }

    public void NB(List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> r2) {
        this.sUS.addAll(r2);
    }

    public void Wyp(List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> r2) {
        this.pvs.addAll(r2);
    }

    public void icD(long r3) {
        pvs(r3, this.vG, null);
    }

    public void icD(List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> r2) {
        this.vG.addAll(r2);
    }

    public void kj(List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> r2) {
        this.Wyp.addAll(r2);
    }

    public List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> pvs(long r6, float r8) {
        ArrayList r0 = new ArrayList();
        int r1 = 0;
        int r2 = 0;
    L4:
        if (r2 >= this.qh.size()) goto L10;
        com.bytedance.sdk.openadsdk.core.yiw.icD.icD r3 = this.qh.get(r2);
        if (r3.pvs(r8) == false) goto L8;
        r0.add(r3);
    L8:
        r2 = r2 + 1;
    L10:
        if (r1 >= this.kj.size()) goto L15;
        com.bytedance.sdk.openadsdk.core.yiw.icD.pvs r9 = this.kj.get(r1);
        if (r9.pvs(r6) == false) goto L14;
        r0.add(r9);
    L14:
        r1 = r1 + 1;
        goto L10
    L15:
        return r0;
    }

    public JSONObject pvs() throws JSONException {
        JSONObject r0 = new JSONObject();
        r0.put("errorTrackers", com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(this.pvs));
        r0.put("impressionTrackers", com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(this.icD));
        r0.put("pauseTrackers", com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(this.vG));
        r0.put("resumeTrackers", com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(this.Jd));
        r0.put("completeTrackers", com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(this.NB));
        r0.put("closeTrackers", com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(this.sUS));
        r0.put("skipTrackers", com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(this.yiw));
        r0.put("clickTrackers", com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(this.so));
        r0.put("muteTrackers", com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(this.Mxy));
        r0.put("unMuteTrackers", com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(this.Wyp));
        r0.put("fractionalTrackers", icD());
        r0.put("absoluteTrackers", vG());
        return r0;
    }

    public void pvs(long r8) {
        if (this.IP.compareAndSet(false, true) == false) goto L6;
        pvs(r8, this.icD, null, new com.bytedance.sdk.openadsdk.core.yiw.icD.vG.icD("show_impression", this.vA));
        return;
    }

    public void pvs(long r8, long r10, sUS r12) {
        if ((System.currentTimeMillis() - this.mnm) >= 1000) goto L6;
        return;
    L6:
        if (r8 >= 0) goto L8;
        return;
    L8:
        if (r10 <= 0) goto L39;
        this.mnm = System.currentTimeMillis();
        float r0 = r8 / r10;
        List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> r4 = pvs(r8, r0);
        if (r0 < 0.25f) goto L18;
        if (this.cR == true) goto L18;
        icD("firstQuartile");
        this.cR = true;
        if (r12 == null) goto L16;
        pvs(r12, 6);
    L16:
        r0 = 0.25f;
    L34:
        if (r0 >= 0.03f) goto L36;
        r0 = 0.0f;
    L36:
        pvs(r8, r4, null, new com.bytedance.sdk.openadsdk.core.yiw.icD.vG.icD("video_progress", this.vA, r0));
        return;
    L18:
        if (r0 < 0.5f) goto L26;
        if (this.zM == true) goto L26;
        icD("midpoint");
        this.zM = true;
        if (r12 == null) goto L24;
        pvs(r12, 7);
    L24:
        r0 = 0.5f;
    L26:
        if (r0 < 0.75f) goto L34;
        if (this.uc == true) goto L34;
        icD("thirdQuartile");
        this.uc = true;
        if (r12 == null) goto L32;
        pvs(r12, 8);
    L32:
        r0 = 0.75f;
        goto L34
    }

    public void pvs(cR r1) {
        this.vA = r1;
    }

    public void pvs(Jd r2) {
        Wyp(r2.pvs);
        pvs(r2.icD);
        icD(r2.vG);
        vG(r2.Jd);
        Jd(r2.NB);
        NB(r2.sUS);
        sUS(r2.yiw);
        yiw(r2.so);
        qh(r2.Mxy);
        kj(r2.Wyp);
        so(r2.qh);
        Mxy(r2.kj);
    }

    public void pvs(com.bytedance.sdk.openadsdk.core.yiw.pvs.pvs r4) {
        pvs(-1, this.pvs, r4);
    }

    public void pvs(String r1) {
        this.rCZ = r1;
    }

    public void pvs(String r2, float r3) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        if (r3 < 0.0f) goto L10;
        so(Collections.singletonList(new com.bytedance.sdk.openadsdk.core.yiw.icD.icD.pvs(r2, r3).pvs()));
        return;
    }

    public void pvs(String r4, long r5) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        if (r5 < 0) goto L10;
        Mxy(Collections.singletonList(new com.bytedance.sdk.openadsdk.core.yiw.icD.pvs.C0251pvs(r4, r5).pvs()));
        return;
    }

    public void pvs(List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> r2) {
        this.icD.addAll(r2);
    }

    public void pvs(JSONObject r3) {
        Wyp(com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(r3.optJSONArray("errorTrackers")));
        pvs(com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(r3.optJSONArray("impressionTrackers")));
        icD(com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(r3.optJSONArray("pauseTrackers"), true));
        vG(com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(r3.optJSONArray("resumeTrackers"), true));
        Jd(com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(r3.optJSONArray("completeTrackers")));
        NB(com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(r3.optJSONArray("closeTrackers")));
        sUS(com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(r3.optJSONArray("skipTrackers")));
        yiw(com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(r3.optJSONArray("clickTrackers")));
        qh(com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(r3.optJSONArray("muteTrackers"), true));
        kj(com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(r3.optJSONArray("unMuteTrackers"), true));
        so(com.bytedance.sdk.openadsdk.core.yiw.icD.vG.icD(r3.optJSONArray("fractionalTrackers")));
        Mxy(com.bytedance.sdk.openadsdk.core.yiw.icD.vG.vG(r3.optJSONArray("absoluteTrackers")));
    }

    public void qh(List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> r2) {
        this.Mxy.addAll(r2);
    }

    public void sUS(long r3) {
        pvs(r3, this.yiw, null);
    }

    public void sUS(List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> r2) {
        this.yiw.addAll(r2);
    }

    public void so(long r3) {
        pvs(r3, this.Mxy, null);
    }

    public void so(List<com.bytedance.sdk.openadsdk.core.yiw.icD.icD> r2) {
        this.qh.addAll(r2);
        Collections.sort(this.qh);
    }

    public void vG(long r3) {
        pvs(r3, this.Jd, null);
    }

    public void vG(List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> r2) {
        this.Jd.addAll(r2);
    }

    public void yiw(long r7) {
        pvs(r7, this.so, null, new com.bytedance.sdk.openadsdk.core.yiw.icD.vG.icD("click", this.vA));
    }

    public void yiw(List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> r2) {
        this.so.addAll(r2);
    }
}
