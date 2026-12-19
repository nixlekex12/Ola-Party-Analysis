package com.yy.hiyo.ktvtool.videoktv.base.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.weight.e;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class DotLoadingView extends YYLinearLayout {

    @NotNull
    private final LinkedList<View> a;
    private int b;
    private int c;
    private int d;
    private int f;
    private int g;

    @Nullable
    private GradientDrawable h;

    @Nullable
    private GradientDrawable i;
    private int j;

    @NotNull
    private final Runnable k;

    public DotLoadingView(@Nullable Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public DotLoadingView(@Nullable Context r5, @Nullable AttributeSet r6, int r7) {
        super(r5, r6, r7);
        this.a = new LinkedList();
        this.b = -1;
        this.c = Color.parseColor("#fed77a");
        this.d = w0.d(8.0f);
        this.f = w0.d(10.0f);
        this.g = 1000;
        this.k = new a(this);
        setOrientation(0);
        int r0 = 3;
        if (r5 == null) goto L6;
        if (r6 == null) goto L6;
        TypedArray r8 = r5.obtainStyledAttributes(r6, new int[]{R.attr.loading_dot_count, R.attr.loading_dot_padding, R.attr.loading_dot_size, R.attr.loading_interval, R.attr.loading_loading_color, R.attr.loading_reset_color});
        Intrinsics.checkNotNullExpressionValue(r8, "context.obtainStyledAttr…styleable.DotLoadingView)");
        int r1 = r8.getInteger(0, 3);
        this.b = r8.getColor(5, this.b);
        this.c = r8.getColor(4, this.c);
        this.d = r8.getDimensionPixelSize(2, this.d);
        this.f = r8.getDimensionPixelSize(1, this.f);
        this.g = r8.getInteger(3, this.g);
        r8.recycle();
        r0 = r1;
    L6:
        int r9 = 0;
    L7:
        if (r9 >= r0) goto L12;
        View r2 = new YYView(r5);
        r2.setBackground(u());
        int r3 = this.d;
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(r3, r3);
        r4.gravity = 16;
        if (r9 <= 0) goto L11;
        e.c(r4, this.f, 0, 0, 0);
    L11:
        addView(r2, r4);
        this.a.add(r2);
        r9 = r9 + 1;
        goto L7
    }

    private final void A() {
        u.Y(this.k);
        u.X(this.k, this.g);
    }

    private static final void D(DotLoadingView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.E();
        r1.A();
    }

    private final void E() {
        int r0 = this.a.size();
        int r1 = this.j;
        boolean r3 = false;
        if (r1 < 0) goto L6;
        if (r1 >= r0) goto L6;
        r3 = true;
    L6:
        if (r3 == true) goto L8;
        z();
        return;
    L8:
        View r2 = this.a.get(r1);
        Intrinsics.checkNotNullExpressionValue(r2, "dotViews[nextIndex]");
        r2.setBackground(s());
        this.j++;
    }

    public static /* synthetic */ void r(DotLoadingView r0) {
        D(r0);
    }

    private final GradientDrawable s() {
        GradientDrawable r0 = this.i;
        if (r0 != null) goto L6;
        GradientDrawable r1 = new GradientDrawable();
        r1.setShape(1);
        r1.setColor(this.c);
        this.i = r1;
        return r1;
    L6:
        return r0;
    }

    private final GradientDrawable u() {
        GradientDrawable r0 = this.h;
        if (r0 != null) goto L6;
        GradientDrawable r1 = new GradientDrawable();
        r1.setShape(1);
        r1.setColor(this.b);
        this.h = r1;
        return r1;
    L6:
        return r0;
    }

    private final void z() {
        Iterator<View> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().setBackground(u());
        goto L4
    L6:
        this.j = 0;
    }

    public final void B() {
        C();
        z();
        A();
    }

    public final void C() {
        u.Y(this.k);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.View
    public void setVisibility(int r1) {
        super.setVisibility(r1);
        if (r1 == 0) goto L6;
        C();
        return;
    }
}
