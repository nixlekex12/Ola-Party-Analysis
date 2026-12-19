package com.bytedance.adsdk.lottie.sUS;

import android.view.Choreographer;
import com.bytedance.component.sdk.annotation.FloatRange;
import com.bytedance.component.sdk.annotation.MainThread;
import com.inmobi.commons.core.configs.CrashConfig;

/* JADX INFO: loaded from: classes.dex */
public class vG extends pvs implements Choreographer.FrameCallback {
    private long Jd;
    private float Mxy;
    private float NB;
    private com.bytedance.adsdk.lottie.sUS Wyp;
    private float icD;
    protected boolean pvs;
    private boolean qh;
    private float sUS;
    private float so;
    private boolean vG;
    private int yiw;

    public vG() {
        this.icD = 1.0f;
        this.so = -2.1474836E9f;
        this.Mxy = 2.1474836E9f;
    }

    private void rCZ() {
        if (this.Wyp != null) goto L5;
        return;
    L5:
        float r0 = this.sUS;
        if (r0 < this.so) goto L11;
        if (r0 > this.Mxy) goto L11;
        return;
    L11:
        throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", new Object[]{Float.valueOf(this.so), Float.valueOf(this.Mxy), Float.valueOf(this.sUS)}));
    }

    private boolean uc() {
        if (Wyp() >= 0.0f) goto L6;
        return true;
    L6:
        return false;
    }

    private float zM() {
        com.bytedance.adsdk.lottie.sUS r0 = this.Wyp;
        if (r0 != null) goto L7;
        return Float.MAX_VALUE;
    L7:
        return (1.0E9f / r0.so()) / Math.abs(this.icD);
    }

    @MainThread
    public void IP() {
        this.pvs = true;
        vA();
        this.Jd = 0;
        if (uc() == false) goto L9;
        if (yiw() != bNS()) goto L9;
        float r0 = mnm();
    L7:
        pvs(r0);
    L13:
        NB();
        return;
    L9:
        if (uc() == true) goto L13;
        if (yiw() != mnm()) goto L13;
        r0 = bNS();
        goto L7
    }

