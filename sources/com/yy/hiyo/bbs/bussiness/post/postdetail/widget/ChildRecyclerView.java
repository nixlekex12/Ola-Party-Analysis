package com.yy.hiyo.bbs.bussiness.post.postdetail.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ChildRecyclerView extends YYRecyclerView {

    @NotNull
    private final com.yy.hiyo.bbs.bussiness.post.postdetail.widget.a f;
    private int g;
    private int h;
    private boolean i;
    private int j;

    @Nullable
    private ParentRecyclerView k;

    public static final class a extends RecyclerView.q {
        final /* synthetic */ ChildRecyclerView a;

        a(ChildRecyclerView r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            if (r3 != 0) goto L5;
            ChildRecyclerView.b(this.a);
        L5:
            super.onScrollStateChanged(r2, r3);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(@NotNull RecyclerView r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            super.onScrolled(r2, r3, r4);
            if (this.a.g() == false) goto L5;
            this.a.setTotalDy(0);
            this.a.setStartFling(false);
        L5:
            ChildRecyclerView r5 = this.a;
            r5.setTotalDy(r5.getTotalDy() + r4);
        }
    }

    public ChildRecyclerView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        com.yy.hiyo.bbs.bussiness.post.postdetail.widget.a r6 = new com.yy.hiyo.bbs.bussiness.post.postdetail.widget.a(r5);
        this.f = r6;
        this.g = r6.d(w0.f() * 4);
        setOverScrollMode(2);
        e();
    }

    public ChildRecyclerView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        com.yy.hiyo.bbs.bussiness.post.postdetail.widget.a r6 = new com.yy.hiyo.bbs.bussiness.post.postdetail.widget.a(r5);
        this.f = r6;
        this.g = r6.d(w0.f() * 4);
        setOverScrollMode(2);
        e();
    }

    public static final /* synthetic */ void b(ChildRecyclerView r0) {
        r0.c();
    }

    private final void c() {
        ParentRecyclerView r0 = d();
        this.k = r0;
        if (r0 != null) goto L5;
        return;
    L5:
        if (f() == false) goto L14;
        int r1 = this.h;
        if (r1 == 0) goto L15;
        double r2 = this.f.c(r1);
        if (r2 <= Math.abs(this.j)) goto L11;
        r0.fling(0, -this.f.d(r2 + ((double) this.j)));
    L11:
        this.j = 0;
        this.h = 0;
        return;
    L15:
        return;
    }

    private final void e() {
        addOnScrollListener(new a(this));
    }

    @Nullable
    public final ParentRecyclerView d() {
        ViewParent r0 = getParent();
    L3:
        if (r0 == null) goto L8;
        if ((r0 instanceof ParentRecyclerView) == true) goto L8;
        r0 = r0.getParent();
    L8:
        if ((r0 instanceof ParentRecyclerView) == true) goto L14;
        return null;
    L14:
        return (ParentRecyclerView) r0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@Nullable MotionEvent r2) {
        if (r2 == null) goto L7;
        if (r2.getAction() != 0) goto L7;
        this.h = 0;
    L7:
        return super.dispatchTouchEvent(r2);
    }

    public final boolean f() {
        return !canScrollVertically(-1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public boolean fling(int r3, int r4) {
        if (isAttachedToWindow() == true) goto L5;
        return false;
    L5:
        boolean r5 = super.fling(r3, r4);
        if (r5 == false) goto L10;
        if (r4 >= 0) goto L10;
        this.i = true;
        this.h = r4;
    L11:
        return r5;
    L10:
        this.h = 0;
        goto L11
    }

    public final boolean g() {
        return this.i;
    }

    @Nullable
    public final ParentRecyclerView getMParentRecyclerView() {
        return this.k;
    }

    public final int getTotalDy() {
        return this.j;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRecyclerView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setMParentRecyclerView(@Nullable ParentRecyclerView r1) {
        this.k = r1;
    }

    public final void setStartFling(boolean r1) {
        this.i = r1;
    }

    public final void setTotalDy(int r1) {
        this.j = r1;
    }
}
