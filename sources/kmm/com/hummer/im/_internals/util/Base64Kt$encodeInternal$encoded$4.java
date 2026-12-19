package kmm.com.hummer.im._internals.util;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class Base64Kt$encodeInternal$encoded$4 extends Lambda implements Function1<Integer, Character> {
    final /* synthetic */ a $encoding;

    Base64Kt$encodeInternal$encoded$4(a r1) {
        this.$encoding = r1;
        super(1);
    }

    @NotNull
    public final Character invoke(int r2) {
        return Character.valueOf(this.$encoding.a().charAt(r2));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Character invoke(Integer r1) {
        return invoke(r1.intValue());
    }
}
