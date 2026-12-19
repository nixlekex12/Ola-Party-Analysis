package kmm.com.hummer.im._internals.util;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.Sequence;
import kotlin.sequences.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class Base64Kt$encodeInternal$encoded$3 extends Lambda implements Function1<Integer, Sequence<? extends Integer>> {
    public static final Base64Kt$encodeInternal$encoded$3 INSTANCE = null;

    static {
        INSTANCE = new Base64Kt$encodeInternal$encoded$3();
    }

    Base64Kt$encodeInternal$encoded$3() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Sequence<? extends Integer> invoke(Integer r1) {
        return invoke(r1.intValue());
    }

    @NotNull
    public final Sequence<Integer> invoke(int r4) {
        return k.k(new Integer[]{Integer.valueOf((r4 >> 18) & 63), Integer.valueOf((r4 >> 12) & 63), Integer.valueOf((r4 >> 6) & 63), Integer.valueOf(r4 & 63)});
    }
}
