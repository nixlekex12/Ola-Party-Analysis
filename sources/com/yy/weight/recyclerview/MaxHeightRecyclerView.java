package com.yy.weight.recyclerview;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class MaxHeightRecyclerView extends YYRecyclerView {
    private int f;

    public MaxHeightRecyclerView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public MaxHeightRecyclerView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.f = Integer.MIN_VALUE;
        b(r2, r3, r4);
    }

    public MaxHeightRecyclerView(@NotNull Context r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "fromSource");
        super(r2, r3);
        this.f = Integer.MIN_VALUE;
    }

    private final void b(Context r4, AttributeSet r5, int r6) {
        TypedArray r7 = r4.getTheme().obtainStyledAttributes(r5, new int[]{R.attr.maxHeight}, r6, 0);
        Intrinsics.checkNotNullExpressionValue(r7, "context.theme.obtainStyl…ecyclerView, defStyle, 0)");
        this.f = r7.getLayoutDimension(0, this.f);
        r7.recycle();
    }

    @Override // com.yy.base.memoryrecycle.views.YYRecyclerView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
    protected void onMeasure(int r2, int r3) {
        int r0 = this.f;
        if (r0 <= 0) goto L5;
        r3 = View.MeasureSpec.makeMeasureSpec(r0, Integer.MIN_VALUE);
    L5:
        super.onMeasure(r2, r3);
    }

    public final void setMaxHeight(int r1) {
        this.f = r1;
    }
}
