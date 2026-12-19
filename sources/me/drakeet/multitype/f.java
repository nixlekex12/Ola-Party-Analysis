package me.drakeet.multitype;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.CheckResult;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class f extends RecyclerView.Adapter<RecyclerView.a0> {

    @NonNull
    private List<?> i;

    @NonNull
    private l j;

    public f() {
        this(Collections.emptyList());
    }

    public f(@NonNull List<?> r2) {
        this(r2, new g());
    }

    public f(@NonNull List<?> r2, int r3) {
        this(r2, new g(r3));
    }

    public f(@NonNull List<?> r1, @NonNull l r2) {
        k.a(r1);
        k.a(r2);
        this.i = r1;
        this.j = r2;
    }

    private void r(@NonNull Class<?> r3) {
        if (this.j.b(r3) == false) goto L6;
        Log.w("MultiTypeAdapter", "You have registered the " + r3.getSimpleName() + " type. It will override the original binder(s).");
        return;
    }

    @NonNull
    private d t(@NonNull RecyclerView.a0 r2) {
        return this.j.a(r2.getItemViewType());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int r3) {
        Object r0 = this.i.get(r3);
        int r4 = getItemViewType(r3);
        return this.j.a(r4).b(r0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int r2) {
        return u(r2, this.i.get(r2));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @Deprecated
    public final void onBindViewHolder(RecyclerView.a0 r2, int r3) {
        onBindViewHolder(r2, r3, Collections.emptyList());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.a0 r3, int r4, List<Object> r5) {
        Object r6 = this.i.get(r4);
        this.j.a(r3.getItemViewType()).e(r3, r6, r5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.a0 onCreateViewHolder(ViewGroup r3, int r4) {
        LayoutInflater r0 = LayoutInflater.from(r3.getContext());
        return this.j.a(r4).f(r0, r3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final boolean onFailedToRecycleView(@NonNull RecyclerView.a0 r2) {
        return t(r2).g(r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(@NonNull RecyclerView.a0 r2) {
        t(r2).h(r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(@NonNull RecyclerView.a0 r2) {
        t(r2).i(r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(@NonNull RecyclerView.a0 r2) {
        t(r2).j(r2);
    }

    @NonNull
    public List<?> s() {
        return this.i;
    }

    int u(int r3, @NonNull Object r4) throws BinderNotFoundException {
        int r0 = this.j.d(r4.getClass());
        if (r0 == (-1)) goto L7;
        return r0 + this.j.e(r0).a(r3, r4);
    L7:
        throw new BinderNotFoundException(r4.getClass());
    }

    @NonNull
    @CheckResult
    public <T> j<T> v(@NonNull Class<? extends T> r2) {
        k.a(r2);
        r(r2);
        return new h(this, r2);
    }

    public <T> void w(@NonNull Class<? extends T> r2, @NonNull d<T, ?> r3) {
        k.a(r2);
        k.a(r3);
        r(r2);
        x(r2, r3, new c());
    }

    <T> void x(@NonNull Class<? extends T> r2, @NonNull d<T, ?> r3, @NonNull e<T> r4) {
        this.j.c(r2, r3, r4);
        r3.a = this;
    }

    public void y(@NonNull List<?> r1) {
        k.a(r1);
        this.i = r1;
    }
}
