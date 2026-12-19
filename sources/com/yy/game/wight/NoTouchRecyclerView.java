package com.yy.game.wight;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes5.dex */
public class NoTouchRecyclerView extends YYRecyclerView {
    public NoTouchRecyclerView(Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
    }

    public NoTouchRecyclerView(Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent r1) {
        return false;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRecyclerView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
