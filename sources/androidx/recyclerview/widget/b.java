package androidx.recyclerview.widget;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public final class b implements s {

    @NonNull
    private final RecyclerView.Adapter a;

    public b(@NonNull RecyclerView.Adapter r1) {
        this.a = r1;
    }

    @Override // androidx.recyclerview.widget.s
    public void onChanged(int r2, int r3, Object r4) {
        this.a.notifyItemRangeChanged(r2, r3, r4);
    }

    @Override // androidx.recyclerview.widget.s
    public void onInserted(int r2, int r3) {
        this.a.notifyItemRangeInserted(r2, r3);
    }

    @Override // androidx.recyclerview.widget.s
    public void onMoved(int r2, int r3) {
        this.a.notifyItemMoved(r2, r3);
    }

    @Override // androidx.recyclerview.widget.s
    public void onRemoved(int r2, int r3) {
        this.a.notifyItemRangeRemoved(r2, r3);
    }
}
