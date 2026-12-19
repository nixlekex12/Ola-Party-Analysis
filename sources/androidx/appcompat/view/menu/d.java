package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import androidx.annotation.RestrictTo;
import com.live.party.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class d implements l, AdapterView.OnItemClickListener {
    Context a;
    LayoutInflater b;
    f c;
    ExpandedMenuView d;
    int f;
    int g;
    int h;
    private l.a i;
    a j;
    private int k;

    private class a extends BaseAdapter {
        private int a;
        final /* synthetic */ d b;

        public a(d r1) {
            this.b = r1;
            this.a = -1;
            a();
        }

        void a() {
            h r0 = this.b.c.getExpandedItem();
            if (r0 == null) goto L11;
            ArrayList<h> r1 = this.b.c.getNonActionItems();
            int r2 = r1.size();
            int r3 = 0;
        L5:
            if (r3 >= r2) goto L11;
            if (r1.get(r3) == r0) goto L8;
            r3 = r3 + 1;
            goto L5
        L8:
            this.a = r3;
            return;
        L11:
            this.a = -1;
        }

        public h b(int r3) {
            ArrayList<h> r0 = this.b.c.getNonActionItems();
            int r4 = r3 + this.b.f;
            int r1 = this.a;
            if (r1 < 0) goto L7;
            if (r4 < r1) goto L7;
            r4 = r4 + 1;
        L7:
            return r0.get(r4);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int r0 = this.b.c.getNonActionItems().size() - this.b.f;
            if (this.a >= 0) goto L6;
            return r0;
        L6:
            return r0 - 1;
        }

        @Override // android.widget.Adapter
        public /* bridge */ /* synthetic */ Object getItem(int r1) {
            return b(r1);
        }

        @Override // android.widget.Adapter
        public long getItemId(int r3) {
            return r3;
        }

        @Override // android.widget.Adapter
        public View getView(int r3, View r4, ViewGroup r5) {
            if (r4 != null) goto L5;
            d r6 = this.b;
            r4 = r6.b.inflate(r6.h, r5, false);
        L5:
            ((m.a) r4).initialize(b(r3), 0);
            return r4;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public d(int r1, int r2) {
        this.h = r1;
        this.g = r2;
    }

    public d(Context r2, int r3) {
        this(r3, 0);
        this.a = r2;
        this.b = LayoutInflater.from(r2);
    }

    public ListAdapter a() {
        if (this.j != null) goto L6;
        this.j = new a(this);
    L6:
        return this.j;
    }

    public m b(ViewGroup r4) {
        if (this.d != null) goto L9;
        this.d = (ExpandedMenuView) this.b.inflate(R.layout.abc_expanded_menu_layout, r4, false);
        if (this.j != null) goto L7;
        this.j = new a(this);
    L7:
        this.d.setAdapter(this.j);
        this.d.setOnItemClickListener(this);
    L9:
        return this.d;
    }

    public void c(Bundle r2) {
        SparseArray<Parcelable> r3 = r2.getSparseParcelableArray("android:menu:list");
        if (r3 == null) goto L6;
        this.d.restoreHierarchyState(r3);
        return;
    }

    @Override // androidx.appcompat.view.menu.l
    public boolean collapseItemActionView(f r1, h r2) {
        return false;
    }

    public void d(Bundle r3) {
        SparseArray<Parcelable> r0 = new SparseArray();
        ExpandedMenuView r1 = this.d;
        if (r1 == null) goto L5;
        r1.saveHierarchyState(r0);
    L5:
        r3.putSparseParcelableArray("android:menu:list", r0);
    }

    @Override // androidx.appcompat.view.menu.l
    public boolean expandItemActionView(f r1, h r2) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.l
    public boolean flagActionItems() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.l
    public int getId() {
        return this.k;
    }

    @Override // androidx.appcompat.view.menu.l
    public void initForMenu(Context r3, f r4) {
        if (this.g == 0) goto L7;
        ContextThemeWrapper r0 = new ContextThemeWrapper(r3, this.g);
        this.a = r0;
        LayoutInflater r5 = LayoutInflater.from(r0);
    L5:
        this.b = r5;
    L11:
        this.c = r4;
        a r6 = this.j;
        if (r6 == null) goto L15;
        r6.notifyDataSetChanged();
        return;
    L15:
        return;
    L7:
        if (this.a == null) goto L11;
        this.a = r3;
        if (this.b != null) goto L11;
        r5 = LayoutInflater.from(r3);
        goto L5
    }

    @Override // androidx.appcompat.view.menu.l
    public void onCloseMenu(f r2, boolean r3) {
        l.a r0 = this.i;
        if (r0 == null) goto L6;
        r0.onCloseMenu(r2, r3);
        return;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> r1, View r2, int r3, long r4) {
        this.c.performItemAction(this.j.b(r3), this, 0);
    }

    @Override // androidx.appcompat.view.menu.l
    public void onRestoreInstanceState(Parcelable r1) {
        c((Bundle) r1);
    }

    @Override // androidx.appcompat.view.menu.l
    public Parcelable onSaveInstanceState() {
        if (this.d != null) goto L6;
        return null;
    L6:
        Bundle r0 = new Bundle();
        d(r0);
        return r0;
    }

    @Override // androidx.appcompat.view.menu.l
    public boolean onSubMenuSelected(q r3) {
        if (r3.hasVisibleItems() == true) goto L6;
        return false;
    L6:
        new g(r3).c(null);
        l.a r0 = this.i;
        if (r0 == null) goto L11;
        r0.a(r3);
        return true;
    L11:
        return true;
    }

    @Override // androidx.appcompat.view.menu.l
    public void setCallback(l.a r1) {
        this.i = r1;
    }

    @Override // androidx.appcompat.view.menu.l
    public void updateMenuView(boolean r1) {
        a r2 = this.j;
        if (r2 == null) goto L6;
        r2.notifyDataSetChanged();
        return;
    }
}
