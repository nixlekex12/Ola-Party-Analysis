package com.bytedance.sdk.component.NB.vG.pvs.icD;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.NB.cR;

/* JADX INFO: loaded from: classes.dex */
public class Jd implements cR {
    private final com.bytedance.sdk.component.NB.vG.pvs.icD icD;
    private final cR pvs;

    public Jd(cR r2) {
        this(r2, null);
    }

    public Jd(cR r1, com.bytedance.sdk.component.NB.vG.pvs.icD r2) {
        this.pvs = r1;
        this.icD = r2;
    }

    @Override // com.bytedance.sdk.component.NB.pvs
    public /* bridge */ /* synthetic */ boolean icD(String r1) {
        return icD2(r1);
    }

    /* JADX INFO: renamed from: icD, reason: avoid collision after fix types in other method */
    public boolean icD2(String r2) {
        return this.pvs.icD(r2);
    }

    /* JADX INFO: renamed from: pvs, reason: avoid collision after fix types in other method */
    public Bitmap pvs2(String r2) {
        return this.pvs.pvs(r2);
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
        return this.pvs.pvs(r2, r3);
    }
}
