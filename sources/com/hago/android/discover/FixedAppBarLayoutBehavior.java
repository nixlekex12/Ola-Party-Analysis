package com.hago.android.discover;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.yy.base.utils.DontProguardClass;
import java.lang.reflect.Field;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@DontProguardClass
public final class FixedAppBarLayoutBehavior extends AppBarLayout.Behavior {
    private boolean isFling;

    @NotNull
    private final String logTag;
    private boolean shouldBlockNestedScroll;
    private final int typeFling;

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public FixedAppBarLayoutBehavior(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        this(r3, null, 2, 0 == true ? 1 : 0);
    }

    @JvmOverloads
    public FixedAppBarLayoutBehavior(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        this.logTag = "FixedAppBarLayoutBehavior";
        this.typeFling = 1;
    }

    public /* synthetic */ FixedAppBarLayoutBehavior(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    private final Field getFlingRunnableField() {
        Class r1 = FixedAppBarLayoutBehavior.class.getSuperclass();     // Catch: Exception -> L10
        if (r1 == null) goto L9;
        Class r2 = r1.getSuperclass();     // Catch: Exception -> L10
        if (r2 == null) goto L9;
        return r2.getDeclaredField("mFlingRunnable");
    L9:
        return null;
    L10:
        e = move-exception;
        com.yy.base.logger.m.d(this.logTag, "getFlingRunnableField error: " + e, new Object[0]);
        return FixedAppBarLayoutBehavior.class.getSuperclass().getSuperclass().getSuperclass().getDeclaredField("flingRunnable");
    }

    private final Field getScrollerField() {
        Class r2 = FixedAppBarLayoutBehavior.class.getSuperclass();     // Catch: Exception -> L9
        if (r2 == null) goto L20;
        Class r3 = r2.getSuperclass();     // Catch: Exception -> L9
        if (r3 == null) goto L21;
        return r3.getDeclaredField("mScroller");
    L21:
        return null;
    L20:
        return null;
    L9:
        e = move-exception;
        com.yy.base.logger.m.d(this.logTag, "getScrollerField error: " + e, new Object[0]);
        Class r0 = FixedAppBarLayoutBehavior.class.getSuperclass();
        if (r0 == null) goto L22;
        Class r1 = r0.getSuperclass();
        if (r1 == null) goto L23;
        Class r4 = r1.getSuperclass();
        if (r4 != null) goto L17;
        return null;
    L17:
        return r4.getDeclaredField("scroller");
    L23:
        return null;
    L22:
        return null;
    }

    private final void stopAppBarLayoutFling(AppBarLayout r6) {
        Field r0 = getFlingRunnableField();     // Catch: Exception -> L30
        if (r0 == null) goto L5;
        r0.setAccessible(true);     // Catch: Exception -> L30
    L5:
        Field r2 = getScrollerField();     // Catch: Exception -> L30
        if (r2 == null) goto L9;
        r2.setAccessible(true);     // Catch: Exception -> L30
    L9:
        if (r0 == null) goto L11;
        Object r3 = r0.get(this);     // Catch: Exception -> L30
    L13:
        if ((r3 instanceof Runnable) == false) goto L15;
        Runnable r4 = (Runnable) r3;     // Catch: Exception -> L30
    L16:
        if (r2 == null) goto L18;
        Object r5 = r2.get(this);     // Catch: Exception -> L30
    L20:
        if ((r5 instanceof OverScroller) == false) goto L22;
        OverScroller r7 = (OverScroller) r5;     // Catch: Exception -> L30
    L23:
        if (r4 == null) goto L25;
        r6.removeCallbacks(r4);     // Catch: Exception -> L30
        r0.set(this, null);     // Catch: Exception -> L30
    L25:
        if (r7 != null) goto L27;
        return;
    L27:
        if (r7.isFinished() == true) goto L36;
        r7.abortAnimation();     // Catch: Exception -> L30
        return;
    L36:
        return;
    L22:
        r7 = null;
        goto L23
    L18:
        r5 = null;
        goto L20
    L15:
        r4 = null;
        goto L16
    L11:
        r3 = null;
    L30:
        e = move-exception;
        com.yy.base.logger.m.d(this.logTag, "stopAppBarLayoutFling error: " + e, new Object[0]);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, com.google.android.material.appbar.HeaderBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public /* bridge */ /* synthetic */ boolean onInterceptTouchEvent(CoordinatorLayout r1, View r2, MotionEvent r3) {
        return onInterceptTouchEvent(r1, (AppBarLayout) r2, r3);
    }

    public boolean onInterceptTouchEvent(@NotNull CoordinatorLayout r2, @NotNull AppBarLayout r3, @NotNull MotionEvent r4) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "child");
        Intrinsics.checkNotNullParameter(r4, "ev");
        this.shouldBlockNestedScroll = this.isFling;
        if (r4.getActionMasked() != 0) goto L6;
        stopAppBarLayoutFling(r3);
    L6:
        return super.onInterceptTouchEvent(r2, r3, r4);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public /* bridge */ /* synthetic */ void onNestedPreScroll(CoordinatorLayout r1, View r2, View r3, int r4, int r5, int[] r6, int r7) {
        onNestedPreScroll(r1, (AppBarLayout) r2, r3, r4, r5, r6, r7);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
    public void onNestedPreScroll(@NotNull CoordinatorLayout r2, @NotNull AppBarLayout r3, @NotNull View r4, int r5, int r6, @NotNull int[] r7, int r8) {
        Intrinsics.checkNotNullParameter(r2, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(r3, "child");
        Intrinsics.checkNotNullParameter(r4, "target");
        Intrinsics.checkNotNullParameter(r7, "consumed");
        if (r8 != this.typeFling) goto L6;
        this.isFling = true;
    L6:
        if (this.shouldBlockNestedScroll == true) goto L9;
        super.onNestedPreScroll(r2, r3, r4, r5, r6, r7, r8);
        return;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public /* bridge */ /* synthetic */ void onNestedScroll(CoordinatorLayout r1, View r2, View r3, int r4, int r5, int r6, int r7, int r8) {
        onNestedScroll(r1, (AppBarLayout) r2, r3, r4, r5, r6, r7, r8);
    }

    public void onNestedScroll(@NotNull CoordinatorLayout r2, @NotNull AppBarLayout r3, @NotNull View r4, int r5, int r6, int r7, int r8, int r9) {
        Intrinsics.checkNotNullParameter(r2, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(r3, "child");
        Intrinsics.checkNotNullParameter(r4, "target");
        if (this.shouldBlockNestedScroll == true) goto L6;
        super.onNestedScroll(r2, r3, r4, r5, r6, r7, r8, r9);
        return;
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public /* bridge */ /* synthetic */ boolean onStartNestedScroll(CoordinatorLayout r1, View r2, View r3, View r4, int r5, int r6) {
        return onStartNestedScroll(r1, (AppBarLayout) r2, r3, r4, r5, r6);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
    public boolean onStartNestedScroll(@NotNull CoordinatorLayout r2, @NotNull AppBarLayout r3, @NotNull View r4, @NotNull View r5, int r6, int r7) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "child");
        Intrinsics.checkNotNullParameter(r4, "directTargetChild");
        Intrinsics.checkNotNullParameter(r5, "target");
        stopAppBarLayoutFling(r3);
        return super.onStartNestedScroll(r2, r3, r4, r5, r6, r7);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public /* bridge */ /* synthetic */ void onStopNestedScroll(CoordinatorLayout r1, View r2, View r3, int r4) {
        onStopNestedScroll(r1, (AppBarLayout) r2, r3, r4);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
    public void onStopNestedScroll(@NotNull CoordinatorLayout r2, @NotNull AppBarLayout r3, @NotNull View r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(r3, "abl");
        Intrinsics.checkNotNullParameter(r4, "target");
        super.onStopNestedScroll(r2, r3, r4, r5);
        this.isFling = false;
        this.shouldBlockNestedScroll = false;
    }
}
