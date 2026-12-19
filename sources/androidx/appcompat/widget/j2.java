package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.core.view.e3;
import androidx.core.view.g3;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class j2 implements j1 {
    Toolbar a;
    private int b;
    private View c;
    private View d;
    private Drawable e;
    private Drawable f;
    private Drawable g;
    private boolean h;
    CharSequence i;
    private CharSequence j;
    private CharSequence k;
    Window.Callback l;
    boolean m;
    private ActionMenuPresenter n;
    private int o;
    private int p;
    private Drawable q;

    class a implements View.OnClickListener {
        final androidx.appcompat.view.menu.a a;
        final /* synthetic */ j2 b;

        a(j2 r9) {
            this.b = r9;
            this.a = new androidx.appcompat.view.menu.a(r9.a.getContext(), 0, R.id.home, 0, 0, r9.i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            j2 r4 = this.b;
            Window.Callback r0 = r4.l;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r4.m == false) goto L9;
            r0.onMenuItemSelected(0, this.a);
            return;
        }
    }

    class b extends g3 {
        private boolean a;
        final /* synthetic */ int b;
        final /* synthetic */ j2 c;

        b(j2 r1, int r2) {
            this.c = r1;
            this.b = r2;
        }

        @Override // androidx.core.view.g3, androidx.core.view.f3
        public void a(View r1) {
            this.a = true;
        }

        @Override // androidx.core.view.f3
        public void b(View r2) {
            if (this.a == true) goto L6;
            this.c.a.setVisibility(this.b);
            return;
        }

        @Override // androidx.core.view.g3, androidx.core.view.f3
        public void c(View r2) {
            this.c.a.setVisibility(0);
        }
    }

    public j2(Toolbar r3, boolean r4) {
        this(r3, r4, com.live.party.R.string.abc_action_bar_up_description, com.live.party.R.drawable.abc_ic_ab_back_material);
    }

    public j2(Toolbar r4, boolean r5, int r6, int r7) {
        this.a = r4;
        this.i = r4.getTitle();
        this.j = r4.getSubtitle();
        if (this.i == null) goto L5;
        boolean r8 = true;
    L6:
        this.h = r8;
        this.g = r4.getNavigationIcon();
        h2 r9 = h2.v(r4.getContext(), null, new int[]{com.live.party.R.attr.background, com.live.party.R.attr.backgroundSplit, com.live.party.R.attr.backgroundStacked, com.live.party.R.attr.contentInsetEnd, com.live.party.R.attr.contentInsetEndWithActions, com.live.party.R.attr.contentInsetLeft, com.live.party.R.attr.contentInsetRight, com.live.party.R.attr.contentInsetStart, com.live.party.R.attr.contentInsetStartWithNavigation, com.live.party.R.attr.customNavigationLayout, com.live.party.R.attr.displayOptions, com.live.party.R.attr.divider, com.live.party.R.attr.elevation, com.live.party.R.attr.height, com.live.party.R.attr.hideOnContentScroll, com.live.party.R.attr.homeAsUpIndicator, com.live.party.R.attr.homeLayout, com.live.party.R.attr.icon, com.live.party.R.attr.indeterminateProgressStyle, com.live.party.R.attr.itemPadding, com.live.party.R.attr.logo, com.live.party.R.attr.navigationMode, com.live.party.R.attr.popupTheme, com.live.party.R.attr.progressBarPadding, com.live.party.R.attr.progressBarStyle, com.live.party.R.attr.subtitle, com.live.party.R.attr.subtitleTextStyle, com.live.party.R.attr.title, com.live.party.R.attr.titleTextStyle}, com.live.party.R.attr.actionBarStyle, 0);
        this.q = r9.g(15);
        if (r5 == false) goto L44;
        CharSequence r10 = r9.p(27);
        if (TextUtils.isEmpty(r10) == true) goto L11;
        setTitle(r10);
    L11:
        CharSequence r11 = r9.p(25);
        if (TextUtils.isEmpty(r11) == true) goto L14;
        D(r11);
    L14:
        Drawable r12 = r9.g(20);
        if (r12 == null) goto L17;
        A(r12);
    L17:
        Drawable r13 = r9.g(17);
        if (r13 == null) goto L21;
        setIcon(r13);
    L21:
        if (this.g != null) goto L25;
        Drawable r14 = this.q;
        if (r14 == null) goto L25;
        p(r14);
    L25:
        i(r9.k(10, 0));
        int r15 = r9.n(9, 0);
        if (r15 == 0) goto L28;
        y(LayoutInflater.from(this.a.getContext()).inflate(r15, this.a, false));
        i(this.b | 16);
    L28:
        int r16 = r9.m(13, 0);
        if (r16 <= 0) goto L31;
        ViewGroup.LayoutParams r17 = this.a.getLayoutParams();
        r17.height = r16;
        this.a.setLayoutParams(r17);
    L31:
        int r18 = r9.e(7, -1);
        int r19 = r9.e(3, -1);
        if (r18 >= 0) goto L34;
        if (r19 >= 0) goto L34;
    L35:
        int r20 = r9.n(28, 0);
        if (r20 == 0) goto L38;
        Toolbar r21 = this.a;
        r21.setTitleTextAppearance(r21.getContext(), r20);
    L38:
        int r22 = r9.n(26, 0);
        if (r22 == 0) goto L41;
        Toolbar r23 = this.a;
        r23.setSubtitleTextAppearance(r23.getContext(), r22);
    L41:
        int r24 = r9.n(22, 0);
        if (r24 == 0) goto L45;
        this.a.setPopupTheme(r24);
    L45:
        r9.w();
        z(r6);
        this.k = this.a.getNavigationContentDescription();
        this.a.setNavigationOnClickListener(new a(this));
        return;
    L34:
        this.a.setContentInsetsRelative(Math.max(r18, 0), Math.max(r19, 0));
        goto L35
    L44:
        this.b = x();
        goto L45
    L5:
        r8 = false;
        goto L6
    }

    private void E(CharSequence r2) {
        this.i = r2;
        if ((this.b & 8) == 0) goto L8;
        this.a.setTitle(r2);
        if (this.h == false) goto L9;
        ViewCompat.A0(this.a.getRootView(), r2);
        return;
    L9:
        return;
    }

    private void F() {
        if ((this.b & 4) != 0) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(this.k) == false) goto L7;
        this.a.setNavigationContentDescription(this.p);
        return;
    L7:
        this.a.setNavigationContentDescription(this.k);
    }

    private void G() {
        if ((this.b & 4) == 0) goto L8;
        Toolbar r0 = this.a;
        Drawable r1 = this.g;
        if (r1 != null) goto L9;
        r1 = this.q;
    L9:
        r0.setNavigationIcon(r1);
        return;
    L8:
        r0 = this.a;
        r1 = null;
        goto L9
    }

    private void H() {
        int r0 = this.b;
        if ((r0 & 2) != 0) goto L5;
        Drawable r1 = null;
    L11:
        this.a.setLogo(r1);
        return;
    L5:
        if ((r0 & 1) == 0) goto L9;
        r1 = this.f;
        if (r1 != null) goto L11;
    L9:
        r1 = this.e;
        goto L11
    }

    private int x() {
        if (this.a.getNavigationIcon() == null) goto L5;
        this.q = this.a.getNavigationIcon();
        return 15;
    L5:
        return 11;
    }

    public void A(Drawable r1) {
        this.f = r1;
        H();
    }

    public void B(int r2) {
        if (r2 != 0) goto L4;
        String r3 = null;
    L5:
        C(r3);
        return;
    L4:
        r3 = getContext().getString(r2);
        goto L5
    }

    public void C(CharSequence r1) {
        this.k = r1;
        F();
    }

    public void D(CharSequence r2) {
        this.j = r2;
        if ((this.b & 8) == 0) goto L6;
        this.a.setSubtitle(r2);
        return;
    }

    @Override // androidx.appcompat.widget.j1
    public boolean a() {
        return this.a.canShowOverflowMenu();
    }

    @Override // androidx.appcompat.widget.j1
    public boolean b() {
        return this.a.showOverflowMenu();
    }

    @Override // androidx.appcompat.widget.j1
    public boolean c() {
        return this.a.isOverflowMenuShowing();
    }

    @Override // androidx.appcompat.widget.j1
    public void collapseActionView() {
        this.a.collapseActionView();
    }

    @Override // androidx.appcompat.widget.j1
    public boolean d() {
        return this.a.hideOverflowMenu();
    }

    @Override // androidx.appcompat.widget.j1
    public void e(Menu r3, androidx.appcompat.view.menu.l.a r4) {
        if (this.n != null) goto L5;
        ActionMenuPresenter r0 = new ActionMenuPresenter(this.a.getContext());
        this.n = r0;
        r0.i(com.live.party.R.id.action_menu_presenter);
    L5:
        this.n.setCallback(r4);
        this.a.setMenu((androidx.appcompat.view.menu.f) r3, this.n);
    }

    @Override // androidx.appcompat.widget.j1
    public void f() {
        this.m = true;
    }

    @Override // androidx.appcompat.widget.j1
    public boolean g() {
        return this.a.isOverflowMenuShowPending();
    }

    @Override // androidx.appcompat.widget.j1
    public Context getContext() {
        return this.a.getContext();
    }

    @Override // androidx.appcompat.widget.j1
    public CharSequence getTitle() {
        return this.a.getTitle();
    }

    @Override // androidx.appcompat.widget.j1
    public boolean h() {
        return this.a.hasExpandedActionView();
    }

    @Override // androidx.appcompat.widget.j1
    public void i(int r4) {
        int r0 = this.b ^ r4;
        this.b = r4;
        if (r0 != 0) goto L5;
        return;
    L5:
        if ((r0 & 4) == 0) goto L11;
        if ((r4 & 4) == 0) goto L9;
        F();
    L9:
        G();
    L11:
        if ((r0 & 3) == 0) goto L14;
        H();
    L14:
        if ((r0 & 8) == 0) goto L21;
        if ((r4 & 8) == 0) goto L18;
        this.a.setTitle(this.i);
        Toolbar r1 = this.a;
        CharSequence r2 = this.j;
    L19:
        r1.setSubtitle(r2);
        goto L21
    L18:
        r2 = null;
        this.a.setTitle(null);
        r1 = this.a;
    L21:
        if ((r0 & 16) == 0) goto L30;
        View r3 = this.d;
        if (r3 != null) goto L25;
        return;
    L25:
        if ((r4 & 16) == 0) goto L27;
        this.a.addView(r3);
        return;
    L27:
        this.a.removeView(r3);
        return;
    }

    @Override // androidx.appcompat.widget.j1
    public int j() {
        return this.o;
    }

    @Override // androidx.appcompat.widget.j1
    public void k() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.j1
    public void l(boolean r2) {
        this.a.setCollapsible(r2);
    }

    @Override // androidx.appcompat.widget.j1
    public void m() {
        this.a.dismissPopupMenus();
    }

    @Override // androidx.appcompat.widget.j1
    public int n() {
        return this.b;
    }

    @Override // androidx.appcompat.widget.j1
    public void o() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.j1
    public void p(Drawable r1) {
        this.g = r1;
        G();
    }

    @Override // androidx.appcompat.widget.j1
    public Menu q() {
        return this.a.getMenu();
    }

    @Override // androidx.appcompat.widget.j1
    public e3 r(int r3, long r4) {
        e3 r0 = ViewCompat.e(this.a);
        if (r3 != 0) goto L5;
        float r1 = 1.0f;
    L7:
        return r0.b(r1).i(r4).k(new b(this, r3));
    L5:
        r1 = 0.0f;
        goto L7
    }

    @Override // androidx.appcompat.widget.j1
    public ViewGroup s() {
        return this.a;
    }

    @Override // androidx.appcompat.widget.j1
    public void setBackgroundDrawable(Drawable r2) {
        ViewCompat.C0(this.a, r2);
    }

    @Override // androidx.appcompat.widget.j1
    public void setIcon(int r2) {
        if (r2 == 0) goto L4;
        Drawable r3 = androidx.appcompat.content.res.a.b(getContext(), r2);
    L5:
        setIcon(r3);
        return;
    L4:
        r3 = null;
        goto L5
    }

    @Override // androidx.appcompat.widget.j1
    public void setIcon(Drawable r1) {
        this.e = r1;
        H();
    }

    @Override // androidx.appcompat.widget.j1
    public void setTitle(CharSequence r2) {
        this.h = true;
        E(r2);
    }

    @Override // androidx.appcompat.widget.j1
    public void setVisibility(int r2) {
        this.a.setVisibility(r2);
    }

    @Override // androidx.appcompat.widget.j1
    public void setWindowCallback(Window.Callback r1) {
        this.l = r1;
    }

    @Override // androidx.appcompat.widget.j1
    public void setWindowTitle(CharSequence r2) {
        if (this.h == true) goto L6;
        E(r2);
        return;
    }

    @Override // androidx.appcompat.widget.j1
    public void t(boolean r1) {
    }

    @Override // androidx.appcompat.widget.j1
    public void u(a2 r3) {
        View r0 = this.c;
        if (r0 == null) goto L7;
        ViewParent r1 = r0.getParent();
        Toolbar r2 = this.a;
        if (r1 != r2) goto L7;
        r2.removeView(this.c);
    L7:
        this.c = r3;
        if (r3 != null) goto L10;
        return;
    L10:
        if (this.o != 2) goto L14;
        this.a.addView(r3, 0);
        Toolbar.LayoutParams r4 = (Toolbar.LayoutParams) this.c.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) r4).width = -2;
        ((ViewGroup.MarginLayoutParams) r4).height = -2;
        r4.a = 8388691;
        r3.setAllowCollapse(true);
        return;
    }

    @Override // androidx.appcompat.widget.j1
    public void v(int r2) {
        if (r2 == 0) goto L4;
        Drawable r3 = androidx.appcompat.content.res.a.b(getContext(), r2);
    L5:
        A(r3);
        return;
    L4:
        r3 = null;
        goto L5
    }

    @Override // androidx.appcompat.widget.j1
    public void w(androidx.appcompat.view.menu.l.a r2, androidx.appcompat.view.menu.f.a r3) {
        this.a.setMenuCallbacks(r2, r3);
    }

    public void y(View r3) {
        View r0 = this.d;
        if (r0 != null) goto L5;
    L7:
        this.d = r3;
        if (r3 != null) goto L10;
        return;
    L10:
        if ((this.b & 16) == 0) goto L14;
        this.a.addView(r3);
        return;
    L14:
        return;
    L5:
        if ((this.b & 16) == 0) goto L7;
        this.a.removeView(r0);
        goto L7
    }

    public void z(int r2) {
        if (r2 != this.p) goto L5;
        return;
    L5:
        this.p = r2;
        if (TextUtils.isEmpty(this.a.getNavigationContentDescription()) == false) goto L9;
        B(this.p);
        return;
    }
}
