package com.yy.hiyo.channel.module.recommend.v2.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.module.recommend.databinding.g2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class NationFilterFoldView extends YYConstraintLayout {

    @NotNull
    private final g2 d;

    public NationFilterFoldView(@Nullable Context r2) {
        this(r2, null);
    }

    public NationFilterFoldView(@Nullable Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public NationFilterFoldView(@Nullable Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        g2 r7 = g2.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Nat…FoldViewBinding::inflate)");
        this.d = r7;
        r3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = g2.b(r8, this);
        goto L7
    }

    private final void r3() {
        setBackground(x0.e(R.drawable.shape_nation_filter_item_bg_unselect));
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setFolded(boolean r2) {
        RecycleImageView r0 = this.d.b;
        if (r2 == false) goto L5;
        int r3 = R.drawable.ic_nation_filter_unfold;
    L6:
        r0.setImageResource(r3);
        return;
    L5:
        r3 = R.drawable.ic_nation_filter_fold;
        goto L6
    }
}
