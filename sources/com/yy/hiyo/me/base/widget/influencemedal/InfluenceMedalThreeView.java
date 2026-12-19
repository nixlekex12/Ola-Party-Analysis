package com.yy.hiyo.me.base.widget.influencemedal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class InfluenceMedalThreeView extends BaseInfluenceMedalView {

    @NotNull
    private final com.yy.hiyo.me.base.databinding.b h;

    public InfluenceMedalThreeView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.me.base.databinding.b r7 = com.yy.hiyo.me.base.databinding.b.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Ite…dalThreeBinding::inflate)");
        this.h = r7;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.me.base.databinding.b.b(r8, this);
        goto L7
    }

    @Override // com.yy.hiyo.me.base.widget.influencemedal.BaseInfluenceMedalView
    @NotNull
    public RecycleImageView getMedalImageView() {
        RecycleImageView r0 = this.h.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.rivMedalImage");
        return r0;
    }

    @Override // com.yy.hiyo.me.base.widget.influencemedal.BaseInfluenceMedalView
    @NotNull
    public YYTextView getMedalNameView() {
        YYTextView r0 = this.h.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tvMedalName");
        return r0;
    }

    @Override // com.yy.hiyo.me.base.widget.influencemedal.BaseInfluenceMedalView, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
