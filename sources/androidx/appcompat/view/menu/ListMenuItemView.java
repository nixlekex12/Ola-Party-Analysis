package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.h2;
import androidx.core.view.ViewCompat;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class ListMenuItemView extends LinearLayout implements m.a, AbsListView.SelectionBoundsAdjuster {
    private h a;
    private ImageView b;
    private RadioButton c;
    private TextView d;
    private CheckBox f;
    private TextView g;
    private ImageView h;
    private ImageView i;
    private LinearLayout j;
    private Drawable k;
    private int l;
    private Context m;
    private boolean n;
    private Drawable o;
    private boolean p;
    private LayoutInflater q;
    private boolean r;

    public ListMenuItemView(Context r2, AttributeSet r3) {
        this(r2, r3, R.attr.listMenuViewStyle);
    }

    public ListMenuItemView(Context r4, AttributeSet r5, int r6) {
        super(r4, r5);
        h2 r7 = h2.v(getContext(), r5, new int[]{android.R.attr.windowAnimationStyle, android.R.attr.itemTextAppearance, android.R.attr.horizontalDivider, android.R.attr.verticalDivider, android.R.attr.headerBackground, android.R.attr.itemBackground, android.R.attr.itemIconDisabledAlpha, R.attr.preserveIconSpacing, R.attr.subMenuArrow}, r6, 0);
        this.k = r7.g(5);
        this.l = r7.n(1, -1);
        this.n = r7.a(7, false);
        this.m = r4;
        this.o = r7.g(8);
        TypedArray r8 = r4.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.p = r8.hasValue(0);
        r7.w();
        r8.recycle();
    }

    private void a(View r2) {
        b(r2, -1);
    }

    private void b(View r2, int r3) {
        LinearLayout r0 = this.j;
        if (r0 == null) goto L5;
        r0.addView(r2, r3);
        return;
    L5:
        addView(r2, r3);
    }

    private void c() {
        CheckBox r0 = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, this, false);
        this.f = r0;
        a(r0);
    }

    private void d() {
        ImageView r0 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, this, false);
        this.b = r0;
        b(r0, 0);
    }

    private void e() {
        RadioButton r0 = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, this, false);
        this.c = r0;
        a(r0);
    }

    private LayoutInflater getInflater() {
        if (this.q != null) goto L6;
        this.q = LayoutInflater.from(getContext());
    L6:
        return this.q;
    }

    private void setSubMenuArrowVisible(boolean r2) {
        ImageView r0 = this.h;
        if (r0 == null) goto L9;
        if (r2 == false) goto L6;
        int r3 = 0;
    L7:
        r0.setVisibility(r3);
        return;
    L6:
        r3 = 8;
        goto L7
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect r5) {
        ImageView r0 = this.i;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getVisibility() != 0) goto L9;
        LinearLayout.LayoutParams r1 = (LinearLayout.LayoutParams) this.i.getLayoutParams();
        r5.top += (this.i.getHeight() + r1.topMargin) + r1.bottomMargin;
        return;
    }

    public void f(boolean r2, char r3) {
        if (r2 == true) goto L4;
    L6:
        int r4 = 8;
    L7:
        if (r4 != 0) goto L10;
        this.g.setText(this.a.h());
    L10:
        if (this.g.getVisibility() == r4) goto L13;
        this.g.setVisibility(r4);
        return;
    L13:
        return;
    L4:
        if (this.a.A() == false) goto L6;
        r4 = 0;
        goto L7
    }

    @Override // androidx.appcompat.view.menu.m.a
    public h getItemData() {
        return this.a;
    }

    @Override // androidx.appcompat.view.menu.m.a
    public void initialize(h r2, int r3) {
        this.a = r2;
        if (r2.isVisible() == false) goto L5;
        int r4 = 0;
    L6:
        setVisibility(r4);
        setTitle(r2.i(this));
        setCheckable(r2.isCheckable());
        f(r2.A(), r2.g());
        setIcon(r2.getIcon());
        setEnabled(r2.isEnabled());
        setSubMenuArrowVisible(r2.hasSubMenu());
        setContentDescription(r2.getContentDescription());
        return;
    L5:
        r4 = 8;
        goto L6
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        ViewCompat.C0(this, this.k);
        TextView r0 = (TextView) findViewById(R.id.title);
        this.d = r0;
        int r1 = this.l;
        if (r1 == (-1)) goto L5;
        r0.setTextAppearance(this.m, r1);
    L5:
        this.g = (TextView) findViewById(R.id.shortcut);
        ImageView r2 = (ImageView) findViewById(R.id.submenuarrow);
        this.h = r2;
        if (r2 == null) goto L8;
        r2.setImageDrawable(this.o);
    L8:
        this.i = (ImageView) findViewById(R.id.group_divider);
        this.j = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int r4, int r5) {
        if (this.b != null) goto L5;
    L11:
        super.onMeasure(r4, r5);
        return;
    L5:
        if (this.n == false) goto L11;
        ViewGroup.LayoutParams r0 = getLayoutParams();
        LinearLayout.LayoutParams r1 = (LinearLayout.LayoutParams) this.b.getLayoutParams();
        int r2 = r0.height;
        if (r2 <= 0) goto L11;
        if (r1.width > 0) goto L11;
        r1.width = r2;
        goto L11
    }

    @Override // androidx.appcompat.view.menu.m.a
    public boolean prefersCondensedTitle() {
        return false;
    }

    public void setCheckable(boolean r4) {
        if (r4 == true) goto L9;
        if (this.c != null) goto L9;
        if (this.f != null) goto L9;
        return;
    L9:
        if (this.a.m() == false) goto L15;
        if (this.c != null) goto L13;
        e();
    L13:
        CompoundButton r0 = this.c;
        View r1 = this.f;
    L19:
        if (r4 == false) goto L27;
        r0.setChecked(this.a.isChecked());
        if (r0.getVisibility() == 0) goto L23;
        r0.setVisibility(0);
    L23:
        if (r1 != null) goto L25;
        return;
    L25:
        if (r1.getVisibility() == 8) goto L35;
        r1.setVisibility(8);
        return;
    L35:
        return;
    L27:
        CheckBox r5 = this.f;
        if (r5 == null) goto L30;
        r5.setVisibility(8);
    L30:
        RadioButton r6 = this.c;
        if (r6 == null) goto L37;
        r6.setVisibility(8);
        return;
    L37:
        return;
    L15:
        if (this.f != null) goto L17;
        c();
    L17:
        r0 = this.f;
        r1 = this.c;
        goto L19
    }

    public void setChecked(boolean r2) {
        if (this.a.m() == false) goto L9;
        if (this.c != null) goto L7;
        e();
    L7:
        CompoundButton r0 = this.c;
    L12:
        r0.setChecked(r2);
        return;
    L9:
        if (this.f != null) goto L11;
        c();
    L11:
        r0 = this.f;
        goto L12
    }

    public void setForceShowIcon(boolean r1) {
        this.r = r1;
        this.n = r1;
    }

    public void setGroupDividerEnabled(boolean r3) {
        ImageView r0 = this.i;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.p == true) goto L8;
        if (r3 == false) goto L8;
        int r4 = 0;
    L9:
        r0.setVisibility(r4);
        return;
    L8:
        r4 = 8;
        goto L9
    }

    public void setIcon(Drawable r5) {
        if (this.a.z() == false) goto L5;
    L8:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L11;
    L13:
        ImageView r2 = this.b;
        if (r2 != null) goto L19;
        if (r5 != null) goto L19;
        if (this.n == true) goto L19;
        return;
    L19:
        if (r2 != null) goto L21;
        d();
    L21:
        if (r5 == null) goto L23;
    L26:
        ImageView r3 = this.b;
        if (r0 == true) goto L30;
        r5 = null;
    L30:
        r3.setImageDrawable(r5);
        if (this.b.getVisibility() == 0) goto L35;
        this.b.setVisibility(0);
        return;
    L35:
        return;
    L23:
        if (this.n == true) goto L26;
        this.b.setVisibility(8);
        return;
    L11:
        if (this.n == true) goto L13;
        return;
    L5:
        if (this.r == true) goto L8;
        r0 = false;
        goto L9
    }

    public void setTitle(CharSequence r2) {
        if (r2 == null) goto L6;
        this.d.setText(r2);
        if (this.d.getVisibility() == 0) goto L11;
        TextView r3 = this.d;
        int r0 = 0;
    L9:
        r3.setVisibility(r0);
        return;
    L11:
        return;
    L6:
        r0 = 8;
        if (this.d.getVisibility() == 8) goto L12;
        r3 = this.d;
        goto L9
    }
}
