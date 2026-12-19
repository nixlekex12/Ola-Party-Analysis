package com.handmark.pulltorefresh.library.extras_view;

import android.database.DataSetObserver;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ListAdapter;
import android.widget.WrapperListAdapter;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class a implements WrapperListAdapter, Filterable {
    static final ArrayList<C0411a> g = null;
    private final ListAdapter a;
    private final boolean b;
    ArrayList<C0411a> c;
    ArrayList<C0411a> d;
    boolean f;

    /* JADX INFO: renamed from: com.handmark.pulltorefresh.library.extras_view.a$a, reason: collision with other inner class name */
    public static class C0411a {
        public View a;
        public Object b;
        public boolean c;

        public C0411a() {
        }
    }

    static {
        g = new ArrayList();
    }

    public a(ArrayList<C0411a> r1, ArrayList<C0411a> r2, ListAdapter r3) {
        this.a = r3;
        this.b = r3 instanceof Filterable;
        if (r1 != null) goto L5;
        r1 = g;
    L5:
        this.c = r1;
        if (r2 != null) goto L8;
        this.d = g;
    L10:
        if (a(this.c) == true) goto L12;
    L14:
        boolean r4 = false;
    L15:
        this.f = r4;
        return;
    L12:
        if (a(this.d) == false) goto L14;
        r4 = true;
        goto L15
    L8:
        this.d = r2;
        goto L10
    }

    private boolean a(ArrayList<C0411a> r2) {
        if (r2 == null) goto L10;
        Iterator<C0411a> r3 = r2.iterator();
    L5:
        if (r3.hasNext() == false) goto L15;
        if (r3.next().c == true) goto L5;
        return false;
    L15:
        return true;
    L10:
        return true;
    }

    @Override // android.widget.ListAdapter
    public boolean areAllItemsEnabled() {
        ListAdapter r0 = this.a;
        if (r0 != null) goto L5;
        return true;
    L5:
        if (this.f == true) goto L7;
    L9:
        return false;
    L7:
        if (r0.areAllItemsEnabled() == false) goto L9;
        return true;
    }

    public int b() {
        return this.d.size();
    }

    public int c() {
        return this.c.size();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (this.a == null) goto L7;
        int r0 = b() + c();
        int r1 = this.a.getCount();
    L6:
        return r0 + r1;
    L7:
        r0 = b();
        r1 = c();
        goto L6
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.b == true) goto L5;
        return null;
    L5:
        return ((Filterable) this.a).getFilter();
    }

    @Override // android.widget.Adapter
    public Object getItem(int r3) {
        int r0 = c();
        if (r3 < r0) goto L5;
        int r4 = r3 - r0;
        int r1 = 0;
        ListAdapter r2 = this.a;
        if (r2 == null) goto L13;
        r1 = r2.getCount();
        if (r4 >= r1) goto L13;
        return this.a.getItem(r4);
    L13:
        return this.d.get(r4 - r1).b;
    L5:
        return this.c.get(r3).b;
    }

    @Override // android.widget.Adapter
    public long getItemId(int r3) {
        int r0 = c();
        ListAdapter r1 = this.a;
        if (r1 == null) goto L9;
        if (r3 < r0) goto L11;
        int r4 = r3 - r0;
        if (r4 < r1.getCount()) goto L8;
        return -1;
    L8:
        return this.a.getItemId(r4);
    L11:
        return -1;
    L9:
        return -1;
    }

    @Override // android.widget.Adapter
    public int getItemViewType(int r3) {
        int r0 = c();
        ListAdapter r1 = this.a;
        if (r1 == null) goto L9;
        if (r3 < r0) goto L11;
        int r4 = r3 - r0;
        if (r4 < r1.getCount()) goto L8;
        return -2;
    L8:
        return this.a.getItemViewType(r4);
    L11:
        return -2;
    L9:
        return -2;
    }

    @Override // android.widget.Adapter
    public View getView(int r3, View r4, ViewGroup r5) {
        int r0 = c();     // Catch: Throwable -> L20
        if (r3 < r0) goto L5;
        int r6 = r3 - r0;     // Catch: Throwable -> L20
        int r1 = 0;
        ListAdapter r2 = this.a;     // Catch: Throwable -> L20
        if (r2 == null) goto L12;
        r1 = r2.getCount();     // Catch: Throwable -> L20
        if (r6 >= r1) goto L12;
        return this.a.getView(r6, r4, r5);
    L12:
        int r7 = r6 - r1;     // Catch: Throwable -> L20
        if (r7 >= this.d.size()) goto L17;
        return this.d.get(r7).a;
    L17:
        if (this.d.size() <= 0) goto L25;
        ArrayList<C0411a> r8 = this.d;     // Catch: Throwable -> L20
        return r8.get(r8.size() - 1).a;
    L25:
        return null;
    L5:
        return this.c.get(r3).a;
    L20:
        th = move-exception;
        Log.e("HeaderViewListAdapter", "printStackTrace", th);
        return null;
    }

    @Override // android.widget.Adapter
    public int getViewTypeCount() {
        ListAdapter r0 = this.a;
        if (r0 != null) goto L5;
        return 1;
    L5:
        return r0.getViewTypeCount();
    }

    @Override // android.widget.WrapperListAdapter
    public ListAdapter getWrappedAdapter() {
        return this.a;
    }

    @Override // android.widget.Adapter
    public boolean hasStableIds() {
        ListAdapter r0 = this.a;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.hasStableIds();
    }

    @Override // android.widget.Adapter
    public boolean isEmpty() {
        ListAdapter r0 = this.a;
        if (r0 != null) goto L5;
    L8:
        return true;
    L5:
        if (r0.isEmpty() == true) goto L8;
        return false;
    }

    @Override // android.widget.ListAdapter
    public boolean isEnabled(int r3) {
        int r0 = c();
        if (r3 < r0) goto L5;
        int r4 = r3 - r0;
        int r1 = 0;
        ListAdapter r2 = this.a;
        if (r2 == null) goto L13;
        r1 = r2.getCount();
        if (r4 >= r1) goto L13;
        return this.a.isEnabled(r4);
    L13:
        return this.d.get(r4 - r1).c;
    L5:
        return this.c.get(r3).c;
    }

    @Override // android.widget.Adapter
    public void registerDataSetObserver(DataSetObserver r2) {
        ListAdapter r0 = this.a;
        if (r0 == null) goto L6;
        r0.registerDataSetObserver(r2);
        return;
    }

    @Override // android.widget.Adapter
    public void unregisterDataSetObserver(DataSetObserver r2) {
        ListAdapter r0 = this.a;
        if (r0 == null) goto L6;
        r0.unregisterDataSetObserver(r2);
        return;
    }
}
