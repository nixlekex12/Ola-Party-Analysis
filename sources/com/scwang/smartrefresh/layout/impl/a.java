package com.scwang.smartrefresh.layout.impl;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.core.view.o0;
import androidx.core.view.s0;
import androidx.legacy.widget.Space;
import androidx.viewpager.widget.ViewPager;
import com.scwang.smartrefresh.layout.api.h;
import com.scwang.smartrefresh.layout.api.j;
import com.scwang.smartrefresh.layout.util.e;
import java.util.Collections;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes4.dex */
public class a implements com.scwang.smartrefresh.layout.api.d, com.scwang.smartrefresh.layout.listener.a, ValueAnimator.AnimatorUpdateListener {
    protected View a;
    protected View b;
    protected View c;
    protected View d;
    protected View f;
    protected int g;
    protected boolean h;
    protected boolean i;
    protected d j;

    public a(@NonNull View r2) {
        this.h = true;
        this.i = true;
        this.j = new d();
        this.c = r2;
        this.b = r2;
        this.a = r2;
    }

    @Override // com.scwang.smartrefresh.layout.api.d
    public void a(MotionEvent r3) {
        PointF r0 = new PointF(r3.getX(), r3.getY());
        r0.offset(-this.a.getLeft(), -this.a.getTop());
        View r4 = this.c;
        View r1 = this.a;
        if (r4 == r1) goto L6;
        this.c = l(r1, r0, r4);
    L6:
        if (this.c != this.a) goto L8;
        d r5 = this.j;
        r0 = null;
    L9:
        r5.a = r0;
        return;
    L8:
        r5 = this.j;
        goto L9
    }

    @Override // com.scwang.smartrefresh.layout.api.d
    public void b(j r2) {
        if ((r2 instanceof d) == false) goto L5;
        this.j = (d) r2;
        return;
    L5:
        this.j.b = r2;
    }

    @Override // com.scwang.smartrefresh.layout.api.d
    public void c(boolean r2) {
        this.j.c = r2;
    }

    @Override // com.scwang.smartrefresh.layout.api.d
    public ValueAnimator.AnimatorUpdateListener d(int r2) {
        View r0 = this.c;
        if (r0 == null) goto L13;
        if (r2 == 0) goto L15;
        if (r2 < 0) goto L7;
    L8:
        if (r2 > 0) goto L10;
        return null;
    L10:
        if (com.scwang.smartrefresh.layout.util.d.d(this.c) == false) goto L17;
    L11:
        this.g = r2;
        return this;
    L17:
        return null;
    L7:
        if (com.scwang.smartrefresh.layout.util.d.c(r0) == true) goto L11;
    L15:
        return null;
    L13:
        return null;
    }

    @Override // com.scwang.smartrefresh.layout.api.d
    public void e(h r7, View r8, View r9) {
        k(this.a, r7);
        if (r8 != null) goto L5;
        if (r9 != null) goto L5;
        return;
    L5:
        this.d = r8;
        this.f = r9;
        FrameLayout r0 = new FrameLayout(this.a.getContext());
        r7.b().getLayout().removeView(this.a);
        ViewGroup.LayoutParams r1 = this.a.getLayoutParams();
        r0.addView(this.a, -1, -1);
        r7.b().getLayout().addView(r0, r1);
        this.a = r0;
        if (r8 == null) goto L8;
        r8.setClickable(true);
        ViewGroup.LayoutParams r2 = r8.getLayoutParams();
        ViewGroup r3 = (ViewGroup) r8.getParent();
        int r4 = r3.indexOfChild(r8);
        r3.removeView(r8);
        r2.height = e.c(r8);
        r3.addView(new Space(this.a.getContext()), r4, r2);
        r0.addView(r8);
    L8:
        if (r9 == null) goto L12;
        r9.setClickable(true);
        ViewGroup.LayoutParams r10 = r9.getLayoutParams();
        ViewGroup r11 = (ViewGroup) r9.getParent();
        int r5 = r11.indexOfChild(r9);
        r11.removeView(r9);
        FrameLayout.LayoutParams r6 = new FrameLayout.LayoutParams(r10);
        r10.height = e.c(r9);
        r11.addView(new Space(this.a.getContext()), r5, r10);
        r6.gravity = 80;
        r0.addView(r9, r6);
        return;
    }

