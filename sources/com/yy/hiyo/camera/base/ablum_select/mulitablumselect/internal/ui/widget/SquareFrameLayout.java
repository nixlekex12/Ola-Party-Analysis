package com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes6.dex */
public class SquareFrameLayout extends YYFrameLayout {
    public SquareFrameLayout(Context r1) {
        super(r1);
    }

    public SquareFrameLayout(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r1);
    }
}
