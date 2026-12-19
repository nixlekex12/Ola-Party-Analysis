package com.yy.hiyo.highlight.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.yy.base.utils.i;
import com.yy.hiyo.highlight.shape.HighlightShape;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class MaskContainer extends FrameLayout implements b {
    private int a;
    private int b;
    private int c;

    @NotNull
    private final List<com.yy.hiyo.highlight.parameter.b> d;

    @Nullable
    private Function0<Unit> f;
    private boolean g;
    private boolean h;
    private boolean i;

    @Nullable
    private Function0<Unit> j;

    public MaskContainer(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        this.c = -1;
        this.d = new ArrayList();
        this.g = true;
        this.i = true;
        setWillNotDraw(false);
    }

    public /* synthetic */ MaskContainer(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ void a(MaskContainer r0, com.yy.hiyo.highlight.parameter.b r1, View r2) {
        c(r0, r1, r2);
    }

    private final void b(final com.yy.hiyo.highlight.parameter.b r9) {
        RectF r0 = r9.i();
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        View r7 = new HolderView(r2, null, 0, 6, null);
        FrameLayout.LayoutParams r1 = new FrameLayout.LayoutParams((int) (r0.right - r0.left), (int) (r0.bottom - r0.top));
        r1.setMarginStart((int) r0.left);
        r1.topMargin = (int) r0.top;
        r7.setLayoutParams(r1);
        r7.setId(View.generateViewId());
        r9.p(r7.getId());
        if (r9.h() == null) goto L5;
        r7.setOnClickListener(new c(this, r9));
    L5:
        addView(r7);
    }

    private static final void c(MaskContainer r0, com.yy.hiyo.highlight.parameter.b r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$param");
        Function0<Unit> r3 = r0.j;
        if (r3 == null) goto L5;
        r3.invoke();
    L5:
        Function1<View, Unit> r4 = r1.h();
        Intrinsics.e(r4);
        r4.invoke(r1.b());
    }

    private final void d() {
        Iterator<T> r0 = this.d.iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        com.yy.hiyo.highlight.parameter.b r1 = (com.yy.hiyo.highlight.parameter.b) r0.next();
        View r2 = r1.k();
        if (r2 == null) goto L4;
        b(r1);
        FrameLayout.LayoutParams r3 = e(r2, r1);
        if (r1.j() == null) goto L10;
        r2.startAnimation(r1.j());
    L10:
        addView(r2, r3);
        goto L4
    }

    private final FrameLayout.LayoutParams e(View r8, com.yy.hiyo.highlight.parameter.b r9) {
        ViewGroup.LayoutParams r10 = r8.getLayoutParams();
        if (r10 != null) goto L5;
        r10 = new FrameLayout.LayoutParams(-2, -2);
    L5:
        FrameLayout.LayoutParams r11 = (FrameLayout.LayoutParams) r10;
        com.yy.hiyo.highlight.parameter.c r0 = r9.g();
        RectF r1 = r9.i();
        ArrayList r2 = new ArrayList();
        Iterator<T> r12 = r9.a().iterator();
    L7:
        if (r12.hasNext() == false) goto L39;
        com.yy.hiyo.highlight.parameter.a r3 = (com.yy.hiyo.highlight.parameter.a) r12.next();
        int r5 = 8388611;
        if (Intrinsics.c(r3, com.yy.hiyo.highlight.parameter.a.f.a) == true) goto L10;
        int r6 = 8388613;
        if (Intrinsics.c(r3, com.yy.hiyo.highlight.parameter.a.d.a) == true) goto L16;
        if (Intrinsics.c(r3, com.yy.hiyo.highlight.parameter.a.e.a) == true) goto L21;
        if (Intrinsics.c(r3, com.yy.hiyo.highlight.parameter.a.c.a) == true) goto L24;
        r5 = 48;
        if (Intrinsics.c(r3, com.yy.hiyo.highlight.parameter.a.h.a) == true) goto L27;
        r6 = 80;
        if (Intrinsics.c(r3, com.yy.hiyo.highlight.parameter.a.C1942a.a) == true) goto L31;
        if (Intrinsics.c(r3, com.yy.hiyo.highlight.parameter.a.b.a) == true) goto L35;
        if (Intrinsics.c(r3, com.yy.hiyo.highlight.parameter.a.g.a) == false) goto L7;
        float r4 = r1.bottom;
    L28:
        r11.topMargin = (int) (r4 + r0.d());
    L12:
        Integer r7 = Integer.valueOf(r5);
    L13:
        r2.add(r7);
        goto L7
    L35:
        float r13 = (this.b - r1.bottom) + r1.height();
    L32:
        r11.bottomMargin = (int) (r13 + r0.a());
    L18:
        r7 = Integer.valueOf(r6);
        goto L13
    L31:
        r13 = this.b - r1.bottom;
        goto L32
    L27:
        r4 = r1.top;
        goto L28
    L24:
        float r14 = this.a - r1.right;
    L17:
        r11.rightMargin = (int) (r14 + r0.b());
        goto L18
    L21:
        float r15 = r1.right;
    L11:
        r11.leftMargin = (int) (r15 + r0.c());
        goto L12
    L16:
        r14 = (this.a - r1.right) + r1.width();
        goto L17
    L10:
        r15 = r1.left;
        goto L11
    L39:
        int r16 = 0;
        Iterator r17 = r2.iterator();
    L41:
        if (r17.hasNext() == false) goto L50;
        Object r18 = r17.next();
        int r19 = r16 + 1;
        if (r16 >= 0) goto L45;
        r.v();
    L45:
        int r20 = ((Number) r18).intValue();
        if (r16 != 0) goto L48;
        r11.gravity = r20;
    L49:
        r16 = r19;
        goto L41
    L48:
        r11.gravity |= r20;
        goto L49
    L50:
        return r11;
    }

    private final int getDefaultBgColor() {
        return i.e("#00000000");
    }

    private final int getDefaultHighlightBgColor() {
        return i.e("#80000000");
    }

    @Override // com.yy.hiyo.highlight.view.b
    @NotNull
    public ViewGroup H0() {
        return this;
    }

    @Override // com.yy.hiyo.highlight.view.b
    public boolean getAutoNext() {
        return this.i;
    }

    public boolean getEnableHighlight() {
        return this.g;
    }

    @Override // com.yy.hiyo.highlight.view.b
    public boolean getInterceptBackPressed() {
        return this.h;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.clear();
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas r5) {
        Intrinsics.checkNotNullParameter(r5, "canvas");
        super.onDraw(r5);
        if (getEnableHighlight() == false) goto L21;
        r5.save();
        Iterator<T> r0 = this.d.iterator();
    L6:
        if (r0.hasNext() == false) goto L11;
        HighlightShape r2 = ((com.yy.hiyo.highlight.parameter.b) r0.next()).d();
        if (r2 == null) goto L6;
        r5.clipPath(r2.d(), Region.Op.DIFFERENCE);
        goto L6
    L11:
        if (this.c != (-1)) goto L13;
        this.c = getDefaultHighlightBgColor();
    L13:
        r5.drawColor(this.c);
        Iterator<T> r1 = this.d.iterator();
    L15:
        if (r1.hasNext() == false) goto L19;
        HighlightShape r3 = ((com.yy.hiyo.highlight.parameter.b) r1.next()).d();
        if (r3 == null) goto L15;
        r3.a(r5);
        goto L15
    L19:
        r5.restore();
        return;
    L21:
        if (this.c != (-1)) goto L23;
        this.c = getDefaultBgColor();
    L23:
        r5.drawColor(this.c);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int r2, @Nullable KeyEvent r3) {
        if (r2 != 4) goto L10;
        Function0<Unit> r4 = this.f;
        if (r4 == null) goto L8;
        r4.invoke();
    L8:
        return getInterceptBackPressed();
    L10:
        return super.onKeyDown(r2, r3);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r2);
    }

    public void setAutoNext(boolean r1) {
        this.i = r1;
    }

    @Override // android.view.View
    public void setBackgroundColor(int r1) {
        this.c = r1;
    }

    public void setEnableHighlight(boolean r1) {
        this.g = r1;
    }

    @Override // com.yy.hiyo.highlight.view.b
    public void setHighLightParameters(@NotNull List<com.yy.hiyo.highlight.parameter.b> r4) {
        Intrinsics.checkNotNullParameter(r4, "list");
        int r0 = getChildCount();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        View r2 = getChildAt(r1);
        if (r2 == null) goto L7;
        r2.clearAnimation();
    L7:
        r1 = r1 + 1;
        goto L3
    L8:
        removeAllViews();
        this.d.clear();
        this.d.addAll(r4);
        d();
    }

    @Override // com.yy.hiyo.highlight.view.b
    public void setInterceptBackPressed(boolean r1) {
        this.h = r1;
    }

    @Override // com.yy.hiyo.highlight.view.b
    public void setOnBackPressedCallback(@NotNull Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "block");
        this.f = r2;
    }

    @Override // com.yy.hiyo.highlight.view.b
    public void setOnHighlightClickCallback(@NotNull Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "block");
        this.j = r2;
    }

    @Override // com.yy.hiyo.highlight.view.b
    public void setRootHeight(int r1) {
        this.b = r1;
    }

    @Override // com.yy.hiyo.highlight.view.b
    public void setRootWidth(int r1) {
        this.a = r1;
    }
}
