package kmm.com.hummer.im._internals;

import kmm.com.hummer.im.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class HummerException extends Exception {

    @NotNull
    private final f error;

    public HummerException(int r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r3, "infoObject");
        this(new f(r2, r3.toString()));
    }

    public HummerException(@NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "error");
        super(r2.toString());
        this.error = r2;
    }

    @NotNull
    public final f getError() {
        return this.error;
    }
}
