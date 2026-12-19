package com.yy.hiyo.channel.component.bottombar.virtual;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.hiyo.channel.component.bottombar.d0;
import com.yy.hiyo.channel.databinding.w1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class p extends YYConstraintLayout {

    @NotNull
    private final w1 d;

    @Nullable
    private d0 f;

    public p(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        w1 r6 = w1.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Lay…eParty3dBinding::inflate)");
        this.d = r6;
        t3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = w1.b(r7, this);
        goto L7
    }

    public static /* synthetic */ void r3(p r0, View r1) {
        u3(r0, r1);
    }

    private final void s3() {
        d0 r0 = this.f;
        if (r0 == null) goto L6;
        r0.l();
        return;
    }

    private static final void u3(p r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.s3();
    }

    @NotNull
    public final w1 getBinding$channel_components_release() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setOnViewClickListener(@Nullable d0 r1) {
        this.f = r1;
    }

    public final void t3() {
        this.d.b.setOnClickListener(new o(this));
    }
}
