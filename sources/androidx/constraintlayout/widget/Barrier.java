package androidx.constraintlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.h;

/* JADX INFO: loaded from: classes.dex */
public class Barrier extends ConstraintHelper {
    private int k;
    private int l;
    private androidx.constraintlayout.solver.widgets.a m;

    public Barrier(Context r1) {
        super(r1);
        super.setVisibility(8);
    }

    public Barrier(Context r1, AttributeSet r2) {
        super(r1, r2);
        super.setVisibility(8);
    }

    public Barrier(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        super.setVisibility(8);
    }

    private void y(ConstraintWidget r4, int r5, boolean r6) {
        this.l = r5;
        if (r6 == false) goto L9;
        int r7 = this.k;
        if (r7 != 5) goto L7;
    L6:
        this.l = 1;
    L15:
        if ((r4 instanceof androidx.constraintlayout.solver.widgets.a) == false) goto L18;
        ((androidx.constraintlayout.solver.widgets.a) r4).n1(this.l);
        return;
    L18:
        return;
    L7:
        if (r7 != 6) goto L15;
    L11:
        this.l = 0;
        goto L15
    L9:
        int r8 = this.k;
        if (r8 == 5) goto L11;
        if (r8 != 6) goto L15;
        goto L6
    }

    public int getMargin() {
        return this.m.j1();
    }

