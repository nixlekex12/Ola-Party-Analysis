package kotlinx.coroutines.internal;

import java.lang.reflect.Constructor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class ExceptionsConstructorKt$createConstructor$1$1 extends Lambda implements Function1<Throwable, Throwable> {
    final /* synthetic */ Constructor<?> $constructor;

    ExceptionsConstructorKt$createConstructor$1$1(Constructor<?> r1) {
        this.$constructor = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Throwable invoke(Throwable r1) {
        return invoke2(r1);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Throwable invoke2(@NotNull Throwable r5) {
        Object r6 = this.$constructor.newInstance(new Object[]{r5.getMessage(), r5});
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.Throwable");
        return (Throwable) r6;
    }
}
