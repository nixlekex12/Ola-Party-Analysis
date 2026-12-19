package com.bytedance.sdk.component.NB.vG;

import com.bytedance.sdk.component.NB.qh;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Jd<T> implements qh {
    private T Jd;
    private boolean Mxy;
    private int NB;
    private com.bytedance.sdk.component.NB.yiw Wyp;
    private String icD;
    private String pvs;
    private int qh;
    private int sUS;
    private boolean so;
    private T vG;
    private Map<String, String> yiw;

    public Jd() {
    }

    @Override // com.bytedance.sdk.component.NB.qh
    public Map<String, String> Jd() {
        return this.yiw;
    }

    @Override // com.bytedance.sdk.component.NB.qh
    public boolean NB() {
        return this.so;
    }

    @Override // com.bytedance.sdk.component.NB.qh
    public T icD() {
        return this.vG;
    }

    public Jd pvs(vG r1, T r2) {
        this.vG = r2;
        this.pvs = r1.NB();
        this.icD = r1.pvs();
        this.NB = r1.icD();
        this.sUS = r1.vG();
        this.Mxy = r1.bNS();
        this.Wyp = r1.mnm();
        this.qh = r1.vA();
        return this;
    }

    public Jd pvs(vG r1, T r2, Map<String, String> r3, boolean r4) {
        this.yiw = r3;
        this.so = r4;
        return pvs(r1, r2);
    }

    @Override // com.bytedance.sdk.component.NB.qh
    public String pvs() {
        return this.icD;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.component.NB.qh
    public void pvs(Object r2) {
        this.Jd = this.vG;
        this.vG = r2;
    }

    @Override // com.bytedance.sdk.component.NB.qh
    public boolean sUS() {
        return this.Mxy;
    }

    @Override // com.bytedance.sdk.component.NB.qh
    public T vG() {
        return this.Jd;
    }

    @Override // com.bytedance.sdk.component.NB.qh
    public int yiw() {
        return this.qh;
    }
}
