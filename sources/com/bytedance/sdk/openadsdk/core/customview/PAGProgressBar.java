package com.bytedance.sdk.openadsdk.core.customview;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RotateDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.hms.android.HwBuildEx;

/* JADX INFO: loaded from: classes2.dex */
public class PAGProgressBar extends FrameLayout {
    private Drawable Jd;
    private Drawable NB;
    private int icD;
    private int pvs;
    private boolean sUS;
    private boolean so;
    private Drawable vG;
    private ValueAnimator yiw;

    public PAGProgressBar(Context r1) {
        super(r1);
        this.pvs = 100;
    }

    public PAGProgressBar(Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.pvs = 100;
    }

    private void pvs() {
        ValueAnimator r0 = ValueAnimator.ofInt(new int[]{0, HwBuildEx.VersionCodes.CUR_DEVELOPMENT});
        this.yiw = r0;
        r0.setDuration(2000);
        this.yiw.setRepeatCount(-1);
        this.yiw.setInterpolator(new LinearInterpolator());
        this.yiw.setRepeatMode(1);
        this.yiw.addUpdateListener(new AnonymousClass1(this));
        this.yiw.start();
        setMax(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.sUS = true;
        if (this.NB == null) goto L6;
        pvs();
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.sUS = false;
        ValueAnimator r0 = this.yiw;
        if (r0 == null) goto L6;
        r0.cancel();
        this.yiw.removeAllUpdateListeners();
        this.yiw = null;
        return;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r2);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@NonNull View r1, int r2) {
        super.onVisibilityChanged(r1, r2);
        if (r2 == 0) goto L5;
        ValueAnimator r3 = this.yiw;
        if (r3 != null) goto L15;
        return;
    L15:
        if (this.so == true) goto L20;
        this.so = true;
        r3.pause();
        return;
    L20:
        return;
    L5:
        if (this.so == false) goto L18;
        this.so = false;
        ValueAnimator r4 = this.yiw;
        if (r4 == null) goto L10;
        r4.resume();
        return;
    L10:
        pvs();
        return;
    }

    public void setIndeterminateDrawable(Drawable r1) {
        this.NB = r1;
        setProgressDrawable(r1);
        if (this.sUS == true) goto L5;
        return;
    L5:
        if (this.yiw != null) goto L9;
        pvs();
        return;
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams r1) {
        super.setLayoutParams(pvs.pvs(this, r1));
    }

    public void setMax(int r1) {
        this.pvs = r1;
    }

    @Override // android.view.View
    public void setPadding(int r1, int r2, int r3, int r4) {
        super.setPaddingRelative(r1, r2, r3, r4);
    }

    public void setProgress(int r3) {
        this.icD = r3;
        Drawable r0 = this.vG;
        if (r0 == null) goto L6;
        r0.setLevel((int) ((r3 * 10000.0f) / this.pvs));
        return;
    }

    public void setProgressDrawable(Drawable r4) {
        this.Jd = r4;
        setBackground(r4);
        Drawable r5 = this.Jd;
        if ((r5 instanceof LayerDrawable) == false) goto L12;
        int r6 = ((LayerDrawable) r5).getNumberOfLayers();
        int r0 = 0;
    L5:
        if (r0 >= r6) goto L12;
        Drawable r1 = ((LayerDrawable) this.Jd).getDrawable(r0);
        if ((r1 instanceof ScaleDrawable) == false) goto L9;
    L10:
        this.vG = r1;
    L11:
        r0 = r0 + 1;
        goto L5
    L9:
        if ((r1 instanceof ClipDrawable) == false) goto L11;
    L12:
        Drawable r7 = this.Jd;
        if ((r7 instanceof RotateDrawable) == false) goto L19;
        this.vG = r7;
        return;
    }
}
