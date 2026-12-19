package com.bytedance.adsdk.lottie.vG;

import android.annotation.SuppressLint;
import android.graphics.PointF;
import com.bytedance.component.sdk.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class pvs {
    private final PointF icD;
    private final PointF pvs;
    private final PointF vG;

    public pvs() {
        this.pvs = new PointF();
        this.icD = new PointF();
        this.vG = new PointF();
    }

    public pvs(PointF r1, PointF r2, PointF r3) {
        this.pvs = r1;
        this.icD = r2;
        this.vG = r3;
    }

    public PointF icD() {
        return this.icD;
    }

    public void icD(float r2, float r3) {
        this.icD.set(r2, r3);
    }

    public PointF pvs() {
        return this.pvs;
    }

    public void pvs(float r2, float r3) {
        this.pvs.set(r2, r3);
    }

    @SuppressLint({"DefaultLocale"})
    public String toString() {
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", new Object[]{Float.valueOf(this.vG.x), Float.valueOf(this.vG.y), Float.valueOf(this.pvs.x), Float.valueOf(this.pvs.y), Float.valueOf(this.icD.x), Float.valueOf(this.icD.y)});
    }

    public PointF vG() {
        return this.vG;
    }

    public void vG(float r2, float r3) {
        this.vG.set(r2, r3);
    }
}
