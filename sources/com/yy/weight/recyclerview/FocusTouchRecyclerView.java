package com.yy.weight.recyclerview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes10.dex */
public class FocusTouchRecyclerView extends YYRecyclerView {
    float f;
    float g;

    public FocusTouchRecyclerView(Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
    }

    public FocusTouchRecyclerView(Context r1, String r2) {
        super(r1, r2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent r4) {
        int r0 = r4.getAction();
        if (r0 != 0) goto L5;
        this.f = r4.getX();
        this.g = r4.getY();
    L18:
        return super.dispatchTouchEvent(r4);
    L15:
        th = move-exception;
        m.c("FocusTouchRecyclerView", getFromSource(), th, new Object[0]);
        throw th;
    L5:
        if (r0 != 2) goto L18;
        if (Math.abs(this.f - r4.getX()) <= (Math.abs(this.g - r4.getY()) * 2.0f)) goto L18;
        if (canScrollHorizontally((int) (this.f - r4.getX())) == false) goto L18;
        getParent().requestDisallowInterceptTouchEvent(true);
        goto L18
    }

    @Override // com.yy.base.memoryrecycle.views.YYRecyclerView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
