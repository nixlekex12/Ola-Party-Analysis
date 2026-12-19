package androidx.lifecycle;

import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class r<T> extends t<T> {
    private androidx.arch.core.internal.b<LiveData<?>, a<?>> l;

    private static class a<V> implements u<V> {
        final LiveData<V> a;
        final u<? super V> b;
        int c;

        a(LiveData<V> r2, u<? super V> r3) {
            this.c = -1;
            this.a = r2;
            this.b = r3;
        }

        void a() {
            this.a.k(this);
        }

        void b() {
            this.a.o(this);
        }

        @Override // androidx.lifecycle.u
        public void onChanged(@Nullable V r3) {
            if (this.c == this.a.g()) goto L6;
            this.c = this.a.g();
            this.b.onChanged(r3);
            return;
        }
    }

    public r() {
        this.l = new androidx.arch.core.internal.b();
    }

    @Override // androidx.lifecycle.LiveData
    @CallSuper
    protected void l() {
        Iterator<Map.Entry<LiveData<?>, a<?>>> r0 = this.l.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().getValue().a();
        goto L4
    }

    @Override // androidx.lifecycle.LiveData
    @CallSuper
    protected void m() {
        Iterator<Map.Entry<LiveData<?>, a<?>>> r0 = this.l.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().getValue().b();
        goto L4
    }

    @MainThread
    public <S> void r(@NonNull LiveData<S> r3, @NonNull u<? super S> r4) {
        a<?> r0 = new a(r3, r4);
        a<?> r5 = this.l.f(r3, r0);
        if (r5 != null) goto L5;
    L9:
        if (r5 == null) goto L12;
        return;
    L12:
        if (h() == false) goto L15;
        r0.a();
        return;
    L15:
        return;
    L5:
        if (r5.b == r4) goto L9;
        throw new IllegalArgumentException("This source was already added with the different observer");
    }
}
