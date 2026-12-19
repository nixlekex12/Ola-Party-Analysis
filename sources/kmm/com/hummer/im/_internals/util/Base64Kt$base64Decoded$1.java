package kmm.com.hummer.im._internals.util;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class Base64Kt$base64Decoded$1 extends Lambda implements Function1<Integer, Character> {
    public static final Base64Kt$base64Decoded$1 INSTANCE = null;

    static {
        INSTANCE = new Base64Kt$base64Decoded$1();
    }

    Base64Kt$base64Decoded$1() {
        super(1);
    }

    @NotNull
    public final Character invoke(int r1) {
        return Character.valueOf((char) r1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Character invoke(Integer r1) {
        return invoke(r1.intValue());
    }
}
