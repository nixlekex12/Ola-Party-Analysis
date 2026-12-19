package kmm.com.hummer.im._internals.util;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class Base64Kt$decodeInternal$1 extends Lambda implements Function1<CharSequence, Integer> {
    final /* synthetic */ a $encoding;

    Base64Kt$decodeInternal$1(a r1) {
        this.$encoding = r1;
        super(1);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Integer invoke2(@NotNull CharSequence r9) {
        Intrinsics.checkNotNullParameter(r9, "it");
        return Integer.valueOf((((h.g0(this.$encoding.a(), r9.charAt(0), 0, false, 6, null) << 18) + (h.g0(this.$encoding.a(), r9.charAt(1), 0, false, 6, null) << 12)) + (h.g0(this.$encoding.a(), r9.charAt(2), 0, false, 6, null) << 6)) + h.g0(this.$encoding.a(), r9.charAt(3), 0, false, 6, null));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Integer invoke(CharSequence r1) {
        return invoke2(r1);
    }
}
