package com.yy.hiyo.camera.album.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class MyDialogViewPager extends ViewPager {
    private boolean a;

    public MyDialogViewPager(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3);
        this.a = true;
    }

    public final boolean getAllowSwiping() {
        return this.a;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(@NotNull MotionEvent r2) {
        Intrinsics.checkNotNullParameter(r2, "ev");
        return false;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    protected void onMeasure(int r6, int r7) {
        int r8 = getChildCount();
        int r1 = 0;
        int r2 = 0;
    L3:
        if (r1 >= r8) goto L8;
        View r3 = getChildAt(r1);
        r3.measure(r6, View.MeasureSpec.makeMeasureSpec(0, 0));
        int r4 = r3.getMeasuredHeight();
        if (r4 <= r2) goto L7;
        r2 = r4;
    L7:
        r1 = r1 + 1;
        goto L3
    L8:
        super.onMeasure(r6, View.MeasureSpec.makeMeasureSpec(r2, 1073741824));
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent r3) {
        Intrinsics.checkNotNullParameter(r3, "ev");
        if (this.a == true) goto L8;
        return false;
    L8:
        return super.onTouchEvent(r3);
    L7:
        return false;
    }

    public final void setAllowSwiping(boolean r1) {
        this.a = r1;
    }
}
