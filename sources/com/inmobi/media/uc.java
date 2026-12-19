package com.inmobi.media;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Point;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
public final class uc extends j9 implements ViewPager.OnPageChangeListener {
    public final String b;

    @Nullable
    public final ViewPager c;

    @NotNull
    public final Point d;

    @NotNull
    public final Point e;
    public boolean f;

    @Nullable
    public j9.a g;

    public uc(@NotNull Context r2, byte r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        this.b = uc.class.getSimpleName();
        this.d = new Point();
        this.e = new Point();
        setClipChildren(false);
        setLayerType(1, null);
        ViewPager r4 = new ViewPager(getContext());
        this.c = r4;
        r4.addOnPageChangeListener(this);
        addView(r4);
    }

    @Override // com.inmobi.media.j9
    public void a(@NotNull r8 r3, @NotNull k9 r4, int r5, int r6, @Nullable j9.a r7) {
        Intrinsics.checkNotNullParameter(r3, "scrollableContainerAsset");
        Intrinsics.checkNotNullParameter(r4, "dataSource");
        v8 r1 = null;
        if (r3.B <= 0) goto L5;
        o8 r8 = r3.A.get(0);
    L6:
        if (r8 == null) goto L8;
        FrameLayout.LayoutParams r9 = (FrameLayout.LayoutParams) x9.c.a(r8, this);
        r9.setMarginStart(20);
        r9.setMarginEnd(20);
        r9.gravity = r6;
    L9:
        ViewPager r10 = this.c;
        if (r10 == null) goto L16;
        r10.setLayoutParams(r9);
        if ((r4 instanceof v8) == false) goto L15;
        r1 = (v8) r4;
    L15:
        r10.setAdapter(r1);
        r10.setOffscreenPageLimit(2);
        r10.setPageMargin(16);
        r10.setCurrentItem(r5);
    L16:
        this.g = r7;
        return;
    L8:
        r9 = null;
        goto L9
    L5:
        r8 = null;
        goto L6
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int r1) {
        if (r1 == 0) goto L4;
        boolean r2 = true;
    L5:
        this.f = r2;
        return;
    L4:
        r2 = false;
        goto L5
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int r1, float r2, int r3) {
        if (this.f == false) goto L6;
        invalidate();
        return;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int r4) {
        Intrinsics.checkNotNullExpressionValue(this.b, "TAG");
        Intrinsics.o("Page Selected:", Integer.valueOf(r4));
        ViewPager r0 = this.c;
        FrameLayout.LayoutParams r1 = null;
        if (r0 != null) goto L5;
        ViewGroup.LayoutParams r2 = null;
    L7:
        if ((r2 instanceof FrameLayout.LayoutParams) == false) goto L9;
        r1 = (FrameLayout.LayoutParams) r2;
    L9:
        j9.a r3 = this.g;
        if (r3 == null) goto L20;
        if (r1 == null) goto L15;
        r1.gravity = r3.onPageSelected(r4);
    L15:
        ViewPager r5 = this.c;
        if (r5 == null) goto L21;
        r5.requestLayout();
        return;
    L21:
        return;
    L20:
        return;
    L5:
        r2 = r0.getLayoutParams();
        goto L7
    }

    @Override // android.view.View
    public void onSizeChanged(int r1, int r2, int r3, int r4) {
        Point r5 = this.d;
        r5.x = r1 / 2;
        r5.y = r2 / 2;
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@NotNull MotionEvent r9) {
        Intrinsics.checkNotNullParameter(r9, "ev");
        int r0 = r9.getAction();
        if (r0 != 0) goto L5;
        this.e.x = (int) r9.getX();
        this.e.y = (int) r9.getY();
    L42:
        Point r1 = this.d;
        int r2 = r1.x;
        Point r3 = this.e;
        r9.offsetLocation(r2 - r3.x, r1.y - r3.y);
        ViewPager r4 = this.c;
        if (r4 != null) goto L46;
        return false;
    L46:
        return r4.dispatchTouchEvent(r9);
    L5:
        if (r0 != 1) goto L42;
        float r5 = this.e.x;
        float r6 = r9.getX();
        ViewPager r7 = this.c;
        Intrinsics.e(r7);
        int r8 = r7.getCurrentItem();
        PagerAdapter r10 = this.c.getAdapter();
        Intrinsics.e(r10);
        int r11 = r10.getCount();
        int r12 = this.c.getWidth();
        int r13 = getWidth();
        if (r8 != 0) goto L10;
    L22:
        float r14 = r13 - r12;
        if (r8 != 0) goto L30;
        if (r5 > r14) goto L27;
    L35:
        int r15 = 0;
    L36:
        if (r15 == 0) goto L42;
        r9.setAction(3);
        ViewPager r16 = this.c;
        if (r16 == null) goto L42;
        r16.setCurrentItem(r16.getCurrentItem() + r15);
        goto L42
    L27:
        if (r6 <= r14) goto L35;
    L28:
        double r17 = Math.ceil((r6 - r14) / r12);
    L34:
        r15 = (int) r17;
        goto L36
    L30:
        if (r5 >= r14) goto L35;
        if (r6 >= r14) goto L35;
    L33:
        r17 = -Math.ceil((r14 - r6) / r12);
        goto L34
    L10:
        if ((r11 - 1) == r8) goto L22;
        r14 = (r13 - r12) / 2;
        if (r5 < r14) goto L15;
    L17:
        r14 = (r13 + r12) / 2;
        if (r5 <= r14) goto L35;
        if (r6 <= r14) goto L35;
    L15:
        if (r6 >= r14) goto L17;
        goto L17
    }
}
