package com.yy.hiyo.channel.component.bottombar.virtual;

import android.content.Context;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class BottomPropContainer extends YYFrameLayout {

    @Nullable
    private Function1<? super Boolean, Unit> a;

    @JvmOverloads
    public BottomPropContainer(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Function1<? super Boolean, Unit> r0 = this.a;
        if (r0 == null) goto L6;
        r0.invoke(Boolean.TRUE);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Function1<? super Boolean, Unit> r0 = this.a;
        if (r0 == null) goto L6;
        r0.invoke(Boolean.FALSE);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public void onWindowInvisible() {
        super.onWindowInvisible();
        Function1<? super Boolean, Unit> r0 = this.a;
        if (r0 == null) goto L6;
        r0.invoke(Boolean.FALSE);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public void onWindowRealVisible() {
        super.onWindowRealVisible();
        Function1<? super Boolean, Unit> r0 = this.a;
        if (r0 == null) goto L6;
        r0.invoke(Boolean.TRUE);
        return;
    }

    public final void setOnPropContainerVisibleListener(@Nullable Function1<? super Boolean, Unit> r1) {
        this.a = r1;
    }
}
