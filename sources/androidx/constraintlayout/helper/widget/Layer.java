package androidx.constraintlayout.helper.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes.dex */
public class Layer extends ConstraintHelper {
    private boolean A;
    private boolean B;
    private float k;
    private float l;
    private float m;
    ConstraintLayout n;
    private float o;
    private float p;
    protected float q;
    protected float r;
    protected float s;
    protected float t;
    protected float u;
    protected float v;
    boolean w;
    View[] x;
    private float y;
    private float z;

    public Layer(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.k = Float.NaN;
        this.l = Float.NaN;
        this.m = Float.NaN;
        this.o = 1.0f;
        this.p = 1.0f;
        this.q = Float.NaN;
        this.r = Float.NaN;
        this.s = Float.NaN;
        this.t = Float.NaN;
        this.u = Float.NaN;
        this.v = Float.NaN;
        this.w = true;
    }

    public Layer(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.k = Float.NaN;
        this.l = Float.NaN;
        this.m = Float.NaN;
        this.o = 1.0f;
        this.p = 1.0f;
        this.q = Float.NaN;
        this.r = Float.NaN;
        this.s = Float.NaN;
        this.t = Float.NaN;
        this.u = Float.NaN;
        this.v = Float.NaN;
        this.w = true;
    }

    private void y() {
        if (this.n != null) goto L5;
        return;
    L5:
        int r0 = this.b;
        if (r0 != 0) goto L8;
        return;
    L8:
        View[] r1 = this.x;
        if (r1 != null) goto L11;
    L12:
        this.x = new View[r0];
    L13:
        int r2 = 0;
    L15:
        if (r2 >= this.b) goto L17;
        int r3 = this.a[r2];
        this.x[r2] = this.n.getViewById(r3);
        r2 = r2 + 1;
        goto L15
    L17:
        return;
    L11:
        if (r1.length == r0) goto L13;
        goto L12
    }

