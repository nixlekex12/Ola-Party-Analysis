package androidx.concurrent.futures;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.google.common.util.concurrent.m;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class b<V> extends AbstractResolvableFuture<V> {
    private b() {
    }

    public static <V> b<V> a() {
        return new b();
    }

    @Override // androidx.concurrent.futures.AbstractResolvableFuture
    public boolean set(@Nullable V r1) {
        return super.set(r1);
    }

    @Override // androidx.concurrent.futures.AbstractResolvableFuture
    public boolean setException(Throwable r1) {
        return super.setException(r1);
    }

    @Override // androidx.concurrent.futures.AbstractResolvableFuture
    public boolean setFuture(m<? extends V> r1) {
        return super.setFuture(r1);
    }
}
