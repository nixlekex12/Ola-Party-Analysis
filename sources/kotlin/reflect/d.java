package kotlin.reflect;

import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.internal.LowPriorityInOverloadResolution;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@JvmName
@SourceDebugExtension
public final class d {
    /* JADX WARN: Multi-variable type inference failed */
    @SinceKotlin
    @NotNull
    @LowPriorityInOverloadResolution
    @WasExperimental
    public static final <T> T a(@NotNull c<T> r2, @Nullable Object r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        if (r2.d(r3) == false) goto L7;
        Intrinsics.f(r3, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.cast");
        return r3;
    L7:
        throw new ClassCastException("Value cannot be cast to " + r2.a());
    }
}
