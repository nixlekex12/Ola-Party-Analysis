package kotlin;

import java.io.Serializable;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class InitializedLazyImpl<T> implements j<T>, Serializable {
    private final T value;

    public InitializedLazyImpl(T r1) {
        this.value = r1;
    }

    @Override // kotlin.j
    public T getValue() {
        return this.value;
    }

    @Override // kotlin.j
    public boolean isInitialized() {
        return true;
    }

    @NotNull
    public String toString() {
        return String.valueOf(getValue());
    }
}
