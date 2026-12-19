package kotlin.coroutines;

import kotlin.Result;
import kotlin.SinceKotlin;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class e {
    @SinceKotlin
    public static final <T> void a(@NotNull Function1<? super c<? super T>, ? extends Object> r1, @NotNull c<? super T> r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "completion");
        c r3 = kotlin.coroutines.intrinsics.a.c(kotlin.coroutines.intrinsics.a.a(r1, r2));
        Result.a r4 = Result.Companion;
        r3.resumeWith(Result.m826constructorimpl(Unit.a));
    }

    @SinceKotlin
    public static final <R, T> void b(@NotNull Function2<? super R, ? super c<? super T>, ? extends Object> r1, R r2, @NotNull c<? super T> r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r3, "completion");
        c r4 = kotlin.coroutines.intrinsics.a.c(kotlin.coroutines.intrinsics.a.b(r1, r2, r3));
        Result.a r5 = Result.Companion;
        r4.resumeWith(Result.m826constructorimpl(Unit.a));
    }
}
