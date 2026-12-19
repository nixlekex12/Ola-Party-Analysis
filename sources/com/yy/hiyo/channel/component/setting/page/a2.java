package com.yy.hiyo.channel.component.setting.page;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class a2 extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.channel.databinding.l3 d;

    public a2(@NotNull Context r4, @NotNull com.yy.hiyo.channel.component.setting.callback.p r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "uiCallback");
        super(r4);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.databinding.l3 r7 = com.yy.hiyo.channel.databinding.l3.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…viewPageBinding::inflate)");
        this.d = r7;
        t3();
        u3(r5);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.databinding.l3.b(r8, this);
        goto L7
    }

    public static /* synthetic */ void r3(com.yy.hiyo.channel.component.setting.callback.p r0, View r1) {
        w3(r0, r1);
    }

    public static /* synthetic */ void s3(com.yy.hiyo.channel.component.setting.callback.p r0, View r1) {
        v3(r0, r1);
    }

    private final void t3() {
        setBackgroundColor(-16777216);
    }

    private final void u3(final com.yy.hiyo.channel.component.setting.callback.p r3) {
        this.d.b.setOnClickListener(new y1(r3));
        this.d.f.setOnClickListener(new z1(r3));
        RecycleImageView r0 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.bgImg");
        com.yy.weight.extensions.k.s(r0, r3.D());
    }

    private static final void v3(com.yy.hiyo.channel.component.setting.callback.p r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$uiCallback");
        r0.xk();
    }

    private static final void w3(com.yy.hiyo.channel.component.setting.callback.p r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$uiCallback");
        r0.Lh();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
