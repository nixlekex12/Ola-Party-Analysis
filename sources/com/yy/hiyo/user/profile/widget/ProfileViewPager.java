package com.yy.hiyo.user.profile.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.yy.framework.core.ui.WindowSwipeHelper;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes9.dex */
public class ProfileViewPager extends YYViewPager implements WindowSwipeHelper.c {
    public ProfileViewPager(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    @Override // com.yy.framework.core.ui.WindowSwipeHelper.c
    public boolean a() {
        if (getCurrentItem() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.weight.viewpager.YYViewPager, com.yy.weight.viewpager.ViewPagerFixed, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.weight.viewpager.YYViewPager, androidx.viewpager.widget.ViewPager, android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r2);
    }
}
