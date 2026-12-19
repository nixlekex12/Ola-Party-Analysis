package com.scwang.smartrefresh.layout.header;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.scwang.smartrefresh.layout.api.c;
import com.scwang.smartrefresh.layout.api.f;
import com.scwang.smartrefresh.layout.api.h;
import com.scwang.smartrefresh.layout.api.i;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.internal.b;

/* JADX INFO: loaded from: classes4.dex */
public class TwoLevelHeader extends b implements f {
    protected int c;
    protected float d;
    protected float f;
    protected float g;
    protected float h;
    protected boolean i;
    protected boolean j;
    protected int k;
    protected int l;
    protected f m;
    protected h n;
    protected c o;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;
        static final /* synthetic */ int[] b = null;

        static {
            int[] r0 = new int[SpinnerStyle.values().length];
            b = r0;
            r0[SpinnerStyle.Translate.ordinal()] = 1;     // Catch: NoSuchFieldError -> L12
        L18:
            b[SpinnerStyle.Scale.ordinal()] = 2;     // Catch: NoSuchFieldError -> L13
        L6:
            int[] r2 = new int[RefreshState.values().length];
            a = r2;
            r2[RefreshState.TwoLevelReleased.ordinal()] = 1;     // Catch: NoSuchFieldError -> L14
        L24:
            a[RefreshState.TwoLevel.ordinal()] = 2;     // Catch: NoSuchFieldError -> L15
        L28:
            a[RefreshState.TwoLevelFinish.ordinal()] = 3;     // Catch: NoSuchFieldError -> L16
        L20:
            a[RefreshState.PullDownToRefresh.ordinal()] = 4;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public TwoLevelHeader(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public TwoLevelHeader(@NonNull Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        this.f = 2.5f;
        this.g = 1.9f;
        this.h = 1.0f;
        this.i = true;
        this.j = true;
        this.k = 1000;
        this.b = SpinnerStyle.FixedBehind;
        TypedArray r5 = r2.obtainStyledAttributes(r3, new int[]{R.attr.srlEnablePullToCloseTwoLevel, R.attr.srlEnableTwoLevel, R.attr.srlFloorDuration, R.attr.srlFloorRage, R.attr.srlMaxRage, R.attr.srlRefreshRage});
        this.f = r5.getFloat(4, this.f);
        this.g = r5.getFloat(3, this.g);
        this.h = r5.getFloat(5, this.h);
        this.k = r5.getInt(2, this.k);
        this.i = r5.getBoolean(1, this.i);
        this.j = r5.getBoolean(0, this.j);
        r5.recycle();
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    public void b(@NonNull h r3, int r4, int r5) {
        if ((((r5 + r4) * 1.0f) / r4) == this.f) goto L9;
        if (this.l != 0) goto L9;
        this.l = r4;
        r3.b().c(this.f);
        return;
    L9:
        if (isInEditMode() == false) goto L11;
    L15:
        this.l = r4;
        this.n = r3;
        r3.f(this.k);
        this.m.b(this.n, r4, r5);
        this.n.i(this, !this.j);
        return;
    L11:
        if (this.m.getSpinnerStyle() != SpinnerStyle.Translate) goto L15;
        if (this.n != null) goto L15;
        ViewGroup.MarginLayoutParams r0 = (ViewGroup.MarginLayoutParams) this.m.getView().getLayoutParams();
        r0.topMargin -= r4;
        this.m.getView().setLayoutParams(r0);
        goto L15
    }

    protected void d(int r7) {
        if (this.c != r7) goto L5;
        return;
    L5:
        if (this.m.getView() == this) goto L15;
        this.c = r7;
        int r0 = a.b[this.m.getSpinnerStyle().ordinal()];
        if (r0 != 1) goto L9;
        this.m.getView().setTranslationY(r7);
        return;
    L9:
        if (r0 != 2) goto L17;
        View r1 = this.m.getView();
        r1.layout(r1.getLeft(), r1.getTop(), r1.getRight(), r1.getTop() + Math.max(0, r7));
        return;
    L17:
        return;
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    @NonNull
    public View getView() {
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.listener.f
    public void i(@NonNull i r4, @NonNull RefreshState r5, @NonNull RefreshState r6) {
        this.m.i(r4, r5, r6);
        int r7 = a.a[r6.ordinal()];
        boolean r0 = true;
        if (r7 == 1) goto L18;
        if (r7 == 3) goto L15;
        if (r7 == 4) goto L10;
        return;
    L10:
        if (this.m.getView().getAlpha() == 0.0f) goto L12;
        return;
    L12:
        if (this.m.getView() == this) goto L29;
        this.m.getView().setAlpha(1.0f);
        return;
    L29:
        return;
    L15:
        if (this.m.getView() == this) goto L31;
        this.m.getView().animate().alpha(1.0f).setDuration(this.k / 2);
        return;
    L31:
        return;
    L18:
        if (this.m.getView() == this) goto L20;
        this.m.getView().animate().alpha(0.0f).setDuration(this.k / 2);
    L20:
        h r8 = this.n;
        c r9 = this.o;
        if (r9 != null) goto L23;
    L26:
        r8.g(r0);
        return;
    L23:
        if (r9.a(r4) == true) goto L26;
        r0 = false;
        goto L26
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    public void k(boolean r7, float r8, int r9, int r10, int r11) {
        d(r9);
        this.m.k(r7, r8, r9, r10, r11);
        if (r7 == false) goto L24;
        float r12 = this.d;
        float r13 = this.g;
        if (r12 >= r13) goto L12;
        if (r8 < r13) goto L12;
        if (this.i == false) goto L12;
        h r14 = this.n;
        RefreshState r15 = RefreshState.ReleaseToTwoLevel;
    L16:
        r14.d(r15);
    L22:
        this.d = r8;
        return;
    L12:
        if (r12 < r13) goto L18;
        if (r8 >= this.h) goto L18;
        r14 = this.n;
        r15 = RefreshState.PullDownToRefresh;
    L18:
        if (r12 < r13) goto L22;
        if (r8 >= r13) goto L22;
        r14 = this.n;
        r15 = RefreshState.ReleaseToRefresh;
        goto L16
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b = SpinnerStyle.MatchLayout;
        if (this.m != null) goto L6;
        this.m = new com.scwang.smartrefresh.layout.impl.c(this);
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b = SpinnerStyle.FixedBehind;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int r0 = getChildCount();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L9;
        View r2 = getChildAt(r1);
        if ((r2 instanceof f) == true) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        this.a = r2;
        this.m = (f) r2;
        bringChildToFront(r2);
    L9:
        if (this.m != null) goto L14;
        this.m = new com.scwang.smartrefresh.layout.impl.c(this);
        return;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int r3, int r4) {
        if (this.m.getView() != this) goto L5;
    L7:
        super.onMeasure(r3, r4);
        return;
    L5:
        if (View.MeasureSpec.getMode(r4) != Integer.MIN_VALUE) goto L7;
        this.m.getView().measure(r3, r4);
        int r5 = this.m.getView().getMeasuredHeight();
        super.setMeasuredDimension(View.resolveSize(super.getSuggestedMinimumWidth(), r3), r5);
    }
}
