package com.yy.weight.auto;

import android.content.Context;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes10.dex */
public class AutoAdjustFrameLayout extends YYFrameLayout {
    private a a;
    private boolean b;

    public AutoAdjustFrameLayout(Context r2, AttributeSet r3) {
        super(r2, r3);
        this.a = new a();
        this.b = true;
        gc(r2, r3);
    }

    public AutoAdjustFrameLayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.a = new a();
        this.b = true;
        gc(r1, r2);
    }

    private void gc(Context r2, AttributeSet r3) {
        this.a.c(r2, r3);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r2, int r3) {
        if (this.b == false) goto L5;
        this.a.d(r2, r3);
        r2 = this.a.b();
        r3 = this.a.a();
    L5:
        super.onMeasure(r2, r3);
    }

    public void setAutoAdjust(boolean r1) {
        this.b = r1;
    }

    public void setScaleRate(float r2) {
        this.a.h(r2);
    }
}
