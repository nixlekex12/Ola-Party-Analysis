package com.yy.framework.core.ui.recyclerview;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class BaseAdapter<T> extends RecyclerView.Adapter<a<T>> {

    @NotNull
    private final Function1<Integer, Integer> i;

    @NotNull
    private List<? extends T> j;

    @NotNull
    private final Map<Integer, Pair<Integer, Class<? extends a<T>>>> k;

    /* JADX WARN: Multi-variable type inference failed */
    public BaseAdapter(@NotNull Function1<? super Integer, Integer> r2) {
        Intrinsics.checkNotNullParameter(r2, "mTypeFunction");
        this.i = r2;
        this.j = new ArrayList();
        this.k = new LinkedHashMap();
    }

    public /* synthetic */ BaseAdapter(Function1 r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = AnonymousClass1.INSTANCE;
    L5:
        this(r1);
    }

    public final void A(@NotNull List<? extends T> r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.j = r2;
        notifyItemRangeRemoved(r3, r4);
    }

    public final void B(@NotNull List<? extends T> r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.j = r2;
        notifyItemRangeChanged(r3, r4);
    }

    public final T getItem(int r2) {
        return this.j.get(r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int r3) {
        return super.getItemId(r3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int r2) {
        return this.i.invoke(Integer.valueOf(r2)).intValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
        t((a) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
        return u(r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onViewAttachedToWindow(RecyclerView.a0 r1) {
        v((a) r1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onViewDetachedFromWindow(RecyclerView.a0 r1) {
        w((a) r1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onViewRecycled(RecyclerView.a0 r1) {
        x((a) r1);
    }

    public final void r(@NotNull List<? extends T> r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.j = r2;
        notifyItemRangeInserted(r3, r4);
    }

    public final void s(@NotNull List<? extends T> r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.j = r2;
        notifyItemMoved(r3, r4 + r3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void setHasStableIds(boolean r1) {
        super.setHasStableIds(r1);
    }

    public void t(@NotNull a<T> r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "holder");
        r2.v(r3, getItem(r3));
    }

    @NotNull
    public a<T> u(@NotNull ViewGroup r6, int r7) {
        Intrinsics.checkNotNullParameter(r6, "parent");
        Pair<Integer, Class<? extends a<T>>> r8 = this.k.get(Integer.valueOf(r7));
        Intrinsics.e(r8);
        a<T> r9 = r8.getSecond().getConstructor(new Class[]{View.class}).newInstance(new Object[]{LayoutInflater.from(r6.getContext()).inflate(r8.getFirst().intValue(), r6, false)});
        Intrinsics.checkNotNullExpressionValue(r9, "pair!!.second.getConstru…ir.first, parent, false))");
        return r9;
    }

    public void v(@NotNull a<T> r2) {
        Intrinsics.checkNotNullParameter(r2, "holder");
        super.onViewAttachedToWindow(r2);
        r2.s();
    }

    public void w(@NotNull a<T> r2) {
        Intrinsics.checkNotNullParameter(r2, "holder");
        super.onViewDetachedFromWindow(r2);
        r2.t();
    }

    public void x(@NotNull a<T> r2) {
        Intrinsics.checkNotNullParameter(r2, "holder");
        super.onViewRecycled(r2);
        r2.u();
    }

    public final void y(int r3, int r4, @NotNull Class<? extends a<T>> r5) {
        Intrinsics.checkNotNullParameter(r5, "holderClass");
        Integer r6 = Integer.valueOf(r3);
        this.k.put(r6, new Pair(Integer.valueOf(r4), r5));
    }

    public final void z(@NotNull List<? extends T> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.j = r2;
        notifyDataSetChanged();
    }
}
