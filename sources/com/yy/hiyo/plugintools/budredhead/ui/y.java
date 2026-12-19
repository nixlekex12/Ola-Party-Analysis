package com.yy.hiyo.plugintools.budredhead.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.dyres.api.DyResLoader;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class y extends com.yy.hiyo.plugintools.budredhead.callback.d {

    @NotNull
    private final View.OnClickListener d;

    @NotNull
    private final com.yy.hiyo.plugintools.databinding.t f;

    public y(@NotNull Context r4, @NotNull View.OnClickListener r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "clickListener");
        super(r4);
        this.d = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.plugintools.databinding.t r7 = com.yy.hiyo.plugintools.databinding.t.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…ressViewBinding::inflate)");
        this.f = r7;
        r7.b.setOnClickListener(new x(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.plugintools.databinding.t.c(r8, this, true);
        goto L7
    }

    public static /* synthetic */ void t3(y r0, View r1) {
        u3(r0, r1);
    }

    private static final void u3(y r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.d.onClick(r2);
    }

    @NotNull
    public final View.OnClickListener getClickListener() {
        return this.d;
    }

    @Override // com.yy.hiyo.plugintools.budredhead.callback.d, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.plugintools.budredhead.callback.d
    public void r3(int r3, @Nullable com.yy.hiyo.dyres.inner.d r4) {
        if (r4 == null) goto L4;
        DyResLoader.a.m(this.f.d, r4, true);
        return;
    L4:
        this.f.d.setImageResource(r3);
    }

    @Override // com.yy.hiyo.plugintools.budredhead.callback.d
    public void setBgRes(int r2) {
        this.f.b.setBackgroundResource(r2);
    }

    @Override // com.yy.hiyo.plugintools.budredhead.callback.d
    public void setData(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
        this.f.c.setText(r2);
    }
}
