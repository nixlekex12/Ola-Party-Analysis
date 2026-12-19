package com.bytedance.sdk.component.yiw.vG;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Jd {
    public int IP;
    public Map<String, String> Jd;
    public String Ju;
    public int Mxy;
    public int NB;
    public int Wyp;
    public long bNS;
    public boolean icD;
    public int kj;
    public boolean pvs;
    public int qh;
    public int sUS;
    public int so;
    public Map<String, Integer> vG;
    public int yiw;

    public Jd() {
        this.icD = true;
        this.NB = 10;
        this.sUS = 1;
        this.yiw = 1;
        this.so = 10;
        this.Mxy = 1;
        this.Wyp = 1;
        this.qh = 900;
        this.kj = 120;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append(" localEnable: ");
        r0.append(this.pvs);
        r0.append(" probeEnable: ");
        r0.append(this.icD);
        r0.append(" hostFilter: ");
        Map<String, Integer> r1 = this.vG;
        int r2 = 0;
        if (r1 == null) goto L5;
        int r3 = r1.size();
    L6:
        r0.append(r3);
        r0.append(" hostMap: ");
        Map<String, String> r4 = this.Jd;
        if (r4 == null) goto L9;
        r2 = r4.size();
    L9:
        r0.append(r2);
        r0.append(" reqTo: ");
        r0.append(this.NB);
        r0.append("#");
        r0.append(this.sUS);
        r0.append("#");
        r0.append(this.yiw);
        r0.append(" reqErr: ");
        r0.append(this.so);
        r0.append("#");
        r0.append(this.Mxy);
        r0.append("#");
        r0.append(this.Wyp);
        r0.append(" updateInterval: ");
        r0.append(this.qh);
        r0.append(" updateRandom: ");
        r0.append(this.kj);
        r0.append(" httpBlack: ");
        r0.append(this.Ju);
        return r0.toString();
    L5:
        r3 = 0;
        goto L6
    }
}
