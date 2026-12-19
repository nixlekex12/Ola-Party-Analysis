package androidx.lifecycle;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class c0 {

    /* JADX INFO: Add missing generic type declarations: [X] */
    class a<X> implements u<X> {
        final /* synthetic */ r a;
        final /* synthetic */ androidx.arch.core.util.a b;

        a(r r1, androidx.arch.core.util.a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // androidx.lifecycle.u
        public void onChanged(@Nullable X r3) {
            this.a.q(this.b.apply(r3));
        }
    }

    @NonNull
    @MainThread
    public static <X, Y> LiveData<Y> a(@NonNull LiveData<X> r2, @NonNull androidx.arch.core.util.a<X, Y> r3) {
        r r0 = new r();
        r0.r(r2, new a(r0, r3));
        return r0;
    }
}
