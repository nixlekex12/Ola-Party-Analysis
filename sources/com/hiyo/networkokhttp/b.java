package com.hiyo.networkokhttp;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
final class b<T> implements Future<T> {
    public b() {
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean r1) {
        return true;
    }

    @Override // java.util.concurrent.Future
    @Nullable
    public T get() {
        return null;
    }

    @Override // java.util.concurrent.Future
    @Nullable
    public T get(long r1, @Nullable TimeUnit r3) {
        return null;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return true;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }
}
