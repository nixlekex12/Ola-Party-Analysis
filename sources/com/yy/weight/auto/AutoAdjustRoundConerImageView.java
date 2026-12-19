package com.yy.weight.auto;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.e;
import com.yy.weight.image.RoundConerPressedImageView;

/* JADX INFO: loaded from: classes10.dex */
public class AutoAdjustRoundConerImageView extends RoundConerPressedImageView {
    private a E;
    private int F;
    private int G;

    public AutoAdjustRoundConerImageView(Context r2, AttributeSet r3) {
        super(r2, r3);
        this.E = new a();
        r(r2, r3);
    }

    public AutoAdjustRoundConerImageView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.E = new a();
        r(r1, r2);
    }

    private void r(Context r2, AttributeSet r3) {
        this.E.c(r2, r3);
    }

    @Override // com.yy.base.imageloader.view.PressedRecycleImageView, com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public boolean closeAutoRecycleDrawables() {
        return true;
    }

    @Override // com.yy.weight.image.RoundConerPressedImageView, com.yy.base.imageloader.view.PressedRecycleImageView, com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int r4, int r5) {
        int r0 = this.G;
        int r1 = 0;
        if (r0 == 0) goto L7;
        int r2 = this.F;
        if (r2 == 0) goto L7;
        r1 = r2;
    L11:
        this.E.f(r0);
        this.E.g(r1);
        this.E.d(r4, r5);
        super.onMeasure(this.E.b(), this.E.a());
        return;
    L7:
        Drawable r3 = getDrawable();
        if (r3 == null) goto L10;
        r1 = r3.getIntrinsicWidth();
        r0 = r3.getIntrinsicHeight();
        goto L11
    L10:
        r0 = 0;
        goto L11
    }

    public void setAdjustType(int r2) {
        this.E.e(r2);
    }

    public void setCustHeight(int r1) {
        this.G = r1;
    }

    public void setCustWidth(int r1) {
        this.F = r1;
    }

    public void setScaleRate(float r2) {
        this.E.h(r2);
    }
}
