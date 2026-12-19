package kotlin.io;

import java.io.Closeable;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@JvmName
public final class b {
    @SinceKotlin
    @PublishedApi
    public static final void a(@Nullable Closeable r0, @Nullable Throwable r1) {
        if (r0 == null) goto L12;
        if (r1 != null) goto L10;
        r0.close();
        return;
    L10:
        r0.close();     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        kotlin.e.a(r1, th);
        return;
    }
}
