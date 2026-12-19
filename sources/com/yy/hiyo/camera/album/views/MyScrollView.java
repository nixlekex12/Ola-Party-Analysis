package com.yy.hiyo.camera.album.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.yy.base.memoryrecycle.views.YYScrollView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class MyScrollView extends YYScrollView {
    private boolean d;

    public MyScrollView(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3);
        this.d = true;
    }

    public MyScrollView(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3, r4);
        this.d = true;
    }

    @Override // com.yy.base.memoryrecycle.views.YYScrollView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(@Nullable MotionEvent r2) {
        if (this.d == true) goto L6;
        return false;
    L6:
        return super.onInterceptTouchEvent(r2);
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent r2) {
        Intrinsics.checkNotNullParameter(r2, "ev");
        if (r2.getAction() != 0) goto L7;
        boolean r0 = this.d;
        if (r0 == true) goto L7;
        return r0;
    L7:
        return super.onTouchEvent(r2);
    }

    public final void setScrollable(boolean r1) {
        this.d = r1;
    }
}
