package com.yy.hiyo.bbs.bussiness.post.postdetail.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.w0;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ParentRecyclerView extends YYRecyclerView {
    private int f;

    @NotNull
    private final com.yy.hiyo.bbs.bussiness.post.postdetail.widget.a g;
    private float h;
    private int i;
    private boolean j;
    private int k;
    private int l;

    @NotNull
    private AtomicBoolean m;
    private LinearLayoutManager n;

    @Nullable
    private a o;

    public interface a {
        void a(int r1);
    }

    public ParentRecyclerView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        com.yy.hiyo.bbs.bussiness.post.postdetail.widget.a r6 = new com.yy.hiyo.bbs.bussiness.post.postdetail.widget.a(r5);
        this.g = r6;
        this.m = new AtomicBoolean(true);
        this.f = r6.d(w0.f() * 4);
        addOnScrollListener(new d(this));
        j();
    }

    public ParentRecyclerView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        com.yy.hiyo.bbs.bussiness.post.postdetail.widget.a r6 = new com.yy.hiyo.bbs.bussiness.post.postdetail.widget.a(r5);
        this.g = r6;
        this.m = new AtomicBoolean(true);
        this.f = r6.d(w0.f() * 4);
        addOnScrollListener(new d(this));
        j();
    }

    public static /* synthetic */ void b(ParentRecyclerView r0, int r1) {
        n(r0, r1);
    }

    public static final /* synthetic */ void c(ParentRecyclerView r0) {
        r0.h();
    }

    public static final /* synthetic */ ChildRecyclerView d(ParentRecyclerView r0) {
        return r0.i();
    }

    public static final /* synthetic */ int e(ParentRecyclerView r0) {
        return r0.l;
    }

    public static final /* synthetic */ void f(ParentRecyclerView r0, int r1) {
        r0.l = r1;
    }

    private final void g(int r3) {
        ChildRecyclerView r0 = i();
        if (r0 == null) goto L6;
        r0.fling(0, r3);
        return;
    }

    private final void h() {
        if (k() == false) goto L9;
        int r0 = this.k;
        if (r0 == 0) goto L9;
        double r1 = this.g.c(r0);
        int r2 = this.i;
        if (r1 <= r2) goto L9;
        g(this.g.d(r1 - ((double) r2)));
    L9:
        this.i = 0;
        this.k = 0;
    }

    private final ChildRecyclerView i() {
        LinearLayoutManager r0 = this.n;
        if (r0 != null) goto L5;
        Intrinsics.x("linearLayoutManager");
        r0 = null;
    L5:
        int r1 = r0.findFirstVisibleItemPosition();
        LinearLayoutManager r3 = this.n;
        if (r3 != null) goto L8;
        Intrinsics.x("linearLayoutManager");
        r3 = null;
    L8:
        int r2 = r3.findLastVisibleItemPosition();
        if (r1 > r2) goto L18;
    L10:
        Object r4 = findViewHolderForAdapterPosition(r2);
        if ((r4 instanceof b) == false) goto L16;
        RecyclerView r5 = ((b) r4).n();
        if ((r5 instanceof ChildRecyclerView) == false) goto L16;
        return (ChildRecyclerView) r5;
    L16:
        if (r2 == r1) goto L18;
        r2 = r2 - 1;
    L18:
        return null;
    }

    private final void j() {
        final Context r0 = getContext();
        LinearLayoutManager r1 = new ParentRecyclerView$initLayoutManager$1(this, r0);
        this.n = r1;
        r1.setOrientation(1);
        LinearLayoutManager r2 = this.n;
        if (r2 != null) goto L5;
        Intrinsics.x("linearLayoutManager");
        r2 = null;
    L5:
        setLayoutManager(r2);
    }

    private static final void n(ParentRecyclerView r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        super.scrollToPosition(r2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@Nullable MotionEvent r5) {
        if (r5 != null) goto L21;
    L9:
        if (r5 != null) goto L11;
    L17:
        return super.dispatchTouchEvent(r5);
    L7:
        e = move-exception;
        m.d("ParentRecyclerView", "dispatchTouchEvent error: " + Log.getStackTraceString(e), new Object[0]);
        return true;
    L11:
        if (r5.getAction() == 2) goto L17;
        this.h = 0.0f;     // Catch: Exception -> L7
        AtomicBoolean r2 = this.m;     // Catch: Exception -> L7
        if (k() == true) goto L15;
        boolean r3 = true;
    L16:
        r2.set(r3);     // Catch: Exception -> L7
        goto L17
    L15:
        r3 = false;
        goto L16
    L21:
        if (r5.getAction() != 0) goto L9;
        this.k = 0;     // Catch: Exception -> L7
        stopScroll();     // Catch: Exception -> L7
        goto L9
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public boolean fling(int r2, int r3) {
        boolean r4 = super.fling(r2, r3);
        if (r4 == false) goto L7;
        if (r3 <= 0) goto L7;
        this.j = true;
    L8:
        this.k = r3;
        return r4;
    L7:
        r3 = 0;
        goto L8
    }

    @NotNull
    public final AtomicBoolean getCanScrollVertically() {
        return this.m;
    }

    @Nullable
    public final a getMOnScrollListen() {
        return this.o;
    }

    public final int getTotalDy() {
        return this.i;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRecyclerView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final boolean k() {
        return true ^ canScrollVertically(1);
    }

    public final boolean l() {
        return !canScrollVertically(-1);
    }

    public final boolean m() {
        return this.j;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(@NotNull View r1, float r2, float r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r1, "target");
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(@NotNull View r4, float r5, float r6) {
        Intrinsics.checkNotNullParameter(r4, "target");
        ChildRecyclerView r7 = i();
        if (r6 > 0.0f) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r6 >= 0.0f) goto L13;
        if (r7 == null) goto L13;
        if (r7.f() == false) goto L13;
        boolean r8 = true;
    L14:
        if (r2 == true) goto L17;
        if (r8 == true) goto L17;
        return false;
    L17:
        fling(0, (int) r6);
        return true;
    L13:
        r8 = false;
        goto L14
    L5:
        if (k() == true) goto L7;
        r2 = true;
        goto L8
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(@NotNull View r3, int r4, int r5, @NotNull int[] r6) {
        Intrinsics.checkNotNullParameter(r3, "target");
        Intrinsics.checkNotNullParameter(r6, "consumed");
        ChildRecyclerView r7 = i();
        if (r5 > 0) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r5 >= 0) goto L13;
        if (r7 == null) goto L13;
        if (r7.f() == false) goto L13;
        boolean r8 = true;
    L14:
        if (r1 == true) goto L16;
        if (r8 == true) goto L16;
        return;
    L16:
        scrollBy(0, r5);
        r6[1] = r5;
        return;
    L13:
        r8 = false;
        goto L14
    L5:
        if (k() == true) goto L7;
        r1 = true;
        goto L8
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(@NotNull View r1, @NotNull View r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "child");
        Intrinsics.checkNotNullParameter(r2, "target");
        return r2 instanceof ChildRecyclerView;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(@Nullable MotionEvent r7) {
        if (r7 != null) goto L31;
    L29:
        return super.onTouchEvent(r7);
    L26:
        e = move-exception;
        m.d("ParentRecyclerView", "onTouchEvent super error: " + Log.getStackTraceString(e), new Object[0]);
        return true;
    L31:
    L22:
        e = move-exception;
        m.d("ParentRecyclerView", "onTouchEvent error: " + Log.getStackTraceString(e), new Object[0]);
        goto L29
    L5:
        if (this.h != 0.0f) goto L7;
        boolean r3 = true;
    L8:
        if (r3 == false) goto L11;
        this.h = r7.getY();     // Catch: Exception -> L22
    L11:
        if (k() == false) goto L16;
        ChildRecyclerView r4 = i();     // Catch: Exception -> L22
        if (r4 == null) goto L16;
        int r5 = (int) (this.h - r7.getY());     // Catch: Exception -> L22
        this.m.set(false);     // Catch: Exception -> L22
        r4.scrollBy(0, r5);     // Catch: Exception -> L22
    L16:
        if (r7.getAction() != 1) goto L20;
        this.m.set(true);     // Catch: Exception -> L22
        a r6 = this.o;     // Catch: Exception -> L22
        if (r6 == null) goto L20;
        r6.a(this.l);     // Catch: Exception -> L22
    L20:
        this.h = r7.getY();     // Catch: Exception -> L22
        goto L29
    L7:
        r3 = false;
        goto L8
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void scrollToPosition(final int r4) {
        ChildRecyclerView r0 = i();
        if (r0 == null) goto L5;
        r0.scrollToPosition(r4);
    L5:
        postDelayed(new c(this, r4), 50);
    }

    public final void setCanScrollVertically(@NotNull AtomicBoolean r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.m = r2;
    }

    public final void setMOnScrollListen(@Nullable a r1) {
        this.o = r1;
    }

    public final void setStartFling(boolean r1) {
        this.j = r1;
    }

    public final void setTotalDy(int r1) {
        this.i = r1;
    }
}
