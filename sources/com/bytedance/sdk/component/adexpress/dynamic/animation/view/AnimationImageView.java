package com.bytedance.sdk.component.adexpress.dynamic.animation.view;

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.dynamic.vG.yiw;

/* JADX INFO: loaded from: classes.dex */
public class AnimationImageView extends ImageView implements IAnimation {
    private float Jd;
    private float NB;
    private float icD;
    pvs pvs;
    private yiw sUS;
    private float vG;

    public AnimationImageView(Context r1) {
        super(r1);
        this.pvs = new pvs();
    }

    public yiw getBrickNativeValue() {
        return this.sUS;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getMarqueeValue() {
        return this.Jd;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getRippleValue() {
        return this.icD;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getShineValue() {
        return this.vG;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getStretchValue() {
        return this.NB;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r2) {
        super.onDraw(r2);
        this.pvs.pvs(r2, this, this);
        if (getRippleValue() == 0.0f) goto L10;
        yiw r3 = this.sUS;
        if (r3 != null) goto L7;
        return;
    L7:
        if (r3.icD() <= 0) goto L12;
        ((ViewGroup) getParent()).setClipChildren(false);
        ((ViewGroup) getParent().getParent()).setClipChildren(false);
        return;
    L12:
        return;
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        this.pvs.pvs(this, r1, r2);
    }

    public void setBrickNativeValue(yiw r1) {
        this.sUS = r1;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setMarqueeValue(float r1) {
        this.Jd = r1;
        postInvalidate();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setRippleValue(float r1) {
        this.icD = r1;
        postInvalidate();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setShineValue(float r1) {
        this.vG = r1;
        postInvalidate();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setStretchValue(float r2) {
        this.NB = r2;
        this.pvs.pvs(this, r2);
    }
}
