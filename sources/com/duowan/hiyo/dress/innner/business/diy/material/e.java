package com.duowan.hiyo.dress.innner.business.diy.material;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.duowan.hiyo.dress.databinding.x;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class e extends YYConstraintLayout {

    @NotNull
    private final com.duowan.hiyo.dress.innner.business.diy.callback.b d;

    @NotNull
    private final x f;

    public e(@NotNull Context r4, @NotNull com.duowan.hiyo.dress.innner.business.diy.callback.b r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callback");
        super(r4);
        this.d = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        x r7 = x.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…rialPageBinding::inflate)");
        this.f = r7;
        r7.b.setOnClickListener(new c(this));
        r7.c.setOnClickListener(new d(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = x.c(r8, this, true);
        goto L7
    }

    public static /* synthetic */ void r3(e r0, View r1) {
        u3(r0, r1);
    }

    public static /* synthetic */ void s3(e r0, View r1) {
        t3(r0, r1);
    }

    private static final void t3(e r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d.b();
    }

    private static final void u3(e r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d.m();
    }

    @NotNull
    public final com.duowan.hiyo.dress.innner.business.diy.callback.b getCallback() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
