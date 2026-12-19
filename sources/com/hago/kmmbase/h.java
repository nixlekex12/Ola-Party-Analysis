package com.hago.kmmbase;

import java.util.concurrent.LinkedBlockingQueue;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class h<T> {

    @NotNull
    private final LinkedBlockingQueue<T> a;

    public h() {
        this.a = new LinkedBlockingQueue();
    }

    public final void a(T r2) {
        this.a.offer(r2);
    }

    @Nullable
    public final T b() {
        return this.a.poll();
    }
}
