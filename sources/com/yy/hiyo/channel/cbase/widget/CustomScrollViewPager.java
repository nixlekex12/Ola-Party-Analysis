package com.yy.hiyo.channel.cbase.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.live.party.R;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes6.dex */
public class CustomScrollViewPager extends YYViewPager {
    private boolean k;

    public CustomScrollViewPager(Context r5, AttributeSet r6) {
        super(r5, r6);
        this.k = true;
        TypedArray r7 = r5.obtainStyledAttributes(r6, new int[]{R.attr.canScroll});
        this.k = r7.getBoolean(0, true);
        r7.recycle();
    }

    @Override // com.yy.weight.viewpager.YYViewPager, com.yy.weight.viewpager.ViewPagerFixed, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.weight.viewpager.ViewPagerFixed, androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r2) {
        if (this.k == true) goto L5;
        return false;
    L5:
        return super.onInterceptTouchEvent(r2);
    }

    @Override // com.yy.weight.viewpager.ViewPagerFixed, androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent r2) {
        if (this.k == true) goto L5;
        return true;
    L5:
        return super.onTouchEvent(r2);
    }

    public void setCanScroll(boolean r1) {
        this.k = r1;
    }
}
