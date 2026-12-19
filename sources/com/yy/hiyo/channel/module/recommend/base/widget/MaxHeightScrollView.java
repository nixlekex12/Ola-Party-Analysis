package com.yy.hiyo.channel.module.recommend.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.YYScrollView;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes7.dex */
public class MaxHeightScrollView extends YYScrollView {
    private int d;

    public MaxHeightScrollView(Context r1) {
        super(r1);
        this.d = -1;
    }

    public MaxHeightScrollView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.d = -1;
    }

    public MaxHeightScrollView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.d = -1;
    }

    @Override // com.yy.base.memoryrecycle.views.YYScrollView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r2);
        int r3 = this.d;
        if (r3 < 0) goto L6;
        int r4 = Math.min(r3, getMeasuredHeight());
        setMeasuredDimension(getMeasuredWidth(), r4);
        return;
    }

    public void setMaxHeight(int r1) {
        this.d = r1;
    }
}
