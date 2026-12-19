package com.yy.hiyo.tools.revenue.giftmenuv2.longclick;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.hiyo.tools.revenue.databinding.v;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class c extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.tools.revenue.giftmenuv2.longclick.callback.a d;

    @NotNull
    private final v f;

    public c(@NotNull Context r4, @NotNull com.yy.hiyo.tools.revenue.giftmenuv2.longclick.callback.a r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callback");
        super(r4);
        this.d = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        v r7 = v.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…GiftMoreBinding::inflate)");
        this.f = r7;
        setLayoutParams(new ViewGroup.LayoutParams(com.yy.appbase.f.h, -1));
        setOnClickListener(new b(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = v.c(r8, this, true);
        goto L7
    }

    public static /* synthetic */ void r3(c r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(c r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d.p();
    }

    @NotNull
    public final com.yy.hiyo.tools.revenue.giftmenuv2.longclick.callback.a getCallback() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
