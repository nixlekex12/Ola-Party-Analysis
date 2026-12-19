package com.yy.base.memoryrecycle.views;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.style.ViewStyleChangeHelper;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class YYRecyclerView extends RecyclerView implements g, com.yy.base.memoryrecycle.style.a {

    @Nullable
    private String a;
    private boolean b;

    @Nullable
    private final p c;

    @NotNull
    private final ViewStyleChangeHelper d;

    @Deprecated
    public YYRecyclerView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.a = "";
        this.d = new ViewStyleChangeHelper(this);
        this.c = new p("YYRecyclerView");
    }

    public YYRecyclerView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        this.a = "";
        this.d = new ViewStyleChangeHelper(this);
        this.c = new p("YYRecyclerView");
        a(r3);
    }

    public YYRecyclerView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.a = "";
        this.d = new ViewStyleChangeHelper(this);
        this.c = new p("YYRecyclerView");
        a(r3);
    }

    public YYRecyclerView(@NotNull Context r2, @Nullable String r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.a = "";
        this.d = new ViewStyleChangeHelper(this);
        this.c = new p("YYRecyclerView");
        if (r3 == null) goto L6;
        setItemAnimator(new m(r3));
        return;
    }

    private final void a(AttributeSet r6) {
        String r0 = "";
        if (r6 == null) goto L18;
        Resources r1 = getResources();
        if (r1 == null) goto L7;
        TypedArray r2 = r1.obtainAttributes(r6, new int[]{R.attr.from_source});
    L8:
        if (r2 != null) goto L23;
    L16:
        if (r2 == null) goto L18;
        r2.recycle();
        goto L18
    L23:
    L13:
        th = move-exception;
        r2.recycle();
        throw th;
    L10:
        if (r2.hasValue(0) == false) goto L16;
        r0 = r2.getString(0);     // Catch: Throwable -> L13
        goto L16
    L7:
        r2 = null;
    L18:
        setItemAnimator(new m(r0));
        if (TextUtils.isEmpty(r0) == true) goto L21;
        this.a = r0;
    L21:
        this.d.p(r6);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void addListener(@Nullable g.a r2) {
        p r0 = this.c;
        if (r0 == null) goto L6;
        r0.a(r2);
        return;
    }

    @Override // android.view.ViewGroup
    public void addView(@Nullable View r4) {
        if (isComputingLayout() == false) goto L5;
        com.yy.base.a.l("YYRecycleView", "addView isComputingLayout", new Object[0]);
    L5:
        super.addView(r4);
    }

    @Override // android.view.ViewGroup
    public void addView(@Nullable View r4, int r5) {
        if (isComputingLayout() == false) goto L5;
        com.yy.base.a.l("YYRecycleView", "addView isComputingLayout", new Object[0]);
    L5:
        super.addView(r4, r5);
    }

    @Override // android.view.ViewGroup
    public void addView(@Nullable View r4, int r5, int r6) {
        if (isComputingLayout() == false) goto L5;
        com.yy.base.a.l("YYRecycleView", "addView isComputingLayout", new Object[0]);
    L5:
        super.addView(r4, r5, r6);
    }

    @Override // android.view.ViewGroup
    public void addView(@Nullable View r4, int r5, @Nullable ViewGroup.LayoutParams r6) {
        if (isComputingLayout() == false) goto L5;
        com.yy.base.a.l("YYRecycleView", "addView isComputingLayout", new Object[0]);
    L5:
        super.addView(r4, r5, r6);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(@Nullable View r4, @Nullable ViewGroup.LayoutParams r5) {
        if (isComputingLayout() == false) goto L5;
        com.yy.base.a.l("YYRecycleView", "addView isComputingLayout", new Object[0]);
    L5:
        super.addView(r4, r5);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public /* synthetic */ boolean canRecycleRes() {
        return e.a(this);
    }

    @Override // com.yy.base.memoryrecycle.style.a
    public void changeStyle(int r2) {
        this.d.changeStyle(r2);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public boolean closeAutoRecycleDrawables() {
        return true;
    }

    @Override // android.view.View
    public void forceLayout() {
        p r0 = this.c;
        if (r0 == null) goto L7;
        Intrinsics.e(r0);
        if (j.a(r0.d(this)) == false) goto L7;
        return;
    L7:
        super.forceLayout();
    }

    @Override // com.yy.base.memoryrecycle.views.g
    @NotNull
    public Drawable getBackgroundInner() {
        Drawable r0 = super.getBackground();
        Intrinsics.checkNotNullExpressionValue(r0, "super.getBackground()");
        return r0;
    }

    @NotNull
    public final String getFromSource() {
        String r0 = this.a;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    @NotNull
    public View getTheRealView() {
        return this;
    }

    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View
    public void invalidate() {
        p r0 = this.c;
        if (r0 == null) goto L7;
        Intrinsics.e(r0);
        if (j.a(r0.f(this)) == false) goto L7;
        return;
    L7:
        super.invalidate();
    }

    @Override // android.view.View
    @Deprecated
    public void invalidate(int r7, int r8, int r9, int r10) {
        p r0 = this.c;
        if (r0 == null) goto L7;
        Intrinsics.e(r0);
        if (j.a(r0.g(this, r7, r8, r9, r10)) == false) goto L7;
        return;
    L7:
        super.invalidate(r7, r8, r9, r10);
    }

    @Override // android.view.View
    @Deprecated
    public void invalidate(@Nullable Rect r2) {
        p r0 = this.c;
        if (r0 == null) goto L7;
        Intrinsics.e(r0);
        if (j.a(r0.h(this, r2)) == false) goto L7;
        return;
    L7:
        super.invalidate(r2);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NotNull Drawable r2) {
        Intrinsics.checkNotNullParameter(r2, "drawable");
        p r0 = this.c;
        if (r0 == null) goto L7;
        Intrinsics.e(r0);
        if (j.a(r0.i(this, r2)) == false) goto L7;
        return;
    L7:
        super.invalidateDrawable(r2);
    }

    @Override // android.view.View
    public void invalidateOutline() {
        p r0 = this.c;
        if (r0 == null) goto L7;
        Intrinsics.e(r0);
        if (j.a(r0.j(this)) == false) goto L7;
        return;
    L7:
        super.invalidateOutline();
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public boolean isAttachToWindow() {
        return this.b;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public boolean isWindowInVisible() {
        p r0 = this.c;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.k();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        this.b = true;
        super.onAttachedToWindow();
        p r0 = this.c;
        if (r0 == null) goto L6;
        r0.l(this);
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.b = false;
        super.onDetachedFromWindow();
        p r0 = this.c;
        if (r0 == null) goto L6;
        r0.m(this);
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    protected void onMeasure(int r3, int r4) {
        super.onMeasure(r3, r4);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        if (this.a == null) goto L14;
        if (isComputingLayout() == false) goto L12;
        throw new RuntimeException("YYRecyclerView " + this.a + " onMeasure isComputingLayout:", th);
    L12:
        throw new RuntimeException("YYRecyclerView " + this.a + " onMeasure:", th);
    L14:
        if (isComputingLayout() == false) goto L18;
        throw new RuntimeException("YYRecyclerView isComputingLayout onMeasure:", th);
    L18:
        throw new RuntimeException("YYRecyclerView onMeasure:", th);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(@Nullable MotionEvent r4) {
        return super.onTouchEvent(r4);
    L4:
        th = move-exception;
        if (this.a == null) goto L14;
        if (isComputingLayout() == false) goto L12;
        throw new RuntimeException("YYRecyclerView " + this.a + " onTouchEvent isComputingLayout:", th);
    L12:
        throw new RuntimeException("YYRecyclerView " + this.a + " onTouchEvent:", th);
    L14:
        if (isComputingLayout() == false) goto L18;
        throw new RuntimeException("YYRecyclerView isComputingLayout onTouchEvent:", th);
    L18:
        throw new RuntimeException("YYRecyclerView onTouchEvent:", th);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void onWindowInvisible() {
        k.a(this);
        p r0 = this.c;
        if (r0 == null) goto L6;
        r0.p(this);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void onWindowRealVisible() {
        k.b(this);
        p r0 = this.c;
        if (r0 == null) goto L6;
        r0.q(this);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public /* synthetic */ boolean recycleRes() {
        return e.d(this);
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        com.yy.base.memoryrecycle.a.InterfaceC0811a r0 = com.yy.base.memoryrecycle.a.a();
        Intrinsics.e(r0);
        if (r0.b() == false) goto L5;
        com.yy.base.a.d("MonitorRemoveView", new RuntimeException("removeAllViews()"));
    L5:
        com.yy.base.a.l("YYRecycleView", "removeViewAt:%s", new Object[]{String.valueOf(isComputingLayout())});
        super.removeAllViews();
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        com.yy.base.memoryrecycle.a.InterfaceC0811a r0 = com.yy.base.memoryrecycle.a.a();
        Intrinsics.e(r0);
        if (r0.b() == false) goto L5;
        com.yy.base.a.d("MonitorRemoveView", new RuntimeException("removeAllViewsInLayout()"));
    L5:
        com.yy.base.a.l("YYRecycleView", "removeViewAt:%s", new Object[]{String.valueOf(isComputingLayout())});
        super.removeAllViewsInLayout();
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void removeListener(@Nullable g.a r2) {
        p r0 = this.c;
        if (r0 == null) goto L6;
        r0.s(r2);
        return;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(@Nullable View r4) {
        com.yy.base.memoryrecycle.a.InterfaceC0811a r0 = com.yy.base.memoryrecycle.a.a();
        Intrinsics.e(r0);
        if (r0.b() == false) goto L22;
        com.yy.base.a.d("MonitorRemoveView", new RuntimeException("removeView()"));
    L22:
        super.removeView(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        if (this.a == null) goto L17;
        if (isComputingLayout() == false) goto L15;
        throw new RuntimeException("YYRecyclerView " + this.a + " removeView isComputingLayout:", th);
    L15:
        throw new RuntimeException("YYRecyclerView " + this.a + " removeView :", th);
    L17:
        if (isComputingLayout() == false) goto L21;
        throw new RuntimeException("YYRecyclerView removeView isComputingLayout:", th);
    L21:
        throw new RuntimeException("YYRecyclerView removeView :", th);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int r4) {
        com.yy.base.memoryrecycle.a.InterfaceC0811a r0 = com.yy.base.memoryrecycle.a.a();
        Intrinsics.e(r0);
        if (r0.b() == false) goto L22;
        com.yy.base.a.d("MonitorRemoveView", new RuntimeException("removeViewAt()"));
    L22:
        super.removeViewAt(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        if (this.a == null) goto L17;
        if (isComputingLayout() == false) goto L15;
        throw new RuntimeException("YYRecyclerView " + this.a + " removeViewAt isComputingLayout:", th);
    L15:
        throw new RuntimeException("YYRecyclerView " + this.a + " removeViewAt :", th);
    L17:
        if (isComputingLayout() == false) goto L21;
        throw new RuntimeException("YYRecyclerView removeViewAt isComputingLayout:", th);
    L21:
        throw new RuntimeException("YYRecyclerView removeViewAt :", th);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public void requestLayout() {
        p r0 = this.c;
        if (r0 == null) goto L7;
        Intrinsics.e(r0);
        if (j.a(r0.t(this)) == false) goto L7;
        return;
    L7:
        super.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(@Nullable RecyclerView.Adapter<?> r2) {
        String r0 = this.a;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L11;
    L15:
        super.setAdapter(r2);
        return;
    L11:
        if (com.yy.base.a.b == false) goto L15;
        throw new RuntimeException("要在xml中加入fromSource属性，或者手动设置");
    L5:
        if (r0.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void setBackgroundToNull() {
        super.setBackgroundDrawable(null);
    }

    public final void setFromSource(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "fromSource");
        setItemAnimator(new m(r2));
        this.a = r2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setItemAnimator(@Nullable RecyclerView.ItemAnimator r2) {
        super.setItemAnimator(r2);
        if ((r2 instanceof m) == false) goto L6;
        this.a = ((m) r2).a();
        return;
    }

    @Override // android.view.View
    public void setVisibility(int r2) {
        super.setVisibility(r2);
        p r0 = this.c;
        if (r0 == null) goto L6;
        r0.w(this, r2);
        return;
    }

    @Override // android.view.View
    public void startAnimation(@Nullable Animation r2) {
        super.startAnimation(r2);
        p r0 = this.c;
        if (r0 == null) goto L6;
        r0.x(this, r2);
        return;
    }

    @Override // android.view.View
    @NotNull
    public String toString() {
        String r1 = "YYRecycleView ";
        if (this.a == null) goto L11;
        if (isComputingLayout() == false) goto L9;
        StringBuilder r0 = new StringBuilder();
        r0.append("YYRecycleView ");
        r0.append(this.a);
        r1 = " isComputingLayout ";
    L7:
        r0.append(r1);
        r0.append(super.toString());
        return r0.toString();
    L9:
        r0 = new StringBuilder();
        r0.append("YYRecycleView ");
        r1 = this.a;
        goto L7
    L11:
        if (isComputingLayout() == false) goto L13;
        r0 = new StringBuilder();
        r1 = "YYRecycleView isComputingLayout";
        goto L7
    L13:
        r0 = new StringBuilder();
        goto L7
    }
}
