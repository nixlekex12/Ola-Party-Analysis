package com.yy.game.gamerecom.ui.v2.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractLoadingView extends YYView {
    public AbstractLoadingView(Context r2) {
        this(r2, null);
    }

    public AbstractLoadingView(Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public AbstractLoadingView(Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        b();
    }

    protected abstract void b();

    @Override // com.yy.base.memoryrecycle.views.YYView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
