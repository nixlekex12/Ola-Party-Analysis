package com.yy.im.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes9.dex */
public class SquareRelativeLayout extends YYRelativeLayout {
    public SquareRelativeLayout(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public SquareRelativeLayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r1);
    }
}
