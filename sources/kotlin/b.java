package kotlin;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class b {

    @NotNull
    private static final Object a = null;

    static {
        Result.a r0 = Result.Companion;
        a = Result.m826constructorimpl(kotlin.coroutines.intrinsics.a.d());
    }

    public static final /* synthetic */ Object a() {
        return a;
    }

    @SinceKotlin
    @WasExperimental
    public static final <T, R> R b(@NotNull a<T, R> r1, T r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return (R) new d(r1.a(), r2).c();
    }
}
