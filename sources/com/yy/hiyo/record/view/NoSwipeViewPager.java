package com.yy.hiyo.record.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.yy.base.memoryrecycle.views.e;
import com.yy.weight.viewpager.YYViewPager;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class NoSwipeViewPager extends YYViewPager {
    private boolean k;

    public NoSwipeViewPager(@Nullable Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
    }

    @Override // com.yy.weight.viewpager.YYViewPager, com.yy.weight.viewpager.ViewPagerFixed, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.weight.viewpager.ViewPagerFixed, androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(@Nullable MotionEvent r2) {
        if (this.k == true) goto L5;
    L7:
        return false;
    L5:
        if (super.onInterceptTouchEvent(r2) == false) goto L7;
        return true;
    }

    @Override // com.yy.weight.viewpager.ViewPagerFixed, androidx.viewpager.widget.ViewPager, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@Nullable MotionEvent r2) {
        if (this.k == true) goto L5;
    L7:
        return false;
    L5:
        if (super.onTouchEvent(r2) == false) goto L7;
        return true;
    }
}
