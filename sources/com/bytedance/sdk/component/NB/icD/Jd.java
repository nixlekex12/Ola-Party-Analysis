package com.bytedance.sdk.component.NB.icD;

import com.bytedance.sdk.component.NB.sUS;
import com.bytedance.sdk.component.NB.yiw;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Jd<T> implements sUS {
    private String Jd;
    private yiw NB;
    private int icD;
    Map<String, String> pvs;
    private T vG;

    public Jd(int r1, T r2, String r3) {
        this.icD = r1;
        this.vG = r2;
        this.Jd = r3;
    }

    public Jd(int r1, T r2, String r3, Map<String, String> r4) {
        this(r1, r2, r3);
        this.pvs = r4;
    }

    @Override // com.bytedance.sdk.component.NB.sUS
    public String Jd() {
        return this.Jd;
    }

    @Override // com.bytedance.sdk.component.NB.sUS
    public Map<String, String> NB() {
        return this.pvs;
    }

    @Override // com.bytedance.sdk.component.NB.sUS
    public int icD() {
        return this.icD;
    }

    @Override // com.bytedance.sdk.component.NB.sUS
    public yiw pvs() {
        return this.NB;
    }

    public void pvs(yiw r1) {
        this.NB = r1;
    }

    @Override // com.bytedance.sdk.component.NB.sUS
    public T vG() {
        return this.vG;
    }
}
