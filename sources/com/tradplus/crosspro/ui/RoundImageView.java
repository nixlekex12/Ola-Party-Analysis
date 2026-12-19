package com.tradplus.crosspro.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import com.tradplus.ads.base.CommonUtil;

/* JADX INFO: loaded from: classes4.dex */
public class RoundImageView extends NativeImageView {
    boolean mIsRadiu;
    int mRadiu;

    public RoundImageView(Context r2) {
        super(r2);
        this.mRadiu = CommonUtil.dip2px(getContext(), 5.0f);
    }

    public RoundImageView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.mRadiu = CommonUtil.dip2px(getContext(), 5.0f);
    }

    public RoundImageView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.mRadiu = CommonUtil.dip2px(getContext(), 5.0f);
    }

    @Override // com.tradplus.crosspro.ui.NativeImageView, android.view.View
    protected void dispatchDraw(Canvas r8) {
        if (this.mIsRadiu == false) goto L5;
        int r0 = getWidth();     // Catch: Exception -> L7
        int r1 = getHeight();     // Catch: Exception -> L7
        Path r2 = new Path();     // Catch: Exception -> L7
        r2.moveTo(this.mRadiu, 0.0f);     // Catch: Exception -> L7
        r2.lineTo(r0 - this.mRadiu, 0.0f);     // Catch: Exception -> L7
        float r3 = r0;
        r2.quadTo(r3, 0.0f, r3, this.mRadiu);     // Catch: Exception -> L7
        r2.lineTo(r3, r1 - this.mRadiu);     // Catch: Exception -> L7
        float r5 = r1;
        r2.quadTo(r3, r5, r0 - this.mRadiu, r5);     // Catch: Exception -> L7
        r2.lineTo(this.mRadiu, r5);     // Catch: Exception -> L7
        r2.quadTo(0.0f, r5, 0.0f, r1 - this.mRadiu);     // Catch: Exception -> L7
        r2.lineTo(0.0f, this.mRadiu);     // Catch: Exception -> L7
        r2.quadTo(0.0f, 0.0f, this.mRadiu, 0.0f);     // Catch: Exception -> L7
        r8.clipPath(r2);     // Catch: Exception -> L7
    L5:
        super.dispatchDraw(r8);     // Catch: Exception -> L7
        return;
    }

    @Override // com.tradplus.crosspro.ui.NativeImageView, android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r8) {
        if (this.mIsRadiu == false) goto L5;
        int r0 = getWidth();     // Catch: Exception -> L7
        int r1 = getHeight();     // Catch: Exception -> L7
        Path r2 = new Path();     // Catch: Exception -> L7
        r2.moveTo(this.mRadiu, 0.0f);     // Catch: Exception -> L7
        r2.lineTo(r0 - this.mRadiu, 0.0f);     // Catch: Exception -> L7
        float r3 = r0;
        r2.quadTo(r3, 0.0f, r3, this.mRadiu);     // Catch: Exception -> L7
        r2.lineTo(r3, r1 - this.mRadiu);     // Catch: Exception -> L7
        float r5 = r1;
        r2.quadTo(r3, r5, r0 - this.mRadiu, r5);     // Catch: Exception -> L7
        r2.lineTo(this.mRadiu, r5);     // Catch: Exception -> L7
        r2.quadTo(0.0f, r5, 0.0f, r1 - this.mRadiu);     // Catch: Exception -> L7
        r2.lineTo(0.0f, this.mRadiu);     // Catch: Exception -> L7
        r2.quadTo(0.0f, 0.0f, this.mRadiu, 0.0f);     // Catch: Exception -> L7
        r8.clipPath(r2);     // Catch: Exception -> L7
    L5:
        super.onDraw(r8);     // Catch: Exception -> L7
        return;
    }

    public void setNeedRadiu(boolean r1) {
        this.mIsRadiu = r1;
    }
}
