package com.duowan.hiyo.dress.innner.business.paint.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.duowan.hiyo.dress.databinding.o1;
import com.yy.base.imageloader.view.RecycleImageView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class ItemPaletteEnterView extends PaletteEnterView {

    @NotNull
    private final o1 m;

    public ItemPaletteEnterView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        o1 r7 = o1.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…intEnterBinding::inflate)");
        this.m = r7;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = o1.b(r8, this);
        goto L7
    }

    @Override // com.duowan.hiyo.dress.innner.business.paint.ui.PaletteEnterView
    @NotNull
    public RecycleImageView getIconPalette() {
        RecycleImageView r0 = this.m.d;
        Intrinsics.checkNotNullExpressionValue(r0, "viewBinding.iconPalette");
        return r0;
    }

    @Override // com.duowan.hiyo.dress.innner.business.paint.ui.PaletteEnterView
    @NotNull
    public RecycleImageView getIconPaletteSaved() {
        RecycleImageView r0 = this.m.c;
        Intrinsics.checkNotNullExpressionValue(r0, "viewBinding.iconCurColor");
        return r0;
    }

    @Override // com.duowan.hiyo.dress.innner.business.paint.ui.PaletteEnterView, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
