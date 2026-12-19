package com.yy.hiyo.game.base.widget.label;

import android.R;
import android.content.Context;
import android.view.View;
import android.widget.Checkable;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes8.dex */
public class LabelView extends YYFrameLayout implements Checkable {
    private static final int[] CHECK_STATE = null;
    private boolean isChecked;

    static {
        CHECK_STATE = new int[]{R.attr.state_checked};
    }

    public LabelView(Context r1) {
        super(r1);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean canRecycleRes() {
        return e.a(this);
    }

    public View getLabelView() {
        return getChildAt(0);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.isChecked;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout
    public /* bridge */ /* synthetic */ void logCreate() {
        e.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int r2) {
        int[] r3 = super.onCreateDrawableState(r2 + 1);
        if (isChecked() == false) goto L5;
        View.mergeDrawableStates(r3, CHECK_STATE);
    L5:
        return r3;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean recycleRes() {
        return e.d(this);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean r2) {
        if (this.isChecked == r2) goto L6;
        this.isChecked = r2;
        refreshDrawableState();
        return;
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.isChecked);
    }
}
