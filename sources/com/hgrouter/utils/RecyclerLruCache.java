package com.hgrouter.utils;

import android.util.LruCache;
import kotlin.Unit;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class RecyclerLruCache<K, V> extends LruCache<K, V> {

    @NotNull
    private n<? super K, ? super V, ? super V, Unit> a;

    public interface a<K, V> {
        void a(K r1, V r2, V r3);
    }

    public RecyclerLruCache(int r1) {
        super(r1);
        this.a = RecyclerLruCache$mListener$1.INSTANCE;
    }

    public final void a(@NotNull n<? super K, ? super V, ? super V, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "block");
        this.a = r2;
    }

    @Override // android.util.LruCache
    protected void entryRemoved(boolean r1, K r2, V r3, V r4) {
        super.entryRemoved(r1, r2, r3, r4);
        this.a.invoke(r2, r3, r4);
    }
}
