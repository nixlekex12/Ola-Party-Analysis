package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.a2;
import androidx.appcompat.widget.j1;
import androidx.core.view.ViewCompat;
import androidx.core.view.e3;
import androidx.core.view.f3;
import androidx.core.view.g3;
import androidx.core.view.h3;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class o extends ActionBar implements ActionBarOverlayLayout.d {
    private static final Interpolator E = null;
    private static final Interpolator F = null;
    boolean A;
    final f3 B;
    final f3 C;
    final h3 D;
    Context a;
    private Context b;
    private Activity c;
    ActionBarOverlayLayout d;
    ActionBarContainer e;
    j1 f;
    ActionBarContextView g;
    View h;
    a2 i;
    private ArrayList<Object> j;
    private int k;
    private boolean l;
    d m;
    androidx.appcompat.view.b n;
    androidx.appcompat.view.b.a o;
    private boolean p;
    private ArrayList<ActionBar.a> q;
    private boolean r;
    private int s;
    boolean t;
    boolean u;
    boolean v;
    private boolean w;
    private boolean x;
    androidx.appcompat.view.h y;
    private boolean z;

    class a extends g3 {
        final /* synthetic */ o a;

        a(o r1) {
            this.a = r1;
        }

        @Override // androidx.core.view.f3
        public void b(View r2) {
            o r3 = this.a;
            if (r3.t == false) goto L7;
            View r4 = r3.h;
            if (r4 == null) goto L7;
            r4.setTranslationY(0.0f);
            this.a.e.setTranslationY(0.0f);
        L7:
            this.a.e.setVisibility(8);
            this.a.e.setTransitioning(false);
            o r5 = this.a;
            r5.y = null;
            r5.C();
            ActionBarOverlayLayout r6 = this.a.d;
            if (r6 == null) goto L11;
            ViewCompat.u0(r6);
            return;
        }
    }

    class b extends g3 {
        final /* synthetic */ o a;

        b(o r1) {
            this.a = r1;
        }

        @Override // androidx.core.view.f3
        public void b(View r2) {
            o r3 = this.a;
            r3.y = null;
            r3.e.requestLayout();
        }
    }

    class c implements h3 {
        final /* synthetic */ o a;

        c(o r1) {
            this.a = r1;
        }

        @Override // androidx.core.view.h3
        public void a(View r1) {
            ((View) this.a.e.getParent()).invalidate();
        }
    }

    @RestrictTo
    public class d extends androidx.appcompat.view.b implements androidx.appcompat.view.menu.f.a {
        private final Context c;
        private final androidx.appcompat.view.menu.f d;
        private androidx.appcompat.view.b.a f;
        private WeakReference<View> g;
        final /* synthetic */ o h;

        public d(o r1, Context r2, androidx.appcompat.view.b.a r3) {
            this.h = r1;
            this.c = r2;
            this.f = r3;
            androidx.appcompat.view.menu.f r4 = new androidx.appcompat.view.menu.f(r2).setDefaultShowAsAction(1);
            this.d = r4;
            r4.setCallback(this);
        }

        @Override // androidx.appcompat.view.b
        public void a() {
            o r0 = this.h;
            if (r0.m == this) goto L6;
            return;
        L6:
            if (o.B(r0.u, r0.v, false) == true) goto L8;
            o r1 = this.h;
            r1.n = this;
            r1.o = this.f;
        L9:
            this.f = null;
            this.h.A(false);
            this.h.g.g();
            o r2 = this.h;
            r2.d.setHideOnContentScrollEnabled(r2.A);
            this.h.m = null;
            return;
        L8:
            this.f.d(this);
            goto L9
        }

        @Override // androidx.appcompat.view.b
        public View b() {
            WeakReference<View> r0 = this.g;
            if (r0 != null) goto L7;
            return null;
        L7:
            return r0.get();
        }

        @Override // androidx.appcompat.view.b
        public Menu c() {
            return this.d;
        }

        @Override // androidx.appcompat.view.b
        public MenuInflater d() {
            return new androidx.appcompat.view.g(this.c);
        }

        @Override // androidx.appcompat.view.b
        public CharSequence e() {
            return this.h.g.getSubtitle();
        }

        @Override // androidx.appcompat.view.b
        public CharSequence g() {
            return this.h.g.getTitle();
        }

        @Override // androidx.appcompat.view.b
        public void i() {
            if (this.h.m == this) goto L5;
            return;
        L5:
            this.d.stopDispatchingItemsChanged();
            this.f.c(this, this.d);     // Catch: Throwable -> L9
            this.d.startDispatchingItemsChanged();
            return;
        L9:
            th = move-exception;
            this.d.startDispatchingItemsChanged();
            throw th;
        }

        @Override // androidx.appcompat.view.b
        public boolean j() {
            return this.h.g.j();
        }

        @Override // androidx.appcompat.view.b
        public void k(View r2) {
            this.h.g.setCustomView(r2);
            this.g = new WeakReference(r2);
        }

        @Override // androidx.appcompat.view.b
        public void l(int r2) {
            m(this.h.a.getResources().getString(r2));
        }

        @Override // androidx.appcompat.view.b
        public void m(CharSequence r2) {
            this.h.g.setSubtitle(r2);
        }

        @Override // androidx.appcompat.view.b
        public void o(int r2) {
            p(this.h.a.getResources().getString(r2));
        }

        @Override // androidx.appcompat.view.menu.f.a
        public boolean onMenuItemSelected(@NonNull androidx.appcompat.view.menu.f r1, @NonNull MenuItem r2) {
            androidx.appcompat.view.b.a r3 = this.f;
            if (r3 != null) goto L5;
            return false;
        L5:
            return r3.b(this, r2);
        }

        @Override // androidx.appcompat.view.menu.f.a
        public void onMenuModeChange(@NonNull androidx.appcompat.view.menu.f r1) {
            if (this.f != null) goto L5;
            return;
        L5:
            i();
            this.h.g.l();
        }

        @Override // androidx.appcompat.view.b
        public void p(CharSequence r2) {
            this.h.g.setTitle(r2);
        }

        @Override // androidx.appcompat.view.b
        public void q(boolean r2) {
            super.q(r2);
            this.h.g.setTitleOptional(r2);
        }

        public boolean r() {
            this.d.stopDispatchingItemsChanged();
            boolean r0 = this.f.a(this, this.d);     // Catch: Throwable -> L6
            this.d.startDispatchingItemsChanged();
            return r0;
        L6:
            th = move-exception;
            this.d.startDispatchingItemsChanged();
            throw th;
        }
    }

    static {
        E = new AccelerateInterpolator();
        F = new DecelerateInterpolator();
    }

    public o(Activity r2, boolean r3) {
        this.j = new ArrayList();
        this.k = -1;
        this.q = new ArrayList();
        this.s = 0;
        this.t = true;
        this.x = true;
        this.B = new a(this);
        this.C = new b(this);
        this.D = new c(this);
        this.c = r2;
        View r4 = r2.getWindow().getDecorView();
        I(r4);
        if (r3 == true) goto L6;
        this.h = r4.findViewById(R.id.content);
        return;
    }

    public o(Dialog r2) {
        this.j = new ArrayList();
        this.k = -1;
        this.q = new ArrayList();
        this.s = 0;
        this.t = true;
        this.x = true;
        this.B = new a(this);
        this.C = new b(this);
        this.D = new c(this);
        I(r2.getWindow().getDecorView());
    }

    static boolean B(boolean r1, boolean r2, boolean r3) {
        if (r3 == false) goto L5;
        return true;
    L5:
        if (r1 == true) goto L9;
        if (r2 == true) goto L11;
        return true;
    L11:
        return false;
    L9:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private j1 F(View r4) {
        if ((r4 instanceof j1) == false) goto L7;
        return (j1) r4;
    L7:
        if ((r4 instanceof Toolbar) == true) goto L9;
        StringBuilder r1 = new StringBuilder();
        r1.append("Can't make a decor toolbar out of ");
        if (r4 == 0) goto L13;
        String r5 = r4.getClass().getSimpleName();
    L14:
        r1.append(r5);
        throw new IllegalStateException(r1.toString());
    L13:
        r5 = "null";
        goto L14
    L9:
        return ((Toolbar) r4).getWrapper();
    }

    private void H() {
        if (this.w == false) goto L9;
        this.w = false;
        ActionBarOverlayLayout r1 = this.d;
        if (r1 == null) goto L7;
        r1.setShowingForActionMode(false);
    L7:
        R(false);
        return;
    }

    private void I(View r6) {
        ActionBarOverlayLayout r0 = (ActionBarOverlayLayout) r6.findViewById(com.live.party.R.id.decor_content_parent);
        this.d = r0;
        if (r0 == null) goto L5;
        r0.setActionBarVisibilityCallback(this);
    L5:
        this.f = F(r6.findViewById(com.live.party.R.id.action_bar));
        this.g = (ActionBarContextView) r6.findViewById(com.live.party.R.id.action_context_bar);
        ActionBarContainer r7 = (ActionBarContainer) r6.findViewById(com.live.party.R.id.action_bar_container);
        this.e = r7;
        j1 r1 = this.f;
        if (r1 == null) goto L31;
        if (this.g == null) goto L31;
        if (r7 == null) goto L31;
        this.a = r1.getContext();
        if ((this.f.n() & 4) == 0) goto L13;
        boolean r8 = true;
    L14:
        if (r8 == false) goto L16;
        this.l = true;
    L16:
        androidx.appcompat.view.a r2 = androidx.appcompat.view.a.b(this.a);
        if (r2.a() == true) goto L21;
        if (r8 == true) goto L21;
        boolean r9 = false;
    L22:
        O(r9);
        M(r2.g());
        TypedArray r10 = this.a.obtainStyledAttributes(null, new int[]{com.live.party.R.attr.background, com.live.party.R.attr.backgroundSplit, com.live.party.R.attr.backgroundStacked, com.live.party.R.attr.contentInsetEnd, com.live.party.R.attr.contentInsetEndWithActions, com.live.party.R.attr.contentInsetLeft, com.live.party.R.attr.contentInsetRight, com.live.party.R.attr.contentInsetStart, com.live.party.R.attr.contentInsetStartWithNavigation, com.live.party.R.attr.customNavigationLayout, com.live.party.R.attr.displayOptions, com.live.party.R.attr.divider, com.live.party.R.attr.elevation, com.live.party.R.attr.height, com.live.party.R.attr.hideOnContentScroll, com.live.party.R.attr.homeAsUpIndicator, com.live.party.R.attr.homeLayout, com.live.party.R.attr.icon, com.live.party.R.attr.indeterminateProgressStyle, com.live.party.R.attr.itemPadding, com.live.party.R.attr.logo, com.live.party.R.attr.navigationMode, com.live.party.R.attr.popupTheme, com.live.party.R.attr.progressBarPadding, com.live.party.R.attr.progressBarStyle, com.live.party.R.attr.subtitle, com.live.party.R.attr.subtitleTextStyle, com.live.party.R.attr.title, com.live.party.R.attr.titleTextStyle}, com.live.party.R.attr.actionBarStyle, 0);
        if (r10.getBoolean(14, false) == false) goto L25;
        N(true);
    L25:
        int r3 = r10.getDimensionPixelSize(12, 0);
        if (r3 == 0) goto L28;
        L(r3);
    L28:
        r10.recycle();
        return;
    L21:
        r9 = true;
        goto L22
    L13:
        r8 = false;
    L31:
        throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
    }

    private void M(boolean r5) {
        this.r = r5;
        if (r5 == true) goto L5;
        this.f.u(null);
        this.e.setTabContainer(this.i);
    L6:
        boolean r1 = true;
        if (G() != 2) goto L9;
        boolean r6 = true;
    L10:
        a2 r0 = this.i;
        if (r0 == null) goto L17;
        if (r6 == false) goto L16;
        r0.setVisibility(0);
        ActionBarOverlayLayout r2 = this.d;
        if (r2 == null) goto L17;
        ViewCompat.u0(r2);
        goto L17
    L16:
        r0.setVisibility(8);
    L17:
        j1 r3 = this.f;
        if (this.r == true) goto L21;
        if (r6 == false) goto L21;
        boolean r4 = true;
    L22:
        r3.l(r4);
        ActionBarOverlayLayout r7 = this.d;
        if (this.r == true) goto L26;
        if (r6 == false) goto L26;
    L27:
        r7.setHasNonEmbeddedTabs(r1);
        return;
    L26:
        r1 = false;
    L21:
        r4 = false;
        goto L22
    L9:
        r6 = false;
        goto L10
    L5:
        this.e.setTabContainer(null);
        this.f.u(this.i);
        goto L6
    }

    private boolean P() {
        return ViewCompat.b0(this.e);
    }

    private void Q() {
        if (this.w == true) goto L9;
        this.w = true;
        ActionBarOverlayLayout r1 = this.d;
        if (r1 == null) goto L7;
        r1.setShowingForActionMode(true);
    L7:
        R(false);
        return;
    }

    private void R(boolean r4) {
        if (B(this.u, this.v, this.w) == false) goto L8;
        if (this.x == true) goto L11;
        this.x = true;
        E(r4);
        return;
    L11:
        return;
    L8:
        if (this.x == false) goto L13;
        this.x = false;
        D(r4);
        return;
    }

    public void A(boolean r9) {
        if (r9 == false) goto L4;
        Q();
    L6:
        if (P() == true) goto L8;
        if (r9 == false) goto L14;
        this.f.setVisibility(4);
        this.g.setVisibility(0);
        return;
    L14:
        this.f.setVisibility(0);
        this.g.setVisibility(8);
        return;
    L8:
        if (r9 == false) goto L10;
        e3 r10 = this.f.r(4, 100);
        e3 r0 = this.g.f(0, 200);
    L11:
        androidx.appcompat.view.h r1 = new androidx.appcompat.view.h();
        r1.d(r10, r0);
        r1.h();
        return;
    L10:
        r0 = this.f.r(0, 200);
        r10 = this.g.f(8, 100);
        goto L11
    L4:
        H();
        goto L6
    }

    void C() {
        androidx.appcompat.view.b.a r0 = this.o;
        if (r0 == null) goto L6;
        r0.d(this.n);
        this.n = null;
        this.o = null;
        return;
    }

    public void D(boolean r5) {
        androidx.appcompat.view.h r0 = this.y;
        if (r0 == null) goto L6;
        r0.a();
    L6:
        if (this.s == 0) goto L8;
    L19:
        this.B.b(null);
        return;
    L8:
        if (this.z == true) goto L10;
        if (r5 == false) goto L19;
    L10:
        this.e.setAlpha(1.0f);
        this.e.setTransitioning(true);
        androidx.appcompat.view.h r1 = new androidx.appcompat.view.h();
        float r2 = -this.e.getHeight();
        if (r5 == false) goto L13;
        int[] r6 = {0, 0};
        this.e.getLocationInWindow(r6);
        r2 = r2 - r6[1];
    L13:
        e3 r7 = ViewCompat.e(this.e).q(r2);
        r7.n(this.D);
        r1.c(r7);
        if (this.t == false) goto L18;
        View r8 = this.h;
        if (r8 == null) goto L18;
        r1.c(ViewCompat.e(r8).q(r2));
    L18:
        r1.f(E);
        r1.e(250);
        r1.g(this.B);
        this.y = r1;
        r1.h();
    }

    public void E(boolean r5) {
        androidx.appcompat.view.h r0 = this.y;
        if (r0 == null) goto L5;
        r0.a();
    L5:
        this.e.setVisibility(0);
        if (this.s == 0) goto L8;
    L19:
        this.e.setAlpha(1.0f);
        this.e.setTranslationY(0.0f);
        if (this.t == false) goto L24;
        View r6 = this.h;
        if (r6 == null) goto L24;
        r6.setTranslationY(0.0f);
    L24:
        this.C.b(null);
    L25:
        ActionBarOverlayLayout r7 = this.d;
        if (r7 == null) goto L29;
        ViewCompat.u0(r7);
        return;
    L29:
        return;
    L8:
        if (this.z == true) goto L10;
        if (r5 == false) goto L19;
    L10:
        this.e.setTranslationY(0.0f);
        float r1 = -this.e.getHeight();
        if (r5 == false) goto L13;
        int[] r8 = {0, 0};
        this.e.getLocationInWindow(r8);
        r1 = r1 - r8[1];
    L13:
        this.e.setTranslationY(r1);
        androidx.appcompat.view.h r9 = new androidx.appcompat.view.h();
        e3 r2 = ViewCompat.e(this.e).q(0.0f);
        r2.n(this.D);
        r9.c(r2);
        if (this.t == false) goto L18;
        View r3 = this.h;
        if (r3 == null) goto L18;
        r3.setTranslationY(r1);
        r9.c(ViewCompat.e(this.h).q(0.0f));
    L18:
        r9.f(F);
        r9.e(250);
        r9.g(this.C);
        this.y = r9;
        r9.h();
        goto L25
    }

    public int G() {
        return this.f.j();
    }

    public void J(boolean r2) {
        if (r2 == false) goto L5;
        int r3 = 4;
    L6:
        K(r3, 4);
        return;
    L5:
        r3 = 0;
        goto L6
    }

    public void K(int r3, int r4) {
        int r0 = this.f.n();
        if ((r4 & 4) == 0) goto L5;
        this.l = true;
    L5:
        this.f.i((r3 & r4) | ((~r4) & r0));
    }

    public void L(float r2) {
        ViewCompat.G0(this.e, r2);
    }

    public void N(boolean r2) {
        if (r2 == true) goto L4;
    L8:
        this.A = r2;
        this.d.setHideOnContentScrollEnabled(r2);
        return;
    L4:
        if (this.d.q() == true) goto L8;
        throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
    }

    public void O(boolean r2) {
        this.f.t(r2);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void a() {
        if (this.v == false) goto L6;
        this.v = false;
        R(true);
        return;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void b() {
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void c() {
        if (this.v == true) goto L6;
        this.v = true;
        R(true);
        return;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void d() {
        androidx.appcompat.view.h r0 = this.y;
        if (r0 == null) goto L6;
        r0.a();
        this.y = null;
        return;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void e(boolean r1) {
        this.t = r1;
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean g() {
        j1 r0 = this.f;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.h() == false) goto L10;
        this.f.collapseActionView();
        return true;
    L10:
        return false;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void h(boolean r4) {
        if (r4 != this.p) goto L5;
        return;
    L5:
        this.p = r4;
        int r0 = this.q.size();
        int r1 = 0;
    L6:
        if (r1 >= r0) goto L8;
        this.q.get(r1).onMenuVisibilityChanged(r4);
        r1 = r1 + 1;
        goto L6
    }

    @Override // androidx.appcompat.app.ActionBar
    public int i() {
        return this.f.n();
    }

    @Override // androidx.appcompat.app.ActionBar
    public Context j() {
        if (this.b != null) goto L9;
        TypedValue r0 = new TypedValue();
        this.a.getTheme().resolveAttribute(com.live.party.R.attr.actionBarWidgetTheme, r0, true);
        int r1 = r0.resourceId;
        if (r1 == 0) goto L7;
        this.b = new ContextThemeWrapper(this.a, r1);
        goto L9
    L7:
        this.b = this.a;
    L9:
        return this.b;
    }

    @Override // androidx.appcompat.app.ActionBar
    public CharSequence k() {
        return this.f.getTitle();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void l() {
        if (this.u == true) goto L6;
        this.u = true;
        R(false);
        return;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void n(Configuration r1) {
        M(androidx.appcompat.view.a.b(this.a).g());
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void onWindowVisibilityChanged(int r1) {
        this.s = r1;
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean p(int r5, KeyEvent r6) {
        d r0 = this.m;
        if (r0 != null) goto L5;
        return false;
    L5:
        Menu r1 = r0.c();
        if (r1 == null) goto L16;
        if (r6 == null) goto L9;
        int r2 = r6.getDeviceId();
    L10:
        boolean r3 = true;
        if (KeyCharacterMap.load(r2).getKeyboardType() != 1) goto L14;
        r3 = false;
    L14:
        r1.setQwertyMode(r3);
        return r1.performShortcut(r5, r6, 0);
    L9:
        r2 = -1;
        goto L10
    L16:
        return false;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void s(Drawable r2) {
        this.e.setPrimaryBackground(r2);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void t(boolean r2) {
        if (this.l == true) goto L6;
        J(r2);
        return;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void u(Drawable r2) {
        this.f.p(r2);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void v(boolean r1) {
        this.z = r1;
        if (r1 == true) goto L8;
        androidx.appcompat.view.h r2 = this.y;
        if (r2 == null) goto L9;
        r2.a();
        return;
    L9:
        return;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void w(CharSequence r2) {
        this.f.setTitle(r2);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void x(CharSequence r2) {
        this.f.setWindowTitle(r2);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void y() {
        if (this.u == false) goto L6;
        this.u = false;
        R(false);
        return;
    }

    @Override // androidx.appcompat.app.ActionBar
    public androidx.appcompat.view.b z(androidx.appcompat.view.b.a r3) {
        d r0 = this.m;
        if (r0 == null) goto L5;
        r0.a();
    L5:
        this.d.setHideOnContentScrollEnabled(false);
        this.g.k();
        d r1 = new d(this, this.g.getContext(), r3);
        if (r1.r() == false) goto L9;
        this.m = r1;
        r1.i();
        this.g.h(r1);
        A(true);
        return r1;
    L9:
        return null;
    }
}
