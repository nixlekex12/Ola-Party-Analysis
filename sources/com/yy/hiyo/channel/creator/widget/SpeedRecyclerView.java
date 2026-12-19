package com.yy.hiyo.channel.creator.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.yy.base.memoryrecycle.views.YYRecyclerView;

/* JADX INFO: loaded from: classes7.dex */
public class SpeedRecyclerView extends YYRecyclerView {
    public SpeedRecyclerView(Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
    }

    public SpeedRecyclerView(Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    private int b(int r2) {
        if (r2 <= 0) goto L6;
        return Math.min(r2, 2500);
    L6:
        return Math.max(r2, -2500);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public boolean fling(int r1, int r2) {
        return super.fling(b(r1), b(r2));
    }

    @Override // com.yy.base.memoryrecycle.views.YYRecyclerView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
