package androidx.constraintlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class Constraints extends ViewGroup {
    b a;

    public static class LayoutParams extends ConstraintLayout.LayoutParams {
        public float A0;
        public float B0;
        public float p0;
        public boolean q0;
        public float r0;
        public float s0;
        public float t0;
        public float u0;
        public float v0;
        public float w0;
        public float x0;
        public float y0;
        public float z0;

        public LayoutParams(int r1, int r2) {
            super(r1, r2);
            this.p0 = 1.0f;
            this.v0 = 1.0f;
            this.w0 = 1.0f;
        }

        public LayoutParams(Context r4, AttributeSet r5) {
            super(r4, r5);
            this.p0 = 1.0f;
            this.v0 = 1.0f;
            this.w0 = 1.0f;
            TypedArray r6 = r4.obtainStyledAttributes(r5, new int[]{R.attr.orientation, R.attr.id, R.attr.visibility, R.attr.layout_width, R.attr.layout_height, R.attr.layout_marginLeft, R.attr.layout_marginTop, R.attr.layout_marginRight, R.attr.layout_marginBottom, R.attr.maxWidth, R.attr.maxHeight, R.attr.minWidth, R.attr.minHeight, R.attr.pivotX, R.attr.pivotY, R.attr.alpha, R.attr.transformPivotX, R.attr.transformPivotY, R.attr.translationX, R.attr.translationY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.rotationX, R.attr.rotationY, R.attr.layout_marginStart, R.attr.layout_marginEnd, R.attr.translationZ, R.attr.elevation, com.live.party.R.attr.animate_relativeTo, com.live.party.R.attr.barrierAllowsGoneWidgets, com.live.party.R.attr.barrierDirection, com.live.party.R.attr.barrierMargin, com.live.party.R.attr.chainUseRtl, com.live.party.R.attr.constraint_referenced_ids, com.live.party.R.attr.constraint_referenced_tags, com.live.party.R.attr.deriveConstraintsFrom, com.live.party.R.attr.drawPath, com.live.party.R.attr.flow_firstHorizontalBias, com.live.party.R.attr.flow_firstHorizontalStyle, com.live.party.R.attr.flow_firstVerticalBias, com.live.party.R.attr.flow_firstVerticalStyle, com.live.party.R.attr.flow_horizontalAlign, com.live.party.R.attr.flow_horizontalBias, com.live.party.R.attr.flow_horizontalGap, com.live.party.R.attr.flow_horizontalStyle, com.live.party.R.attr.flow_lastHorizontalBias, com.live.party.R.attr.flow_lastHorizontalStyle, com.live.party.R.attr.flow_lastVerticalBias, com.live.party.R.attr.flow_lastVerticalStyle, com.live.party.R.attr.flow_maxElementsWrap, com.live.party.R.attr.flow_verticalAlign, com.live.party.R.attr.flow_verticalBias, com.live.party.R.attr.flow_verticalGap, com.live.party.R.attr.flow_verticalStyle, com.live.party.R.attr.flow_wrapMode, com.live.party.R.attr.layout_constrainedHeight, com.live.party.R.attr.layout_constrainedWidth, com.live.party.R.attr.layout_constraintBaseline_creator, com.live.party.R.attr.layout_constraintBaseline_toBaselineOf, com.live.party.R.attr.layout_constraintBottom_creator, com.live.party.R.attr.layout_constraintBottom_toBottomOf, com.live.party.R.attr.layout_constraintBottom_toTopOf, com.live.party.R.attr.layout_constraintCircle, com.live.party.R.attr.layout_constraintCircleAngle, com.live.party.R.attr.layout_constraintCircleRadius, com.live.party.R.attr.layout_constraintDimensionRatio, com.live.party.R.attr.layout_constraintEnd_toEndOf, com.live.party.R.attr.layout_constraintEnd_toStartOf, com.live.party.R.attr.layout_constraintGuide_begin, com.live.party.R.attr.layout_constraintGuide_end, com.live.party.R.attr.layout_constraintGuide_percent, com.live.party.R.attr.layout_constraintHeight_default, com.live.party.R.attr.layout_constraintHeight_max, com.live.party.R.attr.layout_constraintHeight_min, com.live.party.R.attr.layout_constraintHeight_percent, com.live.party.R.attr.layout_constraintHorizontal_bias, com.live.party.R.attr.layout_constraintHorizontal_chainStyle, com.live.party.R.attr.layout_constraintHorizontal_weight, com.live.party.R.attr.layout_constraintLeft_creator, com.live.party.R.attr.layout_constraintLeft_toLeftOf, com.live.party.R.attr.layout_constraintLeft_toRightOf, com.live.party.R.attr.layout_constraintRight_creator, com.live.party.R.attr.layout_constraintRight_toLeftOf, com.live.party.R.attr.layout_constraintRight_toRightOf, com.live.party.R.attr.layout_constraintStart_toEndOf, com.live.party.R.attr.layout_constraintStart_toStartOf, com.live.party.R.attr.layout_constraintTag, com.live.party.R.attr.layout_constraintTop_creator, com.live.party.R.attr.layout_constraintTop_toBottomOf, com.live.party.R.attr.layout_constraintTop_toTopOf, com.live.party.R.attr.layout_constraintVertical_bias, com.live.party.R.attr.layout_constraintVertical_chainStyle, com.live.party.R.attr.layout_constraintVertical_weight, com.live.party.R.attr.layout_constraintWidth_default, com.live.party.R.attr.layout_constraintWidth_max, com.live.party.R.attr.layout_constraintWidth_min, com.live.party.R.attr.layout_constraintWidth_percent, com.live.party.R.attr.layout_editor_absoluteX, com.live.party.R.attr.layout_editor_absoluteY, com.live.party.R.attr.layout_goneMarginBottom, com.live.party.R.attr.layout_goneMarginEnd, com.live.party.R.attr.layout_goneMarginLeft, com.live.party.R.attr.layout_goneMarginRight, com.live.party.R.attr.layout_goneMarginStart, com.live.party.R.attr.layout_goneMarginTop, com.live.party.R.attr.motionProgress, com.live.party.R.attr.motionStagger, com.live.party.R.attr.pathMotionArc, com.live.party.R.attr.pivotAnchor, com.live.party.R.attr.transitionEasing, com.live.party.R.attr.transitionPathRotate});
            int r7 = r6.getIndexCount();
            int r0 = 0;
        L3:
            if (r0 >= r7) goto L41;
            int r1 = r6.getIndex(r0);
            if (r1 != 15) goto L8;
            this.p0 = r6.getFloat(r1, this.p0);
        L40:
            r0 = r0 + 1;
            goto L3
        L8:
            if (r1 != 28) goto L11;
            this.r0 = r6.getFloat(r1, this.r0);
            this.q0 = true;
            goto L40
        L11:
            if (r1 != 23) goto L14;
            this.t0 = r6.getFloat(r1, this.t0);
            goto L40
        L14:
            if (r1 != 24) goto L17;
            this.u0 = r6.getFloat(r1, this.u0);
            goto L40
        L17:
            if (r1 != 22) goto L20;
            this.s0 = r6.getFloat(r1, this.s0);
            goto L40
        L20:
            if (r1 != 20) goto L23;
            this.v0 = r6.getFloat(r1, this.v0);
            goto L40
        L23:
            if (r1 != 21) goto L26;
            this.w0 = r6.getFloat(r1, this.w0);
            goto L40
        L26:
            if (r1 != 16) goto L29;
            this.x0 = r6.getFloat(r1, this.x0);
            goto L40
        L29:
            if (r1 != 17) goto L32;
            this.y0 = r6.getFloat(r1, this.y0);
            goto L40
        L32:
            if (r1 != 18) goto L35;
            this.z0 = r6.getFloat(r1, this.z0);
            goto L40
        L35:
            if (r1 != 19) goto L38;
            this.A0 = r6.getFloat(r1, this.A0);
            goto L40
        L38:
            if (r1 != 27) goto L40;
            this.B0 = r6.getFloat(r1, this.B0);
            goto L40
        L41:
            r6.recycle();
        }
    }

    public Constraints(Context r1, AttributeSet r2) {
        super(r1, r2);
        c(r2);
        super.setVisibility(8);
    }

    public Constraints(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        c(r2);
        super.setVisibility(8);
    }

    private void c(AttributeSet r1) {
    }

    protected LayoutParams a() {
        return new LayoutParams(-2, -2);
    }

    public LayoutParams b(AttributeSet r3) {
        return new LayoutParams(getContext(), r3);
    }

    @Override // android.view.ViewGroup
    protected /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return a();
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet r1) {
        return b(r1);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r2) {
        return new ConstraintLayout.LayoutParams(r2);
    }

    public b getConstraintSet() {
        if (this.a != null) goto L5;
        this.a = new b();
    L5:
        this.a.m(this);
        return this.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
    }
}
