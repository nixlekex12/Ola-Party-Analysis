package com.yy.hiyo.bbs.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.yy.base.imageloader.view.RecycleImageView;

/* JADX INFO: loaded from: classes6.dex */
public class ScreenWidthImageView extends RecycleImageView {
    public ScreenWidthImageView(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public ScreenWidthImageView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int r3, int r4) {
        Drawable r0 = getDrawable();
        if (r0 == null) goto L5;
        int r5 = View.MeasureSpec.getSize(r3);
        setMeasuredDimension(r5, (int) Math.ceil((r5 * r0.getIntrinsicHeight()) / r0.getIntrinsicWidth()));
        return;
    L5:
        super.onMeasure(r3, r4);
    }
}
