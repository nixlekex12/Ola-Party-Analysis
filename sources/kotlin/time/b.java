package kotlin.time;

import java.text.DecimalFormat;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class b {
    private static final boolean a = false;

    @NotNull
    private static final ThreadLocal<DecimalFormat>[] b = null;

    static {
        int r0 = 0;
        a = false;
        ThreadLocal<DecimalFormat>[] r2 = new ThreadLocal[4];
    L3:
        if (r0 >= 4) goto L5;
        r2[r0] = new ThreadLocal();
        r0 = r0 + 1;
        goto L3
    L5:
        b = r2;
    }

    public static final boolean a() {
        return a;
    }
}
