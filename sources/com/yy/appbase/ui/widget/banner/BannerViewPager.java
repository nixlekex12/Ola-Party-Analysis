package com.yy.appbase.ui.widget.banner;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;
import com.yy.base.logger.m;

/* JADX INFO: loaded from: classes5.dex */
public class BannerViewPager extends ViewPager {
    private boolean a;

    public BannerViewPager(Context r1) {
        super(r1);
        this.a = true;
    }

    public BannerViewPager(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.a = true;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r3) {
        if (this.a == true) goto L5;
        return false;
    L5:
        if (getCurrentItem() != 0) goto L10;
        if (getChildCount() != 0) goto L10;
        return false;
    L10:
        return super.onInterceptTouchEvent(r3);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent r3) {
        if (this.a == true) goto L5;
    L13:
        return false;
    L5:
        if (getCurrentItem() == 0) goto L7;
    L14:
        return super.onTouchEvent(r3);
    L11:
        e = move-exception;
        m.e("BannerViewPager", e);
        goto L13
    L7:
        if (getChildCount() != 0) goto L14;
        return false;
    }

    public void setScrollable(boolean r1) {
        this.a = r1;
    }
}
