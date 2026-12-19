package com.yy.hiyo.channel.plugins.micup.guide;

import android.content.Context;
import android.widget.RelativeLayout;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends com.yy.appbase.ui.panel.a implements com.yy.hiyo.channel.cbase.widget.e {
    private e a;

    @Nullable
    private b b;

    public a(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        U();
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
    }

    private final void U() {
        this.a = new e(getContext());
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -1);
        e r1 = this.a;
        e r2 = null;
        if (r1 != null) goto L5;
        Intrinsics.x("micUpGuidePage");
        r1 = null;
    L5:
        r1.setCallback(this);
        e r3 = this.a;
        if (r3 != null) goto L8;
        Intrinsics.x("micUpGuidePage");
        r3 = null;
    L8:
        setContent(r3, r0);
        e r4 = this.a;
        if (r4 != null) goto L11;
        Intrinsics.x("micUpGuidePage");
    L12:
        r2.setCallback(this);
        return;
    L11:
        r2 = r4;
        goto L12
    }

    @Nullable
    public final b getUiCallbacks() {
        return this.b;
    }

    @Override // com.yy.appbase.ui.panel.a, com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.cbase.widget.e
    public void onClose() {
        b r0 = this.b;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    public final void setUiCallbacks(@Nullable b r1) {
        this.b = r1;
    }
}
