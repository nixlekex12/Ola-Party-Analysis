package com.yy.weight.auto;

import android.content.Context;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes10.dex */
public class AutoAdjustLinearlayout extends YYLinearLayout {
    private a a;

    public AutoAdjustLinearlayout(Context r2, AttributeSet r3) {
        super(r2, r3);
        this.a = new a();
        r(r2, r3);
    }

    public AutoAdjustLinearlayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.a = new a();
        r(r1, r2);
    }

    private void r(Context r2, AttributeSet r3) {
        this.a.c(r2, r3);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int r1, int r2) {
        this.a.d(r1, r1);
        super.onMeasure(this.a.b(), this.a.a());
    }

    public void setAdjustType(int r2) {
        this.a.e(r2);
    }

    public void setScaleRate(float r2) {
        this.a.h(r2);
    }
}
