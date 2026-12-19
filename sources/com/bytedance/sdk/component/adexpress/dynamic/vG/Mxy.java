package com.bytedance.sdk.component.adexpress.dynamic.vG;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class Mxy {
    public float icD;
    public float pvs;

    public Mxy(float r1, float r2) {
        this.pvs = r1;
        this.icD = r2;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L15:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L15;
        Mxy r6 = (Mxy) r5;
        if (Float.compare(r6.pvs, this.pvs) != 0) goto L15;
        if (Float.compare(r6.icD, this.icD) != 0) goto L15;
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.pvs), Float.valueOf(this.icD)});
    }
}
