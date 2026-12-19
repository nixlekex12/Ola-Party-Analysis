package kotlin;

import java.io.Serializable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class SynchronizedLazyImpl<T> implements j<T>, Serializable {

    @Nullable
    private volatile Object _value;

    @Nullable
    private Function0<? extends T> initializer;

    @NotNull
    private final Object lock;

    public SynchronizedLazyImpl(@NotNull Function0<? extends T> r2, @Nullable Object r3) {
        Intrinsics.checkNotNullParameter(r2, "initializer");
        this.initializer = r2;
        this._value = v.a;
        if (r3 != null) goto L5;
        r3 = this;
    L5:
        this.lock = r3;
    }

    public /* synthetic */ SynchronizedLazyImpl(Function0 r1, Object r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    private final Object writeReplace() {
        return new InitializedLazyImpl(getValue());
    }

    @Override // kotlin.j
    public T getValue() {
        T r0 = (T) this._value;
        v r1 = v.a;
        if (r0 == r1) goto L5;
        return r0;
    L5:
        Object r2 = this.lock;
        monitor-enter(r2);
        T r3 = (T) this._value;
        if (r3 != r1) goto L11;
        Function0<? extends T> r4 = this.initializer;     // Catch: Throwable -> L13
        Intrinsics.e(r4);     // Catch: Throwable -> L13
        r3 = r4.invoke();     // Catch: Throwable -> L13
        this._value = r3;     // Catch: Throwable -> L13
        this.initializer = null;     // Catch: Throwable -> L13
    L11:
        monitor-exit(r2);
        return r3;
    L13:
        th = move-exception;
        throw th;
    }

    @Override // kotlin.j
    public boolean isInitialized() {
        if (this._value == v.a) goto L5;
        return true;
    L5:
        return false;
    }

    @NotNull
    public String toString() {
        if (isInitialized() == true) goto L7;
        return "Lazy value not initialized yet.";
    L7:
        return String.valueOf(getValue());
    }
}
