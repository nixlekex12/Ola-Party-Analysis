package kmm.com.hummer.im._internals.util;

import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class Base64Kt$encodeInternal$encoded$2 extends Lambda implements Function1<Triple<? extends Integer, ? extends Integer, ? extends Integer>, Integer> {
    public static final Base64Kt$encodeInternal$encoded$2 INSTANCE = null;

    static {
        INSTANCE = new Base64Kt$encodeInternal$encoded$2();
    }

    Base64Kt$encodeInternal$encoded$2() {
        super(1);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Integer invoke2(@NotNull Triple<Integer, Integer, Integer> r3) {
        Intrinsics.checkNotNullParameter(r3, "<name for destructuring parameter 0>");
        int r0 = r3.component1().intValue();
        int r1 = r3.component2().intValue();
        return Integer.valueOf((((r0 & 255) << 16) + ((r1 & 255) << 8)) + (r3.component3().intValue() & 255));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Integer invoke(Triple<? extends Integer, ? extends Integer, ? extends Integer> r1) {
        return invoke2(r1);
    }
}
