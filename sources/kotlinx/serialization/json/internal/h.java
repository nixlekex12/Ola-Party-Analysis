package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class h {

    @NotNull
    public static final h a = null;

    @NotNull
    private static final kotlin.collections.i<char[]> b = null;
    private static int c;
    private static final int d = 0;

    static {
        a = new h();
        b = new kotlin.collections.i();
        Result.a r0 = Result.Companion;     // Catch: Throwable -> L5
        String r1 = System.getProperty("kotlinx.serialization.json.pool.size");     // Catch: Throwable -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "getProperty(\"kotlinx.ser…lization.json.pool.size\")");     // Catch: Throwable -> L5
        Object r2 = Result.m826constructorimpl(kotlin.text.h.n(r1));     // Catch: Throwable -> L5
    L8:
        if (Result.m832isFailureimpl(r2) == false) goto L10;
        r2 = null;
    L10:
        Integer r3 = (Integer) r2;
        if (r3 == null) goto L13;
        int r4 = r3.intValue();
    L14:
        d = r4;
        return;
    L13:
        r4 = 1048576;
    L5:
        th = move-exception;
        Result.a r5 = Result.Companion;
        r2 = Result.m826constructorimpl(kotlin.n.a(th));
        goto L8
    }

    private h() {
    }

    public final void a(@NotNull char[] r4) {
        Intrinsics.checkNotNullParameter(r4, "array");
        monitor-enter(this);
        int r0 = c;     // Catch: Throwable -> L10
        if ((r4.length + r0) >= d) goto L7;
        c = r0 + r4.length;     // Catch: Throwable -> L10
        b.addLast(r4);     // Catch: Throwable -> L10
    L7:
        Unit r5 = Unit.a;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final char[] b() {
        monitor-enter(this);
        char[] r0 = b.k();     // Catch: Throwable -> L12
        if (r0 == null) goto L7;
        c -= r0.length;     // Catch: Throwable -> L12
    L8:
        monitor-exit(this);
        if (r0 == null) goto L11;
        return r0;
    L11:
        return new char[TJ.FLAG_FORCESSE3];
    L7:
        r0 = null;
    L12:
        th = move-exception;
        throw th;
    }
}
