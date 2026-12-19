package com.yy.appbase.animation;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.annotation.SuppressLint;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.ani.g;
import com.yy.base.utils.r;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a extends RecyclerView.Adapter<RecyclerView.a0> {
    private RecyclerView.Adapter<RecyclerView.a0> i;
    private int j;
    private Interpolator k;
    private int l;
    private int m;
    private boolean n;
    private int o;
    private SparseBooleanArray p;

    public a(RecyclerView.Adapter<RecyclerView.a0> r2) {
        this.j = 300;
        this.k = new LinearInterpolator();
        this.l = -1;
        this.m = -1;
        this.n = true;
        this.o = 2;
        this.p = new SparseBooleanArray();
        this.i = r2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.getItemCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int r3) {
        return this.i.getItemId(r3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int r2) {
        return this.i.getItemViewType(r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@NonNull RecyclerView r2) {
        super.onAttachedToRecyclerView(r2);
        this.i.onAttachedToRecyclerView(r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.a0 r4, @SuppressLint({"RecyclerView"}) int r5) {
        this.i.onBindViewHolder(r4, r5);
        int r0 = this.l;
        if (r5 <= r0) goto L6;
        int r1 = 2;
    L5:
        this.o = r1;
    L8:
        this.l = r5;
        int r2 = r4.getAdapterPosition();
        if (r2 > this.m) goto L11;
        d.a(r4.itemView);
        return;
    L11:
        if (this.p.get(r5, false) == true) goto L21;
        if ((r4 instanceof b) == true) goto L15;
    L17:
        PropertyValuesHolder[] r6 = r(r4.itemView, this.o);
        if (r.j(r6) == true) goto L21;
        ObjectAnimator r7 = g.d(r4.itemView, r6);
        r7.setInterpolator(this.k);
        r7.setDuration(this.j).start();
        goto L21
    L15:
        if (((b) r4).a() == true) goto L17;
        return;
    L21:
        if (this.n == false) goto L25;
        this.m = r2;
        return;
    L25:
        return;
    L6:
        if (r5 >= r0) goto L8;
        r1 = 1;
        goto L5
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.a0 r3, int r4, @NonNull List<Object> r5) {
        this.p.put(r4, !r5.isEmpty());
        if (r.f(r5) == true) goto L5;
        this.i.onBindViewHolder(r3, r4, r5);
    L6:
        this.p.put(r4, false);
        return;
    L5:
        super.onBindViewHolder(r3, r4, r5);
        goto L6
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r2, int r3) {
        return this.i.onCreateViewHolder(r2, r3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(@NonNull RecyclerView r2) {
        super.onDetachedFromRecyclerView(r2);
        this.i.onDetachedFromRecyclerView(r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(@NonNull RecyclerView.a0 r2) {
        super.onViewAttachedToWindow(r2);
        this.i.onViewAttachedToWindow(r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(@NonNull RecyclerView.a0 r2) {
        super.onViewDetachedFromWindow(r2);
        this.i.onViewDetachedFromWindow(r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(@NonNull RecyclerView.a0 r2) {
        this.i.onViewRecycled(r2);
        super.onViewRecycled(r2);
    }

    @Nullable
    protected abstract PropertyValuesHolder[] r(View r1, int r2);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void registerAdapterDataObserver(@NonNull RecyclerView.i r2) {
        super.registerAdapterDataObserver(r2);
        this.i.registerAdapterDataObserver(r2);
    }

    public void s() {
        this.l = -1;
    }

    public void setDuration(int r1) {
        this.j = r1;
    }

    public void t(boolean r1) {
        this.n = r1;
    }

    public void u(Interpolator r1) {
        this.k = r1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void unregisterAdapterDataObserver(@NonNull RecyclerView.i r2) {
        super.unregisterAdapterDataObserver(r2);
        this.i.unregisterAdapterDataObserver(r2);
    }

    public void v(int r1) {
        this.m = r1;
    }
}
