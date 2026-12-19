package kmm.com.hummer.im._internals;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class d {

    @NotNull
    public static final d a = null;

    static {
        a = new d();
    }

    private d() {
    }

    public final boolean a(@Nullable Object r5, @Nullable Object r6) {
        if (r5 != null) goto L6;
        if (r6 != null) goto L6;
        boolean r2 = true;
    L7:
        if (r5 == null) goto L10;
        if (r6 == null) goto L10;
        boolean r3 = true;
    L11:
        if (r2 == true) goto L18;
        if (r3 == true) goto L14;
    L16:
        return false;
    L14:
        if (Intrinsics.c(r5, r6) == false) goto L16;
        return true;
    L18:
        return true;
    L10:
        r3 = false;
    L6:
        r2 = false;
        goto L7
    }
}