    @Override // com.scwang.smartrefresh.layout.api.d
    public boolean f() {
        if (this.i == true) goto L5;
    L7:
        return false;
    L5:
        if (this.j.a(this.a) == false) goto L7;
        return true;
    }

    @Override // com.scwang.smartrefresh.layout.api.d
    public void g(int r4) {
        this.b.setTranslationY(r4);
        View r0 = this.d;
        if (r0 == null) goto L5;
        r0.setTranslationY(Math.max(0, r4));
    L5:
        View r1 = this.f;
        if (r1 == null) goto L9;
        r1.setTranslationY(Math.min(0, r4));
        return;
    }

    @Override // com.scwang.smartrefresh.layout.api.d
    @NonNull
    public View getView() {
        return this.a;
    }

    @Override // com.scwang.smartrefresh.layout.api.d
    @NonNull
    public View h() {
        return this.c;
    }

    @Override // com.scwang.smartrefresh.layout.api.d
    public boolean i() {
        if (this.h == true) goto L5;
    L7:
        return false;
    L5:
        if (this.j.b(this.a) == false) goto L7;
        return true;
    }

    @Override // com.scwang.smartrefresh.layout.listener.a
    public void j(boolean r1, boolean r2) {
        this.h = r1;
        this.i = r2;
    }

    protected void k(View r4, h r5) {
        boolean r0 = this.a.isInEditMode();
        View r1 = null;
    L3:
        if (r1 != null) goto L5;
    L8:
        if (r1 != null) goto L10;
        boolean r2 = true;
    L11:
        r4 = m(r4, r2);
        if (r4 == r1) goto L13;
        if (r0 == true) goto L18;
        com.scwang.smartrefresh.layout.util.c.a(r4, r5, this);
    L18:
        r1 = r4;
    L13:
        if (r1 == null) goto L24;
        this.c = r1;
        return;
    L24:
        return;
    L10:
        r2 = false;
        goto L11
    L5:
        if ((r1 instanceof s0) == false) goto L13;
        if ((r1 instanceof o0) == true) goto L13;
        goto L8
    }

    protected View l(View r6, PointF r7, View r8) {
        if ((r6 instanceof ViewGroup) == false) goto L16;
        if (r7 == null) goto L16;
        ViewGroup r9 = (ViewGroup) r6;
        int r0 = r9.getChildCount();
        PointF r1 = new PointF();
    L6:
        if (r0 <= 0) goto L16;
        View r2 = r9.getChildAt(r0 - 1);
        if (com.scwang.smartrefresh.layout.util.d.e(r9, r2, r7.x, r7.y, r1) == true) goto L10;
        r0 = r0 - 1;
        goto L6
    L10:
        if ((r2 instanceof ViewPager) == false) goto L12;
    L13:
        r7.offset(r1.x, r1.y);
        View r3 = l(r2, r7, r8);
        r7.offset(-r1.x, -r1.y);
        return r3;
    L12:
        if (e.b(r2) == false) goto L13;
        return r2;
    L16:
        return r8;
    }

    protected View m(View r6, boolean r7) {
        LinkedList r0 = new LinkedList(Collections.singletonList(r6));
        View r1 = null;
    L4:
        if (r0.isEmpty() == true) goto L19;
        if (r1 != null) goto L19;
        View r2 = (View) r0.poll();
        if (r2 == null) goto L4;
        if (r7 == true) goto L11;
        if (r2 != r6) goto L11;
    L14:
        if ((r2 instanceof ViewGroup) == false) goto L4;
        ViewGroup r3 = (ViewGroup) r2;
        int r4 = 0;
    L17:
        if (r4 >= r3.getChildCount()) goto L4;
        r0.add(r3.getChildAt(r4));
        r4 = r4 + 1;
    L11:
        if (e.b(r2) == false) goto L14;
        r1 = r2;
    L19:
        if (r1 != null) goto L22;
        return r6;
    L22:
        return r1;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator r4) {
        int r5 = ((Integer) r4.getAnimatedValue()).intValue();
        View r0 = this.c;     // Catch: Throwable -> L9
        if ((r0 instanceof AbsListView) == false) goto L6;
        e.d((AbsListView) r0, r5 - this.g);     // Catch: Throwable -> L9
    L10:
        goto L7
    L6:
        r0.scrollBy(0, r5 - this.g);     // Catch: Throwable -> L9
    L7:
        this.g = r5;
    }
}
