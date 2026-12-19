package com.bytedance.adsdk.lottie.vG;

import com.bytedance.adsdk.lottie.vG.icD.mnm;
import com.bytedance.component.sdk.annotation.RestrictTo;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class Jd {
    private final double Jd;
    private final String NB;
    private final char icD;
    private final List<mnm> pvs;
    private final String sUS;
    private final double vG;

    public Jd(List<mnm> r1, char r2, double r3, double r5, String r7, String r8) {
        this.pvs = r1;
        this.icD = r2;
        this.vG = r3;
        this.Jd = r5;
        this.NB = r7;
        this.sUS = r8;
    }

    public static int pvs(char r0, String r1, String r2) {
        return (((r0 * 31) + r1.hashCode()) * 31) + r2.hashCode();
    }

    public int hashCode() {
        return pvs(this.icD, this.sUS, this.NB);
    }

    public double icD() {
        return this.Jd;
    }

    public List<mnm> pvs() {
        return this.pvs;
    }
}
