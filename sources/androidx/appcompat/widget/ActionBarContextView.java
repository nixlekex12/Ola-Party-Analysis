package androidx.appcompat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.core.view.e3;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class ActionBarContextView extends androidx.appcompat.widget.a {
    private CharSequence j;
    private CharSequence k;
    private View l;
    private View m;
    private View n;
    private LinearLayout o;
    private TextView p;
    private TextView q;
    private int r;
    private int s;
    private boolean t;
    private int u;

    class a implements View.OnClickListener {
        final /* synthetic */ androidx.appcompat.view.b a;
        final /* synthetic */ ActionBarContextView b;

        a(ActionBarContextView r1, androidx.appcompat.view.b r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.a();
        }
    }

    public ActionBarContextView(@NonNull Context r2) {
        this(r2, null);
    }

    public ActionBarContextView(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, R.attr.actionModeStyle);
    }

    public ActionBarContextView(@NonNull Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        h2 r6 = h2.v(r3, r4, new int[]{R.attr.background, R.attr.backgroundSplit, R.attr.closeItemLayout, R.attr.height, R.attr.subtitleTextStyle, R.attr.titleTextStyle}, r5, 0);
        ViewCompat.C0(this, r6.g(0));
        this.r = r6.n(5, 0);
        this.s = r6.n(4, 0);
        this.f = r6.m(3, 0);
        this.u = r6.n(2, R.layout.abc_action_mode_close_item_material);
        r6.w();
    }

    private void i() {
        if (this.o != null) goto L10;
        LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
        LinearLayout r0 = (LinearLayout) getChildAt(getChildCount() - 1);
        this.o = r0;
        this.p = (TextView) r0.findViewById(R.id.action_bar_title);
        this.q = (TextView) this.o.findViewById(R.id.action_bar_subtitle);
        if (this.r == 0) goto L8;
        this.p.setTextAppearance(getContext(), this.r);
    L8:
        if (this.s == 0) goto L10;
        this.q.setTextAppearance(getContext(), this.s);
    L10:
        this.p.setText(this.j);
        this.q.setText(this.k);
        boolean r1 = !TextUtils.isEmpty(this.j);
        boolean r2 = !TextUtils.isEmpty(this.k);
        TextView r3 = this.q;
        int r4 = 0;
        if (r2 == false) goto L13;
        int r5 = 0;
    L14:
        r3.setVisibility(r5);
        LinearLayout r6 = this.o;
        if (r1 == true) goto L19;
        if (r2 == true) goto L19;
        r4 = 8;
    L19:
        r6.setVisibility(r4);
        if (this.o.getParent() != null) goto L23;
        addView(this.o);
        return;
    L23:
        return;
    L13:
        r5 = 8;
        goto L14
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ e3 f(int r1, long r2) {
        return super.f(r1, r2);
    }

    public void g() {
        if (this.l != null) goto L6;
        k();
        return;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet r3) {
        return new ViewGroup.MarginLayoutParams(getContext(), r3);
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.k;
    }

    public CharSequence getTitle() {
        return this.j;
    }

    public void h(androidx.appcompat.view.b r4) {
        View r0 = this.l;
        if (r0 != null) goto L7;
        View r1 = LayoutInflater.from(getContext()).inflate(this.u, this, false);
        this.l = r1;
    L5:
        addView(r1);
    L9:
        View r2 = this.l.findViewById(R.id.action_mode_close_button);
        this.m = r2;
        r2.setOnClickListener(new a(this, r4));
        androidx.appcompat.view.menu.f r5 = (androidx.appcompat.view.menu.f) r4.c();
        ActionMenuPresenter r3 = this.d;
        if (r3 == null) goto L12;
        r3.r();
    L12:
        ActionMenuPresenter r6 = new ActionMenuPresenter(getContext());
        this.d = r6;
        r6.C(true);
        ViewGroup.LayoutParams r7 = new ViewGroup.LayoutParams(-2, -1);
        r5.addMenuPresenter(this.d, this.b);
        ActionMenuView r8 = (ActionMenuView) this.d.h(this);
        this.c = r8;
        ViewCompat.C0(r8, null);
        addView(this.c, r7);
        return;
    L7:
        if (r0.getParent() != null) goto L9;
        r1 = this.l;
        goto L5
    }

    public boolean j() {
        return this.t;
    }

    public void k() {
        removeAllViews();
        this.n = null;
        this.c = null;
        this.d = null;
        View r1 = this.m;
        if (r1 == null) goto L6;
        r1.setOnClickListener(null);
        return;
    }

    public boolean l() {
        ActionMenuPresenter r0 = this.d;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.D();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ActionMenuPresenter r0 = this.d;
        if (r0 == null) goto L6;
        r0.u();
        this.d.v();
        return;
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent r1) {
        return super.onHoverEvent(r1);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r10, int r11, int r12, int r13, int r14) {
        boolean r15 = p2.b(this);
        if (r15 == false) goto L5;
        int r0 = (r13 - r11) - getPaddingRight();
    L6:
        int r6 = getPaddingTop();
        int r16 = ((r14 - r12) - getPaddingTop()) - getPaddingBottom();
        View r17 = this.l;
        if (r17 != null) goto L9;
    L18:
        int r18 = r0;
        LinearLayout r1 = this.o;
        if (r1 != null) goto L21;
    L25:
        int r2 = r18;
        View r3 = this.n;
        if (r3 == null) goto L28;
        e(r3, r2, r6, r16, r15);
    L28:
        if (r15 == false) goto L30;
        int r4 = getPaddingLeft();
    L31:
        ActionMenuView r5 = this.c;
        if (r5 == null) goto L35;
        e(r5, r4, r6, r16, !r15);
        return;
    L35:
        return;
    L30:
        r4 = (r13 - r11) - getPaddingRight();
        goto L31
    L21:
        if (this.n != null) goto L25;
        if (r1.getVisibility() == 8) goto L25;
        r18 = r18 + e(this.o, r18, r6, r16, r15);
        goto L25
    L9:
        if (r17.getVisibility() == 8) goto L18;
        ViewGroup.MarginLayoutParams r19 = (ViewGroup.MarginLayoutParams) this.l.getLayoutParams();
        if (r15 == false) goto L13;
        int r7 = r19.rightMargin;
    L14:
        if (r15 == false) goto L16;
        int r110 = r19.leftMargin;
    L17:
        int r8 = androidx.appcompat.widget.a.d(r0, r7, r15);
        r0 = androidx.appcompat.widget.a.d(r8 + e(this.l, r8, r6, r16, r15), r110, r15);
        goto L18
    L16:
        r110 = r19.rightMargin;
        goto L17
    L13:
        r7 = r19.leftMargin;
        goto L14
    L5:
        r0 = getPaddingLeft();
        goto L6
    }

    @Override // android.view.View
    protected void onMeasure(int r11, int r12) {
        int r1 = 1073741824;
        if (View.MeasureSpec.getMode(r11) != 1073741824) goto L65;
        if (View.MeasureSpec.getMode(r12) == 0) goto L63;
        int r13 = View.MeasureSpec.getSize(r11);
        int r0 = this.f;
        if (r0 > 0) goto L10;
        r0 = View.MeasureSpec.getSize(r12);
    L10:
        int r14 = getPaddingTop() + getPaddingBottom();
        int r2 = (r13 - getPaddingLeft()) - getPaddingRight();
        int r3 = r0 - r14;
        int r5 = View.MeasureSpec.makeMeasureSpec(r3, Integer.MIN_VALUE);
        View r6 = this.l;
        int r7 = 0;
        if (r6 == null) goto L13;
        int r4 = c(r6, r2, r5, 0);
        ViewGroup.MarginLayoutParams r8 = (ViewGroup.MarginLayoutParams) this.l.getLayoutParams();
        r2 = r4 - (r8.leftMargin + r8.rightMargin);
    L13:
        ActionMenuView r9 = this.c;
        if (r9 != null) goto L16;
    L18:
        LinearLayout r10 = this.o;
        if (r10 != null) goto L21;
    L36:
        View r15 = this.n;
        if (r15 == null) goto L52;
        ViewGroup.LayoutParams r16 = r15.getLayoutParams();
        int r17 = r16.width;
        if (r17 == (-2)) goto L41;
        int r18 = 1073741824;
    L42:
        if (r17 < 0) goto L44;
        r2 = Math.min(r17, r2);
    L44:
        int r19 = r16.height;
        if (r19 != (-2)) goto L48;
        r1 = Integer.MIN_VALUE;
    L48:
        if (r19 < 0) goto L50;
        r3 = Math.min(r19, r3);
    L50:
        this.n.measure(View.MeasureSpec.makeMeasureSpec(r2, r18), View.MeasureSpec.makeMeasureSpec(r3, r1));
        goto L52
    L41:
        r18 = Integer.MIN_VALUE;
    L52:
        if (this.f > 0) goto L60;
        int r20 = getChildCount();
        int r21 = 0;
    L54:
        if (r7 >= r20) goto L59;
        int r22 = getChildAt(r7).getMeasuredHeight() + r14;
        if (r22 <= r21) goto L58;
        r21 = r22;
    L58:
        r7 = r7 + 1;
        goto L54
    L59:
        setMeasuredDimension(r13, r21);
        return;
    L60:
        setMeasuredDimension(r13, r0);
        return;
    L21:
        if (this.n != null) goto L36;
        if (this.t == false) goto L35;
        this.o.measure(View.MeasureSpec.makeMeasureSpec(0, 0), r5);
        int r23 = this.o.getMeasuredWidth();
        if (r23 > r2) goto L27;
        boolean r24 = true;
    L28:
        if (r24 == false) goto L30;
        r2 = r2 - r23;
    L30:
        LinearLayout r25 = this.o;
        if (r24 == false) goto L33;
        int r26 = 0;
    L34:
        r25.setVisibility(r26);
        goto L36
    L33:
        r26 = 8;
        goto L34
    L27:
        r24 = false;
        goto L28
    L35:
        r2 = c(r10, r2, r5, 0);
        goto L36
    L16:
        if (r9.getParent() != this) goto L18;
        r2 = c(this.c, r2, r5, 0);
        goto L18
    L63:
        throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
    L65:
        throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent r1) {
        return super.onTouchEvent(r1);
    }

    @Override // androidx.appcompat.widget.a
    public void setContentHeight(int r1) {
        this.f = r1;
    }

    public void setCustomView(View r2) {
        View r0 = this.n;
        if (r0 == null) goto L5;
        removeView(r0);
    L5:
        this.n = r2;
        if (r2 == null) goto L10;
        LinearLayout r1 = this.o;
        if (r1 == null) goto L10;
        removeView(r1);
        this.o = null;
    L10:
        if (r2 == null) goto L12;
        addView(r2);
    L12:
        requestLayout();
    }

    public void setSubtitle(CharSequence r1) {
        this.k = r1;
        i();
    }

    public void setTitle(CharSequence r1) {
        this.j = r1;
        i();
        ViewCompat.A0(this, r1);
    }

    public void setTitleOptional(boolean r2) {
        if (r2 == this.t) goto L5;
        requestLayout();
    L5:
        this.t = r2;
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int r1) {
        super.setVisibility(r1);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
