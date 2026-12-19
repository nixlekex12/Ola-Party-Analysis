package kotlin;

import java.io.Serializable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class UnsafeLazyImpl<T> implements j<T>, Serializable {

    @Nullable
    private Object _value;

    @Nullable
    private Function0<? extends T> initializer;

    public UnsafeLazyImpl(@NotNull Function0<? extends T> r2) {
        Intrinsics.checkNotNullParameter(r2, "initializer");
        this.initializer = r2;
        this._value = v.a;
    }

    private final Object writeReplace() {
        return new InitializedLazyImpl(getValue());
    }

    @Override // kotlin.j
    public T getValue() {
        if (this._value != v.a) goto L6;
        Function0<? extends T> r0 = this.initializer;
        Intrinsics.e(r0);
        this._value = r0.invoke();
        this.initializer = null;
    L6:
        return (T) this._value;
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
