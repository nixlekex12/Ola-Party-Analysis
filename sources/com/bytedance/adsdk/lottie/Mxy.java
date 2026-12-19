package com.bytedance.adsdk.lottie;

import android.graphics.Bitmap;
import com.bytedance.component.sdk.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
public class Mxy {
    private final String Jd;
    private final String NB;
    private final int icD;
    private final int pvs;
    private Bitmap sUS;
    private final String vG;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Mxy(int r1, int r2, String r3, String r4, String r5) {
        this.pvs = r1;
        this.icD = r2;
        this.vG = r3;
        this.Jd = r4;
        this.NB = r5;
    }

    public String Jd() {
        return this.Jd;
    }

    public String NB() {
        return this.NB;
    }

    public int icD() {
        return this.icD;
    }

    public int pvs() {
        return this.pvs;
    }

    public void pvs(Bitmap r1) {
        this.sUS = r1;
    }

    public Bitmap sUS() {
        return this.sUS;
    }

    public String vG() {
        return this.vG;
    }
}
