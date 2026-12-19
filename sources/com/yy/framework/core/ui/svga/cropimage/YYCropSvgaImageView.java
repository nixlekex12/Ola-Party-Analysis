package com.yy.framework.core.ui.svga.cropimage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes5.dex */
public class YYCropSvgaImageView extends YYSvgaImageView {
    protected ScalableType H;

    public YYCropSvgaImageView(Context r2, AttributeSet r3) {
        super(r2, r3, 0);
        this.H = ScalableType.NONE;
    }

    public YYCropSvgaImageView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.H = ScalableType.NONE;
    }

    private void W() {
        Drawable r0 = getDrawable();
        if (r0 != null) goto L5;
        return;
    L5:
        int r1 = r0.getIntrinsicWidth();
        int r2 = r0.getIntrinsicHeight();
        if (r1 <= 0) goto L17;
        if (r2 <= 0) goto L20;
        int r3 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int r4 = (getHeight() - getPaddingTop()) - getPaddingBottom();
        if (r3 <= 0) goto L18;
        if (r4 <= 0) goto L21;
        Matrix r5 = new a(new b(r3, r4), new b(r1, r2)).k(this.H);
        if (r5 == null) goto L19;
        setImageMatrix(r5);
        return;
    L19:
        return;
    L21:
        return;
    L18:
        return;
    L20:
        return;
    }

    @Override // android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        W();
    }

    public void setScalableType(ScalableType r2) {
        setScaleType(ImageView.ScaleType.MATRIX);
        this.H = r2;
    }
}
