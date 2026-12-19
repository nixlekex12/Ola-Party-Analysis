package com.yy.hiyo.search.ui.newui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class NSearchTabIndicator extends YYFrameLayout {

    @NotNull
    private final YYLinearLayout a;

    private static final class NSearchTabIndicatorItem extends YYLinearLayout {
        public NSearchTabIndicatorItem(@Nullable Context r1, @Nullable AttributeSet r2) {
            super(r1, r2);
        }

        public NSearchTabIndicatorItem(@Nullable Context r1, @Nullable AttributeSet r2, int r3) {
            super(r1, r2, r3);
        }
    }

    public static final class a implements ViewPager.OnPageChangeListener {
        a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r1) {
        }
    }

    public NSearchTabIndicator(@Nullable Context r2, @Nullable AttributeSet r3) {
        super(r2, r3);
        com.yy.hiyo.aab.b r4 = com.yy.hiyo.aab.b.a;
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        r4.a(r5, R.layout.layout_search_tab_indicator, this);
        View r6 = findViewById(R.id.lsti_layout);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.lsti_layout)");
        this.a = (YYLinearLayout) r6;
    }

    public NSearchTabIndicator(@Nullable Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        com.yy.hiyo.aab.b r4 = com.yy.hiyo.aab.b.a;
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        r4.a(r5, R.layout.layout_search_tab_indicator, this);
        View r6 = findViewById(R.id.lsti_layout);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.lsti_layout)");
        this.a = (YYLinearLayout) r6;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setViewPager(@NotNull ViewPager r2) {
        Intrinsics.checkNotNullParameter(r2, "viewPager");
        if (r2.getAdapter() != null) goto L5;
        return;
    L5:
        r2.addOnPageChangeListener(new a());
    }
}
