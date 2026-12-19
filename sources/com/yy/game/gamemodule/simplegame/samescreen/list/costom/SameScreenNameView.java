package com.yy.game.gamemodule.simplegame.samescreen.list.costom;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes5.dex */
public class SameScreenNameView extends YYTextView {
    public SameScreenNameView(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public SameScreenNameView(@NonNull Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    public void b(float r2) {
        if (Float.isNaN(r2) == false) goto L5;
        return;
    L5:
        if (Float.isInfinite(r2) == true) goto L10;
        setScaleX(r2);
        setScaleY(r2);
        return;
    }

    public void d(String r1, String r2) {
        setText(r1);
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
