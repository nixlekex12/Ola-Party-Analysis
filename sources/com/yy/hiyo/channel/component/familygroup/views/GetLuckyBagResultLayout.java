package com.yy.hiyo.channel.component.familygroup.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.hiyo.channel.databinding.y2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class GetLuckyBagResultLayout extends YYConstraintLayout {

    @NotNull
    private final y2 d;

    public GetLuckyBagResultLayout(@Nullable Context r2) {
        this(r2, null);
    }

    public GetLuckyBagResultLayout(@Nullable Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public GetLuckyBagResultLayout(@Nullable Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        y2 r8 = y2.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …inding::inflate\n        )");
        this.d = r8;
        r8.b.setOnClickListener(new u(this));
        r8.c.setOnClickListener(new v());
        r8.d.setOnClickListener(new w(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = y2.c(r9, this, true);
        goto L7
    }

    public static /* synthetic */ void r3(GetLuckyBagResultLayout r0, View r1) {
        v3(r0, r1);
    }

    public static /* synthetic */ void s3(View r0) {
        w3(r0);
    }

    private static final void setResult$lambda$3(GetLuckyBagResultLayout r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.weight.extensions.k.E(r1);
    }

    public static /* synthetic */ void t3(GetLuckyBagResultLayout r0) {
        setResult$lambda$3(r0);
    }

    public static /* synthetic */ void u3(GetLuckyBagResultLayout r0, View r1) {
        y3(r0, r1);
    }

    private static final void v3(GetLuckyBagResultLayout r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.weight.extensions.k.E(r0);
    }

    private static final void w3(View r0) {
    }

    private static final void y3(GetLuckyBagResultLayout r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.weight.extensions.k.E(r0);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void z3(@NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "iconUrl");
        Intrinsics.checkNotNullParameter(r4, "result");
        this.d.g.setText(r4);
        com.yy.base.imageloader.g.Q(this.d.f, r3);
        com.yy.weight.extensions.k.Y(this);
        com.yy.base.taskexecutor.u.X(new t(this), 4000);
    }
}
