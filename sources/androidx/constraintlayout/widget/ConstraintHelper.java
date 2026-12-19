package androidx.constraintlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.g;
import androidx.constraintlayout.solver.widgets.h;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class ConstraintHelper extends View {
    protected int[] a;
    protected int b;
    protected Context c;
    protected g d;
    protected boolean f;
    protected String g;
    protected String h;
    private View[] i;
    private HashMap<Integer, String> j;

    public ConstraintHelper(Context r2) {
        super(r2);
        this.a = new int[32];
        this.j = new HashMap();
        this.c = r2;
        o(null);
    }

    public ConstraintHelper(Context r2, AttributeSet r3) {
        super(r2, r3);
        this.a = new int[32];
        this.j = new HashMap();
        this.c = r2;
        o(r3);
    }

    public ConstraintHelper(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.a = new int[32];
        this.j = new HashMap();
        this.c = r1;
        o(r2);
    }

    private void e(String r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.length() != 0) goto L7;
        return;
    L7:
        if (this.c != null) goto L9;
        return;
    L9:
        String r5 = r4.trim();
        if ((getParent() instanceof ConstraintLayout) == false) goto L12;
        ConstraintLayout r0 = (ConstraintLayout) getParent();
    L12:
        int r1 = m(r5);
        if (r1 == 0) goto L15;
        this.j.put(Integer.valueOf(r1), r5);
        f(r1);
        return;
    L15:
        Log.w("ConstraintHelper", "Could not find id of \"" + r5 + "\"");
    }

    private void f(int r4) {
        if (r4 != getId()) goto L5;
        return;
    L5:
        int r0 = this.b + 1;
        int[] r1 = this.a;
        if (r0 <= r1.length) goto L8;
        this.a = Arrays.copyOf(r1, r1.length * 2);
    L8:
        int[] r2 = this.a;
        int r3 = this.b;
        r2[r3] = r4;
        this.b = r3 + 1;
    }

    private void g(String r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        if (r8.length() != 0) goto L7;
        return;
    L7:
        if (this.c != null) goto L9;
        return;
    L9:
        String r9 = r8.trim();
        ConstraintLayout r0 = null;
        if ((getParent() instanceof ConstraintLayout) == false) goto L13;
        r0 = (ConstraintLayout) getParent();
    L13:
        if (r0 != null) goto L16;
        Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
        return;
    L16:
        int r2 = r0.getChildCount();
        int r3 = 0;
    L17:
        if (r3 >= r2) goto L34;
        View r4 = r0.getChildAt(r3);
        ViewGroup.LayoutParams r5 = r4.getLayoutParams();
        if ((r5 instanceof ConstraintLayout.LayoutParams) == false) goto L26;
        if (r9.equals(((ConstraintLayout.LayoutParams) r5).V) == false) goto L26;
        if (r4.getId() != (-1)) goto L25;
        Log.w("ConstraintHelper", "to use ConstraintTag view " + r4.getClass().getSimpleName() + " must have an ID");
        goto L26
    L25:
        f(r4.getId());
    L26:
        r3 = r3 + 1;
        goto L17
    }

    private int[] k(View r5, String r6) {
        String[] r7 = r6.split(",");
        r5.getContext();
        int[] r8 = new int[r7.length];
        int r0 = 0;
        int r1 = 0;
    L4:
        if (r0 >= r7.length) goto L10;
        int r2 = m(r7[r0].trim());
        if (r2 == 0) goto L8;
        r8[r1] = r2;
        r1 = r1 + 1;
    L8:
        r0 = r0 + 1;
        goto L4
    L10:
        if (r1 != r7.length) goto L12;
        return r8;
    L12:
        return Arrays.copyOf(r8, r1);
    }

    private int l(ConstraintLayout r8, String r9) {
        if (r9 == null) goto L22;
        if (r8 == null) goto L22;
        Resources r1 = this.c.getResources();
        if (r1 != null) goto L9;
        return 0;
    L9:
        int r2 = r8.getChildCount();
        int r3 = 0;
    L10:
        if (r3 >= r2) goto L22;
        View r4 = r8.getChildAt(r3);
        if (r4.getId() == (-1)) goto L21;
        String r5 = null;
        r5 = r1.getResourceEntryName(r4.getId());     // Catch: Resources.NotFoundException -> L16
    L18:
        if (r9.equals(r5) == false) goto L21;
        return r4.getId();
    L21:
        r3 = r3 + 1;
    L22:
        return 0;
    }

    private int m(String r6) {
        if ((getParent() instanceof ConstraintLayout) == false) goto L5;
        ConstraintLayout r0 = (ConstraintLayout) getParent();
    L6:
        int r3 = 0;
        if (isInEditMode() == false) goto L12;
        if (r0 == null) goto L12;
        Object r2 = r0.getDesignInformation(0, r6);
        if ((r2 instanceof Integer) == false) goto L12;
        r3 = ((Integer) r2).intValue();
    L12:
        if (r3 != 0) goto L15;
        if (r0 == null) goto L15;
        r3 = l(r0, r6);
    L15:
        if (r3 == 0) goto L22;
    L19:
        if (r3 == 0) goto L21;
        return r3;
    L21:
        return this.c.getResources().getIdentifier(r6, "id", this.c.getPackageName());
    L22:
        r3 = R$id.class.getField(r6).getInt(null);     // Catch: Exception -> L18
        goto L19
    L5:
        r0 = null;
        goto L6
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.a, this.b);
    }

    public void h(View r4) {
        if (r4 != this) goto L5;
        return;
    L5:
        if (r4.getId() != (-1)) goto L9;
        Log.e("ConstraintHelper", "Views added to a ConstraintHelper need to have an id");
        return;
    L9:
        if (r4.getParent() != null) goto L12;
        Log.e("ConstraintHelper", "Views added to a ConstraintHelper need to have a parent");
        return;
    L12:
        this.g = null;
        f(r4.getId());
        requestLayout();
    }

    protected void i() {
        ViewParent r0 = getParent();
        if (r0 != null) goto L5;
        return;
    L5:
        if ((r0 instanceof ConstraintLayout) == false) goto L9;
        j((ConstraintLayout) r0);
        return;
    }

    protected void j(ConstraintLayout r6) {
        int r0 = getVisibility();
        float r1 = getElevation();
        int r2 = 0;
    L4:
        if (r2 >= this.b) goto L11;
        View r3 = r6.getViewById(this.a[r2]);
        if (r3 == null) goto L10;
        r3.setVisibility(r0);
        if (r1 <= 0.0f) goto L10;
        r3.setTranslationZ(r3.getTranslationZ() + r1);
    L10:
        r2 = r2 + 1;
        goto L4
    }

    protected View[] n(ConstraintLayout r4) {
        View[] r0 = this.i;
        if (r0 != null) goto L5;
    L6:
        this.i = new View[this.b];
    L7:
        int r1 = 0;
    L9:
        if (r1 >= this.b) goto L12;
        int r2 = this.a[r1];
        this.i[r1] = r4.getViewById(r2);
        r1 = r1 + 1;
        goto L9
    L12:
        return this.i;
    L5:
        if (r0.length == this.b) goto L7;
        goto L6
    }

    protected void o(AttributeSet r5) {
        if (r5 == null) goto L18;
        TypedArray r6 = getContext().obtainStyledAttributes(r5, new int[]{R.attr.orientation, R.attr.padding, R.attr.paddingLeft, R.attr.paddingTop, R.attr.paddingRight, R.attr.paddingBottom, R.attr.visibility, R.attr.maxWidth, R.attr.maxHeight, R.attr.minWidth, R.attr.minHeight, R.attr.paddingStart, R.attr.paddingEnd, R.attr.elevation, com.live.party.R.attr.barrierAllowsGoneWidgets, com.live.party.R.attr.barrierDirection, com.live.party.R.attr.barrierMargin, com.live.party.R.attr.chainUseRtl, com.live.party.R.attr.constraintSet, com.live.party.R.attr.constraint_referenced_ids, com.live.party.R.attr.constraint_referenced_tags, com.live.party.R.attr.flow_firstHorizontalBias, com.live.party.R.attr.flow_firstHorizontalStyle, com.live.party.R.attr.flow_firstVerticalBias, com.live.party.R.attr.flow_firstVerticalStyle, com.live.party.R.attr.flow_horizontalAlign, com.live.party.R.attr.flow_horizontalBias, com.live.party.R.attr.flow_horizontalGap, com.live.party.R.attr.flow_horizontalStyle, com.live.party.R.attr.flow_lastHorizontalBias, com.live.party.R.attr.flow_lastHorizontalStyle, com.live.party.R.attr.flow_lastVerticalBias, com.live.party.R.attr.flow_lastVerticalStyle, com.live.party.R.attr.flow_maxElementsWrap, com.live.party.R.attr.flow_verticalAlign, com.live.party.R.attr.flow_verticalBias, com.live.party.R.attr.flow_verticalGap, com.live.party.R.attr.flow_verticalStyle, com.live.party.R.attr.flow_wrapMode, com.live.party.R.attr.layoutDescription, com.live.party.R.attr.layout_constrainedHeight, com.live.party.R.attr.layout_constrainedWidth, com.live.party.R.attr.layout_constraintBaseline_creator, com.live.party.R.attr.layout_constraintBaseline_toBaselineOf, com.live.party.R.attr.layout_constraintBottom_creator, com.live.party.R.attr.layout_constraintBottom_toBottomOf, com.live.party.R.attr.layout_constraintBottom_toTopOf, com.live.party.R.attr.layout_constraintCircle, com.live.party.R.attr.layout_constraintCircleAngle, com.live.party.R.attr.layout_constraintCircleRadius, com.live.party.R.attr.layout_constraintDimensionRatio, com.live.party.R.attr.layout_constraintEnd_toEndOf, com.live.party.R.attr.layout_constraintEnd_toStartOf, com.live.party.R.attr.layout_constraintGuide_begin, com.live.party.R.attr.layout_constraintGuide_end, com.live.party.R.attr.layout_constraintGuide_percent, com.live.party.R.attr.layout_constraintHeight_default, com.live.party.R.attr.layout_constraintHeight_max, com.live.party.R.attr.layout_constraintHeight_min, com.live.party.R.attr.layout_constraintHeight_percent, com.live.party.R.attr.layout_constraintHorizontal_bias, com.live.party.R.attr.layout_constraintHorizontal_chainStyle, com.live.party.R.attr.layout_constraintHorizontal_weight, com.live.party.R.attr.layout_constraintLeft_creator, com.live.party.R.attr.layout_constraintLeft_toLeftOf, com.live.party.R.attr.layout_constraintLeft_toRightOf, com.live.party.R.attr.layout_constraintRight_creator, com.live.party.R.attr.layout_constraintRight_toLeftOf, com.live.party.R.attr.layout_constraintRight_toRightOf, com.live.party.R.attr.layout_constraintStart_toEndOf, com.live.party.R.attr.layout_constraintStart_toStartOf, com.live.party.R.attr.layout_constraintTag, com.live.party.R.attr.layout_constraintTop_creator, com.live.party.R.attr.layout_constraintTop_toBottomOf, com.live.party.R.attr.layout_constraintTop_toTopOf, com.live.party.R.attr.layout_constraintVertical_bias, com.live.party.R.attr.layout_constraintVertical_chainStyle, com.live.party.R.attr.layout_constraintVertical_weight, com.live.party.R.attr.layout_constraintWidth_default, com.live.party.R.attr.layout_constraintWidth_max, com.live.party.R.attr.layout_constraintWidth_min, com.live.party.R.attr.layout_constraintWidth_percent, com.live.party.R.attr.layout_editor_absoluteX, com.live.party.R.attr.layout_editor_absoluteY, com.live.party.R.attr.layout_goneMarginBottom, com.live.party.R.attr.layout_goneMarginEnd, com.live.party.R.attr.layout_goneMarginLeft, com.live.party.R.attr.layout_goneMarginRight, com.live.party.R.attr.layout_goneMarginStart, com.live.party.R.attr.layout_goneMarginTop, com.live.party.R.attr.layout_optimizationLevel});
        int r0 = r6.getIndexCount();
        int r1 = 0;
    L4:
        if (r1 >= r0) goto L12;
        int r2 = r6.getIndex(r1);
        if (r2 != 19) goto L9;
        String r3 = r6.getString(r2);
        this.g = r3;
        setIds(r3);
    L11:
        r1 = r1 + 1;
        goto L4
    L9:
        if (r2 != 20) goto L11;
        String r4 = r6.getString(r2);
        this.h = r4;
        setReferenceTags(r4);
        goto L11
    L12:
        r6.recycle();
        return;
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        String r0 = this.g;
        if (r0 == null) goto L5;
        setIds(r0);
    L5:
        String r1 = this.h;
        if (r1 == null) goto L9;
        setReferenceTags(r1);
        return;
    }

    @Override // android.view.View
    public void onDraw(Canvas r1) {
    }

    @Override // android.view.View
    protected void onMeasure(int r2, int r3) {
        if (this.f == false) goto L5;
        super.onMeasure(r2, r3);
        return;
    L5:
        setMeasuredDimension(0, 0);
    }

    public void p(b.a r3, h r4, ConstraintLayout.LayoutParams r5, SparseArray<ConstraintWidget> r6) {
        b.C0033b r7 = r3.d;
        int[] r0 = r7.e0;
        if (r0 == null) goto L5;
        setReferencedIds(r0);
    L10:
        r4.b();
        if (r3.d.e0 == null) goto L19;
        int r8 = 0;
    L13:
        int[] r1 = r3.d.e0;
        if (r8 >= r1.length) goto L23;
        ConstraintWidget r2 = r6.get(r1[r8]);
        if (r2 == null) goto L18;
        r4.a(r2);
    L18:
        r8 = r8 + 1;
        goto L13
    L23:
        return;
    L19:
        return;
    L5:
        String r9 = r7.f0;
        if (r9 == null) goto L10;
        if (r9.length() <= 0) goto L10;
        b.C0033b r10 = r3.d;
        r10.e0 = k(this, r10.f0);
        goto L10
    }

    public void q(ConstraintWidget r1, boolean r2) {
    }

    public void r(ConstraintLayout r1) {
    }

    public void s(ConstraintLayout r1) {
    }

    protected void setIds(String r4) {
        this.g = r4;
        if (r4 != null) goto L5;
        return;
    L5:
        int r0 = 0;
        this.b = 0;
    L6:
        int r1 = r4.indexOf(44, r0);
        if (r1 == (-1)) goto L8;
        e(r4.substring(r0, r1));
        r0 = r1 + 1;
        goto L6
    L8:
        e(r4.substring(r0));
    }

    protected void setReferenceTags(String r4) {
        this.h = r4;
        if (r4 != null) goto L5;
        return;
    L5:
        int r0 = 0;
        this.b = 0;
    L6:
        int r1 = r4.indexOf(44, r0);
        if (r1 == (-1)) goto L8;
        g(r4.substring(r0, r1));
        r0 = r1 + 1;
        goto L6
    L8:
        g(r4.substring(r0));
    }

    public void setReferencedIds(int[] r3) {
        this.g = null;
        int r0 = 0;
        this.b = 0;
    L4:
        if (r0 >= r3.length) goto L6;
        f(r3[r0]);
        r0 = r0 + 1;
        goto L4
    }

    @Override // android.view.View
    public void setTag(int r1, Object r2) {
        super.setTag(r1, r2);
        if (r2 == null) goto L5;
        return;
    L5:
        if (this.g != null) goto L9;
        f(r1);
        return;
    }

    public void t(ConstraintLayout r1) {
    }

    public void u(androidx.constraintlayout.solver.widgets.d r2, g r3, SparseArray<ConstraintWidget> r4) {
        r3.b();
        int r5 = 0;
    L4:
        if (r5 >= this.b) goto L6;
        r3.a(r4.get(this.a[r5]));
        r5 = r5 + 1;
        goto L4
    }

    public void v(ConstraintLayout r6) {
        if (isInEditMode() == false) goto L5;
        setIds(this.g);
    L5:
        g r0 = this.d;
        if (r0 != null) goto L8;
        return;
    L8:
        r0.b();
        int r1 = 0;
    L10:
        if (r1 >= this.b) goto L19;
        int r2 = this.a[r1];
        View r3 = r6.getViewById(r2);
        if (r3 != null) goto L16;
        String r4 = this.j.get(Integer.valueOf(r2));
        int r5 = l(r6, r4);
        if (r5 == 0) goto L16;
        this.a[r1] = r5;
        this.j.put(Integer.valueOf(r5), r4);
        r3 = r6.getViewById(r5);
    L16:
        if (r3 == null) goto L18;
        this.d.a(r6.getViewWidget(r3));
    L18:
        r1 = r1 + 1;
        goto L10
    L19:
        this.d.c(r6.mLayoutWidget);
    }

    public void w() {
        if (this.d != null) goto L5;
        return;
    L5:
        ViewGroup.LayoutParams r0 = getLayoutParams();
        if ((r0 instanceof ConstraintLayout.LayoutParams) == false) goto L9;
        ConstraintWidget r1 = (ConstraintWidget) this.d;
        ((ConstraintLayout.LayoutParams) r0).n0 = r1;
        return;
    }
}
