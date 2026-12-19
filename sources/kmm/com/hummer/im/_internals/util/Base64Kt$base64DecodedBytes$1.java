package kmm.com.hummer.im._internals.util;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class Base64Kt$base64DecodedBytes$1 extends Lambda implements Function1<Integer, Byte> {
    public static final Base64Kt$base64DecodedBytes$1 INSTANCE = null;

    static {
        INSTANCE = new Base64Kt$base64DecodedBytes$1();
    }

    Base64Kt$base64DecodedBytes$1() {
        super(1);
    }

    @NotNull
    public final Byte invoke(int r1) {
        return Byte.valueOf((byte) r1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Byte invoke(Integer r1) {
        return invoke(r1.intValue());
    }
}
