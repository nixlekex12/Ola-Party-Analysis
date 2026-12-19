package com.yy.appbase.ui.widget.gridview;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class MultipleCoverContainer extends ViewGroup {
    private int a;
    private int b;

    @JvmOverloads
    public MultipleCoverContainer(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public MultipleCoverContainer(@NotNull Context r4, @Nullable AttributeSet r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5, r6);
        TypedArray r7 = r4.obtainStyledAttributes(r5, new int[]{R.attr.divider_size}, r6, 0);
        Intrinsics.checkNotNullExpressionValue(r7, "context.obtainStyledAttr…,\n            0\n        )");
        this.b = r7.getDimensionPixelSize(0, 0);
        r7.recycle();
    }

    public /* synthetic */ MultipleCoverContainer(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final int a(int r6, int r7) {
        if (r6 <= 0) goto L26;
        if (r7 <= 0) goto L28;
        int r0 = getChildCount();
        int r1 = 3;
        int r2 = 2;
        int r3 = 1;
        if (r0 == 1) goto L23;
        if (r0 == 2) goto L19;
        if (r0 == 3) goto L19;
        if (r0 == 4) goto L19;
        if (getChildCount() != 5) goto L14;
    L17:
        r3 = r2;
    L24:
        int r4 = r1 - 1;
        int r5 = this.b;
        return Math.min((r6 - (r4 * r5)) / r1, (r7 - (r4 * r5)) / r3);
    L14:
        if (getChildCount() == 6) goto L17;
        r2 = 3;
    L19:
        if (getChildCount() == 2) goto L22;
        r3 = 2;
    L22:
        r1 = 2;
        goto L24
    L23:
        r1 = 1;
        goto L24
    L28:
        return 0;
    L26:
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r18, int r19, int r20, int r21, int r22) {
        if (this.a > 0) goto L5;
        return;
    L5:
        int r1 = getChildCount();
        int r2 = 3;
        if (r1 == 1) goto L13;
        if (r1 == 2) goto L12;
        if (r1 == 3) goto L12;
        if (r1 == 4) goto L12;
    L14:
        int r3 = getChildCount() % r2;
        int r5 = getChildCount() / r2;
        if ((getChildCount() % r2) == 0) goto L17;
        int r6 = 1;
    L18:
        int r7 = r5 + r6;
        int r8 = getPaddingTop() + ((((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - ((this.a * r7) + ((r7 - 1) * this.b))) / 2);
        int r9 = getChildCount();
        int r10 = 0;
        int r11 = 0;
        int r12 = 0;
    L19:
        if (r10 >= r9) goto L36;
        View r13 = getChildAt(r10);
        int r14 = ((this.a + this.b) * r11) + r8;
        int r15 = r13.getMeasuredHeight() + r14;
        if (r11 != 0) goto L24;
        if (r3 == 0) goto L24;
        int r16 = getPaddingLeft();
        int r17 = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int r23 = this.a;
        int r4 = this.b;
        int r110 = (r16 + (((r17 - (r23 * r3)) - ((r3 - 1) * r4)) / 2)) + ((r23 + r4) * r12);
    L25:
        r13.layout(r110, r14, r13.getMeasuredWidth() + r110, r15);
        if (r11 != 0) goto L31;
        if (r12 != (r3 - 1)) goto L31;
        r11 = r11 + 1;
    L33:
        r12 = 0;
    L35:
        r10 = r10 + 1;
    L31:
        if (r12 != (r2 - 1)) goto L34;
        r11 = r11 + 1;
        goto L33
    L34:
        r12 = r12 + 1;
    L24:
        r110 = getPaddingLeft() + ((this.a + this.b) * r12);
        goto L25
    L36:
        return;
    L17:
        r6 = 0;
    L12:
        r2 = 2;
        goto L14
    L13:
        r2 = 1;
        goto L14
    }

    @Override // android.view.View
    protected void onMeasure(int r5, int r6) {
        super.onMeasure(r5, r6);
        int r7 = a((View.MeasureSpec.getSize(r5) - getPaddingLeft()) - getPaddingRight(), (View.MeasureSpec.getSize(r6) - getPaddingTop()) - getPaddingBottom());
        int r8 = getChildCount();
        int r0 = 0;
    L3:
        if (r0 >= r8) goto L5;
        getChildAt(r0).measure(View.MeasureSpec.makeMeasureSpec(r7, 1073741824), View.MeasureSpec.makeMeasureSpec(r7, 1073741824));
        r0 = r0 + 1;
        goto L3
    L5:
        this.a = r7;
    }

    public final void setDivideSize(int r1) {
        this.b = r1;
        requestLayout();
        invalidate();
    }
}
