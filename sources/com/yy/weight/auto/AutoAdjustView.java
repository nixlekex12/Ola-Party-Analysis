package com.yy.weight.auto;

import android.content.Context;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes10.dex */
public class AutoAdjustView extends YYView {
    private a f;
    private boolean g;

    public AutoAdjustView(Context r2, AttributeSet r3) {
        super(r2, r3);
        this.g = true;
        this.f = new a();
        b(r2, r3);
    }

    public AutoAdjustView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.g = true;
        this.f = new a();
        b(r1, r2);
    }

    private void b(Context r2, AttributeSet r3) {
        this.f.c(r2, r3);
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View
    protected void onMeasure(int r2, int r3) {
        if (this.g == false) goto L5;
        this.f.d(r2, r2);
        r2 = this.f.b();
        r3 = this.f.a();
    L5:
        super.onMeasure(r2, r3);
    }

    public void setAdjustType(int r2) {
        this.f.e(r2);
    }

    public void setAutoAdjust(boolean r1) {
        this.g = r1;
    }

    public void setScaleRate(float r2) {
        this.f.h(r2);
    }
}