    public int getType() {
        return this.k;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    protected void o(AttributeSet r7) {
        super.o(r7);
        this.m = new androidx.constraintlayout.solver.widgets.a();
        if (r7 == null) goto L17;
        TypedArray r8 = getContext().obtainStyledAttributes(r7, new int[]{R.attr.orientation, R.attr.padding, R.attr.paddingLeft, R.attr.paddingTop, R.attr.paddingRight, R.attr.paddingBottom, R.attr.visibility, R.attr.maxWidth, R.attr.maxHeight, R.attr.minWidth, R.attr.minHeight, R.attr.paddingStart, R.attr.paddingEnd, R.attr.elevation, com.live.party.R.attr.barrierAllowsGoneWidgets, com.live.party.R.attr.barrierDirection, com.live.party.R.attr.barrierMargin, com.live.party.R.attr.chainUseRtl, com.live.party.R.attr.constraintSet, com.live.party.R.attr.constraint_referenced_ids, com.live.party.R.attr.constraint_referenced_tags, com.live.party.R.attr.flow_firstHorizontalBias, com.live.party.R.attr.flow_firstHorizontalStyle, com.live.party.R.attr.flow_firstVerticalBias, com.live.party.R.attr.flow_firstVerticalStyle, com.live.party.R.attr.flow_horizontalAlign, com.live.party.R.attr.flow_horizontalBias, com.live.party.R.attr.flow_horizontalGap, com.live.party.R.attr.flow_horizontalStyle, com.live.party.R.attr.flow_lastHorizontalBias, com.live.party.R.attr.flow_lastHorizontalStyle, com.live.party.R.attr.flow_lastVerticalBias, com.live.party.R.attr.flow_lastVerticalStyle, com.live.party.R.attr.flow_maxElementsWrap, com.live.party.R.attr.flow_verticalAlign, com.live.party.R.attr.flow_verticalBias, com.live.party.R.attr.flow_verticalGap, com.live.party.R.attr.flow_verticalStyle, com.live.party.R.attr.flow_wrapMode, com.live.party.R.attr.layoutDescription, com.live.party.R.attr.layout_constrainedHeight, com.live.party.R.attr.layout_constrainedWidth, com.live.party.R.attr.layout_constraintBaseline_creator, com.live.party.R.attr.layout_constraintBaseline_toBaselineOf, com.live.party.R.attr.layout_constraintBottom_creator, com.live.party.R.attr.layout_constraintBottom_toBottomOf, com.live.party.R.attr.layout_constraintBottom_toTopOf, com.live.party.R.attr.layout_constraintCircle, com.live.party.R.attr.layout_constraintCircleAngle, com.live.party.R.attr.layout_constraintCircleRadius, com.live.party.R.attr.layout_constraintDimensionRatio, com.live.party.R.attr.layout_constraintEnd_toEndOf, com.live.party.R.attr.layout_constraintEnd_toStartOf, com.live.party.R.attr.layout_constraintGuide_begin, com.live.party.R.attr.layout_constraintGuide_end, com.live.party.R.attr.layout_constraintGuide_percent, com.live.party.R.attr.layout_constraintHeight_default, com.live.party.R.attr.layout_constraintHeight_max, com.live.party.R.attr.layout_constraintHeight_min, com.live.party.R.attr.layout_constraintHeight_percent, com.live.party.R.attr.layout_constraintHorizontal_bias, com.live.party.R.attr.layout_constraintHorizontal_chainStyle, com.live.party.R.attr.layout_constraintHorizontal_weight, com.live.party.R.attr.layout_constraintLeft_creator, com.live.party.R.attr.layout_constraintLeft_toLeftOf, com.live.party.R.attr.layout_constraintLeft_toRightOf, com.live.party.R.attr.layout_constraintRight_creator, com.live.party.R.attr.layout_constraintRight_toLeftOf, com.live.party.R.attr.layout_constraintRight_toRightOf, com.live.party.R.attr.layout_constraintStart_toEndOf, com.live.party.R.attr.layout_constraintStart_toStartOf, com.live.party.R.attr.layout_constraintTag, com.live.party.R.attr.layout_constraintTop_creator, com.live.party.R.attr.layout_constraintTop_toBottomOf, com.live.party.R.attr.layout_constraintTop_toTopOf, com.live.party.R.attr.layout_constraintVertical_bias, com.live.party.R.attr.layout_constraintVertical_chainStyle, com.live.party.R.attr.layout_constraintVertical_weight, com.live.party.R.attr.layout_constraintWidth_default, com.live.party.R.attr.layout_constraintWidth_max, com.live.party.R.attr.layout_constraintWidth_min, com.live.party.R.attr.layout_constraintWidth_percent, com.live.party.R.attr.layout_editor_absoluteX, com.live.party.R.attr.layout_editor_absoluteY, com.live.party.R.attr.layout_goneMarginBottom, com.live.party.R.attr.layout_goneMarginEnd, com.live.party.R.attr.layout_goneMarginLeft, com.live.party.R.attr.layout_goneMarginRight, com.live.party.R.attr.layout_goneMarginStart, com.live.party.R.attr.layout_goneMarginTop, com.live.party.R.attr.layout_optimizationLevel});
        int r0 = r8.getIndexCount();
        int r2 = 0;
    L5:
        if (r2 >= r0) goto L16;
        int r3 = r8.getIndex(r2);
        if (r3 != 15) goto L10;
        setType(r8.getInt(r3, 0));
    L15:
        r2 = r2 + 1;
        goto L5
    L10:
        if (r3 != 14) goto L13;
        this.m.m1(r8.getBoolean(r3, true));
        goto L15
    L13:
        if (r3 != 16) goto L15;
        int r4 = r8.getDimensionPixelSize(r3, 0);
        this.m.o1(r4);
        goto L15
    L16:
        r8.recycle();
    L17:
        this.d = this.m;
        w();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void p(b.a r1, h r2, ConstraintLayout.LayoutParams r3, SparseArray<ConstraintWidget> r4) {
        super.p(r1, r2, r3, r4);
        if ((r2 instanceof androidx.constraintlayout.solver.widgets.a) == false) goto L6;
        androidx.constraintlayout.solver.widgets.a r5 = (androidx.constraintlayout.solver.widgets.a) r2;
        boolean r6 = ((androidx.constraintlayout.solver.widgets.d) r2.L()).D1();
        y(r5, r1.d.b0, r6);
        r5.m1(r1.d.j0);
        r5.o1(r1.d.c0);
        return;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void q(ConstraintWidget r2, boolean r3) {
        y(r2, this.k, r3);
    }

    public void setAllowsGoneWidget(boolean r2) {
        this.m.m1(r2);
    }

    public void setDpMargin(int r2) {
        this.m.o1((int) ((r2 * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int r2) {
        this.m.o1(r2);
    }

    public void setType(int r1) {
        this.k = r1;
    }

    public boolean x() {
        return this.m.h1();
    }
}
