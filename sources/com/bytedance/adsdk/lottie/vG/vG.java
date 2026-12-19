package com.bytedance.adsdk.lottie.vG;

import android.graphics.Typeface;
import com.bytedance.component.sdk.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class vG {
    private final float Jd;
    private Typeface NB;
    private final String icD;
    private final String pvs;
    private final String vG;

    public vG(String r1, String r2, String r3, float r4) {
        this.pvs = r1;
        this.icD = r2;
        this.vG = r3;
        this.Jd = r4;
    }

    public Typeface Jd() {
        return this.NB;
    }

    public String icD() {
        return this.icD;
    }

    public String pvs() {
        return this.pvs;
    }

    public void pvs(Typeface r1) {
        this.NB = r1;
    }

    public String vG() {
        return this.vG;
    }
}
