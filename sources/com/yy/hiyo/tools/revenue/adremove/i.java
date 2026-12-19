package com.yy.hiyo.tools.revenue.adremove;

import android.content.Context;
import android.view.KeyEvent;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class i extends YYFrameLayout {

    @Nullable
    private g a;

    public i(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
    }

    public static /* synthetic */ void gc(i r0) {
        hc(r0);
    }

    private static final void hc(i r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.requestFocus();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(@Nullable KeyEvent r4) {
        if (r4 == null) goto L4;
        g r0 = this.a;
        boolean r1 = false;
        if (r0 != null) goto L8;
    L10:
        if (r1 == false) goto L13;
        return true;
    L13:
        return super.dispatchKeyEvent(r4);
    L8:
        if (r0.dispatchKeyEvent(r4) != true) goto L10;
        r1 = true;
        goto L10
    L4:
        return super.dispatchKeyEvent(r4);
    }

    @Nullable
    public final g getCallback() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        post(new h(this));
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        clearFocus();
    }

    public final void setCallback(@Nullable g r1) {
        this.a = r1;
    }
}
