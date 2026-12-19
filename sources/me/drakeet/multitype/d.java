package me.drakeet.multitype;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.a0;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public abstract class d<T, VH extends RecyclerView.a0> {
    f a;

    public d() {
    }

    @NonNull
    protected final f a() {
        f r0 = this.a;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("ItemViewBinder " + this + " not attached to MultiTypeAdapter. You should not call the method before registering the binder.");
    }

    protected long b(@NonNull T r3) {
        return -1;
    }

    protected final int c(@NonNull RecyclerView.a0 r1) {
        return r1.getAdapterPosition();
    }

    protected abstract void d(@NonNull VH r1, @NonNull T r2);

    protected void e(@NonNull VH r1, @NonNull T r2, @NonNull List<Object> r3) {
        d(r1, r2);
    }

    @NonNull
    protected abstract VH f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2);

    protected boolean g(@NonNull VH r1) {
        return false;
    }

    protected void h(@NonNull VH r1) {
    }

    protected void i(@NonNull VH r1) {
    }

    protected void j(@NonNull VH r1) {
    }
}
