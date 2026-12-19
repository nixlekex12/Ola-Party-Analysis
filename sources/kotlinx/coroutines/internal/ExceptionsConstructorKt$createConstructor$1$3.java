package kotlinx.coroutines.internal;

import java.lang.reflect.Constructor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class ExceptionsConstructorKt$createConstructor$1$3 extends Lambda implements Function1<Throwable, Throwable> {
    final /* synthetic */ Constructor<?> $constructor;

    ExceptionsConstructorKt$createConstructor$1$3(Constructor<?> r1) {
        this.$constructor = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Throwable invoke(Throwable r1) {
        return invoke2(r1);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Throwable invoke2(@NotNull Throwable r4) {
        Object r5 = this.$constructor.newInstance(new Object[]{r4});
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Throwable");
        return (Throwable) r5;
    }
}
