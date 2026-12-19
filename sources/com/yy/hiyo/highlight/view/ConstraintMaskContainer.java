package com.yy.hiyo.highlight.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yy.base.utils.a1;
import com.yy.base.utils.e0;
import com.yy.base.utils.i;
import com.yy.hiyo.highlight.shape.HighlightShape;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ConstraintMaskContainer extends ConstraintLayout implements b {
    private int a;
    private int b;
    private int c;

    @NotNull
    private final List<com.yy.hiyo.highlight.parameter.b> d;

    @Nullable
    private Function0<Unit> f;

    @Nullable
    private Function0<Unit> g;
    private boolean h;
    private boolean i;
    private boolean j;

    public ConstraintMaskContainer(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        this.c = -1;
        this.d = new ArrayList();
        this.h = true;
        this.j = true;
        setWillNotDraw(false);
    }

    public /* synthetic */ ConstraintMaskContainer(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    private final int getDefaultBgColor() {
        return i.e("#00000000");
    }

    private final int getDefaultHighlightBgColor() {
        return i.e("#80000000");
    }

    public static /* synthetic */ void p3(ConstraintMaskContainer r0, com.yy.hiyo.highlight.parameter.b r1, View r2) {
        s3(r0, r1, r2);
    }

    private final void r3(final com.yy.hiyo.highlight.parameter.b r9) {
        RectF r0 = r9.i();
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        View r7 = new HolderView(r2, null, 0, 6, null);
        ConstraintLayout.LayoutParams r1 = new ConstraintLayout.LayoutParams((int) (r0.right - r0.left), (int) (r0.bottom - r0.top));
        r1.h = 0;
        r1.q = 0;
        if (e0.i() == false) goto L5;
        int r3 = a1.f().m() - ((int) r0.right);
    L6:
        r1.setMarginStart(r3);
        ((ViewGroup.MarginLayoutParams) r1).topMargin = (int) r0.top;
        r7.setLayoutParams(r1);
        r7.setId(View.generateViewId());
        r9.p(r7.getId());
        if (r9.h() == null) goto L9;
        r7.setOnClickListener(new a(this, r9));
    L9:
        addView(r7);
        return;
    L5:
        r3 = (int) r0.left;
        goto L6
    }

    private static final void s3(ConstraintMaskContainer r0, com.yy.hiyo.highlight.parameter.b r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$param");
        Function0<Unit> r3 = r0.g;
        if (r3 == null) goto L5;
        r3.invoke();
    L5:
        Function1<View, Unit> r4 = r1.h();
        Intrinsics.e(r4);
        r4.invoke(r1.b());
    }

    private final void t3() {
        Iterator<T> r0 = this.d.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        com.yy.hiyo.highlight.parameter.b r1 = (com.yy.hiyo.highlight.parameter.b) r0.next();
        View r2 = r1.k();
        if (r2 == null) goto L4;
        r3(r1);
        addView(r2, u3(r2, r1));
        if (r1.j() == null) goto L4;
        r2.startAnimation(r1.j());
        goto L4
    }

    private final ConstraintLayout.LayoutParams u3(View r4, com.yy.hiyo.highlight.parameter.b r5) {
        ViewGroup.LayoutParams r6 = r4.getLayoutParams();
        if ((r6 instanceof ConstraintLayout.LayoutParams) == false) goto L5;
        ConstraintLayout.LayoutParams r7 = (ConstraintLayout.LayoutParams) r6;
    L6:
        if (r7 != null) goto L8;
        r7 = new ConstraintLayout.LayoutParams(-2, -2);
    L8:
        Iterator<T> r0 = r5.a().iterator();
    L10:
        if (r0.hasNext() == false) goto L36;
        com.yy.hiyo.highlight.parameter.a r1 = (com.yy.hiyo.highlight.parameter.a) r0.next();
        if (Intrinsics.c(r1, com.yy.hiyo.highlight.parameter.a.f.a) == false) goto L15;
        r7.q = r5.e();
    L35:
        r7.setMarginStart(r5.g().c());
        r7.setMarginEnd(r5.g().b());
        ((ViewGroup.MarginLayoutParams) r7).topMargin = r5.g().d();
        ((ViewGroup.MarginLayoutParams) r7).bottomMargin = r5.g().a();
        goto L10
    L15:
        if (Intrinsics.c(r1, com.yy.hiyo.highlight.parameter.a.d.a) == false) goto L18;
        r7.r = r5.e();
        goto L35
    L18:
        if (Intrinsics.c(r1, com.yy.hiyo.highlight.parameter.a.e.a) == false) goto L21;
        r7.p = r5.e();
        goto L35
    L21:
        if (Intrinsics.c(r1, com.yy.hiyo.highlight.parameter.a.c.a) == false) goto L24;
        r7.s = r5.e();
        goto L35
    L24:
        if (Intrinsics.c(r1, com.yy.hiyo.highlight.parameter.a.h.a) == false) goto L27;
        r7.h = r5.e();
        goto L35
    L27:
        if (Intrinsics.c(r1, com.yy.hiyo.highlight.parameter.a.C1942a.a) == false) goto L30;
        r7.k = r5.e();
        goto L35
    L30:
        if (Intrinsics.c(r1, com.yy.hiyo.highlight.parameter.a.b.a) == false) goto L33;
        r7.j = r5.e();
        goto L35
    L33:
        if (Intrinsics.c(r1, com.yy.hiyo.highlight.parameter.a.g.a) == false) goto L35;
        r7.i = r5.e();
        goto L35
    L36:
        return r7;
    L5:
        r7 = null;
        goto L6
    }

    @Override // com.yy.hiyo.highlight.view.b
    @NotNull
    public ViewGroup H0() {
        return this;
    }

    @Override // com.yy.hiyo.highlight.view.b
    public boolean getAutoNext() {
        return this.j;
    }

    public boolean getEnableHighlight() {
        return this.h;
    }

    @Override // com.yy.hiyo.highlight.view.b
    public boolean getInterceptBackPressed() {
        return this.i;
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

    public void setAutoNext(boolean r1) {
        this.j = r1;
    }

    @Override // android.view.View
    public void setBackgroundColor(int r1) {
        this.c = r1;
    }

    public void setEnableHighlight(boolean r1) {
        this.h = r1;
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
        t3();
    }

    @Override // com.yy.hiyo.highlight.view.b
    public void setInterceptBackPressed(boolean r1) {
        this.i = r1;
    }

    @Override // com.yy.hiyo.highlight.view.b
    public void setOnBackPressedCallback(@NotNull Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "block");
        this.f = r2;
    }

    @Override // com.yy.hiyo.highlight.view.b
    public void setOnHighlightClickCallback(@NotNull Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "block");
        this.g = r2;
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
