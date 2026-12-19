package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.w1;
import androidx.core.view.ViewCompat;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
final class p extends j implements PopupWindow.OnDismissListener, View.OnKeyListener {
    private static final int w = 2131492883;
    private final Context b;
    private final f c;
    private final e d;
    private final boolean f;
    private final int g;
    private final int h;
    private final int i;
    final w1 j;
    final ViewTreeObserver.OnGlobalLayoutListener k;
    private final View.OnAttachStateChangeListener l;
    private PopupWindow.OnDismissListener m;
    private View n;
    View o;
    private l.a p;
    ViewTreeObserver q;
    private boolean r;
    private boolean s;
    private int t;
    private int u;
    private boolean v;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ p a;

        a(p r1) {
            this.a = r1;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (this.a.isShowing() == true) goto L5;
            return;
        L5:
            if (this.a.j.z() == true) goto L15;
            View r0 = this.a.o;
            if (r0 != null) goto L9;
        L12:
            this.a.dismiss();
            return;
        L9:
            if (r0.isShown() == false) goto L12;
            this.a.j.show();
            return;
        }
    }

    class b implements View.OnAttachStateChangeListener {
        final /* synthetic */ p a;

        b(p r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View r1) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View r3) {
            ViewTreeObserver r0 = this.a.q;
            if (r0 != null) goto L5;
        L8:
            r3.removeOnAttachStateChangeListener(this);
            return;
        L5:
            if (r0.isAlive() == true) goto L7;
            p r1 = this.a;
            r1.q = r3.getViewTreeObserver();
        L7:
            p r2 = this.a;
            r2.q.removeGlobalOnLayoutListener(r2.k);
            goto L8
        }
    }

    static {
    }

    public p(Context r4, f r5, View r6, int r7, int r8, boolean r9) {
        this.k = new a(this);
        this.l = new b(this);
        this.u = 0;
        this.b = r4;
        this.c = r5;
        this.f = r9;
        this.d = new e(r5, LayoutInflater.from(r4), r9, w);
        this.h = r7;
        this.i = r8;
        Resources r10 = r4.getResources();
        this.g = Math.max(r10.getDisplayMetrics().widthPixels / 2, r10.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.n = r6;
        this.j = new w1(r4, null, r7, r8);
        r5.addMenuPresenter(this, r4);
    }

    private boolean p() {
        if (isShowing() == false) goto L6;
        return true;
    L6:
        if (this.r == true) goto L30;
        View r0 = this.n;
        if (r0 == null) goto L30;
        this.o = r0;
        this.j.J(this);
        this.j.K(this);
        this.j.I(true);
        View r1 = this.o;
        if (this.q != null) goto L13;
        boolean r3 = true;
    L14:
        ViewTreeObserver r4 = r1.getViewTreeObserver();
        this.q = r4;
        if (r3 == false) goto L17;
        r4.addOnGlobalLayoutListener(this.k);
    L17:
        r1.addOnAttachStateChangeListener(this.l);
        this.j.B(r1);
        this.j.E(this.u);
        if (this.s == true) goto L20;
        this.t = j.e(this.d, null, this.b, this.g);
        this.s = true;
    L20:
        this.j.D(this.t);
        this.j.H(2);
        this.j.F(d());
        this.j.show();
        ListView r2 = this.j.a();
        r2.setOnKeyListener(this);
        if (this.v == true) goto L23;
    L28:
        this.j.m(this.d);
        this.j.show();
        return true;
    L23:
        if (this.c.getHeaderTitle() == null) goto L28;
        FrameLayout r5 = (FrameLayout) LayoutInflater.from(this.b).inflate(R.layout.abc_popup_menu_header_item_layout, r2, false);
        TextView r6 = (TextView) r5.findViewById(android.R.id.title);
        if (r6 == null) goto L27;
        r6.setText(this.c.getHeaderTitle());
    L27:
        r5.setEnabled(false);
        r2.addHeaderView(r5, null, false);
        goto L28
    L13:
        r3 = false;
    L30:
        return false;
    }

    @Override // androidx.appcompat.view.menu.o
    public ListView a() {
        return this.j.a();
    }

    @Override // androidx.appcompat.view.menu.j
    public void b(f r1) {
    }

    @Override // androidx.appcompat.view.menu.o
    public void dismiss() {
        if (isShowing() == false) goto L6;
        this.j.dismiss();
        return;
    }

    @Override // androidx.appcompat.view.menu.j
    public void f(View r1) {
        this.n = r1;
    }

    @Override // androidx.appcompat.view.menu.l
    public boolean flagActionItems() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public void h(boolean r2) {
        this.d.d(r2);
    }

    @Override // androidx.appcompat.view.menu.j
    public void i(int r1) {
        this.u = r1;
    }

    @Override // androidx.appcompat.view.menu.o
    public boolean isShowing() {
        if (this.r == false) goto L5;
    L7:
        return false;
    L5:
        if (this.j.isShowing() == false) goto L7;
        return true;
    }

    @Override // androidx.appcompat.view.menu.j
    public void j(int r2) {
        this.j.j(r2);
    }

    @Override // androidx.appcompat.view.menu.j
    public void k(PopupWindow.OnDismissListener r1) {
        this.m = r1;
    }

    @Override // androidx.appcompat.view.menu.j
    public void l(boolean r1) {
        this.v = r1;
    }

    @Override // androidx.appcompat.view.menu.j
    public void m(int r2) {
        this.j.d(r2);
    }

    @Override // androidx.appcompat.view.menu.l
    public void onCloseMenu(f r2, boolean r3) {
        if (r2 == this.c) goto L5;
        return;
    L5:
        dismiss();
        l.a r0 = this.p;
        if (r0 == null) goto L9;
        r0.onCloseMenu(r2, r3);
        return;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.r = true;
        this.c.close();
        ViewTreeObserver r0 = this.q;
        if (r0 != null) goto L5;
    L8:
        this.o.removeOnAttachStateChangeListener(this.l);
        PopupWindow.OnDismissListener r1 = this.m;
        if (r1 == null) goto L12;
        r1.onDismiss();
        return;
    L12:
        return;
    L5:
        if (r0.isAlive() == true) goto L7;
        this.q = this.o.getViewTreeObserver();
    L7:
        this.q.removeGlobalOnLayoutListener(this.k);
        this.q = null;
        goto L8
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View r1, int r2, KeyEvent r3) {
        if (r3.getAction() == 1) goto L5;
        return false;
    L5:
        if (r2 != 82) goto L10;
        dismiss();
        return true;
    L10:
        return false;
    }

    @Override // androidx.appcompat.view.menu.l
    public void onRestoreInstanceState(Parcelable r1) {
    }

    @Override // androidx.appcompat.view.menu.l
    public Parcelable onSaveInstanceState() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.l
    public boolean onSubMenuSelected(q r10) {
        if (r10.hasVisibleItems() == false) goto L14;
        k r0 = new k(this.b, r10, this.o, this.f, this.h, this.i);
        r0.j(this.p);
        r0.g(j.n(r10));
        r0.i(this.m);
        this.m = null;
        this.c.close(false);
        int r2 = this.j.i();
        int r3 = this.j.g();
        if ((Gravity.getAbsoluteGravity(this.u, ViewCompat.G(this.n)) & 7) != 5) goto L8;
        r2 = r2 + this.n.getWidth();
    L8:
        if (r0.n(r2, r3) == false) goto L14;
        l.a r1 = this.p;
        if (r1 == null) goto L15;
        r1.a(r10);
        return true;
    L15:
        return true;
    L14:
        return false;
    }

    @Override // androidx.appcompat.view.menu.l
    public void setCallback(l.a r1) {
        this.p = r1;
    }

    @Override // androidx.appcompat.view.menu.o
    public void show() {
        if (p() == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
    }

    @Override // androidx.appcompat.view.menu.l
    public void updateMenuView(boolean r1) {
        this.s = false;
        e r2 = this.d;
        if (r2 == null) goto L6;
        r2.notifyDataSetChanged();
        return;
    }
}
