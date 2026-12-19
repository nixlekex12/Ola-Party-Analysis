package com.yy.game.wight;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes5.dex */
public class DisabledispatchTouchEventView extends YYView {
    public DisabledispatchTouchEventView(Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent r1) {
        return true;
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
