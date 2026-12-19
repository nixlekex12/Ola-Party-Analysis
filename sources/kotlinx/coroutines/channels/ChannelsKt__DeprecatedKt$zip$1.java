package kotlinx.coroutines.channels;

import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class ChannelsKt__DeprecatedKt$zip$1 extends Lambda implements Function2 {
    public static final ChannelsKt__DeprecatedKt$zip$1 INSTANCE = null;

    static {
        INSTANCE = new ChannelsKt__DeprecatedKt$zip$1();
    }

    ChannelsKt__DeprecatedKt$zip$1() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
        return invoke(r1, r2);
    }

    @Override // kotlin.jvm.functions.Function2
    @NotNull
    public final Pair invoke(Object r1, Object r2) {
        return kotlin.o.a(r1, r2);
    }
}
