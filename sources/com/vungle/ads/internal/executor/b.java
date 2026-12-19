package com.vungle.ads.internal.executor;

import com.vungle.ads.internal.util.o;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class b<T> implements Future<T> {

    @NotNull
    public static final a Companion = null;
    private static final String TAG = null;

    @Nullable
    private final Future<T> future;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final String getTAG() {
            return b.access$getTAG$cp();
        }
    }

    static {
        Companion = new a(null);
        TAG = b.class.getSimpleName();
    }

    public b(@Nullable Future<T> r1) {
        this.future = r1;
    }

    public static final /* synthetic */ String access$getTAG$cp() {
        return TAG;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean r2) {
        Future<T> r0 = this.future;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.cancel(r2);
    }

    @Override // java.util.concurrent.Future
    @Nullable
    public T get() {
        Future<T> r2 = this.future;     // Catch: ExecutionException -> L7 InterruptedException -> L9
        if (r2 == null) goto L13;
    L14:
        return r2.get();
    L13:
        return null;
    L9:
        o.a r3 = o.Companion;
        String r4 = TAG;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r3.w(r4, "future.get() Interrupted on Thread " + Thread.currentThread().getName());
        Thread.currentThread().interrupt();
        return null;
    L7:
        e = move-exception;
        o.a r5 = o.Companion;
        String r6 = TAG;
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");
        r5.e(r6, "error on execution", e);
        return null;
    }

    @Override // java.util.concurrent.Future
    @Nullable
    public T get(long r4, @NotNull TimeUnit r6) {
        Intrinsics.checkNotNullParameter(r6, "unit");
        Future<T> r2 = this.future;     // Catch: TimeoutException -> L7 ExecutionException -> L9 InterruptedException -> L11
        if (r2 == null) goto L15;
    L16:
        return r2.get(r4, r6);
    L15:
        return null;
    L11:
        o.a r5 = o.Companion;
        String r7 = TAG;
        Intrinsics.checkNotNullExpressionValue(r7, "TAG");
        r5.w(r7, "future.get() Interrupted on Thread " + Thread.currentThread().getName());
        Thread.currentThread().interrupt();
        return null;
    L9:
        e = move-exception;
        o.a r8 = o.Companion;
        String r9 = TAG;
        Intrinsics.checkNotNullExpressionValue(r9, "TAG");
        r8.e(r9, "error on execution", e);
        return null;
    L7:
        e = move-exception;
        o.a r10 = o.Companion;
        String r11 = TAG;
        Intrinsics.checkNotNullExpressionValue(r11, "TAG");
        r10.e(r11, "error on timeout", e);
        Intrinsics.checkNotNullExpressionValue(r11, "TAG");
        r10.w(r11, "future.get() Timeout on Thread " + Thread.currentThread().getName());
        return null;
    }

    @Nullable
    public final Future<T> getFuture() {
        return this.future;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        Future<T> r0 = this.future;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Future<T> r0 = this.future;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.isDone();
    }
}
