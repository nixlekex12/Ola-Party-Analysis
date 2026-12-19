package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView.a0;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class r<T, VH extends RecyclerView.a0> extends RecyclerView.Adapter<VH> {
    final d<T> mDiffer;
    private final d.b<T> mListener;

    class a implements d.b<T> {
        final /* synthetic */ r a;

        a(r r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.d.b
        public void a(@NonNull List<T> r2, @NonNull List<T> r3) {
            this.a.onCurrentListChanged(r2, r3);
        }
    }

    protected r(@NonNull c<T> r4) {
        a r0 = new a(this);
        this.mListener = r0;
        d<T> r1 = new d(new b(this), r4);
        this.mDiffer = r1;
        r1.a(r0);
    }

    protected r(@NonNull h.f<T> r5) {
        a r0 = new a(this);
        this.mListener = r0;
        d<T> r1 = new d(new b(this), new c.a(r5).a());
        this.mDiffer = r1;
        r1.a(r0);
    }

    @NonNull
    public List<T> getCurrentList() {
        return this.mDiffer.b();
    }

    protected T getItem(int r2) {
        return this.mDiffer.b().get(r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mDiffer.b().size();
    }

    public void onCurrentListChanged(@NonNull List<T> r1, @NonNull List<T> r2) {
    }

    public void submitList(@Nullable List<T> r2) {
        this.mDiffer.e(r2);
    }

    public void submitList(@Nullable List<T> r2, @Nullable Runnable r3) {
        this.mDiffer.f(r2, r3);
    }
}