    @MainThread
    protected void Jd(boolean r2) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (r2 == false) goto L6;
        this.pvs = false;
        return;
    }

    @MainThread
    public void Ju() {
        cR();
        Jd();
    }

    public void Mxy() {
        vG(-Wyp());
    }

    public float Wyp() {
        return this.icD;
    }

    public float bNS() {
        com.bytedance.adsdk.lottie.sUS r0 = this.Wyp;
        if (r0 != null) goto L6;
        return 0.0f;
    L6:
        float r1 = this.so;
        if (r1 == (-2.1474836E9f)) goto L9;
        return r1;
    L9:
        return r0.sUS();
    }

    @MainThread
    protected void cR() {
        Jd(true);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    @MainThread
    public void cancel() {
        icD();
        cR();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long r7) {
        vA();
        if (this.Wyp != null) goto L5;
        return;
    L5:
        if (isRunning() == false) goto L44;
        com.bytedance.adsdk.lottie.NB.pvs("LottieValueAnimator#doFrame");
        long r1 = this.Jd;
        long r3 = 0;
        if (r1 == 0) goto L11;
        r3 = r7 - r1;
    L11:
        float r2 = r3 / zM();
        float r4 = this.NB;
        if (uc() == false) goto L14;
        r2 = -r2;
    L14:
        float r5 = r4 + r2;
        boolean r6 = !NB.vG(r5, bNS(), mnm());
        float r8 = this.NB;
        float r9 = NB.icD(r5, bNS(), mnm());
        this.NB = r9;
        if (this.qh == false) goto L17;
        r9 = (float) Math.floor(r9);
    L17:
        this.sUS = r9;
        this.Jd = r7;
        if (this.qh == true) goto L20;
    L21:
        vG();
    L22:
        if (r6 == true) goto L24;
    L41:
        rCZ();
        com.bytedance.adsdk.lottie.NB.icD("LottieValueAnimator#doFrame");
        return;
    L24:
        if (getRepeatCount() != (-1)) goto L26;
    L32:
        pvs();
        this.yiw++;
        if (getRepeatMode() != 2) goto L36;
        this.vG = !this.vG;
        Mxy();
    L40:
        this.Jd = r7;
        goto L41
    L36:
        if (uc() == false) goto L38;
        float r10 = mnm();
    L39:
        this.NB = r10;
        this.sUS = r10;
        goto L40
    L38:
        r10 = bNS();
        goto L39
    L26:
        if (this.yiw < getRepeatCount()) goto L32;
        if (this.icD >= 0.0f) goto L30;
        float r11 = bNS();
    L31:
        this.NB = r11;
        this.sUS = r11;
        cR();
        icD(uc());
        goto L41
    L30:
        r11 = mnm();
        goto L31
    L20:
        if (this.NB == r8) goto L22;
    }

    @Override // android.animation.ValueAnimator
    @FloatRange(from = 0.0d, to = CrashConfig.DEFAULT_CRASH_SAMPLING_PERCENT)
    public float getAnimatedFraction() {
        if (this.Wyp != null) goto L7;
        return 0.0f;
    L7:
        if (uc() == false) goto L11;
        float r0 = mnm();
        float r1 = this.sUS;
    L10:
        return (r0 - r1) / (mnm() - bNS());
    L11:
        r0 = this.sUS;
        r1 = bNS();
        goto L10
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(sUS());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        com.bytedance.adsdk.lottie.sUS r0 = this.Wyp;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return (long) r0.NB();
    }

    @Override // com.bytedance.adsdk.lottie.sUS.pvs
    void icD() {
        super.icD();
        icD(uc());
    }

    public void icD(float r2) {
        pvs(this.so, r2);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.pvs;
    }

    @MainThread
    public void kj() {
        cR();
        icD(uc());
    }

    public float mnm() {
        com.bytedance.adsdk.lottie.sUS r0 = this.Wyp;
        if (r0 != null) goto L6;
        return 0.0f;
    L6:
        float r1 = this.Mxy;
        if (r1 == 2.1474836E9f) goto L9;
        return r1;
    L9:
        return r0.yiw();
    }

    public void pvs(float r3) {
        if (this.NB != r3) goto L5;
        return;
    L5:
        float r4 = NB.icD(r3, bNS(), mnm());
        this.NB = r4;
        if (this.qh == false) goto L8;
        r4 = (float) Math.floor(r4);
    L8:
        this.sUS = r4;
        this.Jd = 0;
        vG();
    }

    public void pvs(float r4, float r5) {
        if (r4 > r5) goto L19;
        com.bytedance.adsdk.lottie.sUS r0 = this.Wyp;
        if (r0 != null) goto L7;
        float r1 = -3.4028235E38f;
    L8:
        com.bytedance.adsdk.lottie.sUS r2 = this.Wyp;
        if (r2 != null) goto L11;
        float r3 = Float.MAX_VALUE;
    L12:
        float r6 = NB.icD(r4, r1, r3);
        float r7 = NB.icD(r5, r1, r3);
        if (r6 == this.so) goto L15;
    L16:
        this.so = r6;
        this.Mxy = r7;
        pvs((int) NB.icD(this.sUS, r6, r7));
        return;
    L15:
        if (r7 != this.Mxy) goto L16;
        return;
    L11:
        r3 = r2.yiw();
        goto L12
    L7:
        r1 = r0.sUS();
        goto L8
    L19:
        throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", new Object[]{Float.valueOf(r4), Float.valueOf(r5)}));
    }

    public void pvs(int r2) {
        pvs(r2, (int) this.Mxy);
    }

    public void pvs(com.bytedance.adsdk.lottie.sUS r3) {
        if (this.Wyp != null) goto L5;
        boolean r0 = true;
    L6:
        this.Wyp = r3;
        if (r0 == false) goto L9;
        float r1 = Math.max(this.so, r3.sUS());
        float r4 = Math.min(this.Mxy, r3.yiw());
    L10:
        pvs(r1, r4);
        float r5 = this.sUS;
        this.sUS = 0.0f;
        this.NB = 0.0f;
        pvs((int) r5);
        vG();
        return;
    L9:
        r1 = (int) r3.sUS();
        r4 = (int) r3.yiw();
        goto L10
    L5:
        r0 = false;
        goto L6
    }

    @MainThread
    public void qh() {
        this.pvs = true;
        pvs(uc());
        if (uc() == false) goto L5;
        float r0 = mnm();
    L6:
        pvs((int) r0);
        this.Jd = 0;
        this.yiw = 0;
        vA();
        return;
    L5:
        r0 = bNS();
        goto L6
    }

    @FloatRange(from = 0.0d, to = CrashConfig.DEFAULT_CRASH_SAMPLING_PERCENT)
    public float sUS() {
        com.bytedance.adsdk.lottie.sUS r0 = this.Wyp;
        if (r0 != null) goto L7;
        return 0.0f;
    L7:
        return (this.sUS - r0.sUS()) / (this.Wyp.yiw() - this.Wyp.sUS());
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int r2) {
        super.setRepeatMode(r2);
        if (r2 != 2) goto L5;
        return;
    L5:
        if (this.vG == false) goto L9;
        this.vG = false;
        Mxy();
        return;
    }

    public void so() {
        this.Wyp = null;
        this.so = -2.1474836E9f;
        this.Mxy = 2.1474836E9f;
    }

    protected void vA() {
        if (isRunning() == false) goto L6;
        Jd(false);
        Choreographer.getInstance().postFrameCallback(this);
        return;
    }

    public void vG(float r1) {
        this.icD = r1;
    }

    public void vG(boolean r1) {
        this.qh = r1;
    }

    public float yiw() {
        return this.sUS;
    }
}
