package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.view.menu.ActionMenuItemView;
import com.live.party.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class ActionMenuPresenter extends androidx.appcompat.view.menu.b implements androidx.core.view.b.a {
    a A;
    c B;
    private b C;
    final f D;
    int E;
    d l;
    private Drawable m;
    private boolean n;
    private boolean o;
    private boolean p;
    private int q;
    private int r;
    private int s;
    private boolean t;
    private boolean u;
    private boolean v;
    private boolean w;
    private int x;
    private final SparseBooleanArray y;
    e z;

    @SuppressLint({"BanParcelableUsage"})
    private static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        public int openSubMenuId;

        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            public SavedState a(Parcel r2) {
                return new SavedState(r2);
            }

            public SavedState[] b(int r1) {
                return new SavedState[r1];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ SavedState createFromParcel(Parcel r1) {
                return a(r1);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ SavedState[] newArray(int r1) {
                return b(r1);
            }
        }

        static {
            CREATOR = new a();
        }

        SavedState() {
        }

        SavedState(Parcel r1) {
            this.openSubMenuId = r1.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r1, int r2) {
            r1.writeInt(this.openSubMenuId);
        }
    }

    private class a extends androidx.appcompat.view.menu.k {
        final /* synthetic */ ActionMenuPresenter m;

        public a(ActionMenuPresenter r7, Context r8, androidx.appcompat.view.menu.q r9, View r10) {
            this.m = r7;
            super(r8, r9, r10, false, R.attr.actionOverflowMenuStyle);
            if (((androidx.appcompat.view.menu.h) r9.getItem()).l() == true) goto L8;
            View r11 = r7.l;
            if (r11 != null) goto L7;
            r11 = (View) ActionMenuPresenter.m(r7);
        L7:
            f(r11);
        L8:
            j(r7.D);
        }

        @Override // androidx.appcompat.view.menu.k
        protected void e() {
            ActionMenuPresenter r0 = this.m;
            r0.A = null;
            r0.E = 0;
            super.e();
        }
    }

    private class b extends ActionMenuItemView.b {
        final /* synthetic */ ActionMenuPresenter a;

        b(ActionMenuPresenter r1) {
            this.a = r1;
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.b
        public androidx.appcompat.view.menu.o a() {
            a r0 = this.a.A;
            if (r0 != null) goto L7;
            return null;
        L7:
            return r0.c();
        }
    }

    private class c implements Runnable {
        private e a;
        final /* synthetic */ ActionMenuPresenter b;

        public c(ActionMenuPresenter r1, e r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ActionMenuPresenter.o(this.b) == null) goto L5;
            ActionMenuPresenter.p(this.b).changeMenuMode();
        L5:
            View r0 = (View) ActionMenuPresenter.q(this.b);
            if (r0 != null) goto L8;
        L12:
            this.b.B = null;
            return;
        L8:
            if (r0.getWindowToken() == null) goto L12;
            if (this.a.m() == false) goto L12;
            ActionMenuPresenter r1 = this.b;
            r1.z = this.a;
            goto L12
        }
    }

    private class d extends AppCompatImageView implements ActionMenuView.a {
        final /* synthetic */ ActionMenuPresenter a;

        class a extends o1 {
            final /* synthetic */ ActionMenuPresenter k;
            final /* synthetic */ d l;

            a(d r1, View r2, ActionMenuPresenter r3) {
                this.l = r1;
                this.k = r3;
                super(r2);
            }

            @Override // androidx.appcompat.widget.o1
            public androidx.appcompat.view.menu.o b() {
                e r0 = this.l.a.z;
                if (r0 != null) goto L7;
                return null;
            L7:
                return r0.c();
            }

            @Override // androidx.appcompat.widget.o1
            public boolean c() {
                this.l.a.D();
                return true;
            }

            @Override // androidx.appcompat.widget.o1
            public boolean d() {
                ActionMenuPresenter r0 = this.l.a;
                if (r0.B == null) goto L6;
                return false;
            L6:
                r0.u();
                return true;
            }
        }

        public d(ActionMenuPresenter r3, Context r4) {
            this.a = r3;
            super(r4, null, R.attr.actionOverflowButtonStyle);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            l2.a(this, getContentDescription());
            setOnTouchListener(new a(this, this, r3));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean c() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick() == false) goto L5;
            return true;
        L5:
            playSoundEffect(0);
            this.a.D();
            return true;
        }

        @Override // android.widget.ImageView
        protected boolean setFrame(int r5, int r6, int r7, int r8) {
            boolean r9 = super.setFrame(r5, r6, r7, r8);
            Drawable r10 = getDrawable();
            Drawable r11 = getBackground();
            if (r10 == null) goto L6;
            if (r11 == null) goto L6;
            int r12 = getWidth();
            int r13 = getHeight();
            int r0 = Math.max(r12, r13) / 2;
            int r1 = getPaddingLeft() - getPaddingRight();
            int r14 = (r12 + r1) / 2;
            int r15 = (r13 + (getPaddingTop() - getPaddingBottom())) / 2;
            androidx.core.graphics.drawable.a.l(r11, r14 - r0, r15 - r0, r14 + r0, r15 + r0);
        L6:
            return r9;
        }
    }

    private class e extends androidx.appcompat.view.menu.k {
        final /* synthetic */ ActionMenuPresenter m;

        public e(ActionMenuPresenter r7, Context r8, androidx.appcompat.view.menu.f r9, View r10, boolean r11) {
            this.m = r7;
            super(r8, r9, r10, r11, R.attr.actionOverflowMenuStyle);
            h(8388613);
            j(r7.D);
        }

        @Override // androidx.appcompat.view.menu.k
        protected void e() {
            if (ActionMenuPresenter.k(this.m) == null) goto L5;
            ActionMenuPresenter.l(this.m).close();
        L5:
            this.m.z = null;
            super.e();
        }
    }

    private class f implements androidx.appcompat.view.menu.l.a {
        final /* synthetic */ ActionMenuPresenter a;

        f(ActionMenuPresenter r1) {
            this.a = r1;
        }

        @Override // androidx.appcompat.view.menu.l.a
        public boolean a(@NonNull androidx.appcompat.view.menu.f r4) {
            if (r4 != ActionMenuPresenter.n(this.a)) goto L5;
            return false;
        L5:
            ActionMenuPresenter r0 = this.a;
            r0.E = ((androidx.appcompat.view.menu.q) r4).getItem().getItemId();
            androidx.appcompat.view.menu.l.a r1 = this.a.f();
            if (r1 != null) goto L8;
            return false;
        L8:
            return r1.a(r4);
        }

        @Override // androidx.appcompat.view.menu.l.a
        public void onCloseMenu(@NonNull androidx.appcompat.view.menu.f r3, boolean r4) {
            if ((r3 instanceof androidx.appcompat.view.menu.q) == false) goto L5;
            r3.getRootMenu().close(false);
        L5:
            androidx.appcompat.view.menu.l.a r0 = this.a.f();
            if (r0 == null) goto L9;
            r0.onCloseMenu(r3, r4);
            return;
        }
    }

    public ActionMenuPresenter(Context r3) {
        super(r3, R.layout.abc_action_menu_layout, R.layout.abc_action_menu_item_layout);
        this.y = new SparseBooleanArray();
        this.D = new f(this);
    }

    static /* synthetic */ androidx.appcompat.view.menu.f k(ActionMenuPresenter r0) {
        return r0.c;
    }

    static /* synthetic */ androidx.appcompat.view.menu.f l(ActionMenuPresenter r0) {
        return r0.c;
    }

    static /* synthetic */ androidx.appcompat.view.menu.m m(ActionMenuPresenter r0) {
        return r0.j;
    }

    static /* synthetic */ androidx.appcompat.view.menu.f n(ActionMenuPresenter r0) {
        return r0.c;
    }

    static /* synthetic */ androidx.appcompat.view.menu.f o(ActionMenuPresenter r0) {
        return r0.c;
    }

    static /* synthetic */ androidx.appcompat.view.menu.f p(ActionMenuPresenter r0) {
        return r0.c;
    }

    static /* synthetic */ androidx.appcompat.view.menu.m q(ActionMenuPresenter r0) {
        return r0.j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private View s(MenuItem r7) {
        ViewGroup r0 = (ViewGroup) this.j;
        if (r0 != null) goto L5;
        return null;
    L5:
        int r2 = r0.getChildCount();
        int r3 = 0;
    L6:
        if (r3 >= r2) goto L13;
        View r4 = r0.getChildAt(r3);
        if ((r4 instanceof androidx.appcompat.view.menu.m.a) == false) goto L12;
        if (((androidx.appcompat.view.menu.m.a) r4).getItemData() != r7) goto L12;
        return r4;
    L12:
        r3 = r3 + 1;
        goto L6
    L13:
        return null;
    }

    public void A(ActionMenuView r2) {
        this.j = r2;
        r2.initialize(this.c);
    }

    public void B(Drawable r2) {
        d r0 = this.l;
        if (r0 == null) goto L5;
        r0.setImageDrawable(r2);
        return;
    L5:
        this.n = true;
        this.m = r2;
    }

    public void C(boolean r1) {
        this.o = r1;
        this.p = true;
    }

    public boolean D() {
        if (this.o == true) goto L5;
        return false;
    L5:
        if (x() == true) goto L18;
        androidx.appcompat.view.menu.f r0 = this.c;
        if (r0 != null) goto L9;
        return false;
    L9:
        if (this.j != null) goto L11;
        return false;
    L11:
        if (this.B == null) goto L13;
        return false;
    L13:
        if (r0.getNonActionItems().isEmpty() == true) goto L22;
        c r1 = new c(this, new e(this, this.b, this.c, this.l, true));
        this.B = r1;
        ((View) this.j).post(r1);
        return true;
    L22:
        return false;
    L18:
        return false;
    }

    @Override // androidx.core.view.b.a
    public void a(boolean r2) {
        if (r2 == false) goto L4;
        super.onSubMenuSelected(null);
        return;
    L4:
        androidx.appcompat.view.menu.f r3 = this.c;
        if (r3 == null) goto L9;
        r3.close(false);
        return;
    }

    @Override // androidx.appcompat.view.menu.b
    public void c(androidx.appcompat.view.menu.h r2, androidx.appcompat.view.menu.m.a r3) {
        r3.initialize(r2, 0);
        ActionMenuItemView r4 = (ActionMenuItemView) r3;
        r4.setItemInvoker((ActionMenuView) this.j);
        if (this.C != null) goto L5;
        this.C = new b(this);
    L5:
        r4.setPopupCallback(this.C);
    }

    @Override // androidx.appcompat.view.menu.b
    public boolean e(ViewGroup r3, int r4) {
        if (r3.getChildAt(r4) != this.l) goto L7;
        return false;
    L7:
        return super.e(r3, r4);
    }

    @Override // androidx.appcompat.view.menu.l
    public boolean flagActionItems() {
        ActionMenuPresenter r0 = this;
        androidx.appcompat.view.menu.f r1 = r0.c;
        View r2 = null;
        int r3 = 0;
        if (r1 == null) goto L5;
        ArrayList<androidx.appcompat.view.menu.h> r4 = r1.getVisibleItems();
        int r5 = r4.size();
    L6:
        int r6 = r0.s;
        int r7 = r0.r;
        int r8 = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup r9 = (ViewGroup) r0.j;
        int r10 = 0;
        boolean r11 = false;
        int r12 = 0;
        int r13 = 0;
    L7:
        if (r10 >= r5) goto L22;
        androidx.appcompat.view.menu.h r14 = r4.get(r10);
        if (r14.o() == false) goto L12;
        r12 = r12 + 1;
    L16:
        if (r0.w == false) goto L20;
        if (r14.isActionViewExpanded() == false) goto L20;
        r6 = 0;
    L20:
        r10 = r10 + 1;
        goto L7
    L12:
        if (r14.n() == false) goto L14;
        r13 = r13 + 1;
        goto L16
    L14:
        r11 = true;
        goto L16
    L22:
        if (r0.o == false) goto L27;
        if (r11 == false) goto L25;
    L26:
        r6 = r6 - 1;
        goto L27
    L25:
        if ((r13 + r12) > r6) goto L26;
    L27:
        int r15 = r6 - r12;
        SparseBooleanArray r16 = r0.y;
        r16.clear();
        if (r0.u == false) goto L30;
        int r17 = r0.x;
        int r18 = r7 / r17;
        int r19 = r17 + ((r7 % r17) / r18);
    L31:
        int r110 = 0;
        int r111 = 0;
    L32:
        if (r110 >= r5) goto L96;
        androidx.appcompat.view.menu.h r112 = r4.get(r110);
        if (r112.o() == false) goto L48;
        View r113 = r0.g(r112, r2, r9);
        if (r0.u == false) goto L38;
        r18 = r18 - ActionMenuView.l(r113, r19, r18, r8, r3);
    L39:
        int r20 = r113.getMeasuredWidth();
        r7 = r7 - r20;
        if (r111 != 0) goto L42;
        r111 = r20;
    L42:
        int r21 = r112.getGroupId();
        if (r21 == 0) goto L45;
        r16.put(r21, true);
    L45:
        r112.u(true);
    L95:
        r110 = r110 + 1;
        r2 = null;
        r0 = this;
        r5 = r5;
        r3 = 0;
        goto L32
    L38:
        r113.measure(r8, r8);
        goto L39
    L48:
        if (r112.n() == false) goto L94;
        int r22 = r112.getGroupId();
        boolean r114 = r16.get(r22);
        if (r15 > 0) goto L52;
        if (r114 == true) goto L52;
    L57:
        boolean r23 = false;
    L58:
        boolean r115 = r23;
        if (r23 == false) goto L78;
        View r24 = r0.g(r112, null, r9);
        if (r0.u == false) goto L65;
        int r116 = ActionMenuView.l(r24, r19, r18, r8, 0);
        r18 = r18 - r116;
        if (r116 != 0) goto L66;
        r115 = false;
    L66:
        boolean r25 = r115;
        int r26 = r24.getMeasuredWidth();
        r7 = r7 - r26;
        if (r111 != 0) goto L70;
        r111 = r26;
    L70:
        if (r0.u == false) goto L74;
        if (r7 >= 0) goto L75;
    L76:
        boolean r27 = false;
    L77:
        r23 = r25 & r27;
    L75:
        r27 = true;
        goto L77
    L74:
        if ((r7 + r111) <= 0) goto L76;
    L65:
        r24.measure(r8, r8);
    L78:
        if (r23 == false) goto L81;
        if (r22 == 0) goto L81;
        r16.put(r22, true);
    L91:
        if (r23 == false) goto L93;
        r15 = r15 - 1;
    L93:
        r112.u(r23);
    L81:
        if (r114 == false) goto L91;
        r16.put(r22, false);
        int r28 = 0;
    L83:
        if (r28 >= r110) goto L91;
        androidx.appcompat.view.menu.h r117 = r4.get(r28);
        if (r117.getGroupId() != r22) goto L90;
        if (r117.l() == false) goto L89;
        r15 = r15 + 1;
    L89:
        r117.u(false);
    L90:
        r28 = r28 + 1;
    L52:
        if (r7 <= 0) goto L57;
        if (r0.u == false) goto L56;
        if (r18 <= 0) goto L57;
    L56:
        r23 = true;
        goto L58
    L94:
        r5 = r5;
        r112.u(false);
        goto L95
    L96:
        return true;
    L30:
        r19 = 0;
        r18 = 0;
        goto L31
    L5:
        r4 = null;
        r5 = 0;
        goto L6
    }

    @Override // androidx.appcompat.view.menu.b
    public View g(androidx.appcompat.view.menu.h r3, View r4, ViewGroup r5) {
        View r0 = r3.getActionView();
        if (r0 != null) goto L5;
    L6:
        r0 = super.g(r3, r4, r5);
    L8:
        if (r3.isActionViewExpanded() == false) goto L10;
        int r6 = 8;
    L11:
        r0.setVisibility(r6);
        ActionMenuView r7 = (ActionMenuView) r5;
        ViewGroup.LayoutParams r8 = r0.getLayoutParams();
        if (r7.checkLayoutParams(r8) == true) goto L14;
        r0.setLayoutParams(r7.e(r8));
    L14:
        return r0;
    L10:
        r6 = 0;
        goto L11
    L5:
        if (r3.j() == false) goto L8;
        goto L6
    }

    @Override // androidx.appcompat.view.menu.b
    public androidx.appcompat.view.menu.m h(ViewGroup r2) {
        androidx.appcompat.view.menu.m r0 = this.j;
        androidx.appcompat.view.menu.m r3 = super.h(r2);
        if (r0 == r3) goto L5;
        ((ActionMenuView) r3).setPresenter(this);
    L5:
        return r3;
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.l
    public void initForMenu(@NonNull Context r5, @Nullable androidx.appcompat.view.menu.f r6) {
        super.initForMenu(r5, r6);
        Resources r7 = r5.getResources();
        androidx.appcompat.view.a r8 = androidx.appcompat.view.a.b(r5);
        if (this.p == true) goto L6;
        this.o = r8.h();
    L6:
        if (this.v == true) goto L9;
        this.q = r8.c();
    L9:
        if (this.t == true) goto L11;
        this.s = r8.d();
    L11:
        int r9 = this.q;
        if (this.o == true) goto L14;
        this.l = null;
    L21:
        this.r = r9;
        this.x = (int) (r7.getDisplayMetrics().density * 56.0f);
        return;
    L14:
        if (this.l != null) goto L19;
        d r0 = new d(this, this.a);
        this.l = r0;
        if (this.n == false) goto L18;
        r0.setImageDrawable(this.m);
        this.m = null;
        this.n = false;
    L18:
        int r1 = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.l.measure(r1, r1);
    L19:
        r9 = r9 - this.l.getMeasuredWidth();
        goto L21
    }

    @Override // androidx.appcompat.view.menu.b
    public boolean j(int r1, androidx.appcompat.view.menu.h r2) {
        return r2.l();
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.l
    public void onCloseMenu(androidx.appcompat.view.menu.f r1, boolean r2) {
        r();
        super.onCloseMenu(r1, r2);
    }

    @Override // androidx.appcompat.view.menu.l
    public void onRestoreInstanceState(Parcelable r2) {
        if ((r2 instanceof SavedState) == true) goto L5;
        return;
    L5:
        int r3 = ((SavedState) r2).openSubMenuId;
        if (r3 <= 0) goto L11;
        MenuItem r4 = this.c.findItem(r3);
        if (r4 == null) goto L12;
        onSubMenuSelected((androidx.appcompat.view.menu.q) r4.getSubMenu());
        return;
    L12:
        return;
    }

    @Override // androidx.appcompat.view.menu.l
    public Parcelable onSaveInstanceState() {
        SavedState r0 = new SavedState();
        r0.openSubMenuId = this.E;
        return r0;
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.l
    public boolean onSubMenuSelected(androidx.appcompat.view.menu.q r8) {
        boolean r1 = false;
        if (r8.hasVisibleItems() == true) goto L5;
        return false;
    L5:
        androidx.appcompat.view.menu.q r0 = r8;
    L7:
        if (r0.getParentMenu() == this.c) goto L9;
        r0 = (androidx.appcompat.view.menu.q) r0.getParentMenu();
        goto L7
    L9:
        View r2 = s(r0.getItem());
        if (r2 != null) goto L12;
        return false;
    L12:
        this.E = r8.getItem().getItemId();
        int r3 = r8.size();
        int r4 = 0;
    L14:
        if (r4 >= r3) goto L21;
        MenuItem r5 = r8.getItem(r4);
        if (r5.isVisible() == false) goto L20;
        if (r5.getIcon() == null) goto L20;
        r1 = true;
    L20:
        r4 = r4 + 1;
    L21:
        a r6 = new a(this, this.b, r8, r2);
        this.A = r6;
        r6.g(r1);
        this.A.k();
        super.onSubMenuSelected(r8);
        return true;
    }

    public boolean r() {
        return u() | v();
    }

    public Drawable t() {
        d r0 = this.l;
        if (r0 == null) goto L7;
        return r0.getDrawable();
    L7:
        if (this.n == true) goto L9;
        return null;
    L9:
        return this.m;
    }

    public boolean u() {
        c r0 = this.B;
        if (r0 == null) goto L8;
        Object r2 = this.j;
        if (r2 == null) goto L8;
        ((View) r2).removeCallbacks(r0);
        this.B = null;
        return true;
    L8:
        e r1 = this.z;
        if (r1 == null) goto L12;
        r1.b();
        return true;
    L12:
        return false;
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.l
    public void updateMenuView(boolean r5) {
        super.updateMenuView(r5);
        ((View) this.j).requestLayout();
        androidx.appcompat.view.menu.f r6 = this.c;
        boolean r0 = false;
        if (r6 == null) goto L10;
        ArrayList<androidx.appcompat.view.menu.h> r7 = r6.getActionItems();
        int r1 = r7.size();
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L10;
        androidx.core.view.b r3 = r7.get(r2).a();
        if (r3 == null) goto L9;
        r3.i(this);
    L9:
        r2 = r2 + 1;
    L10:
        androidx.appcompat.view.menu.f r8 = this.c;
        if (r8 == null) goto L13;
        ArrayList<androidx.appcompat.view.menu.h> r9 = r8.getNonActionItems();
    L15:
        if (this.o == false) goto L22;
        if (r9 == null) goto L22;
        int r4 = r9.size();
        if (r4 != 1) goto L20;
        r0 = !r9.get(0).isActionViewExpanded();
        goto L22
    L20:
        if (r4 <= 0) goto L22;
        r0 = true;
    L22:
        d r10 = this.l;
        if (r0 == false) goto L31;
        if (r10 != null) goto L26;
        this.l = new d(this, this.a);
    L26:
        ViewGroup r11 = (ViewGroup) this.l.getParent();
        if (r11 == this.j) goto L35;
        if (r11 == null) goto L30;
        r11.removeView(this.l);
    L30:
        ActionMenuView r12 = (ActionMenuView) this.j;
        r12.addView(this.l, r12.f());
    L35:
        ((ActionMenuView) this.j).setOverflowReserved(this.o);
        return;
    L31:
        if (r10 == null) goto L35;
        Object r13 = r10.getParent();
        Object r14 = this.j;
        if (r13 != r14) goto L35;
        ((ViewGroup) r14).removeView(this.l);
        goto L35
    L13:
        r9 = null;
        goto L15
    }

    public boolean v() {
        a r0 = this.A;
        if (r0 == null) goto L6;
        r0.b();
        return true;
    L6:
        return false;
    }

    public boolean w() {
        if (this.B == null) goto L5;
    L8:
        return true;
    L5:
        if (x() == true) goto L8;
        return false;
    }

    public boolean x() {
        e r0 = this.z;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.d() == false) goto L7;
        return true;
    }

    public void y(Configuration r2) {
        if (this.t == true) goto L5;
        this.s = androidx.appcompat.view.a.b(this.b).d();
    L5:
        androidx.appcompat.view.menu.f r3 = this.c;
        if (r3 == null) goto L9;
        r3.onItemsChanged(true);
        return;
    }

    public void z(boolean r1) {
        this.w = r1;
    }
}
