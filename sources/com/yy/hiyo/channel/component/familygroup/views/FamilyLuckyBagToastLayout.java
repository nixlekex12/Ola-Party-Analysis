package com.yy.hiyo.channel.component.familygroup.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.hiyo.channel.databinding.a3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class FamilyLuckyBagToastLayout extends YYLinearLayout {

    @NotNull
    private final a3 a;

    @NotNull
    private final Runnable b;

    public FamilyLuckyBagToastLayout(@Nullable Context r2) {
        this(r2, null);
    }

    public FamilyLuckyBagToastLayout(@Nullable Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public FamilyLuckyBagToastLayout(@Nullable Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        a3 r8 = a3.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…stLayoutBinding::inflate)");
        this.a = r8;
        this.b = new q(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = a3.c(r9, this, true);
        goto L7
    }

    public static /* synthetic */ void r(FamilyLuckyBagToastLayout r0) {
        s(r0);
    }

    private static final void s(FamilyLuckyBagToastLayout r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.weight.extensions.k.E(r1);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void onDestroy() {
        com.yy.base.taskexecutor.u.Z(this.b);
    }

    public final void u(@Nullable String r3, int r4) {
        if (r4 == 0) goto L5;
        this.a.b.setImageResource(r4);
        YYImageView r5 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.mIvIcon");
        com.yy.weight.extensions.k.Y(r5);
    L6:
        this.a.c.setText(r3);
        com.yy.weight.extensions.k.Y(this);
        com.yy.base.taskexecutor.u.Z(this.b);
        com.yy.base.taskexecutor.u.X(this.b, 1500);
        return;
    L5:
        YYImageView r6 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.mIvIcon");
        com.yy.weight.extensions.k.E(r6);
        goto L6
    }
}
