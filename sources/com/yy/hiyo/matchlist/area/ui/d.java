package com.yy.hiyo.matchlist.area.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class d extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.matchlistbase.screening.b d;

    @NotNull
    private final com.yy.hiyo.matchlist.databinding.e f;

    public d(@NotNull Context r4, @NotNull com.yy.hiyo.matchlistbase.screening.b r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callback");
        super(r4);
        this.d = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.matchlist.databinding.e r8 = com.yy.hiyo.matchlist.databinding.e.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…lectCityBinding::inflate)");
        this.f = r8;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.matchlist.databinding.e.b(r9, this);
        goto L7
    }

    public static /* synthetic */ void r3(d r0, com.yy.hiyo.matchlistbase.screening.a r1, View r2) {
        t3(r0, r1, r2);
    }

    private static final void t3(d r0, com.yy.hiyo.matchlistbase.screening.a r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$info");
        r0.d.a(r1, "1");
    }

    @NotNull
    public final com.yy.hiyo.matchlist.databinding.e getBinding$match_list_release() {
        return this.f;
    }

    @NotNull
    public final com.yy.hiyo.matchlistbase.screening.b getCallback() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void s3(@NotNull final com.yy.hiyo.matchlistbase.screening.a r3) {
        Intrinsics.checkNotNullParameter(r3, "info");
        this.f.b.setText(r3.b());
        this.f.b.setOnClickListener(new c(this, r3));
    }
}
