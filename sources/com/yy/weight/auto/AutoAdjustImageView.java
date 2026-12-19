package com.yy.weight.auto;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes10.dex */
public class AutoAdjustImageView extends RecycleImageView {
    private a m;
    private int n;
    private int o;
    private boolean p;

    public AutoAdjustImageView(Context r2, AttributeSet r3) {
        super(r2, r3);
        this.p = true;
        this.m = new a();
        com.yy.base.memoryrecycle.drawablerecycle.a.b(this);
        n(r2, r3);
    }

    public AutoAdjustImageView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.p = true;
        this.m = new a();
        com.yy.base.memoryrecycle.drawablerecycle.a.b(this);
        n(r1, r2);
    }

    private void n(Context r2, AttributeSet r3) {
        this.m.c(r2, r3);
        com.yy.base.memoryrecycle.drawablerecycle.a.b(this);
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public boolean closeAutoRecycleDrawables() {
        return true;
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int r4, int r5) {
        if (this.p == false) goto L14;
        int r0 = this.o;
        int r1 = 0;
        if (r0 == 0) goto L9;
        int r2 = this.n;
        if (r2 == 0) goto L9;
        r1 = r2;
    L13:
        this.m.f(r0);
        this.m.g(r1);
        this.m.d(r4, r5);
        r4 = this.m.b();
        r5 = this.m.a();
    L9:
        Drawable r3 = getDrawable();
        if (r3 == null) goto L12;
        r1 = r3.getIntrinsicWidth();
        r0 = r3.getIntrinsicHeight();
        goto L13
    L12:
        r0 = 0;
    L14:
        super.onMeasure(r4, r5);
    }

    public void setAdjustType(int r2) {
        this.m.e(r2);
    }

    public void setAutoAdjust(boolean r1) {
        this.p = r1;
    }

    public void setCustHeight(int r1) {
        this.o = r1;
    }

    public void setCustWidth(int r1) {
        this.n = r1;
    }

    public void setScaleRate(float r2) {
        this.m.h(r2);
    }
}
