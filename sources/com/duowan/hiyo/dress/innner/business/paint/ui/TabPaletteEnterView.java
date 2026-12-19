package com.duowan.hiyo.dress.innner.business.paint.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.duowan.hiyo.dress.databinding.r1;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class TabPaletteEnterView extends PaletteEnterView {

    @NotNull
    private final r1 m;

    public TabPaletteEnterView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        r1 r7 = r1.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…intEnterBinding::inflate)");
        this.m = r7;
        setLayoutParams(new ViewGroup.LayoutParams(-2, w0.d(24.0f)));
        YYTextView r8 = r7.d;
        Intrinsics.checkNotNullExpressionValue(r8, "viewBinding.iconPaletteText");
        k.H(r8);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r9 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = r1.b(r9, this);
        goto L7
    }

    @Override // com.duowan.hiyo.dress.innner.business.paint.ui.PaletteEnterView
    @NotNull
    public RecycleImageView getIconPalette() {
        RecycleImageView r0 = this.m.c;
        Intrinsics.checkNotNullExpressionValue(r0, "viewBinding.iconPalette");
        return r0;
    }

    @Override // com.duowan.hiyo.dress.innner.business.paint.ui.PaletteEnterView
    @NotNull
    public RecycleImageView getIconPaletteSaved() {
        CircleImageView r0 = this.m.b;
        Intrinsics.checkNotNullExpressionValue(r0, "viewBinding.iconCurColor");
        return r0;
    }

    @Override // com.duowan.hiyo.dress.innner.business.paint.ui.PaletteEnterView, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
