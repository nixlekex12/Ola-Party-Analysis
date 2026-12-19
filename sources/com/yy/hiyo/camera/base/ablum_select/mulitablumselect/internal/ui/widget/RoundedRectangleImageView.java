package com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes6.dex */
public class RoundedRectangleImageView extends YYImageView {
    private float d;
    private Path f;
    private RectF g;

    public RoundedRectangleImageView(Context r1, AttributeSet r2) {
        super(r1, r2);
        h(r1);
    }

    public RoundedRectangleImageView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        h(r1);
    }

    private void h(Context r2) {
        this.d = r2.getResources().getDisplayMetrics().density * 2.0f;
        this.f = new Path();
        this.g = new RectF();
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r2) {
        r2.clipPath(this.f);
        super.onDraw(r2);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int r3, int r4) {
        super.onMeasure(r3, r4);
        this.g.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        Path r5 = this.f;
        RectF r6 = this.g;
        float r0 = this.d;
        r5.addRoundRect(r6, r0, r0, Path.Direction.CW);
    }
}
