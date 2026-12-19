package com.bytedance.adsdk.ugeno.component.flexbox;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class vG {
    List<Integer> IP;
    int Jd;
    int Ju;
    int Mxy;
    int NB;
    float Wyp;
    int bNS;
    boolean cR;
    int icD;
    int kj;
    int mnm;
    int pvs;
    float qh;
    int sUS;
    int so;
    boolean vA;
    int vG;
    int yiw;

    vG() {
        this.pvs = Integer.MAX_VALUE;
        this.icD = Integer.MAX_VALUE;
        this.vG = Integer.MIN_VALUE;
        this.Jd = Integer.MIN_VALUE;
        this.IP = new ArrayList();
    }

    public int icD() {
        return this.so - this.Mxy;
    }

    public int pvs() {
        return this.yiw;
    }

    void pvs(View r5, int r6, int r7, int r8, int r9) {
        icD r0 = (icD) r5.getLayoutParams();
        this.pvs = Math.min(this.pvs, (r5.getLeft() - r0.Ju()) - r6);
        this.icD = Math.min(this.icD, (r5.getTop() - r0.IP()) - r7);
        this.vG = Math.max(this.vG, (r5.getRight() + r0.bNS()) + r8);
        this.Jd = Math.max(this.Jd, (r5.getBottom() + r0.mnm()) + r9);
    }
}
