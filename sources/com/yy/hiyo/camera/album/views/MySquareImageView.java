package com.yy.hiyo.camera.album.views;

import android.content.Context;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.YYImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class MySquareImageView extends YYImageView {
    private boolean d;

    public MySquareImageView(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3);
    }

    public MySquareImageView(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3, r4);
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int r2, int r3) {
        if (this.d == false) goto L5;
        r2 = r3;
    L5:
        super.onMeasure(r2, r2);
    }

    public final void setHorizontalScrolling(boolean r1) {
        this.d = r1;
    }
}
