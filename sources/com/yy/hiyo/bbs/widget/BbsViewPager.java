package com.yy.hiyo.bbs.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.viewpager.widget.PagerAdapter;
import com.yy.framework.core.ui.c0;
import com.yy.weight.viewpager.YYViewPager;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class BbsViewPager extends YYViewPager implements c0 {
    public BbsViewPager(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
    }

    @Override // com.yy.framework.core.ui.c0
    public boolean G1() {
        PagerAdapter r0 = getAdapter();
        if (r0 != null) goto L5;
        return false;
    L5:
        if (getCurrentItem() != (r0.getCount() - 1)) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // com.yy.weight.viewpager.YYViewPager, com.yy.weight.viewpager.ViewPagerFixed, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
