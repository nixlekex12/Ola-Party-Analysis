package com.bytedance.sdk.component.NB.vG;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bytedance.sdk.component.NB.Ju;
import com.bytedance.sdk.component.NB.cR;
import com.bytedance.sdk.component.NB.kj;
import com.bytedance.sdk.component.NB.rCZ;
import com.bytedance.sdk.component.NB.vA;
import com.bytedance.sdk.component.NB.zM;
import java.io.File;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class sUS {
    private Map<String, zM> Jd;
    private vA Mxy;
    private Map<String, com.bytedance.sdk.component.NB.vG> NB;
    private final Ju icD;
    private Map<String, List<vG>> pvs;
    private com.bytedance.sdk.component.NB.Jd sUS;
    private ExecutorService so;
    private Map<String, cR> vG;
    private kj yiw;

    public sUS(Context r2, Ju r3) {
        this.pvs = new ConcurrentHashMap();
        this.vG = new HashMap();
        this.Jd = new HashMap();
        this.NB = new HashMap();
        this.icD = (Ju) so.pvs(r3);
        com.bytedance.sdk.component.NB.vG.pvs.pvs.pvs(r2, r3.Mxy());
    }

    private cR Jd(com.bytedance.sdk.component.NB.icD r2) {
        cR r0 = this.icD.NB();
        if (r0 == null) goto L7;
        return com.bytedance.sdk.component.NB.vG.pvs.icD.pvs.pvs(r0);
    L7:
        return com.bytedance.sdk.component.NB.vG.pvs.icD.pvs.pvs(r2.icD());
    }

    private com.bytedance.sdk.component.NB.Jd Mxy() {
        com.bytedance.sdk.component.NB.Jd r0 = this.icD.Jd();
        if (r0 == null) goto L5;
        return r0;
    L5:
        return com.bytedance.sdk.component.NB.icD.icD.pvs();
    }

    private zM NB(com.bytedance.sdk.component.NB.icD r2) {
        zM r0 = this.icD.sUS();
        if (r0 == null) goto L6;
        return r0;
    L6:
        return com.bytedance.sdk.component.NB.vG.pvs.icD.NB.pvs(r2.icD());
    }

    private kj Wyp() {
        kj r0 = this.icD.pvs();
        if (r0 == null) goto L6;
        return r0;
    L6:
        return com.bytedance.sdk.component.NB.pvs.icD.pvs();
    }

    private vA kj() {
        vA r0 = this.icD.so();
        if (r0 == null) goto L5;
        return r0;
    L5:
        return new yiw();
    }

    private ExecutorService qh() {
        ExecutorService r0 = this.icD.icD();
        if (r0 == null) goto L6;
        return r0;
    L6:
        return com.bytedance.sdk.component.NB.pvs.vG.pvs();
    }

    private com.bytedance.sdk.component.NB.vG sUS(com.bytedance.sdk.component.NB.icD r5) {
        com.bytedance.sdk.component.NB.vG r0 = this.icD.yiw();
        if (r0 == null) goto L6;
        return r0;
    L6:
        return new com.bytedance.sdk.component.NB.vG.pvs.pvs.icD(r5.NB(), r5.pvs(), sUS());
    }

    public com.bytedance.sdk.component.NB.Jd Jd() {
        if (this.sUS != null) goto L6;
        this.sUS = Mxy();
    L6:
        return this.sUS;
    }

    public kj NB() {
        if (this.yiw != null) goto L6;
        this.yiw = Wyp();
    L6:
        return this.yiw;
    }

    public zM icD(com.bytedance.sdk.component.NB.icD r3) {
        if (r3 != null) goto L4;
        r3 = com.bytedance.sdk.component.NB.vG.pvs.pvs.yiw();
    L4:
        String r0 = r3.NB().toString();
        zM r1 = this.Jd.get(r0);
        if (r1 != null) goto L8;
        zM r2 = NB(r3);
        this.Jd.put(r0, r2);
        return r2;
    L8:
        return r1;
    }

    public Collection<zM> icD() {
        return this.Jd.values();
    }

    public cR pvs(com.bytedance.sdk.component.NB.icD r3) {
        if (r3 != null) goto L4;
        r3 = com.bytedance.sdk.component.NB.vG.pvs.pvs.yiw();
    L4:
        String r0 = r3.NB().toString();
        cR r1 = this.vG.get(r0);
        if (r1 != null) goto L8;
        cR r2 = Jd(r3);
        this.vG.put(r0, r2);
        return r2;
    L8:
        return r1;
    }

    public com.bytedance.sdk.component.NB.vG.icD.pvs pvs(vG r9) {
        ImageView.ScaleType r0 = r9.Jd();
        if (r0 != null) goto L5;
        r0 = com.bytedance.sdk.component.NB.vG.icD.pvs.pvs;
    L5:
        ImageView.ScaleType r4 = r0;
        Bitmap.Config r1 = r9.qh();
        if (r1 != null) goto L8;
        r1 = com.bytedance.sdk.component.NB.vG.icD.pvs.icD;
    L8:
        int r2 = r9.icD();
        int r3 = r9.vG();
        return new com.bytedance.sdk.component.NB.vG.icD.pvs(r2, r3, r4, r1, r9.yiw(), r9.so());
    }

    public com.bytedance.sdk.component.NB.vG pvs(String r2) {
        return vG(com.bytedance.sdk.component.NB.vG.pvs.pvs.pvs(new File(r2)));
    }

    public Collection<cR> pvs() {
        return this.vG.values();
    }

    public ExecutorService sUS() {
        rCZ r0 = this.icD.vG();
        if (r0 == null) goto L8;
        ExecutorService r1 = r0.pvs();
        if (r1 == null) goto L8;
        return r1;
    L8:
        if (this.so != null) goto L11;
        this.so = qh();
    L11:
        return this.so;
    }

    public vA so() {
        if (this.Mxy != null) goto L6;
        this.Mxy = kj();
    L6:
        return this.Mxy;
    }

    public com.bytedance.sdk.component.NB.vG vG(com.bytedance.sdk.component.NB.icD r3) {
        if (r3 != null) goto L4;
        r3 = com.bytedance.sdk.component.NB.vG.pvs.pvs.yiw();
    L4:
        String r0 = r3.NB().toString();
        com.bytedance.sdk.component.NB.vG r1 = this.NB.get(r0);
        if (r1 != null) goto L8;
        com.bytedance.sdk.component.NB.vG r2 = sUS(r3);
        this.NB.put(r0, r2);
        return r2;
    L8:
        return r1;
    }

    public Collection<com.bytedance.sdk.component.NB.vG> vG() {
        return this.NB.values();
    }

    public Map<String, List<vG>> yiw() {
        return this.pvs;
    }
}
