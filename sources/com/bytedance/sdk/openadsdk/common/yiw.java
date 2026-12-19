package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.bNS;
import com.bytedance.sdk.openadsdk.core.model.vA;

/* JADX INFO: loaded from: classes2.dex */
public abstract class yiw {
    protected String[] Jd;
    protected View NB;
    protected final bNS icD;
    protected Context sUS;
    protected String vG;
    protected vA yiw;

    public yiw(Context r1, String r2, String[] r3, bNS r4, vA r5) {
        this.vG = r2;
        this.Jd = r3;
        this.sUS = r1;
        this.icD = r4;
        this.yiw = r5;
        pvs();
    }

    public void Jd() {
        vG();
        this.NB = null;
        this.sUS = null;
    }

    public View NB() {
        return this.NB;
    }

    public abstract void icD();

    protected abstract void pvs();

    public abstract void pvs(int r1);

    public abstract void vG();
}
