package kotlinx.serialization.modules;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class SerializersModuleBuildersKt$polymorphic$1 extends Lambda implements Function1 {
    public static final SerializersModuleBuildersKt$polymorphic$1 INSTANCE = null;

    static {
        INSTANCE = new SerializersModuleBuildersKt$polymorphic$1();
    }

    public SerializersModuleBuildersKt$polymorphic$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object r1) {
        invoke((b) r1);
        return Unit.a;
    }

    public final void invoke(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "$this$null");
    }
}
