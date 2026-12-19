package com.google.common.util.concurrent;

import com.google.errorprone.annotations.DoNotMock;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes2.dex */
@DoNotMock
@ElementTypesAreNonnullByDefault
public interface m<V> extends Future<V> {
    void addListener(Runnable r1, Executor r2);
}
