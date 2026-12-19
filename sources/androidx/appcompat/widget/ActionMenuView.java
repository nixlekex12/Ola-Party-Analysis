package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.menu.ActionMenuItemView;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends LinearLayoutCompat implements androidx.appcompat.view.menu.f.b, androidx.appcompat.view.menu.m {
    private androidx.appcompat.view.menu.f a;
    private Context b;
    private int c;
    private boolean d;
    private ActionMenuPresenter f;
    private androidx.appcompat.view.menu.l.a g;
    androidx.appcompat.view.menu.f.a h;
    private boolean i;
    private int j;
    private int k;
    private int l;
    d m;

    public static class LayoutParams extends LinearLayoutCompat.LayoutParams {

        @ViewDebug.ExportedProperty
        public boolean a;

        @ViewDebug.ExportedProperty
        public int b;

        @ViewDebug.ExportedProperty
        public int c;

        @ViewDebug.ExportedProperty
        public boolean d;

        @ViewDebug.ExportedProperty
        public boolean e;
        boolean f;

        public LayoutParams(int r1, int r2) {
            super(r1, r2);
        }

        public LayoutParams(Context r1, AttributeSet r2) {
            super(r1, r2);
        }

        public LayoutParams(ViewGroup.LayoutParams r1) {
            super(r1);
        }

        public LayoutParams(LayoutParams r1) {
            super(r1);
            this.a = r1.a;
        }
    }

    @RestrictTo
    public interface a {
        boolean a();

        boolean c();
    }

    private static class b implements androidx.appcompat.view.menu.l.a {
        b() {
        }

        @Override // androidx.appcompat.view.menu.l.a
        public boolean a(@NonNull androidx.appcompat.view.menu.f r1) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.l.a
        public void onCloseMenu(@NonNull androidx.appcompat.view.menu.f r1, boolean r2) {
        }
    }

    private class c implements androidx.appcompat.view.menu.f.a {
        final /* synthetic */ ActionMenuView a;

        c(ActionMenuView r1) {
            this.a = r1;
        }

        @Override // androidx.appcompat.view.menu.f.a
        public boolean onMenuItemSelected(@NonNull androidx.appcompat.view.menu.f r1, @NonNull MenuItem r2) {
            d r3 = this.a.m;
            if (r3 != null) goto L5;
        L7:
            return false;
        L5:
            if (r3.onMenuItemClick(r2) == false) goto L7;
            return true;
        }

        @Override // androidx.appcompat.view.menu.f.a
        public void onMenuModeChange(@NonNull androidx.appcompat.view.menu.f r2) {
            androidx.appcompat.view.menu.f.a r0 = this.a.h;
            if (r0 == null) goto L6;
            r0.onMenuModeChange(r2);
            return;
        }
    }

    public interface d {
        boolean onMenuItemClick(MenuItem r1);
    }

    public ActionMenuView(@NonNull Context r2) {
        this(r2, null);
    }

    public ActionMenuView(@NonNull Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        setBaselineAligned(false);
        float r0 = r3.getResources().getDisplayMetrics().density;
        this.k = (int) (56.0f * r0);
        this.l = (int) (r0 * 4.0f);
        this.b = r3;
        this.c = 0;
    }

    static int l(View r5, int r6, int r7, int r8, int r9) {
        LayoutParams r0 = (LayoutParams) r5.getLayoutParams();
        int r10 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(r8) - r9, View.MeasureSpec.getMode(r8));
        if ((r5 instanceof ActionMenuItemView) == false) goto L5;
        ActionMenuItemView r11 = (ActionMenuItemView) r5;
    L6:
        boolean r1 = true;
        if (r11 != null) goto L9;
    L11:
        boolean r12 = false;
    L12:
        int r3 = 2;
        if (r7 <= 0) goto L23;
        if (r12 == false) goto L16;
        if (r7 < 2) goto L23;
    L16:
        r5.measure(View.MeasureSpec.makeMeasureSpec(r7 * r6, Integer.MIN_VALUE), r10);
        int r13 = r5.getMeasuredWidth();
        int r4 = r13 / r6;
        if ((r13 % r6) == 0) goto L19;
        r4 = r4 + 1;
    L19:
        if (r12 == false) goto L22;
        if (r4 >= 2) goto L22;
    L25:
        if (r0.a == true) goto L28;
        if (r12 == false) goto L28;
    L29:
        r0.d = r1;
        r0.b = r3;
        r5.measure(View.MeasureSpec.makeMeasureSpec(r6 * r3, 1073741824), r10);
        return r3;
    L28:
        r1 = false;
    L22:
        r3 = r4;
    L23:
        r3 = 0;
        goto L25
    L9:
        if (r11.b() == false) goto L11;
        r12 = true;
        goto L12
    L5:
        r11 = null;
        goto L6
    }

    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [boolean, int] */
    private void m(int r30, int r31) {
        int r1 = View.MeasureSpec.getMode(r31);
        int r2 = View.MeasureSpec.getSize(r30);
        int r3 = View.MeasureSpec.getSize(r31);
        int r4 = getPaddingLeft() + getPaddingRight();
        int r5 = getPaddingTop() + getPaddingBottom();
        int r6 = ViewGroup.getChildMeasureSpec(r31, r5, -2);
        int r7 = r2 - r4;
        int r8 = this.k;
        int r9 = r7 / r8;
        int r10 = r7 % r8;
        if (r9 != 0) goto L6;
        setMeasuredDimension(r7, 0);
        return;
    L6:
        int r11 = r8 + (r10 / r9);
        int r12 = getChildCount();
        int r13 = 0;
        int r14 = 0;
        boolean r15 = false;
        int r16 = 0;
        int r17 = 0;
        int r18 = 0;
        long r19 = 0;
    L7:
        if (r14 >= r12) goto L37;
        View r110 = getChildAt(r14);
        int r111 = r3;
        if (r110.getVisibility() == 8) goto L36;
        boolean r20 = r110 instanceof ActionMenuItemView;
        int r112 = r16 + 1;
        if (r20 == false) goto L14;
        int r21 = this.l;
        ?? r113 = 0;
        r110.setPadding(r21, 0, r21, 0);
    L15:
        LayoutParams r22 = (LayoutParams) r110.getLayoutParams();
        r22.f = r113;
        r22.c = r113;
        r22.b = r113;
        r22.d = r113;
        ((LinearLayout.LayoutParams) r22).leftMargin = r113;
        ((LinearLayout.LayoutParams) r22).rightMargin = r113;
        if (r20 == true) goto L18;
    L20:
        boolean r23 = false;
    L21:
        r22.e = r23;
        if (r22.a == false) goto L24;
        int r24 = 1;
    L25:
        int r25 = l(r110, r11, r24, r6, r5);
        r17 = Math.max(r17, r25);
        if (r22.d == false) goto L29;
        r18 = r18 + 1;
    L29:
        if (r22.a == false) goto L31;
        r15 = true;
    L31:
        r9 = r9 - r25;
        r13 = Math.max(r13, r110.getMeasuredHeight());
        if (r25 != 1) goto L35;
        r19 = r19 | ((long) (1 << r14));
        r13 = r13;
    L35:
        r16 = r112;
        goto L36
    L24:
        r24 = r9;
        goto L25
    L18:
        if (((ActionMenuItemView) r110).b() == false) goto L20;
        r23 = true;
        goto L21
    L14:
        r113 = 0;
    L36:
        r14 = r14 + 1;
        r3 = r111;
        goto L7
    L37:
        int r114 = r3;
        if (r15 == false) goto L41;
        if (r16 != 2) goto L41;
        boolean r26 = true;
    L42:
        boolean r27 = false;
    L43:
        if (r18 <= 0) goto L77;
        if (r9 <= 0) goto L77;
        int r28 = 0;
        int r115 = 0;
        int r116 = Integer.MAX_VALUE;
        long r29 = 0;
    L46:
        if (r115 >= r12) goto L56;
        boolean r210 = r27;
        LayoutParams r32 = (LayoutParams) getChildAt(r115).getLayoutParams();
        int r211 = r13;
        if (r32.d == false) goto L55;
        int r33 = r32.b;
        if (r33 >= r116) goto L53;
        r29 = 1 << r115;
        r116 = r33;
        r28 = 1;
        goto L55
    L53:
        if (r33 != r116) goto L55;
        r28 = r28 + 1;
        r29 = r29 | (1 << r115);
    L55:
        r115 = r115 + 1;
        r13 = r211;
        r27 = r210;
        goto L46
    L56:
        boolean r212 = r27;
        int r213 = r13;
        r19 = r19 | r29;
        if (r28 > r9) goto L79;
        int r117 = r116 + 1;
        int r34 = 0;
    L60:
        if (r34 >= r12) goto L76;
        View r35 = getChildAt(r34);
        LayoutParams r118 = (LayoutParams) r35.getLayoutParams();
        int r214 = r7;
        int r119 = r1;
        long r36 = 1 << r34;
        if ((r29 & r36) == 0) goto L64;
        if (r26 == false) goto L74;
        if (r118.e == false) goto L74;
        if (r9 != 1) goto L74;
        int r37 = this.l;
        r35.setPadding(r37 + r11, 0, r37, 0);
    L74:
        r118.b++;
        r118.f = true;
        r9 = r9 - 1;
    L75:
        r34 = r34 + 1;
        r1 = r119;
        r7 = r214;
        r26 = r26;
        goto L60
    L64:
        if (r118.b != r117) goto L66;
        r19 = r19 | r36;
    L66:
        r26 = r26;
        goto L75
    L76:
        r13 = r213;
        r27 = true;
    L79:
        if (r15 == true) goto L82;
        if (r16 != 1) goto L82;
        boolean r38 = true;
    L83:
        if (r9 > 0) goto L85;
    L132:
        boolean r39 = r212;
    L134:
        if (r39 == false) goto L142;
        int r40 = 0;
    L136:
        if (r40 >= r12) goto L142;
        View r41 = getChildAt(r40);
        LayoutParams r42 = (LayoutParams) r41.getLayoutParams();
        if (r42.f == false) goto L141;
        r41.measure(View.MeasureSpec.makeMeasureSpec((r42.b * r11) + r42.c, 1073741824), r6);
    L141:
        r40 = r40 + 1;
    L142:
        if (r1 == 1073741824) goto L144;
        int r43 = r213;
    L145:
        setMeasuredDimension(r7, r43);
        return;
    L144:
        r43 = r114;
        goto L145
    L85:
        if (r19 == 0) goto L132;
        if (r9 < (r16 - 1)) goto L90;
        if (r38 == true) goto L90;
        if (r17 <= 1) goto L132;
    L90:
        float r44 = Long.bitCount(r19);
        if (r38 == true) goto L104;
        if ((r19 & 1) != 0) goto L95;
    L97:
        int r45 = r12 - 1;
        if ((r19 & ((long) (1 << r45))) == 0) goto L104;
        if (((LayoutParams) getChildAt(r45).getLayoutParams()).e == true) goto L104;
        r44 = r44 - 0.5f;
        goto L104
    L95:
        if (((LayoutParams) getChildAt(0).getLayoutParams()).e == true) goto L97;
        r44 = r44 - 0.5f;
    L104:
        if (r44 <= 0.0f) goto L106;
        int r46 = (int) ((r9 * r11) / r44);
    L107:
        r39 = r212;
        int r47 = 0;
    L108:
        if (r47 >= r12) goto L134;
        if ((r19 & ((long) (1 << r47))) == 0) goto L131;
        View r48 = getChildAt(r47);
        LayoutParams r49 = (LayoutParams) r48.getLayoutParams();
        if ((r48 instanceof ActionMenuItemView) == false) goto L122;
        r49.c = r46;
        r49.f = true;
        if (r47 != 0) goto L124;
        if (r49.e == true) goto L124;
        ((LinearLayout.LayoutParams) r49).leftMargin = (-r46) / 2;
    L124:
        r39 = true;
        goto L131
    L122:
        if (r49.a == false) goto L126;
        r49.c = r46;
        r49.f = true;
        ((LinearLayout.LayoutParams) r49).rightMargin = (-r46) / 2;
        goto L124
    L126:
        if (r47 == 0) goto L129;
        ((LinearLayout.LayoutParams) r49).leftMargin = r46 / 2;
    L129:
        if (r47 == (r12 - 1)) goto L131;
        ((LinearLayout.LayoutParams) r49).rightMargin = r46 / 2;
    L131:
        r47 = r47 + 1;
        goto L108
    L106:
        r46 = 0;
    L82:
        r38 = false;
    L77:
        r212 = r27;
        r213 = r13;
    L41:
        r26 = false;
        goto L42
    }

    @Override // androidx.appcompat.view.menu.f.b
    @RestrictTo
    public boolean a(androidx.appcompat.view.menu.h r3) {
        return this.a.performItemAction(r3, 0);
    }

    public void b() {
        ActionMenuPresenter r0 = this.f;
        if (r0 == null) goto L6;
        r0.r();
        return;
    }

    protected LayoutParams c() {
        LayoutParams r0 = new LayoutParams(-2, -2);
        ((LinearLayout.LayoutParams) r0).gravity = 16;
        return r0;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams r1) {
        return r1 instanceof LayoutParams;
    }

    public LayoutParams d(AttributeSet r3) {
        return new LayoutParams(getContext(), r3);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent r1) {
        return false;
    }

    protected LayoutParams e(ViewGroup.LayoutParams r2) {
        if (r2 == null) goto L12;
        if ((r2 instanceof LayoutParams) == false) goto L6;
        LayoutParams r0 = new LayoutParams((LayoutParams) r2);
    L8:
        if (((LinearLayout.LayoutParams) r0).gravity > 0) goto L10;
        ((LinearLayout.LayoutParams) r0).gravity = 16;
    L10:
        return r0;
    L6:
        r0 = new LayoutParams(r2);
        goto L8
    L12:
        return c();
    }

    @RestrictTo
    public LayoutParams f() {
        LayoutParams r0 = c();
        r0.a = true;
        return r0;
    }

    @RestrictTo
    protected boolean g(int r5) {
        boolean r0 = false;
        if (r5 != 0) goto L5;
        return false;
    L5:
        KeyEvent.Callback r1 = getChildAt(r5 - 1);
        KeyEvent.Callback r2 = getChildAt(r5);
        if (r5 < getChildCount()) goto L8;
    L10:
        if (r5 > 0) goto L12;
        return r0;
    L12:
        if ((r2 instanceof a) == true) goto L14;
        return r0;
    L14:
        return r0 | ((a) r2).c();
    L8:
        if ((r1 instanceof a) == false) goto L10;
        r0 = false | ((a) r1).a();
        goto L10
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    protected /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return c();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    protected /* bridge */ /* synthetic */ LinearLayoutCompat.LayoutParams generateDefaultLayoutParams() {
        return c();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet r1) {
        return d(r1);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    protected /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r1) {
        return e(r1);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public /* bridge */ /* synthetic */ LinearLayoutCompat.LayoutParams generateLayoutParams(AttributeSet r1) {
        return d(r1);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    protected /* bridge */ /* synthetic */ LinearLayoutCompat.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r1) {
        return e(r1);
    }

    public Menu getMenu() {
        if (this.a != null) goto L10;
        Context r0 = getContext();
        androidx.appcompat.view.menu.f r1 = new androidx.appcompat.view.menu.f(r0);
        this.a = r1;
        r1.setCallback(new c(this));
        ActionMenuPresenter r2 = new ActionMenuPresenter(r0);
        this.f = r2;
        r2.C(true);
        ActionMenuPresenter r3 = this.f;
        androidx.appcompat.view.menu.l.a r4 = this.g;
        if (r4 != null) goto L8;
        r4 = new b();
    L8:
        r3.setCallback(r4);
        this.a.addMenuPresenter(this.f, this.b);
        this.f.A(this);
    L10:
        return this.a;
    }

    @Nullable
    public Drawable getOverflowIcon() {
        getMenu();
        return this.f.t();
    }

    public int getPopupTheme() {
        return this.c;
    }

    @RestrictTo
    public int getWindowAnimations() {
        return 0;
    }

    public boolean h() {
        ActionMenuPresenter r0 = this.f;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.u() == false) goto L7;
        return true;
    }

    @RestrictTo
    public boolean i() {
        ActionMenuPresenter r0 = this.f;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.w() == false) goto L7;
        return true;
    }

    @Override // androidx.appcompat.view.menu.m
    @RestrictTo
    public void initialize(androidx.appcompat.view.menu.f r1) {
        this.a = r1;
    }

    public boolean j() {
        ActionMenuPresenter r0 = this.f;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.x() == false) goto L7;
        return true;
    }

    @RestrictTo
    public boolean k() {
        return this.d;
    }

    @RestrictTo
    public androidx.appcompat.view.menu.f n() {
        return this.a;
    }

    @RestrictTo
    public void o(androidx.appcompat.view.menu.l.a r1, androidx.appcompat.view.menu.f.a r2) {
        this.g = r1;
        this.h = r2;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration r2) {
        super.onConfigurationChanged(r2);
        ActionMenuPresenter r3 = this.f;
        if (r3 == null) goto L8;
        r3.updateMenuView(false);
        if (this.f.x() == false) goto L9;
        this.f.u();
        this.f.D();
        return;
    L9:
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r18, int r19, int r20, int r21, int r22) {
        if (this.i == true) goto L6;
        super.onLayout(r18, r19, r20, r21, r22);
        return;
    L6:
        int r1 = getChildCount();
        int r2 = (r22 - r20) / 2;
        int r3 = getDividerWidth();
        int r4 = r21 - r19;
        int r5 = (r4 - getPaddingRight()) - getPaddingLeft();
        boolean r6 = p2.b(this);
        int r8 = 0;
        int r9 = 0;
        int r10 = 0;
    L8:
        if (r8 >= r1) goto L24;
        View r13 = getChildAt(r8);
        if (r13.getVisibility() == 8) goto L23;
        LayoutParams r11 = (LayoutParams) r13.getLayoutParams();
        if (r11.a == false) goto L22;
        int r12 = r13.getMeasuredWidth();
        if (g(r8) == false) goto L17;
        r12 = r12 + r3;
    L17:
        int r14 = r13.getMeasuredHeight();
        if (r6 == false) goto L20;
        int r15 = getPaddingLeft() + ((LinearLayout.LayoutParams) r11).leftMargin;
        int r16 = r15 + r12;
    L21:
        int r7 = r2 - (r14 / 2);
        r13.layout(r15, r7, r16, r14 + r7);
        r5 = r5 - r12;
        r9 = 1;
        goto L23
    L20:
        r16 = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) r11).rightMargin;
        r15 = r16 - r12;
        goto L21
    L22:
        r5 = r5 - ((r13.getMeasuredWidth() + ((LinearLayout.LayoutParams) r11).leftMargin) + ((LinearLayout.LayoutParams) r11).rightMargin);
        g(r8);
        r10 = r10 + 1;
    L23:
        r8 = r8 + 1;
        goto L8
    L24:
        if (r1 != 1) goto L28;
        if (r9 != 0) goto L28;
        View r17 = getChildAt(0);
        int r23 = r17.getMeasuredWidth();
        int r24 = r17.getMeasuredHeight();
        int r25 = (r4 / 2) - (r23 / 2);
        int r26 = r2 - (r24 / 2);
        r17.layout(r25, r26, r23 + r25, r24 + r26);
        return;
    L28:
        int r110 = r10 - (r9 ^ 1);
        if (r110 <= 0) goto L31;
        int r27 = r5 / r110;
    L32:
        int r28 = Math.max(0, r27);
        if (r6 == false) goto L43;
        int r29 = getWidth() - getPaddingRight();
        int r30 = 0;
    L35:
        if (r30 >= r1) goto L52;
        View r31 = getChildAt(r30);
        LayoutParams r32 = (LayoutParams) r31.getLayoutParams();
        if (r31.getVisibility() == 8) goto L42;
        if (r32.a == true) goto L42;
        int r33 = r29 - ((LinearLayout.LayoutParams) r32).rightMargin;
        int r34 = r31.getMeasuredWidth();
        int r35 = r31.getMeasuredHeight();
        int r111 = r2 - (r35 / 2);
        r31.layout(r33 - r34, r111, r33, r35 + r111);
        r29 = r33 - ((r34 + ((LinearLayout.LayoutParams) r32).leftMargin) + r28);
    L42:
        r30 = r30 + 1;
        goto L35
    L52:
        return;
    L43:
        int r36 = getPaddingLeft();
        int r37 = 0;
    L44:
        if (r37 >= r1) goto L65;
        View r38 = getChildAt(r37);
        LayoutParams r39 = (LayoutParams) r38.getLayoutParams();
        if (r38.getVisibility() == 8) goto L51;
        if (r39.a == true) goto L51;
        int r40 = r36 + ((LinearLayout.LayoutParams) r39).leftMargin;
        int r41 = r38.getMeasuredWidth();
        int r42 = r38.getMeasuredHeight();
        int r112 = r2 - (r42 / 2);
        r38.layout(r40, r112, r40 + r41, r42 + r112);
        r36 = r40 + ((r41 + ((LinearLayout.LayoutParams) r39).rightMargin) + r28);
    L51:
        r37 = r37 + 1;
        goto L44
    L65:
        return;
    L31:
        r27 = 0;
        goto L32
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    protected void onMeasure(int r6, int r7) {
        boolean r0 = this.i;
        if (View.MeasureSpec.getMode(r6) != 1073741824) goto L5;
        boolean r1 = true;
    L6:
        this.i = r1;
        if (r0 == r1) goto L9;
        this.j = 0;
    L9:
        int r2 = View.MeasureSpec.getSize(r6);
        if (this.i == false) goto L16;
        androidx.appcompat.view.menu.f r3 = this.a;
        if (r3 == null) goto L16;
        if (r2 == this.j) goto L16;
        this.j = r2;
        r3.onItemsChanged(true);
    L16:
        int r4 = getChildCount();
        if (this.i == false) goto L20;
        if (r4 <= 0) goto L20;
        m(r6, r7);
        return;
    L20:
        int r5 = 0;
    L21:
        if (r5 >= r4) goto L23;
        LayoutParams r8 = (LayoutParams) getChildAt(r5).getLayoutParams();
        ((LinearLayout.LayoutParams) r8).rightMargin = 0;
        ((LinearLayout.LayoutParams) r8).leftMargin = 0;
        r5 = r5 + 1;
        goto L21
    L23:
        super.onMeasure(r6, r7);
        return;
    L5:
        r1 = false;
        goto L6
    }

    public boolean p() {
        ActionMenuPresenter r0 = this.f;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.D() == false) goto L7;
        return true;
    }

    @RestrictTo
    public void setExpandedActionViewsExclusive(boolean r2) {
        this.f.z(r2);
    }

    public void setOnMenuItemClickListener(d r1) {
        this.m = r1;
    }

    public void setOverflowIcon(@Nullable Drawable r2) {
        getMenu();
        this.f.B(r2);
    }

    @RestrictTo
    public void setOverflowReserved(boolean r1) {
        this.d = r1;
    }

    public void setPopupTheme(@StyleRes int r3) {
        if (this.c == r3) goto L9;
        this.c = r3;
        if (r3 != 0) goto L7;
        this.b = getContext();
        return;
    L7:
        this.b = new ContextThemeWrapper(getContext(), r3);
        return;
    }

    @RestrictTo
    public void setPresenter(ActionMenuPresenter r1) {
        this.f = r1;
        r1.A(this);
    }
}
