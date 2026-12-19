package com.yy.weight.image;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.e;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes10.dex */
public class CropImageView extends NiceImageView {
    private int L;

    @Retention(RetentionPolicy.SOURCE)
    public @interface CropType {
    }

    public CropImageView(Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public CropImageView(Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.L = -1;
        TypedArray r6 = r3.obtainStyledAttributes(r4, new int[]{R.attr.aspectRatioX, R.attr.aspectRatioY, R.attr.crop_type, R.attr.fixAspectRatio, R.attr.guidelines, R.attr.imageResource}, 0, 0);
        int r7 = r6.getInt(2, -1);
        this.L = r7;
        if (r7 == (-1)) goto L5;
        setScaleType(ImageView.ScaleType.MATRIX);
    L5:
        r6.recycle();
    }

    private void w() {
        if (getDrawable() != null) goto L5;
        return;
    L5:
        Matrix r0 = getImageMatrix();
        int r1 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int r2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
        int r3 = getDrawable().getIntrinsicWidth();
        int r4 = getDrawable().getIntrinsicHeight();
        if ((r3 * r2) <= (r4 * r1)) goto L8;
        float r5 = r2;
        float r6 = r4;
    L9:
        float r7 = r5 / r6;
        RectF r8 = null;
        int r9 = this.L;
        if (r9 != 0) goto L13;
        r8 = new RectF(0.0f, 0.0f, r3, r2 / r7);
    L15:
        r0.setRectToRect(r8, new RectF(0.0f, 0.0f, r1, r2), Matrix.ScaleToFit.FILL);
        setImageMatrix(r0);
        return;
    L13:
        if (r9 != 1) goto L15;
        float r10 = r4;
        r8 = new RectF(0.0f, r10 - (r2 / r7), r3, r10);
        goto L15
    L8:
        r5 = r1;
        r6 = r3;
        goto L9
    }

    @Override // com.yy.weight.image.NiceImageView, com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.weight.image.NiceImageView, android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        if (this.L == (-1)) goto L6;
        w();
        return;
    }

    public void setCropType(int r2) {
        if (this.L == r2) goto L6;
        this.L = r2;
        requestLayout();
        invalidate();
        return;
    }
}
