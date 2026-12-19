package kotlinx.coroutines.internal;

import java.lang.reflect.Constructor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
final class ExceptionsConstructorKt$createConstructor$1$2 extends Lambda implements Function1<Throwable, Throwable> {
    final /* synthetic */ Constructor<?> $constructor;

    ExceptionsConstructorKt$createConstructor$1$2(Constructor<?> r1) {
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
        Object r0 = this.$constructor.newInstance(new Object[]{r5.getMessage()});
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.Throwable");
        Throwable r1 = (Throwable) r0;
        r1.initCause(r5);
        return r1;
    }
}
