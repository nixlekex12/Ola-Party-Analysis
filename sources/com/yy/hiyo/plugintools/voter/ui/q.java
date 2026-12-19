package com.yy.hiyo.plugintools.voter.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.plugintools.databinding.c0;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class q extends com.yy.hiyo.plugintools.budredhead.callback.d {

    @NotNull
    private final View.OnClickListener d;

    @NotNull
    private final c0 f;

    @JvmOverloads
    public q(@NotNull Context r3, @NotNull View.OnClickListener r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "clickListener");
        super(r3);
        this.d = r4;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r0 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r0, "from(context)");     // Catch: Exception -> L5
        c0 r7 = c0.c(r0, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…atusViewBinding::inflate)");
        this.f = r7;
        r7.b().setOnClickListener(new m(this));
        r7.c.setOnClickListener(new n(this));
        r7.d.setOnClickListener(new o(this));
        r7.b.setOnClickListener(new p(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = c0.c(r8, this, true);
        goto L7
    }

    public /* synthetic */ q(Context r1, View.OnClickListener r2, AttributeSet r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        this(r1, r2, r3);
    }

    private static final void B3(q r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.d.onClick(r2);
    }

    private static final void C3(q r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.d.onClick(r2);
    }

    public static /* synthetic */ void t3(q r0, View r1) {
        y3(r0, r1);
    }

    public static /* synthetic */ void u3(q r0, View r1) {
        C3(r0, r1);
    }

    public static /* synthetic */ void v3(q r0, View r1) {
        B3(r0, r1);
    }

    public static /* synthetic */ void w3(q r0, View r1) {
        z3(r0, r1);
    }

    private static final void y3(q r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.d.onClick(r2);
    }

    private static final void z3(q r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.d.onClick(r2);
    }

    @Override // com.yy.hiyo.plugintools.budredhead.callback.d, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.plugintools.budredhead.callback.d
    public void setData(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
        this.f.b.setText(r2);
    }
}
