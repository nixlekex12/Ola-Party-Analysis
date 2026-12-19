package com.yy.hiyo.im.session.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.annotation.Nullable;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.g;
import androidx.databinding.k;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import com.live.party.R;
import com.yy.hiyo.im.session.ui.adapter.e;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c<Data extends e> extends BaseAdapter {
    public ObservableBoolean a;
    public final ObservableBoolean b;
    private k<Data> c;
    private t<List<Data>> d;
    private u<List<Data>> f;

    class a implements u<List<Data>> {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        public void a(@Nullable List<Data> r2) {
            if (this.a.b.get() == false) goto L5;
            return;
        L5:
            c.a(this.a).clear();
            if (r2 == null) goto L8;
            c.a(this.a).addAll(r2);
        L8:
            this.a.b();
            this.a.notifyDataSetChanged();
            this.a.g();
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable Object r1) {
            a((List) r1);
        }
    }

    public c(t<List<Data>> r3) {
        this.a = new ObservableBoolean(true);
        this.b = new ObservableBoolean(false);
        this.c = new ObservableArrayList();
        this.f = new a(this);
        this.d = r3;
        k();
    }

    static /* synthetic */ k a(c r0) {
        return r0.c;
    }

    public void b() {
    }

    public k<Data> c() {
        return this.c;
    }

    public final Data d(int r2) {
        if (this.c.size() > r2) goto L5;
        return null;
    L5:
        return this.c.get(r2);
    }

    public abstract Map<Integer, Integer> e();

    public abstract void f(ViewDataBinding r1, Data r2, int r3);

    public void g() {
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        k<Data> r0 = this.c;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.size();
    }

    @Override // android.widget.Adapter
    public /* bridge */ /* synthetic */ Object getItem(int r1) {
        return d(r1);
    }

    @Override // android.widget.Adapter
    public long getItemId(int r3) {
        return r3;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int r1) {
        e r2 = d(r1);
        if (r2 != null) goto L7;
        return -1;
    L7:
        return r2.getListViewType();
    }

    @Override // android.widget.Adapter
    public final View getView(int r6, View r7, ViewGroup r8) {
        int r0 = getItemViewType(r6);
        if (r0 != (-1)) goto L6;
        return null;
    L6:
        int r1 = e().get(Integer.valueOf(r0)).intValue();
        if (r7 != null) goto L9;
    L8:
        ViewDataBinding r9 = g.e(LayoutInflater.from(r8.getContext()), r1, r8, false);
        r9.getRoot().setTag(R.id.im_databinding_view_type, Integer.valueOf(r1));
        i(r9);
    L14:
        f(r9, d(r6), r6);
        r9.p();
        return r9.getRoot();
    L9:
        r9 = g.d(r7);
        Object r3 = r9.getRoot().getTag(R.id.im_databinding_view_type);
        if ((r3 instanceof Integer) == false) goto L8;
        if (r3.equals(Integer.valueOf(r1)) == true) goto L14;
        goto L14
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return e().size();
    }

    public void h() {
        t<List<Data>> r0 = this.d;
        if (r0 == null) goto L6;
        r0.o(this.f);
        return;
    }

    protected void i(ViewDataBinding r1) {
    }

    public void j() {
        k();
    }

    public void k() {
        t<List<Data>> r0 = this.d;
        if (r0 == null) goto L6;
        r0.k(this.f);
        return;
    }

    public void l() {
        t<List<Data>> r0 = this.d;
        if (r0 == null) goto L6;
        r0.o(this.f);
        return;
    }
}
