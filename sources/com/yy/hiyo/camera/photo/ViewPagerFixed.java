package com.yy.hiyo.camera.photo;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;
import com.yy.base.logger.m;

/* JADX INFO: loaded from: classes6.dex */
public class ViewPagerFixed extends ViewPager {
    public ViewPagerFixed(@NonNull Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r2) {
        return super.onInterceptTouchEvent(r2);
    L4:
        e = move-exception;
        m.e("ViewPagerFixed", e);
        return false;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent r2) {
        return super.onTouchEvent(r2);
    L4:
        e = move-exception;
        m.e("ViewPagerFixed", e);
        return false;
    }
}
