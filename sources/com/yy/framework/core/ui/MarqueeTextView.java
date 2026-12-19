package com.yy.framework.core.ui;

import android.content.Context;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.YYTextView;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class MarqueeTextView extends YYTextView {
    public MarqueeTextView(@Nullable Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
    }

    public MarqueeTextView(@Nullable Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View
    public boolean isFocused() {
        return true;
    }
}
