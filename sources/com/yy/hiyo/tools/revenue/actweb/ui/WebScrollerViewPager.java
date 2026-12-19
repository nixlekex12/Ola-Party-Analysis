package com.yy.hiyo.tools.revenue.actweb.ui;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.yy.weight.viewpager.YYViewPager;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class WebScrollerViewPager extends YYViewPager {

    @NotNull
    public static final a m = null;
    private boolean k;

    @Nullable
    private com.yy.hiyo.tools.revenue.actweb.e l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        m = new a(null);
    }

    public WebScrollerViewPager(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attributeSet");
        super(r2, r3);
    }

    private final boolean q(MotionEvent r8) {
        float r0 = 0.0f;
        if (r8 == null) goto L5;
        float r1 = r8.getY();
    L6:
        if (r8 == null) goto L8;
        r0 = r8.getX();
    L8:
        com.yy.hiyo.tools.revenue.actweb.e r9 = this.l;
        if (r9 == null) goto L31;
        List<Rect> r10 = r9.bt();
        if (r10 == null) goto L31;
        Iterator<T> r11 = r10.iterator();
    L14:
        if (r11.hasNext() == false) goto L27;
        Object r3 = r11.next();
        Rect r5 = (Rect) r3;
        if (r5.left < r0) goto L18;
    L24:
        boolean r6 = false;
    L25:
        if (r6 == false) goto L14;
    L29:
        if (((Rect) r3) == null) goto L31;
        return true;
    L18:
        if (r0 >= r5.right) goto L24;
        if (r1 <= r5.top) goto L24;
        if (r1 >= r5.bottom) goto L24;
        r6 = true;
        goto L25
    L27:
        r3 = null;
    L31:
        return false;
    L5:
        r1 = 0.0f;
        goto L6
    }

    @Nullable
    public final com.yy.hiyo.tools.revenue.actweb.e getCallback() {
        return this.l;
    }

    @Override // com.yy.weight.viewpager.YYViewPager, com.yy.weight.viewpager.ViewPagerFixed, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.weight.viewpager.ViewPagerFixed, androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(@Nullable MotionEvent r4) {
        if (r4 == null) goto L4;
        Integer r0 = Integer.valueOf(r4.getAction());
    L5:
        if (r0 == null) goto L11;
        if (r0.intValue() != 0) goto L11;
        this.k = q(r4);
    L19:
        if (this.k == false) goto L23;
        return false;
    L23:
        return super.onInterceptTouchEvent(r4);
    L11:
        if (r0 != null) goto L14;
    L15:
        if (r0 == null) goto L19;
        r0.intValue();
        goto L19
    L14:
        if (r0.intValue() == 2) goto L19;
    L4:
        r0 = null;
        goto L5
    }

    public final void setCallback(@Nullable com.yy.hiyo.tools.revenue.actweb.e r1) {
        this.l = r1;
    }
}
