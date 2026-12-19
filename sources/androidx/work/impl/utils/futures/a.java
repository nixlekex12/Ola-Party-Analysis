package androidx.work.impl.utils.futures;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.google.common.util.concurrent.m;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class a<V> extends AbstractFuture<V> {
    private a() {
    }

    public static <V> a<V> s() {
        return new a();
    }

    @Override // androidx.work.impl.utils.futures.AbstractFuture
    public boolean o(@Nullable V r1) {
        return super.o(r1);
    }

    @Override // androidx.work.impl.utils.futures.AbstractFuture
    public boolean p(Throwable r1) {
        return super.p(r1);
    }

    @Override // androidx.work.impl.utils.futures.AbstractFuture
    public boolean q(m<? extends V> r1) {
        return super.q(r1);
    }
}
