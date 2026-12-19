package kmm.com.hummer.im._internals.util;

import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class Base64Kt$encodeInternal$encoded$1 extends Lambda implements Function1<CharSequence, Triple<? extends Integer, ? extends Integer, ? extends Integer>> {
    public static final Base64Kt$encodeInternal$encoded$1 INSTANCE = null;

    static {
        INSTANCE = new Base64Kt$encodeInternal$encoded$1();
    }

    Base64Kt$encodeInternal$encoded$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Triple<? extends Integer, ? extends Integer, ? extends Integer> invoke(CharSequence r1) {
        return invoke2(r1);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Triple<Integer, Integer, Integer> invoke2(@NotNull CharSequence r5) {
        Intrinsics.checkNotNullParameter(r5, "it");
        return new Triple(Integer.valueOf(r5.charAt(0)), Integer.valueOf(r5.charAt(1)), Integer.valueOf(r5.charAt(2)));
    }
}
