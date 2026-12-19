package com.yy.hiyo.home.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes8.dex */
public class DrawerDividerOptionView extends DrawerOptionView {
    public DrawerDividerOptionView(Context r2) {
        super(r2, true);
    }

    public DrawerDividerOptionView(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public DrawerDividerOptionView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // com.yy.hiyo.home.base.widget.DrawerOptionView, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.home.base.widget.DrawerOptionView
    public void t3(Context r1, boolean r2) {
        setMinHeight(w0.d(10.0f));
        setMaxHeight(w0.d(10.0f));
        setBackgroundColor(x0.b(R.color.color_f3f4f7));
    }
}
