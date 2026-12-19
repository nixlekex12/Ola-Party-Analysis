package kmm.com.hummer.im._internals.bridge;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class n {

    @NotNull
    public static final n a = null;

    static {
        a = new n();
    }

    private n() {
    }

    @NotNull
    public final String a() {
        String r0 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(r0, "randomUUID().toString()");
        return r0;
    }
}
