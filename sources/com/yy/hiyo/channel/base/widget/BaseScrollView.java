package com.yy.hiyo.channel.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public class BaseScrollView<T> extends YYRelativeLayout {

    @NotNull
    public static final a i = null;
    private int a;
    private int b;
    private boolean c;
    private int d;
    private int f;

    @Nullable
    private com.yy.appbase.push.pushhiido.a<T> g;

    @Nullable
    private T h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new a(null);
    }

    public BaseScrollView(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attributeSet");
        super(r2, r3);
        this.a = w0.d(8.0f);
        this.b = w0.d(56.0f);
    }

    public BaseScrollView(@NotNull Context r2, @Nullable com.yy.appbase.push.pushhiido.a<T> r3, @Nullable T r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.a = w0.d(8.0f);
        this.b = w0.d(56.0f);
        this.h = r4;
        this.g = r3;
    }

    public /* synthetic */ BaseScrollView(Context r2, com.yy.appbase.push.pushhiido.a r3, Object r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L6;
        r3 = null;
    L6:
        if ((r5 & 4) == 0) goto L8;
        r4 = null;
    L8:
        this(r2, r3, r4);
    }

    private final void S() {
        T r0 = this.h;
        if (r0 == null) goto L8;
        com.yy.appbase.push.pushhiido.a<T> r1 = this.g;
        if (r1 == null) goto L9;
        r1.onSuccess(r0);
        return;
    L9:
        return;
    }

    public void b1(int r3, int r4) {
        if ((getLayoutParams() instanceof ViewGroup.MarginLayoutParams) == false) goto L6;
        ViewGroup.LayoutParams r0 = getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams r1 = (ViewGroup.MarginLayoutParams) r0;
        r1.setMarginStart(r3);
        r1.topMargin = r4;
        setLayoutParams(r1);
        return;
    }

    public final int getBORDER_MARGIN() {
        return this.a;
    }

    @Nullable
    public final com.yy.appbase.push.pushhiido.a<T> getCallback() {
        return this.g;
    }

    public int getContainerHeight() {
        return getHeight();
    }

    public int getContainerLeft() {
        return getLeft();
    }

    public int getContainerTop() {
        return getTop();
    }

    public int getContainerWidth() {
        return getWidth();
    }

    @Nullable
    public final T getData() {
        return this.h;
    }

    public final boolean getMIsMotionMove() {
        return this.c;
    }

    protected final int getMLastX() {
        return this.d;
    }

    protected final int getMLastY() {
        return this.f;
    }

    public final int getTOP_MARGIN() {
        return this.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@Nullable MotionEvent r3) {
        getParent().requestDisallowInterceptTouchEvent(true);
        return super.onInterceptTouchEvent(r3);
    }

    @Override // android.view.View
    public boolean onTouchEvent(@Nullable MotionEvent r10) {
        if (r10 != null) goto L5;
        return true;
    L5:
        int r1 = r10.getAction() & 255;
        int r3 = 0;
        if (r1 == 0) goto L50;
        if (r1 == 1) goto L44;
        if (r1 != 2) goto L53;
        int r2 = ((int) r10.getRawX()) - this.d;
        int r5 = ((int) r10.getRawY()) - this.f;
        int r6 = getContainerLeft() + r2;
        int r7 = getContainerTop() + r5;
        if (com.yy.base.g.f == false) goto L15;
        m.l("BaseScrollView", "action_move dx=%d, dy=%d", new Object[]{Integer.valueOf(r2), Integer.valueOf(r5)});
    L15:
        if (Math.abs(r2) <= ViewConfiguration.get(getContext()).getScaledTouchSlop()) goto L17;
    L18:
        this.c = true;
    L19:
        int r4 = w0.j(getContext()) - getContainerWidth();
        int r8 = this.a;
        int r9 = r4 - r8;
        int r11 = (w0.g(getContext()) - getContainerHeight()) - this.b;
        if (e0.i() == false) goto L29;
        int r12 = (w0.j(getContext()) - getContainerWidth()) - r6;
        if (r8 > r12) goto L25;
        if (r12 > r9) goto L25;
        r3 = 1;
    L25:
        if (r3 == 0) goto L42;
        if (r7 < 0) goto L42;
        if (r7 > r11) goto L42;
        b1(r12, r7);
    L42:
        this.d = (int) r10.getRawX();
        this.f = (int) r10.getRawY();
        goto L53
    L29:
        if (r6 >= 0) goto L31;
        if (r7 < 0) goto L42;
    L31:
        if (r6 <= r9) goto L33;
        r6 = r9;
    L33:
        if (r7 <= r11) goto L35;
        r7 = r11;
    L35:
        if (r6 < r8) goto L38;
        r8 = r6;
    L38:
        if (r7 < 0) goto L41;
        r3 = r7;
    L41:
        b1(r8, r3);
        goto L42
    L17:
        if (Math.abs(r5) <= ViewConfiguration.get(getContext()).getScaledTouchSlop()) goto L19;
    L53:
        return true;
    L44:
        if (com.yy.base.g.f == false) goto L47;
        m.l("BaseScrollView", "action_up", new Object[0]);
    L47:
        if (this.c == true) goto L53;
        S();
        goto L53
    L50:
        if (com.yy.base.g.f == false) goto L52;
        m.l("BaseScrollView", "action_down", new Object[0]);
    L52:
        this.d = (int) r10.getRawX();
        this.f = (int) r10.getRawY();
        this.c = false;
        goto L53
    }

    public final void setBORDER_MARGIN(int r1) {
        this.a = r1;
    }

    public final void setCallback(@Nullable com.yy.appbase.push.pushhiido.a<T> r1) {
        this.g = r1;
    }

    public final void setData(@Nullable T r1) {
        this.h = r1;
    }

    public final void setMIsMotionMove(boolean r1) {
        this.c = r1;
    }

    protected final void setMLastX(int r1) {
        this.d = r1;
    }

    protected final void setMLastY(int r1) {
        this.f = r1;
    }

    public final void setTOP_MARGIN(int r1) {
        this.b = r1;
    }
}
