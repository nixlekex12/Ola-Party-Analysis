package com.bytedance.sdk.openadsdk.core;

import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class rCZ {
    public static ConcurrentHashMap<Integer, rCZ> pvs;
    private int Jd;
    private int NB;
    private String icD;
    private String sUS;
    private String vG;

    static {
        pvs = new ConcurrentHashMap();
    }

    public rCZ() {
        this.icD = "";
        this.vG = "";
    }

    public static void icD(com.bytedance.sdk.openadsdk.core.model.cR r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r4.HWd()) == true) goto L25;
        Integer r0 = Integer.valueOf(r4.yTz());
        if (r0.intValue() != 0) goto L9;
        return;
    L9:
        rCZ r1 = null;
        if (pvs != null) goto L13;
        pvs = new ConcurrentHashMap();
    L13:
        if (pvs.containsKey(r0) == false) goto L15;
        r1 = pvs.get(r0);
    L15:
        if (r1 != null) goto L17;
        r1 = new rCZ();
    L17:
        String r2 = r4.Yjw();
        if (TextUtils.isEmpty(r2) == false) goto L20;
    L21:
        r1.sUS();
        r1.pvs(r4);
        pvs.put(r0, r1);
        return;
    L20:
        if (r2.equals(r1.pvs()) == false) goto L21;
        return;
    }

    private void sUS() {
        this.icD = "";
        this.vG = "";
        this.Jd = 0;
        this.NB = 0;
    }

    public static void vG(int r2) {
        if (r2 != 0) goto L5;
        return;
    L5:
        if (pvs != null) goto L8;
        pvs = new ConcurrentHashMap();
    L8:
        if (pvs.containsKey(Integer.valueOf(r2)) == false) goto L13;
        rCZ r3 = pvs.get(Integer.valueOf(r2));
        if (r3 == null) goto L14;
        r3.icD(1);
        return;
    L14:
        return;
    }

    public static void vG(com.bytedance.sdk.openadsdk.core.model.cR r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        Integer r2 = Integer.valueOf(r1.yTz());
        if (r2.intValue() != 0) goto L8;
        return;
    L8:
        if (pvs != null) goto L11;
        pvs = new ConcurrentHashMap();
    L11:
        if (pvs.containsKey(r2) == false) goto L16;
        rCZ r3 = pvs.get(r2);
        if (r3 == null) goto L17;
        r3.pvs(1);
        return;
    L17:
        return;
    }

    public int Jd() {
        return this.Jd;
    }

    public int NB() {
        return this.NB;
    }

    public String icD() {
        return this.icD;
    }

    public void icD(int r1) {
        this.NB = r1;
    }

    public String pvs() {
        return this.sUS;
    }

    public void pvs(int r1) {
        this.Jd = r1;
    }

    public void pvs(com.bytedance.sdk.openadsdk.core.model.cR r4) {
        if (r4 == null) goto L22;
        String r0 = r4.Yjw();
        if (TextUtils.isEmpty(r0) == true) goto L6;
        this.sUS = r0;
    L6:
        String r1 = r4.CjQ();
        if (TextUtils.isEmpty(r1) == false) goto L12;
        if (r4.SJ() == false) goto L12;
        r1 = r4.ig().Mxy();
    L12:
        if (TextUtils.isEmpty(r1) == true) goto L17;
        String[] r2 = r1.split("/");
        if (r2.length < 3) goto L17;
        this.icD = r2[2];
    L17:
        if (r4.Ca() != null) goto L19;
        return;
    L19:
        if (TextUtils.isEmpty(r4.Ca().vG()) == true) goto L24;
        this.vG = r4.Ca().vG();
        return;
    L24:
        return;
    }

    public String vG() {
        return this.vG;
    }
}
