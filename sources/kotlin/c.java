package kotlin;

import kotlin.coroutines.RestrictsSuspension;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
@RestrictsSuspension
@WasExperimental
public abstract class c<T, R> {
    private c() {
    }

    public /* synthetic */ c(DefaultConstructorMarker r1) {
        this();
    }

    @Nullable
    public abstract Object b(T r1, @NotNull kotlin.coroutines.c<? super R> r2);
}
