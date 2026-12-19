package kmm.com.hummer.im._internals.bridge;

import android.content.Context;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class g {

    @NotNull
    public static final g a = null;

    static {
        a = new g();
    }

    private g() {
    }

    @NotNull
    public final String a(@NotNull String r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "fileName");
        Context r1 = kmm.com.hummer.im._internals.a.b;
        if (r1 == null) goto L5;
        File r2 = r1.getCacheDir();
    L6:
        File r0 = new File(r2, r3);
        if (r4 == false) goto L12;
        if (r0.exists() == false) goto L12;
        kotlin.io.g.w(r0);
    L12:
        if (r0.exists() == true) goto L14;
        r0.createNewFile();
    L14:
        String r5 = r0.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r5, "resultFile.absolutePath");
        return r5;
    L5:
        r2 = null;
        goto L6
    }

    @NotNull
    public final synchronized String b(@NotNull String r3) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r3, "filePath");     // Catch: Throwable -> L6
        String r4 = kotlin.io.g.k(new File(r3), null, 1, null);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r4;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean c(@NotNull String r3, @NotNull String r4) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r3, "filePath");     // Catch: Throwable -> L7
        Intrinsics.checkNotNullParameter(r4, "text");     // Catch: Throwable -> L7
        kotlin.io.g.n(new File(r3), r4, null, 2, null);     // Catch: Throwable -> L7
        monitor-exit(this);
        return true;
    L7:
        th = move-exception;
        throw th;
    }
}
