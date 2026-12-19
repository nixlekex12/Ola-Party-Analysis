package okio;

import java.io.Closeable;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final /* synthetic */ class Okio__OkioKt {
    @JvmName
    @NotNull
    public static final Sink blackhole() {
        return new BlackholeSink();
    }

    @NotNull
    public static final BufferedSink buffer(@NotNull Sink r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return new RealBufferedSink(r1);
    }

    @NotNull
    public static final BufferedSource buffer(@NotNull Source r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return new RealBufferedSource(r1);
    }

    public static final <T extends Closeable, R> R use(T r2, @NotNull Function1<? super T, ? extends R> r3) {
        Intrinsics.checkNotNullParameter(r3, "block");
        Throwable r0 = null;
        R r4 = r3.invoke(r2);     // Catch: Throwable -> L5
    L7:
        if (r2 != null) goto L18;
    L14:
        if (r0 != null) goto L17;
        Intrinsics.e(r4);
        return r4;
    L17:
        throw r0;
    L18:
        r2.close();     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        if (r0 != null) goto L13;
        r0 = th;
        goto L14
    L13:
        kotlin.e.a(r0, th);
    L5:
        th = move-exception;
        r0 = th;
        r4 = null;
        goto L7
    }
}
