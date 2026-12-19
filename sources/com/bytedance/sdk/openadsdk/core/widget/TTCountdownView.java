package com.bytedance.sdk.openadsdk.core.widget;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.utils.Pj;

/* JADX INFO: loaded from: classes2.dex */
public class TTCountdownView extends View {
    public static final String pvs = null;
    private RectF IP;
    private int Jd;
    private float Ju;
    private Paint Mxy;
    private float NB;
    private Paint Wyp;
    private pvs bNS;
    private ValueAnimator cR;
    private float icD;
    private float kj;
    private AnimatorSet mnm;
    private Paint qh;
    private float sUS;
    private Paint so;
    private ValueAnimator vA;
    private float vG;
    private final String yiw;
    private ValueAnimator zM;

    public interface pvs {
    }

    static {
        pvs = uc.pvs(mnm.pvs(), "tt_count_down_view");
    }

    private ValueAnimator getArcAnim() {
        ValueAnimator r0 = this.cR;
        if (r0 == null) goto L5;
        r0.cancel();
        this.cR = null;
    L5:
        ValueAnimator r1 = ValueAnimator.ofFloat(new float[]{this.kj, 0.0f});
        this.cR = r1;
        r1.setInterpolator(new LinearInterpolator());
        this.cR.setDuration((long) (pvs(this.kj, this.NB) * 1000.0f));
        this.cR.addUpdateListener(new AnonymousClass2(this));
        return this.cR;
    }

    private ValueAnimator getNumAnim() {
        ValueAnimator r0 = this.vA;
        if (r0 == null) goto L5;
        r0.cancel();
        this.vA = null;
    L5:
        ValueAnimator r1 = ValueAnimator.ofFloat(new float[]{this.Ju, 0.0f});
        this.vA = r1;
        r1.setInterpolator(new LinearInterpolator());
        this.vA.setDuration((long) (pvs(this.Ju, this.sUS) * 1000.0f));
        this.vA.addUpdateListener(new AnonymousClass1(this));
        return this.vA;
    }

    static /* synthetic */ float icD(TTCountdownView r0, float r1) {
        r0.kj = r1;
        return r1;
    }

    private int icD() {
        return (int) ((((this.icD / 2.0f) + this.vG) * 2.0f) + Pj.icD(getContext(), 4.0f));
    }

    private void icD(Canvas r9) {
        r9.save();
        float r5 = pvs(this.kj, 360);
        float r4 = this.Jd;
        r9.drawCircle(0.0f, 0.0f, this.vG, this.Mxy);
        r9.drawCircle(0.0f, 0.0f, this.vG, this.Wyp);
        r9.drawArc(this.IP, r4, r5, false, this.so);
        r9.restore();
    }

    static /* synthetic */ float pvs(TTCountdownView r0, float r1) {
        r0.Ju = r1;
        return r1;
    }

    private void pvs(Canvas r5) {
        r5.save();
        Paint.FontMetrics r0 = this.qh.getFontMetrics();
        String r1 = this.yiw;
        if (TextUtils.isEmpty(r1) == false) goto L5;
        r1 = pvs;
    L5:
        r5.drawText(r1, 0.0f, 0.0f - ((r0.ascent + r0.descent) / 2.0f), this.qh);
        r5.restore();
    }

    public pvs getCountdownListener() {
        return this.bNS;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        pvs();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas r4) {
        super.onDraw(r4);
        r4.translate(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        icD(r4);
        pvs(r4);
    }

    @Override // android.view.View
    protected void onMeasure(int r4, int r5) {
        super.onMeasure(r4, r5);
        int r0 = View.MeasureSpec.getSize(r4);
        int r6 = View.MeasureSpec.getMode(r4);
        int r1 = View.MeasureSpec.getSize(r5);
        int r7 = View.MeasureSpec.getMode(r5);
        if (r6 == 1073741824) goto L5;
        r0 = icD();
    L5:
        if (r7 == 1073741824) goto L7;
        r1 = icD();
    L7:
        setMeasuredDimension(r0, r1);
    }

    public float pvs(float r1, float r2) {
        return r1 * r2;
    }

    public float pvs(float r1, int r2) {
        return r2 * r1;
    }

    public void pvs() {
        AnimatorSet r0 = this.mnm;
        if (r0 == null) goto L5;
        r0.cancel();
        this.mnm = null;
    L5:
        ValueAnimator r1 = this.zM;
        if (r1 == null) goto L8;
        r1.cancel();
        this.zM = null;
    L8:
        ValueAnimator r2 = this.vA;
        if (r2 == null) goto L11;
        r2.cancel();
        this.vA = null;
    L11:
        ValueAnimator r3 = this.cR;
        if (r3 == null) goto L14;
        r3.cancel();
        this.cR = null;
    L14:
        this.kj = 1.0f;
        this.Ju = 1.0f;
        invalidate();
    }

    public void setCountDownTime(int r1) {
        float r2 = r1;
        this.sUS = r2;
        this.NB = r2;
        pvs();
    }

    public void setCountdownListener(pvs r1) {
        this.bNS = r1;
    }
}
