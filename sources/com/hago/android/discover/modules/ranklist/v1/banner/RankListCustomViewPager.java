package com.hago.android.discover.modules.ranklist.v1.banner;

import android.content.Context;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import com.yy.base.memoryrecycle.views.e;
import com.yy.weight.viewpager.YYViewPager;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class RankListCustomViewPager extends YYViewPager {

    @NotNull
    private final SparseIntArray k;

    @NotNull
    private final List<Integer> l;

    @JvmOverloads
    public RankListCustomViewPager(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        this.k = new SparseIntArray();
        this.l = new ArrayList();
        setClipToPadding(false);
        setOverScrollMode(2);
    }

    private final int q(View r4) {
        int[] r1 = new int[2];
        r4.getLocationOnScreen(r1);
        return r1[0] + (r4.getWidth() / 2);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    protected int getChildDrawingOrder(int r6, int r7) {
        if (r7 != 0) goto L4;
    L5:
        this.k.clear();
        this.l.clear();
        int r0 = q(this);
        int r1 = 0;
    L6:
        if (r1 >= r6) goto L8;
        View r2 = getChildAt(r1);
        Intrinsics.checkNotNullExpressionValue(r2, "getChildAt(index)");
        int r3 = Math.abs(r0 - q(r2));
        this.l.add(Integer.valueOf(r3));
        this.k.append(r3, r1);
        r1 = r1 + 1;
        goto L6
    L8:
        r.y(this.l);
    L10:
        return this.k.get(this.l.get((r6 - 1) - r7).intValue());
    L4:
        if (this.k.size() == r6) goto L10;
        goto L5
    }

    @Override // com.yy.weight.viewpager.YYViewPager, com.yy.weight.viewpager.ViewPagerFixed, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
