package androidx.constraintlayout.helper.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.e;
import androidx.constraintlayout.solver.widgets.h;
import androidx.constraintlayout.solver.widgets.j;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.VirtualLayout;
import androidx.constraintlayout.widget.b;

/* JADX INFO: loaded from: classes.dex */
public class Flow extends VirtualLayout {
    private e m;

    public Flow(Context r1) {
        super(r1);
    }

    public Flow(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public Flow(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    protected void o(AttributeSet r8) {
        super.o(r8);
        this.m = new e();
        if (r8 == null) goto L86;
        TypedArray r9 = getContext().obtainStyledAttributes(r8, new int[]{R.attr.orientation, R.attr.padding, R.attr.paddingLeft, R.attr.paddingTop, R.attr.paddingRight, R.attr.paddingBottom, R.attr.visibility, R.attr.maxWidth, R.attr.maxHeight, R.attr.minWidth, R.attr.minHeight, R.attr.paddingStart, R.attr.paddingEnd, R.attr.elevation, com.live.party.R.attr.barrierAllowsGoneWidgets, com.live.party.R.attr.barrierDirection, com.live.party.R.attr.barrierMargin, com.live.party.R.attr.chainUseRtl, com.live.party.R.attr.constraintSet, com.live.party.R.attr.constraint_referenced_ids, com.live.party.R.attr.constraint_referenced_tags, com.live.party.R.attr.flow_firstHorizontalBias, com.live.party.R.attr.flow_firstHorizontalStyle, com.live.party.R.attr.flow_firstVerticalBias, com.live.party.R.attr.flow_firstVerticalStyle, com.live.party.R.attr.flow_horizontalAlign, com.live.party.R.attr.flow_horizontalBias, com.live.party.R.attr.flow_horizontalGap, com.live.party.R.attr.flow_horizontalStyle, com.live.party.R.attr.flow_lastHorizontalBias, com.live.party.R.attr.flow_lastHorizontalStyle, com.live.party.R.attr.flow_lastVerticalBias, com.live.party.R.attr.flow_lastVerticalStyle, com.live.party.R.attr.flow_maxElementsWrap, com.live.party.R.attr.flow_verticalAlign, com.live.party.R.attr.flow_verticalBias, com.live.party.R.attr.flow_verticalGap, com.live.party.R.attr.flow_verticalStyle, com.live.party.R.attr.flow_wrapMode, com.live.party.R.attr.layoutDescription, com.live.party.R.attr.layout_constrainedHeight, com.live.party.R.attr.layout_constrainedWidth, com.live.party.R.attr.layout_constraintBaseline_creator, com.live.party.R.attr.layout_constraintBaseline_toBaselineOf, com.live.party.R.attr.layout_constraintBottom_creator, com.live.party.R.attr.layout_constraintBottom_toBottomOf, com.live.party.R.attr.layout_constraintBottom_toTopOf, com.live.party.R.attr.layout_constraintCircle, com.live.party.R.attr.layout_constraintCircleAngle, com.live.party.R.attr.layout_constraintCircleRadius, com.live.party.R.attr.layout_constraintDimensionRatio, com.live.party.R.attr.layout_constraintEnd_toEndOf, com.live.party.R.attr.layout_constraintEnd_toStartOf, com.live.party.R.attr.layout_constraintGuide_begin, com.live.party.R.attr.layout_constraintGuide_end, com.live.party.R.attr.layout_constraintGuide_percent, com.live.party.R.attr.layout_constraintHeight_default, com.live.party.R.attr.layout_constraintHeight_max, com.live.party.R.attr.layout_constraintHeight_min, com.live.party.R.attr.layout_constraintHeight_percent, com.live.party.R.attr.layout_constraintHorizontal_bias, com.live.party.R.attr.layout_constraintHorizontal_chainStyle, com.live.party.R.attr.layout_constraintHorizontal_weight, com.live.party.R.attr.layout_constraintLeft_creator, com.live.party.R.attr.layout_constraintLeft_toLeftOf, com.live.party.R.attr.layout_constraintLeft_toRightOf, com.live.party.R.attr.layout_constraintRight_creator, com.live.party.R.attr.layout_constraintRight_toLeftOf, com.live.party.R.attr.layout_constraintRight_toRightOf, com.live.party.R.attr.layout_constraintStart_toEndOf, com.live.party.R.attr.layout_constraintStart_toStartOf, com.live.party.R.attr.layout_constraintTag, com.live.party.R.attr.layout_constraintTop_creator, com.live.party.R.attr.layout_constraintTop_toBottomOf, com.live.party.R.attr.layout_constraintTop_toTopOf, com.live.party.R.attr.layout_constraintVertical_bias, com.live.party.R.attr.layout_constraintVertical_chainStyle, com.live.party.R.attr.layout_constraintVertical_weight, com.live.party.R.attr.layout_constraintWidth_default, com.live.party.R.attr.layout_constraintWidth_max, com.live.party.R.attr.layout_constraintWidth_min, com.live.party.R.attr.layout_constraintWidth_percent, com.live.party.R.attr.layout_editor_absoluteX, com.live.party.R.attr.layout_editor_absoluteY, com.live.party.R.attr.layout_goneMarginBottom, com.live.party.R.attr.layout_goneMarginEnd, com.live.party.R.attr.layout_goneMarginLeft, com.live.party.R.attr.layout_goneMarginRight, com.live.party.R.attr.layout_goneMarginStart, com.live.party.R.attr.layout_goneMarginTop, com.live.party.R.attr.layout_optimizationLevel});
        int r0 = r9.getIndexCount();
        int r2 = 0;
    L5:
        if (r2 >= r0) goto L85;
        int r3 = r9.getIndex(r2);
        if (r3 != 0) goto L10;
        this.m.o2(r9.getInt(r3, 0));
    L84:
        r2 = r2 + 1;
        goto L5
    L10:
        if (r3 != 1) goto L13;
        this.m.u1(r9.getDimensionPixelSize(r3, 0));
        goto L84
    L13:
        if (r3 != 11) goto L16;
        this.m.z1(r9.getDimensionPixelSize(r3, 0));
        goto L84
    L16:
        if (r3 != 12) goto L19;
        this.m.w1(r9.getDimensionPixelSize(r3, 0));
        goto L84
    L19:
        if (r3 != 2) goto L22;
        this.m.x1(r9.getDimensionPixelSize(r3, 0));
        goto L84
    L22:
        if (r3 != 3) goto L25;
        this.m.A1(r9.getDimensionPixelSize(r3, 0));
        goto L84
    L25:
        if (r3 != 4) goto L28;
        this.m.y1(r9.getDimensionPixelSize(r3, 0));
        goto L84
    L28:
        if (r3 != 5) goto L31;
        this.m.v1(r9.getDimensionPixelSize(r3, 0));
        goto L84
    L31:
        if (r3 != 38) goto L34;
        this.m.t2(r9.getInt(r3, 0));
        goto L84
    L34:
        if (r3 != 28) goto L37;
        this.m.i2(r9.getInt(r3, 0));
        goto L84
    L37:
        if (r3 != 37) goto L40;
        this.m.s2(r9.getInt(r3, 0));
        goto L84
    L40:
        if (r3 != 22) goto L43;
        this.m.c2(r9.getInt(r3, 0));
        goto L84
    L43:
        if (r3 != 30) goto L46;
        this.m.k2(r9.getInt(r3, 0));
        goto L84
    L46:
        if (r3 != 24) goto L49;
        this.m.e2(r9.getInt(r3, 0));
        goto L84
    L49:
        if (r3 != 32) goto L52;
        this.m.m2(r9.getInt(r3, 0));
        goto L84
    L52:
        if (r3 != 26) goto L55;
        this.m.g2(r9.getFloat(r3, 0.5f));
        goto L84
    L55:
        if (r3 != 21) goto L58;
        this.m.b2(r9.getFloat(r3, 0.5f));
        goto L84
    L58:
        if (r3 != 29) goto L61;
        this.m.j2(r9.getFloat(r3, 0.5f));
        goto L84
    L61:
        if (r3 != 23) goto L64;
        this.m.d2(r9.getFloat(r3, 0.5f));
        goto L84
    L64:
        if (r3 != 31) goto L67;
        this.m.l2(r9.getFloat(r3, 0.5f));
        goto L84
    L67:
        if (r3 != 35) goto L70;
        this.m.q2(r9.getFloat(r3, 0.5f));
        goto L84
    L70:
        if (r3 != 25) goto L73;
        this.m.f2(r9.getInt(r3, 2));
        goto L84
    L73:
        if (r3 != 34) goto L76;
        this.m.p2(r9.getInt(r3, 2));
        goto L84
    L76:
        if (r3 != 27) goto L79;
        this.m.h2(r9.getDimensionPixelSize(r3, 0));
        goto L84
    L79:
        if (r3 != 36) goto L82;
        this.m.r2(r9.getDimensionPixelSize(r3, 0));
        goto L84
    L82:
        if (r3 != 33) goto L84;
        this.m.n2(r9.getInt(r3, -1));
        goto L84
    L85:
        r9.recycle();
    L86:
        this.d = this.m;
        w();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    @SuppressLint({"WrongCall"})
    protected void onMeasure(int r2, int r3) {
        x(this.m, r2, r3);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void p(b.a r1, h r2, ConstraintLayout.LayoutParams r3, SparseArray<ConstraintWidget> r4) {
        super.p(r1, r2, r3, r4);
        if ((r2 instanceof e) == false) goto L8;
        e r5 = (e) r2;
        int r6 = r3.S;
        if (r6 == (-1)) goto L9;
        r5.o2(r6);
        return;
    L9:
        return;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void q(ConstraintWidget r1, boolean r2) {
        this.m.g1(r2);
    }

    public void setFirstHorizontalBias(float r2) {
        this.m.b2(r2);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int r2) {
        this.m.c2(r2);
        requestLayout();
    }

    public void setFirstVerticalBias(float r2) {
        this.m.d2(r2);
        requestLayout();
    }

    public void setFirstVerticalStyle(int r2) {
        this.m.e2(r2);
        requestLayout();
    }

    public void setHorizontalAlign(int r2) {
        this.m.f2(r2);
        requestLayout();
    }

    public void setHorizontalBias(float r2) {
        this.m.g2(r2);
        requestLayout();
    }

    public void setHorizontalGap(int r2) {
        this.m.h2(r2);
        requestLayout();
    }

    public void setHorizontalStyle(int r2) {
        this.m.i2(r2);
        requestLayout();
    }

    public void setMaxElementsWrap(int r2) {
        this.m.n2(r2);
        requestLayout();
    }

    public void setOrientation(int r2) {
        this.m.o2(r2);
        requestLayout();
    }

    public void setPadding(int r2) {
        this.m.u1(r2);
        requestLayout();
    }

    public void setPaddingBottom(int r2) {
        this.m.v1(r2);
        requestLayout();
    }

    public void setPaddingLeft(int r2) {
        this.m.x1(r2);
        requestLayout();
    }

    public void setPaddingRight(int r2) {
        this.m.y1(r2);
        requestLayout();
    }

    public void setPaddingTop(int r2) {
        this.m.A1(r2);
        requestLayout();
    }

    public void setVerticalAlign(int r2) {
        this.m.p2(r2);
        requestLayout();
    }

    public void setVerticalBias(float r2) {
        this.m.q2(r2);
        requestLayout();
    }

    public void setVerticalGap(int r2) {
        this.m.r2(r2);
        requestLayout();
    }

    public void setVerticalStyle(int r2) {
        this.m.s2(r2);
        requestLayout();
    }

    public void setWrapMode(int r2) {
        this.m.t2(r2);
        requestLayout();
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout
    public void x(j r3, int r4, int r5) {
        int r0 = View.MeasureSpec.getMode(r4);
        int r6 = View.MeasureSpec.getSize(r4);
        int r1 = View.MeasureSpec.getMode(r5);
        int r7 = View.MeasureSpec.getSize(r5);
        if (r3 == null) goto L5;
        r3.o1(r0, r6, r1, r7);
        setMeasuredDimension(r3.j1(), r3.i1());
        return;
    L5:
        setMeasuredDimension(0, 0);
    }
}
