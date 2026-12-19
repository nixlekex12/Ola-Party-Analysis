package com.bytedance.sdk.component.icD.pvs.icD;

import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
final class NB {
    boolean Jd;
    boolean NB;
    int icD;
    final byte[] pvs;
    NB sUS;
    int vG;
    NB yiw;

    NB() {
        this.pvs = new byte[Segment.SIZE];
        this.NB = true;
    }

    NB(byte[] r1, int r2, int r3, boolean r4, boolean r5) {
        this.pvs = r1;
        this.icD = r2;
        this.vG = r3;
        this.Jd = r4;
        this.NB = r5;
    }

    public final NB icD() {
        NB r0 = this.sUS;
        if (r0 == this) goto L5;
        NB r2 = r0;
    L6:
        NB r3 = this.yiw;
        if (r3 == null) goto L9;
        r3.sUS = r0;
    L9:
        NB r1 = this.sUS;
        if (r1 == null) goto L12;
        r1.yiw = r3;
    L12:
        this.sUS = null;
        this.yiw = null;
        return r2;
    L5:
        r2 = null;
        goto L6
    }

    final NB pvs() {
        this.Jd = true;
        return new NB(this.pvs, this.icD, this.vG, true, false);
    }

    public final NB pvs(NB r2) {
        r2.yiw = this;
        r2.sUS = this.sUS;
        this.sUS.yiw = r2;
        this.sUS = r2;
        return r2;
    }
}
