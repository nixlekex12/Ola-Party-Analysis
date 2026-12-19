package com.yy.hiyo.channel.component.bottombar.quickanswer.ui;

import android.R;
import android.content.Context;
import android.view.View;
import android.widget.Checkable;
import com.yy.base.memoryrecycle.views.YYFrameLayout;

/* JADX INFO: loaded from: classes6.dex */
public class b extends YYFrameLayout implements Checkable {
    private static final int[] b = null;
    private boolean a;

    static {
        b = new int[]{R.attr.state_checked};
    }

    public b(Context r1) {
        super(r1);
    }

    public View getLabelView() {
        return getChildAt(0);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int r2) {
        int[] r3 = super.onCreateDrawableState(r2 + 1);
        if (isChecked() == false) goto L5;
        View.mergeDrawableStates(r3, b);
    L5:
        return r3;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean r2) {
        if (this.a == r2) goto L6;
        this.a = r2;
        refreshDrawableState();
        return;
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.a);
    }
}
