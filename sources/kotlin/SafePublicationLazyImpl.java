package kotlin;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class SafePublicationLazyImpl<T> implements j<T>, Serializable {

    @NotNull
    public static final a Companion = null;
    private static final AtomicReferenceFieldUpdater<SafePublicationLazyImpl<?>, Object> valueUpdater = null;

    @Nullable
    private volatile Object _value;

    /* JADX INFO: renamed from: final, reason: not valid java name */
    @NotNull
    private final Object f799final;

    @Nullable
    private volatile Function0<? extends T> initializer;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
        valueUpdater = AtomicReferenceFieldUpdater.newUpdater(SafePublicationLazyImpl.class, Object.class, "_value");
    }

    public SafePublicationLazyImpl(@NotNull Function0<? extends T> r2) {
        Intrinsics.checkNotNullParameter(r2, "initializer");
        this.initializer = r2;
        v r3 = v.a;
        this._value = r3;
        this.f799final = r3;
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
        Function0<? extends T> r2 = this.initializer;
        if (r2 == null) goto L12;
        T r3 = r2.invoke();
        if (androidx.concurrent.futures.a.a(valueUpdater, this, r1, r3) == false) goto L12;
        this.initializer = null;
        return r3;
    L12:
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
