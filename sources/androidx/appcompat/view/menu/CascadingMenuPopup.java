package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.appcompat.widget.s1;
import androidx.appcompat.widget.w1;
import androidx.core.view.ViewCompat;
import com.live.party.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class CascadingMenuPopup extends j implements View.OnKeyListener, PopupWindow.OnDismissListener {
    private static final int C = 2131492875;
    private PopupWindow.OnDismissListener A;
    boolean B;
    private final Context b;
    private final int c;
    private final int d;
    private final int f;
    private final boolean g;
    final Handler h;
    private final List<f> i;
    final List<d> j;
    final ViewTreeObserver.OnGlobalLayoutListener k;
    private final View.OnAttachStateChangeListener l;
    private final s1 m;
    private int n;
    private int o;
    private View p;
    View q;
    private int r;
    private boolean s;
    private boolean t;
    private int u;
    private int v;
    private boolean w;
    private boolean x;
    private l.a y;
    ViewTreeObserver z;

    @Retention(RetentionPolicy.SOURCE)
    public @interface HorizPosition {
    }

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ CascadingMenuPopup a;

        a(CascadingMenuPopup r1) {
            this.a = r1;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (this.a.isShowing() == true) goto L5;
            return;
        L5:
            if (this.a.j.size() > 0) goto L7;
            return;
        L7:
            if (this.a.j.get(0).a.z() == true) goto L22;
            View r0 = this.a.q;
            if (r0 != null) goto L11;
        L17:
            this.a.dismiss();
            return;
        L11:
            if (r0.isShown() == false) goto L17;
            Iterator<d> r1 = this.a.j.iterator();
        L15:
            if (r1.hasNext() == false) goto L23;
            r1.next().a.show();
            goto L15
        L23:
            return;
        }
    }

    class b implements View.OnAttachStateChangeListener {
        final /* synthetic */ CascadingMenuPopup a;

        b(CascadingMenuPopup r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View r1) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View r3) {
            ViewTreeObserver r0 = this.a.z;
            if (r0 != null) goto L5;
        L8:
            r3.removeOnAttachStateChangeListener(this);
            return;
        L5:
            if (r0.isAlive() == true) goto L7;
            CascadingMenuPopup r1 = this.a;
            r1.z = r3.getViewTreeObserver();
        L7:
            CascadingMenuPopup r2 = this.a;
            r2.z.removeGlobalOnLayoutListener(r2.k);
            goto L8
        }
    }

    class c implements s1 {
        final /* synthetic */ CascadingMenuPopup a;

        class a implements Runnable {
            final /* synthetic */ d a;
            final /* synthetic */ MenuItem b;
            final /* synthetic */ f c;
            final /* synthetic */ c d;

            a(c r1, d r2, MenuItem r3, f r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                d r0 = this.a;
                if (r0 == null) goto L6;
                this.d.a.B = true;
                r0.b.close(false);
                this.d.a.B = false;
            L6:
                if (this.b.isEnabled() == true) goto L8;
                return;
            L8:
                if (this.b.hasSubMenu() == false) goto L12;
                this.c.performItemAction(this.b, 4);
                return;
            }
        }

        c(CascadingMenuPopup r1) {
            this.a = r1;
        }

        @Override // androidx.appcompat.widget.s1
        public void b(@NonNull f r6, @NonNull MenuItem r7) {
            d r1 = null;
            this.a.h.removeCallbacksAndMessages(null);
            int r0 = this.a.j.size();
            int r2 = 0;
        L4:
            if (r2 >= r0) goto L9;
            if (r6 == this.a.j.get(r2).b) goto L10;
            r2 = r2 + 1;
        L10:
            if (r2 != (-1)) goto L12;
            return;
        L12:
            int r3 = r2 + 1;
            if (r3 >= this.a.j.size()) goto L15;
            r1 = this.a.j.get(r3);
        L15:
            a r4 = new a(this, r1, r7, r6);
            long r5 = SystemClock.uptimeMillis() + 200;
            this.a.h.postAtTime(r4, r6, r5);
            return;
        L9:
            r2 = -1;
            goto L10
        }

        @Override // androidx.appcompat.widget.s1
        public void h(@NonNull f r1, @NonNull MenuItem r2) {
            this.a.h.removeCallbacksAndMessages(r1);
        }
    }

    private static class d {
        public final w1 a;
        public final f b;
        public final int c;

        public d(@NonNull w1 r1, @NonNull f r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public ListView a() {
            return this.a.a();
        }
    }

    static {
    }

    public CascadingMenuPopup(@NonNull Context r2, @NonNull View r3, @AttrRes int r4, @StyleRes int r5, boolean r6) {
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new a(this);
        this.l = new b(this);
        this.m = new c(this);
        this.n = 0;
        this.o = 0;
        this.b = r2;
        this.p = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.w = false;
        this.r = t();
        Resources r7 = r2.getResources();
        this.c = Math.max(r7.getDisplayMetrics().widthPixels / 2, r7.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.h = new Handler();
    }

    private w1 p() {
        w1 r0 = new w1(this.b, null, this.d, this.f);
        r0.S(this.m);
        r0.K(this);
        r0.J(this);
        r0.B(this.p);
        r0.E(this.o);
        r0.I(true);
        r0.H(2);
        return r0;
    }

    private int q(@NonNull f r4) {
        int r0 = this.j.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        if (r4 == this.j.get(r1).b) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return r1;
    L8:
        return -1;
    }

    private MenuItem r(@NonNull f r5, @NonNull f r6) {
        int r0 = r5.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L10;
        MenuItem r2 = r5.getItem(r1);
        if (r2.hasSubMenu() == false) goto L9;
        if (r6 != r2.getSubMenu()) goto L9;
        return r2;
    L9:
        r1 = r1 + 1;
        goto L3
    L10:
        return null;
    }

    @Nullable
    private View s(@NonNull d r8, @NonNull f r9) {
        MenuItem r10 = r(r8.b, r9);
        if (r10 != null) goto L5;
        return null;
    L5:
        ListView r11 = r8.a();
        ListAdapter r1 = r11.getAdapter();
        int r3 = 0;
        if ((r1 instanceof HeaderViewListAdapter) == false) goto L8;
        HeaderViewListAdapter r2 = (HeaderViewListAdapter) r1;
        int r4 = r2.getHeadersCount();
        e r5 = (e) r2.getWrappedAdapter();
    L9:
        int r6 = r5.getCount();
    L11:
        if (r3 >= r6) goto L16;
        if (r10 == r5.c(r3)) goto L17;
        r3 = r3 + 1;
    L17:
        if (r3 != (-1)) goto L19;
        return null;
    L19:
        int r7 = (r3 + r4) - r11.getFirstVisiblePosition();
        if (r7 >= 0) goto L22;
    L26:
        return null;
    L22:
        if (r7 >= r11.getChildCount()) goto L26;
        return r11.getChildAt(r7);
    L16:
        r3 = -1;
        goto L17
    L8:
        r5 = (e) r1;
        r4 = 0;
        goto L9
    }

    private int t() {
        if (ViewCompat.G(this.p) != 1) goto L6;
        return 0;
    L6:
        return 1;
    }

    private int u(int r7) {
        List<d> r0 = this.j;
        ListView r1 = r0.get(r0.size() - 1).a();
        int[] r2 = new int[2];
        r1.getLocationOnScreen(r2);
        Rect r3 = new Rect();
        this.q.getWindowVisibleDisplayFrame(r3);
        if (this.r != 1) goto L9;
        if (((r2[0] + r1.getWidth()) + r7) <= r3.right) goto L7;
        return 0;
    L7:
        return 1;
    L9:
        if ((r2[0] - r7) >= 0) goto L11;
        return 1;
    L11:
        return 0;
    }

    private void v(@NonNull f r15) {
        LayoutInflater r0 = LayoutInflater.from(this.b);
        e r1 = new e(r15, r0, this.g, C);
        if (isShowing() == true) goto L8;
        if (this.w == false) goto L8;
        r1.d(true);
    L10:
        int r2 = j.e(r1, null, this.b, this.c);
        w1 r4 = p();
        r4.m(r1);
        r4.D(r2);
        r4.E(this.o);
        if (this.j.size() <= 0) goto L13;
        List<d> r3 = this.j;
        d r5 = r3.get(r3.size() - 1);
        View r6 = s(r5, r15);
    L15:
        if (r6 == null) goto L38;
        r4.T(false);
        r4.Q(null);
        int r8 = u(r2);
        if (r8 != 1) goto L19;
        boolean r9 = true;
    L20:
        this.r = r8;
        if (Build.VERSION.SDK_INT < 26) goto L23;
        r4.B(r6);
        int r10 = 0;
        int r12 = 0;
    L28:
        if ((this.o & 5) != 5) goto L32;
        if (r9 == true) goto L34;
        r2 = r6.getWidth();
    L35:
        int r13 = r12 - r2;
    L36:
        r4.j(r13);
        r4.L(true);
        r4.d(r10);
    L44:
        this.j.add(new d(r4, r15, this.r));
        r4.show();
        ListView r7 = r4.a();
        r7.setOnKeyListener(this);
        if (r5 == null) goto L47;
        return;
    L47:
        if (this.x == true) goto L49;
        return;
    L49:
        if (r15.getHeaderTitle() == null) goto L54;
        FrameLayout r11 = (FrameLayout) r0.inflate(R.layout.abc_popup_menu_header_item_layout, r7, false);
        TextView r14 = (TextView) r11.findViewById(android.R.id.title);
        r11.setEnabled(false);
        r14.setText(r15.getHeaderTitle());
        r7.addHeaderView(r11, null, false);
        r4.show();
        return;
    L54:
        return;
    L34:
        r13 = r12 + r2;
        goto L36
    L32:
        if (r9 == false) goto L35;
        r2 = r6.getWidth();
        goto L34
    L23:
        int[] r16 = new int[2];
        this.p.getLocationOnScreen(r16);
        int[] r17 = new int[2];
        r6.getLocationOnScreen(r17);
        if ((this.o & 7) != 5) goto L26;
        r16[0] = r16[0] + this.p.getWidth();
        r17[0] = r17[0] + r6.getWidth();
    L26:
        r12 = r17[0] - r16[0];
        r10 = r17[1] - r16[1];
        goto L28
    L19:
        r9 = false;
        goto L20
    L38:
        if (this.s == false) goto L41;
        r4.j(this.u);
    L41:
        if (this.t == false) goto L43;
        r4.d(this.v);
    L43:
        r4.F(d());
        goto L44
    L13:
        r5 = null;
        r6 = null;
    L8:
        if (isShowing() == false) goto L10;
        r1.d(j.n(r15));
        goto L10
    }

    @Override // androidx.appcompat.view.menu.o
    public ListView a() {
        if (this.j.isEmpty() == false) goto L5;
        return null;
    L5:
        List<d> r0 = this.j;
        return r0.get(r0.size() - 1).a();
    }

    @Override // androidx.appcompat.view.menu.j
    public void b(f r2) {
        r2.addMenuPresenter(this, this.b);
        if (isShowing() == false) goto L5;
        v(r2);
        return;
    L5:
        this.i.add(r2);
    }

    @Override // androidx.appcompat.view.menu.j
    protected boolean c() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.o
    public void dismiss() {
        int r0 = this.j.size();
        if (r0 <= 0) goto L10;
        d[] r1 = (d[]) this.j.toArray(new d[r0]);
        int r2 = r0 - 1;
    L5:
        if (r2 < 0) goto L14;
        d r3 = r1[r2];
        if (r3.a.isShowing() == false) goto L9;
        r3.a.dismiss();
    L9:
        r2 = r2 - 1;
        goto L5
    L14:
        return;
    }

    @Override // androidx.appcompat.view.menu.j
    public void f(@NonNull View r2) {
        if (this.p == r2) goto L6;
        this.p = r2;
        this.o = androidx.core.view.r.b(this.n, ViewCompat.G(r2));
        return;
    }

    @Override // androidx.appcompat.view.menu.l
    public boolean flagActionItems() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public void h(boolean r1) {
        this.w = r1;
    }

    @Override // androidx.appcompat.view.menu.j
    public void i(int r2) {
        if (this.n == r2) goto L6;
        this.n = r2;
        this.o = androidx.core.view.r.b(r2, ViewCompat.G(this.p));
        return;
    }

    @Override // androidx.appcompat.view.menu.o
    public boolean isShowing() {
        if (this.j.size() > 0) goto L5;
        return false;
    L5:
        if (this.j.get(0).a.isShowing() == false) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public void j(int r2) {
        this.s = true;
        this.u = r2;
    }

    @Override // androidx.appcompat.view.menu.j
    public void k(PopupWindow.OnDismissListener r1) {
        this.A = r1;
    }

    @Override // androidx.appcompat.view.menu.j
    public void l(boolean r1) {
        this.x = r1;
    }

    @Override // androidx.appcompat.view.menu.j
    public void m(int r2) {
        this.t = true;
        this.v = r2;
    }

    @Override // androidx.appcompat.view.menu.l
    public void onCloseMenu(f r6, boolean r7) {
        int r0 = q(r6);
        if (r0 >= 0) goto L5;
        return;
    L5:
        int r1 = r0 + 1;
        if (r1 >= this.j.size()) goto L8;
        this.j.get(r1).b.close(false);
    L8:
        d r2 = this.j.remove(r0);
        r2.b.removeMenuPresenter(this);
        if (this.B == false) goto L11;
        r2.a.R(null);
        r2.a.C(0);
    L11:
        r2.a.dismiss();
        int r3 = this.j.size();
        if (r3 <= 0) goto L14;
        int r4 = this.j.get(r3 - 1).c;
    L15:
        this.r = r4;
        if (r3 != 0) goto L27;
        dismiss();
        l.a r8 = this.y;
        if (r8 == null) goto L20;
        r8.onCloseMenu(r6, true);
    L20:
        ViewTreeObserver r9 = this.z;
        if (r9 != null) goto L23;
    L26:
        this.q.removeOnAttachStateChangeListener(this.l);
        this.A.onDismiss();
        return;
    L23:
        if (r9.isAlive() == false) goto L25;
        this.z.removeGlobalOnLayoutListener(this.k);
    L25:
        this.z = null;
        goto L26
    L27:
        if (r7 == false) goto L31;
        this.j.get(0).b.close(false);
        return;
    L31:
        return;
    L14:
        r4 = t();
        goto L15
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        int r0 = this.j.size();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L8;
        d r3 = this.j.get(r2);
        if (r3.a.isShowing() == false) goto L9;
        r2 = r2 + 1;
    L9:
        if (r3 == null) goto L14;
        r3.b.close(false);
        return;
    L14:
        return;
    L8:
        r3 = null;
        goto L9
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
    public boolean onSubMenuSelected(q r5) {
        Iterator<d> r0 = this.j.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        d r1 = r0.next();
        if (r5 != r1.b) goto L4;
        r1.a().requestFocus();
        return true;
    L10:
        if (r5.hasVisibleItems() == false) goto L15;
        b(r5);
        l.a r2 = this.y;
        if (r2 == null) goto L14;
        r2.a(r5);
    L14:
        return true;
    L15:
        return false;
    }

    @Override // androidx.appcompat.view.menu.l
    public void setCallback(l.a r1) {
        this.y = r1;
    }

    @Override // androidx.appcompat.view.menu.o
    public void show() {
        if (isShowing() == false) goto L5;
        return;
    L5:
        Iterator<f> r0 = this.i.iterator();
    L7:
        if (r0.hasNext() == false) goto L9;
        v(r0.next());
        goto L7
    L9:
        this.i.clear();
        View r1 = this.p;
        this.q = r1;
        if (r1 != null) goto L12;
        return;
    L12:
        if (this.z != null) goto L14;
        boolean r2 = true;
    L15:
        ViewTreeObserver r3 = r1.getViewTreeObserver();
        this.z = r3;
        if (r2 == false) goto L18;
        r3.addOnGlobalLayoutListener(this.k);
    L18:
        this.q.addOnAttachStateChangeListener(this.l);
        return;
    L14:
        r2 = false;
        goto L15
    }

    @Override // androidx.appcompat.view.menu.l
    public void updateMenuView(boolean r2) {
        Iterator<d> r3 = this.j.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        j.o(r3.next().a().getAdapter()).notifyDataSetChanged();
        goto L4
    }
}