    private void z() {
        if (this.n != null) goto L6;
        return;
    L6:
        if (this.x != null) goto L8;
        y();
    L8:
        x();
        if (Float.isNaN(this.m) == false) goto L11;
        double r0 = 0.0d;
    L12:
        float r2 = (float) Math.sin(r0);
        float r1 = (float) Math.cos(r0);
        float r3 = this.o;
        float r4 = r3 * r1;
        float r5 = this.p;
        float r6 = (-r5) * r2;
        float r7 = r3 * r2;
        float r8 = r5 * r1;
        int r9 = 0;
    L14:
        if (r9 >= this.b) goto L19;
        View r10 = this.x[r9];
        int r11 = (r10.getLeft() + r10.getRight()) / 2;
        int r12 = (r10.getTop() + r10.getBottom()) / 2;
        float r13 = r11 - this.q;
        float r14 = r12 - this.r;
        float r15 = (((r4 * r13) + (r6 * r14)) - r13) + this.y;
        float r16 = (((r13 * r7) + (r8 * r14)) - r14) + this.z;
        r10.setTranslationX(r15);
        r10.setTranslationY(r16);
        r10.setScaleY(this.p);
        r10.setScaleX(this.o);
        if (Float.isNaN(this.m) == true) goto L18;
        r10.setRotation(this.m);
    L18:
        r9 = r9 + 1;
        goto L14
    L19:
        return;
    L11:
        r0 = Math.toRadians(this.m);
        goto L12
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    protected void o(AttributeSet r6) {
        super.o(r6);
        int r0 = 0;
        this.f = false;
        if (r6 == null) goto L19;
        TypedArray r7 = getContext().obtainStyledAttributes(r6, new int[]{R.attr.orientation, R.attr.padding, R.attr.paddingLeft, R.attr.paddingTop, R.attr.paddingRight, R.attr.paddingBottom, R.attr.visibility, R.attr.maxWidth, R.attr.maxHeight, R.attr.minWidth, R.attr.minHeight, R.attr.paddingStart, R.attr.paddingEnd, R.attr.elevation, com.live.party.R.attr.barrierAllowsGoneWidgets, com.live.party.R.attr.barrierDirection, com.live.party.R.attr.barrierMargin, com.live.party.R.attr.chainUseRtl, com.live.party.R.attr.constraintSet, com.live.party.R.attr.constraint_referenced_ids, com.live.party.R.attr.constraint_referenced_tags, com.live.party.R.attr.flow_firstHorizontalBias, com.live.party.R.attr.flow_firstHorizontalStyle, com.live.party.R.attr.flow_firstVerticalBias, com.live.party.R.attr.flow_firstVerticalStyle, com.live.party.R.attr.flow_horizontalAlign, com.live.party.R.attr.flow_horizontalBias, com.live.party.R.attr.flow_horizontalGap, com.live.party.R.attr.flow_horizontalStyle, com.live.party.R.attr.flow_lastHorizontalBias, com.live.party.R.attr.flow_lastHorizontalStyle, com.live.party.R.attr.flow_lastVerticalBias, com.live.party.R.attr.flow_lastVerticalStyle, com.live.party.R.attr.flow_maxElementsWrap, com.live.party.R.attr.flow_verticalAlign, com.live.party.R.attr.flow_verticalBias, com.live.party.R.attr.flow_verticalGap, com.live.party.R.attr.flow_verticalStyle, com.live.party.R.attr.flow_wrapMode, com.live.party.R.attr.layoutDescription, com.live.party.R.attr.layout_constrainedHeight, com.live.party.R.attr.layout_constrainedWidth, com.live.party.R.attr.layout_constraintBaseline_creator, com.live.party.R.attr.layout_constraintBaseline_toBaselineOf, com.live.party.R.attr.layout_constraintBottom_creator, com.live.party.R.attr.layout_constraintBottom_toBottomOf, com.live.party.R.attr.layout_constraintBottom_toTopOf, com.live.party.R.attr.layout_constraintCircle, com.live.party.R.attr.layout_constraintCircleAngle, com.live.party.R.attr.layout_constraintCircleRadius, com.live.party.R.attr.layout_constraintDimensionRatio, com.live.party.R.attr.layout_constraintEnd_toEndOf, com.live.party.R.attr.layout_constraintEnd_toStartOf, com.live.party.R.attr.layout_constraintGuide_begin, com.live.party.R.attr.layout_constraintGuide_end, com.live.party.R.attr.layout_constraintGuide_percent, com.live.party.R.attr.layout_constraintHeight_default, com.live.party.R.attr.layout_constraintHeight_max, com.live.party.R.attr.layout_constraintHeight_min, com.live.party.R.attr.layout_constraintHeight_percent, com.live.party.R.attr.layout_constraintHorizontal_bias, com.live.party.R.attr.layout_constraintHorizontal_chainStyle, com.live.party.R.attr.layout_constraintHorizontal_weight, com.live.party.R.attr.layout_constraintLeft_creator, com.live.party.R.attr.layout_constraintLeft_toLeftOf, com.live.party.R.attr.layout_constraintLeft_toRightOf, com.live.party.R.attr.layout_constraintRight_creator, com.live.party.R.attr.layout_constraintRight_toLeftOf, com.live.party.R.attr.layout_constraintRight_toRightOf, com.live.party.R.attr.layout_constraintStart_toEndOf, com.live.party.R.attr.layout_constraintStart_toStartOf, com.live.party.R.attr.layout_constraintTag, com.live.party.R.attr.layout_constraintTop_creator, com.live.party.R.attr.layout_constraintTop_toBottomOf, com.live.party.R.attr.layout_constraintTop_toTopOf, com.live.party.R.attr.layout_constraintVertical_bias, com.live.party.R.attr.layout_constraintVertical_chainStyle, com.live.party.R.attr.layout_constraintVertical_weight, com.live.party.R.attr.layout_constraintWidth_default, com.live.party.R.attr.layout_constraintWidth_max, com.live.party.R.attr.layout_constraintWidth_min, com.live.party.R.attr.layout_constraintWidth_percent, com.live.party.R.attr.layout_editor_absoluteX, com.live.party.R.attr.layout_editor_absoluteY, com.live.party.R.attr.layout_goneMarginBottom, com.live.party.R.attr.layout_goneMarginEnd, com.live.party.R.attr.layout_goneMarginLeft, com.live.party.R.attr.layout_goneMarginRight, com.live.party.R.attr.layout_goneMarginStart, com.live.party.R.attr.layout_goneMarginTop, com.live.party.R.attr.layout_optimizationLevel});
        int r1 = r7.getIndexCount();
    L5:
        if (r0 >= r1) goto L13;
        int r2 = r7.getIndex(r0);
        if (r2 != 6) goto L10;
        this.A = true;
    L12:
        r0 = r0 + 1;
        goto L5
    L10:
        if (r2 != 13) goto L12;
        this.B = true;
        goto L12
    L13:
        r7.recycle();
        return;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n = (ConstraintLayout) getParent();
        if (this.A == false) goto L5;
    L6:
        int r0 = getVisibility();
        float r1 = getElevation();
        int r2 = 0;
    L8:
        if (r2 >= this.b) goto L26;
        int r3 = this.a[r2];
        View r4 = this.n.getViewById(r3);
        if (r4 == null) goto L19;
        if (this.A == false) goto L15;
        r4.setVisibility(r0);
    L15:
        if (this.B == false) goto L19;
        if (r1 <= 0.0f) goto L19;
        r4.setTranslationZ(r4.getTranslationZ() + r1);
    L19:
        r2 = r2 + 1;
        goto L8
    L26:
        return;
    L5:
        if (this.B == true) goto L6;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void r(ConstraintLayout r5) {
        y();
        this.q = Float.NaN;
        this.r = Float.NaN;
        ConstraintWidget r6 = ((ConstraintLayout.LayoutParams) getLayoutParams()).b();
        r6.Y0(0);
        r6.z0(0);
        x();
        layout(((int) this.u) - getPaddingLeft(), ((int) this.v) - getPaddingTop(), ((int) this.s) + getPaddingRight(), ((int) this.t) + getPaddingBottom());
        z();
    }

    @Override // android.view.View
    public void setElevation(float r1) {
        super.setElevation(r1);
        i();
    }

    @Override // android.view.View
    public void setPivotX(float r1) {
        this.k = r1;
        z();
    }

    @Override // android.view.View
    public void setPivotY(float r1) {
        this.l = r1;
        z();
    }

    @Override // android.view.View
    public void setRotation(float r1) {
        this.m = r1;
        z();
    }

    @Override // android.view.View
    public void setScaleX(float r1) {
        this.o = r1;
        z();
    }

    @Override // android.view.View
    public void setScaleY(float r1) {
        this.p = r1;
        z();
    }

    @Override // android.view.View
    public void setTranslationX(float r1) {
        this.y = r1;
        z();
    }

    @Override // android.view.View
    public void setTranslationY(float r1) {
        this.z = r1;
        z();
    }

    @Override // android.view.View
    public void setVisibility(int r1) {
        super.setVisibility(r1);
        i();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void t(ConstraintLayout r2) {
        this.n = r2;
        float r3 = getRotation();
        if (r3 == 0.0f) goto L5;
    L6:
        this.m = r3;
        return;
    L5:
        if (Float.isNaN(this.m) == false) goto L6;
    }

    protected void x() {
        if (this.n != null) goto L6;
        return;
    L6:
        if (this.w == true) goto L13;
        if (Float.isNaN(this.q) == true) goto L13;
        if (Float.isNaN(this.r) == true) goto L13;
        return;
    L13:
        if (Float.isNaN(this.k) == false) goto L15;
    L18:
        View[] r0 = n(this.n);
        int r1 = 0;
        int r2 = r0[0].getLeft();
        int r3 = r0[0].getTop();
        int r4 = r0[0].getRight();
        int r5 = r0[0].getBottom();
    L20:
        if (r1 >= this.b) goto L22;
        View r6 = r0[r1];
        r2 = Math.min(r2, r6.getLeft());
        r3 = Math.min(r3, r6.getTop());
        r4 = Math.max(r4, r6.getRight());
        r5 = Math.max(r5, r6.getBottom());
        r1 = r1 + 1;
        goto L20
    L22:
        this.s = r4;
        this.t = r5;
        this.u = r2;
        this.v = r3;
        if (Float.isNaN(this.k) == false) goto L25;
        float r7 = (r2 + r4) / 2;
    L26:
        this.q = r7;
        if (Float.isNaN(this.l) == false) goto L29;
        float r8 = (r3 + r5) / 2;
    L30:
        this.r = r8;
        return;
    L29:
        r8 = this.l;
        goto L30
    L25:
        r7 = this.k;
        goto L26
    L15:
        if (Float.isNaN(this.l) == true) goto L18;
        this.r = this.l;
        this.q = this.k;
    }
}
