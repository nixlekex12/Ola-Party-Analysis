package com.bytedance.sdk.component.NB.vG.pvs.icD;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.NB.cR;

/* JADX INFO: loaded from: classes.dex */
public class icD implements cR {
    private int icD;
    private int pvs;
    private com.bytedance.sdk.component.NB.vG.pvs.vG<String, Bitmap> vG;

    public icD(final int r1, int r2) {
        this.icD = r1;
        this.pvs = r2;
        this.vG = new AnonymousClass1(this, r1);
    }

    public static int pvs(Bitmap r0) {
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.getAllocationByteCount();
    }

    @Override // com.bytedance.sdk.component.NB.pvs
    public /* bridge */ /* synthetic */ boolean icD(String r1) {
        return icD2(r1);
    }

    /* JADX INFO: renamed from: icD, reason: avoid collision after fix types in other method */
    public boolean icD2(String r2) {
        if (this.vG.pvs(r2) == null) goto L6;
        return true;
    L6:
        return false;
    }

    /* JADX INFO: renamed from: pvs, reason: avoid collision after fix types in other method */
    public Bitmap pvs2(String r2) {
        return this.vG.pvs(r2);
    }

    @Override // com.bytedance.sdk.component.NB.pvs
    public /* bridge */ /* synthetic */ Bitmap pvs(String r1) {
        return pvs2(r1);
    }

    @Override // com.bytedance.sdk.component.NB.pvs
    public /* bridge */ /* synthetic */ boolean pvs(String r1, Bitmap r2) {
        return pvs2(r1, r2);
    }

    /* JADX INFO: renamed from: pvs, reason: avoid collision after fix types in other method */
    public boolean pvs2(String r2, Bitmap r3) {
        if (r2 == null) goto L7;
        if (r3 == null) goto L9;
        this.vG.pvs(r2, r3);
        return true;
    L9:
        return false;
    L7:
        return false;
    }
}
