package com.yy.hiyo.channel.module.endpage.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.databinding.y;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class EndPageDataItemView extends EndPageDataItemBaseView {

    @NotNull
    private final y b;

    @JvmOverloads
    public EndPageDataItemView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public EndPageDataItemView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        y r8 = y.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, End…tailItemBinding::inflate)");
        this.b = r8;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = y.c(r9, this, true);
        goto L7
    }

    public /* synthetic */ EndPageDataItemView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    @Override // com.yy.hiyo.channel.module.endpage.view.EndPageDataItemBaseView, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.module.endpage.view.EndPageDataItemBaseView
    public void r(@NotNull CharSequence r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "number");
        Intrinsics.checkNotNullParameter(r5, "type");
        super.r(r4, r5);
        YYTextView r0 = this.b.c;
        StringBuilder r1 = new StringBuilder();
        r1.append('+');
        r1.append(r4);
        r0.setText(r1.toString());
        this.b.d.setText(r5);
    }

    @Override // com.yy.hiyo.channel.module.endpage.view.EndPageDataItemBaseView
    public void setGrowthData(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "number");
        this.b.b.setVisibility(0);
        this.b.b.setText(r3);
    }
}
