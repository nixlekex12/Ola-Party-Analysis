package kotlinx.coroutines.internal;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class ExceptionsConstructorKt$createConstructor$nullResult$1 extends Lambda implements Function1 {
    public static final ExceptionsConstructorKt$createConstructor$nullResult$1 INSTANCE = null;

    static {
        INSTANCE = new ExceptionsConstructorKt$createConstructor$nullResult$1();
    }

    ExceptionsConstructorKt$createConstructor$nullResult$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object r1) {
        return invoke((Throwable) r1);
    }

    @Nullable
    public final Void invoke(@NotNull Throwable r1) {
        return null;
    }
}
