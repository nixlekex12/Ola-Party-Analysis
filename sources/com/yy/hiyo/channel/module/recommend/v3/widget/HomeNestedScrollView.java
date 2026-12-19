package com.yy.hiyo.channel.module.recommend.v3.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.q0;
import androidx.core.view.t0;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class HomeNestedScrollView extends YYLinearLayout implements q0 {

    @Nullable
    private View a;

    @Nullable
    private View b;

    @Nullable
    private View c;
    private int d;
    private boolean f;

    @Nullable
    private a g;

    @NotNull
    private final t0 h;

    public interface a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v3.widget.HomeNestedScrollView$a$a, reason: collision with other inner class name */
        public static final class C1494a {
            public static void a(@NotNull a r0, boolean r1) {
            }
        }

        void Na(boolean r1);

        void c5(boolean r1);
    }

    @JvmOverloads
    public HomeNestedScrollView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public HomeNestedScrollView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.f = true;
        this.h = new t0(this);
        setOrientation(1);
    }

    public /* synthetic */ HomeNestedScrollView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final void getTopViewHeight() {
        View r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if ((r0 instanceof YYPlaceHolderView) == false) goto L10;
        r0 = ((YYPlaceHolderView) r0).getContentView();
        if (r0 != null) goto L10;
        int r1 = 0;
    L11:
        this.d = r1;
        return;
    L10:
        r1 = r0.getMeasuredHeight();
        goto L11
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.h.a();
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() <= 0) goto L6;
        this.a = getChildAt(0);
    L6:
        if (getChildCount() <= 1) goto L9;
        this.c = getChildAt(1);
    L9:
        if (getChildCount() <= 2) goto L12;
        this.b = getChildAt(2);
        return;
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int r2, int r3) {
        super.onMeasure(r2, r3);
        View r4 = this.b;
        Intrinsics.e(r4);
        ViewGroup.LayoutParams r5 = r4.getLayoutParams();
        int r6 = getMeasuredHeight();
        View r0 = this.c;
        Intrinsics.e(r0);
        r5.height = r6 - r0.getMeasuredHeight();
        View r7 = this.b;
        Intrinsics.e(r7);
        r7.setLayoutParams(r5);
        getTopViewHeight();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(@NotNull View r2, float r3, float r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "var1");
        return super.onNestedFling(r2, r3, r4, r5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(@NotNull View r2, float r3, float r4) {
        Intrinsics.checkNotNullParameter(r2, "var1");
        return super.onNestedPreFling(r2, r3, r4);
    }

    @Override // androidx.core.view.q0
    public void onNestedPreScroll(@NotNull View r4, int r5, int r6, @NotNull int[] r7, int r8) {
        Intrinsics.checkNotNullParameter(r4, "target");
        Intrinsics.checkNotNullParameter(r7, "consumed");
        if (r6 > 0) goto L5;
    L7:
        boolean r0 = false;
    L8:
        if (r6 < 0) goto L10;
    L14:
        boolean r9 = false;
    L15:
        View r1 = this.a;
        if (r1 != null) goto L18;
    L20:
        boolean r2 = false;
    L21:
        if (r2 == true) goto L26;
        if (r0 == true) goto L24;
        if (r9 == true) goto L24;
        return;
    L24:
        scrollBy(0, r6);
        r7[1] = r6;
        return;
    L26:
        return;
    L18:
        if (r1.getVisibility() != 8) goto L20;
        r2 = true;
        goto L21
    L10:
        if (getScrollY() < 0) goto L14;
        if (r4.canScrollVertically(-1) == true) goto L14;
        r9 = true;
        goto L15
    L5:
        if (getScrollY() >= this.d) goto L7;
        r0 = true;
        goto L8
    }

    @Override // androidx.core.view.q0
    public void onNestedScroll(@NotNull View r1, int r2, int r3, int r4, int r5, int r6) {
        Intrinsics.checkNotNullParameter(r1, "target");
    }

    @Override // androidx.core.view.q0
    public void onNestedScrollAccepted(@NotNull View r2, @NotNull View r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "child");
        Intrinsics.checkNotNullParameter(r3, "target");
        this.h.c(r2, r3, r4, r5);
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        getTopViewHeight();
    }

    @Override // androidx.core.view.q0
    public boolean onStartNestedScroll(@NotNull View r1, @NotNull View r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r1, "child");
        Intrinsics.checkNotNullParameter(r2, "target");
        View r5 = this.b;
        if (r5 != null) goto L5;
    L7:
        View r6 = this.a;
        Intrinsics.e(r6);
        r6.stopNestedScroll();
        if ((r3 & 2) == 0) goto L10;
        return true;
    L10:
        return false;
    L5:
        if ((r5 instanceof RecyclerView) == false) goto L7;
        Intrinsics.f(r5, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        ((RecyclerView) r5).stopScroll();
        goto L7
    }

    @Override // androidx.core.view.q0
    public void onStopNestedScroll(@NotNull View r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "target");
        this.h.e(r2, r3);
    }

    public final boolean r() {
        if (getScrollY() > (this.d / 2)) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // android.view.View
    public void scrollTo(int r4, int r5) {
        int r1 = 0;
        if (r5 >= 0) goto L11;
        if (this.f == true) goto L31;
        a r6 = this.g;
        if (r6 == null) goto L9;
        r6.c5(true);
    L9:
        this.f = true;
    L31:
        if (r1 == getScrollY()) goto L34;
        super.scrollTo(r4, r1);
        return;
    L34:
        return;
    L11:
        if (r5 >= (this.d / 2)) goto L16;
        a r2 = this.g;
        if (r2 == null) goto L16;
        r2.Na(true);
    L16:
        if (r5 < this.d) goto L20;
        a r0 = this.g;
        if (r0 == null) goto L20;
        r0.Na(false);
    L20:
        int r3 = this.d;
        if (r5 <= r3) goto L24;
        r5 = r3;
    L24:
        if (this.f == false) goto L29;
        a r7 = this.g;
        if (r7 == null) goto L28;
        r7.c5(false);
    L28:
        this.f = false;
    L29:
        r1 = r5;
        goto L31
    }

    public final void setOuterCallback(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.g = r2;
    }
}
