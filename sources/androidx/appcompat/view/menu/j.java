package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
abstract class j implements o, l, AdapterView.OnItemClickListener {
    private Rect a;

    j() {
    }

    protected static int e(ListAdapter r9, ViewGroup r10, Context r11, int r12) {
        int r0 = 0;
        int r1 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int r2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int r3 = r9.getCount();
        View r7 = null;
        int r5 = 0;
        int r6 = 0;
    L3:
        if (r0 >= r3) goto L15;
        int r8 = r9.getItemViewType(r0);
        if (r8 == r6) goto L7;
        r7 = null;
        r6 = r8;
    L7:
        if (r10 != null) goto L9;
        r10 = new FrameLayout(r11);
    L9:
        r7 = r9.getView(r0, r7, r10);
        r7.measure(r1, r2);
        int r13 = r7.getMeasuredWidth();
        if (r13 >= r12) goto L11;
        if (r13 <= r5) goto L14;
        r5 = r13;
    L14:
        r0 = r0 + 1;
        goto L3
    L11:
        return r12;
    L15:
        return r5;
    }

    protected static boolean n(f r5) {
        int r0 = r5.size();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L15;
        MenuItem r3 = r5.getItem(r2);
        if (r3.isVisible() == false) goto L9;
        if (r3.getIcon() == null) goto L9;
        return true;
    L9:
        r2 = r2 + 1;
        goto L3
    L15:
        return false;
    }

    protected static e o(ListAdapter r1) {
        if ((r1 instanceof HeaderViewListAdapter) == false) goto L7;
        return (e) ((HeaderViewListAdapter) r1).getWrappedAdapter();
    L7:
        return (e) r1;
    }

    public abstract void b(f r1);

    protected boolean c() {
        return true;
    }

    @Override // androidx.appcompat.view.menu.l
    public boolean collapseItemActionView(f r1, h r2) {
        return false;
    }

    public Rect d() {
        return this.a;
    }

    @Override // androidx.appcompat.view.menu.l
    public boolean expandItemActionView(f r1, h r2) {
        return false;
    }

    public abstract void f(View r1);

    public void g(Rect r1) {
        this.a = r1;
    }

    @Override // androidx.appcompat.view.menu.l
    public int getId() {
        return 0;
    }

    public abstract void h(boolean r1);

    public abstract void i(int r1);

    @Override // androidx.appcompat.view.menu.l
    public void initForMenu(@NonNull Context r1, @Nullable f r2) {
    }

    public abstract void j(int r1);

    public abstract void k(PopupWindow.OnDismissListener r1);

    public abstract void l(boolean r1);

    public abstract void m(int r1);

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> r1, View r2, int r3, long r4) {
        ListAdapter r5 = (ListAdapter) r1.getAdapter();
        f r6 = o(r5).a;
        MenuItem r7 = (MenuItem) r5.getItem(r3);
        if (c() == false) goto L5;
        int r8 = 0;
    L6:
        r6.performItemAction(r7, this, r8);
        return;
    L5:
        r8 = 4;
        goto L6
    }
}
