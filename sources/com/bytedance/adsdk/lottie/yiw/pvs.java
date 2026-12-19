package com.bytedance.adsdk.lottie.yiw;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.bytedance.adsdk.lottie.sUS;
import com.bytedance.component.sdk.annotation.FloatRange;
import com.inmobi.commons.core.configs.CrashConfig;

/* JADX INFO: loaded from: classes.dex */
public class pvs<T> {
    private int IP;
    public final Interpolator Jd;
    private int Ju;
    public PointF Mxy;
    public final Interpolator NB;
    private final sUS Wyp;
    private float bNS;
    public T icD;
    private float kj;
    private float mnm;
    public final T pvs;
    private float qh;
    public final float sUS;
    public PointF so;
    public final Interpolator vG;
    public Float yiw;

    public pvs(sUS r2, T r3, T r4, Interpolator r5, float r6, Float r7) {
        this.qh = -3987645.8f;
        this.kj = -3987645.8f;
        this.Ju = 784923401;
        this.IP = 784923401;
        this.bNS = Float.MIN_VALUE;
        this.mnm = Float.MIN_VALUE;
        this.Wyp = r2;
        this.pvs = r3;
        this.icD = r4;
        this.vG = r5;
        this.sUS = r6;
        this.yiw = r7;
    }

    public pvs(sUS r2, T r3, T r4, Interpolator r5, Interpolator r6, float r7, Float r8) {
        this.qh = -3987645.8f;
        this.kj = -3987645.8f;
        this.Ju = 784923401;
        this.IP = 784923401;
        this.bNS = Float.MIN_VALUE;
        this.mnm = Float.MIN_VALUE;
        this.Wyp = r2;
        this.pvs = r3;
        this.icD = r4;
        this.Jd = r5;
        this.NB = r6;
        this.sUS = r7;
        this.yiw = r8;
    }

    protected pvs(sUS r2, T r3, T r4, Interpolator r5, Interpolator r6, Interpolator r7, float r8, Float r9) {
        this.qh = -3987645.8f;
        this.kj = -3987645.8f;
        this.Ju = 784923401;
        this.IP = 784923401;
        this.bNS = Float.MIN_VALUE;
        this.mnm = Float.MIN_VALUE;
        this.Wyp = r2;
        this.pvs = r3;
        this.icD = r4;
        this.vG = r5;
        this.Jd = r6;
        this.NB = r7;
        this.sUS = r8;
        this.yiw = r9;
    }

    public pvs(T r2) {
        this.qh = -3987645.8f;
        this.kj = -3987645.8f;
        this.Ju = 784923401;
        this.IP = 784923401;
        this.bNS = Float.MIN_VALUE;
        this.mnm = Float.MIN_VALUE;
        this.pvs = r2;
        this.icD = r2;
        this.sUS = Float.MIN_VALUE;
        this.yiw = Float.valueOf(Float.MAX_VALUE);
    }

    private pvs(T r2, T r3) {
        this.qh = -3987645.8f;
        this.kj = -3987645.8f;
        this.Ju = 784923401;
        this.IP = 784923401;
        this.bNS = Float.MIN_VALUE;
        this.mnm = Float.MIN_VALUE;
        this.pvs = r2;
        this.icD = r3;
        this.sUS = Float.MIN_VALUE;
        this.yiw = Float.valueOf(Float.MAX_VALUE);
    }

    public float Jd() {
        if (this.Wyp != null) goto L6;
        return 1.0f;
    L6:
        if (this.mnm != Float.MIN_VALUE) goto L12;
        if (this.yiw != null) goto L10;
        this.mnm = 1.0f;
        goto L12
    L10:
        this.mnm = vG() + ((this.yiw.floatValue() - this.sUS) / this.Wyp.Ju());
    L12:
        return this.mnm;
    }

    public int Mxy() {
        if (this.IP != 784923401) goto L6;
        this.IP = ((Integer) this.icD).intValue();
    L6:
        return this.IP;
    }

    public boolean NB() {
        if (this.vG == null) goto L5;
        return false;
    L5:
        if (this.Jd == null) goto L7;
        return false;
    L7:
        if (this.NB != null) goto L13;
        return true;
    L13:
        return false;
    }

    public pvs<T> pvs(T r2, T r3) {
        return new pvs(r2, r3);
    }

    public boolean pvs(@FloatRange(from = 0.0d, to = CrashConfig.DEFAULT_CRASH_SAMPLING_PERCENT) float r2) {
        if (r2 >= vG()) goto L5;
        return false;
    L5:
        if (r2 >= Jd()) goto L10;
        return true;
    L10:
        return false;
    }

    public float sUS() {
        if (this.qh != (-3987645.8f)) goto L6;
        this.qh = ((Float) this.pvs).floatValue();
    L6:
        return this.qh;
    }

    public int so() {
        if (this.Ju != 784923401) goto L6;
        this.Ju = ((Integer) this.pvs).intValue();
    L6:
        return this.Ju;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.pvs + ", endValue=" + this.icD + ", startFrame=" + this.sUS + ", endFrame=" + this.yiw + ", interpolator=" + this.vG + '}';
    }

    public float vG() {
        sUS r0 = this.Wyp;
        if (r0 != null) goto L7;
        return 0.0f;
    L7:
        if (this.bNS != Float.MIN_VALUE) goto L10;
        this.bNS = (this.sUS - r0.sUS()) / this.Wyp.Ju();
    L10:
        return this.bNS;
    }

    public float yiw() {
        if (this.kj != (-3987645.8f)) goto L6;
        this.kj = ((Float) this.icD).floatValue();
    L6:
        return this.kj;
    }
}
