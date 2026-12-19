package com.yy.appbase.common.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class LifecycleFrameLayout extends YYFrameLayout {

    @Nullable
    private a a;

    public interface a {
        void onAttachedToWindow();

        void onDetachedFromWindow();
    }

    public LifecycleFrameLayout(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3);
    }

    public LifecycleFrameLayout(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3, r4);
    }

    @Nullable
    public final a getLifecycleCallback() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        a r0 = this.a;
        if (r0 == null) goto L6;
        r0.onAttachedToWindow();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        a r0 = this.a;
        if (r0 == null) goto L5;
        r0.onDetachedFromWindow();
    L5:
        super.onDetachedFromWindow();
    }

    public final void setLifecycleCallback(@Nullable a r1) {
        this.a = r1;
    }
}
