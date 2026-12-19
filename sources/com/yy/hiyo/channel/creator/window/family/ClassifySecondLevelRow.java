package com.yy.hiyo.channel.creator.window.family;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
final class ClassifySecondLevelRow extends LinearLayout {

    @NotNull
    private final com.yy.hiyo.channel.creator.databinding.b a;

    @NotNull
    private String b;

    @JvmOverloads
    public ClassifySecondLevelRow(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.creator.databinding.b r7 = com.yy.hiyo.channel.creator.databinding.b.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Cre…ondLevelBinding::inflate)");
        this.a = r7;
        this.b = "";
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.creator.databinding.b.b(r8, this);
        goto L7
    }

    public /* synthetic */ ClassifySecondLevelRow(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public final void a(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        this.b = r2;
        this.a.c.setText(r2);
    }

    @Override // android.view.View
    public void setSelected(boolean r2) {
        super.setSelected(r2);
        RecycleImageView r0 = this.a.b;
        if (r2 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 4;
        goto L6
    }
}
