package com.yy.hiyo.channel.component.wish.ui;

import android.content.Context;
import android.view.LayoutInflater;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.hiyo.channel.databinding.c5;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a extends WishItemView {

    @NotNull
    private final c5 i;

    public a(@NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r2 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        c5 r7 = c5.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…uideViewBinding::inflate)");
        this.i = r7;
        YYTextView r8 = r7.c;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.tvWishTitle");
        k.D(r8, FontUtils.FontType.HagoTitle);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = c5.c(r9, this, true);
        goto L7
    }

    @NotNull
    public final c5 getBinding() {
        return this.i;
    }

    @Override // com.yy.hiyo.channel.component.wish.ui.WishItemView
    public long getTime() {
        return -1;
    }

    @Override // com.yy.hiyo.channel.component.wish.ui.WishItemView, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
