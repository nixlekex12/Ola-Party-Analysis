package com.yy.hiyo.channel.component.seat.seatview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import com.yy.base.memoryrecycle.views.YYRecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public class CustomRecyclerView extends YYRecyclerView {
    public CustomRecyclerView(Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
    }

    public CustomRecyclerView(Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    public CustomRecyclerView(Context r1, String r2) {
        super(r1, r2);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRecyclerView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent r3) {
        if (findChildViewUnder(r3.getX(), r3.getY()) != null) goto L5;
        return false;
    L5:
        return super.onTouchEvent(r3);
    }
}
