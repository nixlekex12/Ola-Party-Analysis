package com.yy.hiyo.bbs.bussiness.post.postdetail.v2.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.core.widget.NestedScrollView;
import com.yy.base.utils.a1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class BbsDetailScrollView extends NestedScrollView {
    private final int F;
    private float G;
    private float H;

    public BbsDetailScrollView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public BbsDetailScrollView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.F = a1.f().b(1);
        setFillViewport(true);
        setOverScrollMode(2);
    }

    @Override // androidx.core.widget.NestedScrollView
    public boolean O(int r1, int r2) {
        return super.O(r1, r2);
    }

    @Override // androidx.core.widget.NestedScrollView
    public void Q(int r1) {
        super.Q(r1);
    }

    @Override // androidx.core.widget.NestedScrollView
    public boolean h(int r3, int r4, @Nullable int[] r5, @Nullable int[] r6, int r7) {
        if (canScrollVertically(r4) == true) goto L5;
    L9:
        ViewParent r0 = getParent();
        if (r0 == null) goto L14;
        boolean r1 = false;
    L12:
        r0.requestDisallowInterceptTouchEvent(r1);
    L14:
        return super.h(r3, r4, r5, r6, r7);
    L5:
        if (Math.abs(r4) <= Math.abs(r3)) goto L9;
        r0 = getParent();
        if (r0 == null) goto L14;
        r1 = true;
        goto L12
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(@NotNull MotionEvent r7) {
        Intrinsics.checkNotNullParameter(r7, "ev");
        float r0 = r7.getX();
        float r1 = r7.getY();
        int r2 = r7.getAction() & 255;
        boolean r3 = false;
        if (r2 != 0) goto L5;
        super.onInterceptTouchEvent(r7);
    L17:
        this.G = r0;
        this.H = r1;
        return r3;
    L5:
        if (r2 != 1) goto L7;
    L9:
        float r4 = this.G;
        float r5 = r1 - this.H;
        if (Math.abs(r0 - r4) >= Math.abs(r1 - this.H)) goto L17;
        if (Math.abs(r5) <= this.F) goto L17;
        if (canScrollVertically(-((int) r5)) == false) goto L17;
        r3 = true;
        goto L17
    L7:
        if (r2 == 2) goto L9;
        goto L9
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(@NotNull View r2, int r3, int r4, int r5, int r6) {
        Intrinsics.checkNotNullParameter(r2, "target");
        super.onNestedScroll(r2, r3, r4, r5, r6);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    protected void onOverScrolled(int r1, int r2, boolean r3, boolean r4) {
        super.onOverScrolled(r1, r2, r3, r4);
    }
}
