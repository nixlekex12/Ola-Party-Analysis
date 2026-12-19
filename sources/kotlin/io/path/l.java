package kotlin.io.path;

import java.nio.file.FileSystemException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class l {
    private final int a;
    private int b;

    @NotNull
    private final List<Exception> c;

    @Nullable
    private Path d;

    public l(int r1) {
        this.a = r1;
        this.c = new ArrayList();
    }

    public /* synthetic */ l(int r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = 64;
    L5:
        this(r1);
    }

    public final void a(@NotNull Exception r4) {
        Intrinsics.checkNotNullParameter(r4, "exception");
        boolean r1 = true;
        this.b++;
        if (this.c.size() < this.a) goto L6;
        r1 = false;
    L6:
        if (r1 == true) goto L8;
        return;
    L8:
        if (this.d == null) goto L10;
        Throwable r5 = i.a(new FileSystemException(String.valueOf(this.d)), r4);
        Intrinsics.f(r5, "null cannot be cast to non-null type java.nio.file.FileSystemException");
        r4 = (FileSystemException) r5;
    L10:
        this.c.add(r4);
    }

    public final void b(@NotNull Path r2) {
        Intrinsics.checkNotNullParameter(r2, "name");
        Path r0 = this.d;
        if (r0 == null) goto L5;
        Path r3 = h.a(r0, r2);
    L6:
        this.d = r3;
        return;
    L5:
        r3 = null;
        goto L6
    }

    public final void c(@NotNull Path r3) {
        Intrinsics.checkNotNullParameter(r3, "name");
        Path r0 = this.d;
        Path r1 = null;
        if (r0 == null) goto L5;
        Path r2 = j.a(r0);
    L7:
        if (Intrinsics.c(r3, r2) == false) goto L14;
        Path r4 = this.d;
        if (r4 == null) goto L11;
        r1 = k.a(r4);
    L11:
        this.d = r1;
        return;
    L14:
        throw new IllegalArgumentException("Failed requirement.".toString());
    L5:
        r2 = null;
        goto L7
    }

    @NotNull
    public final List<Exception> d() {
        return this.c;
    }

    public final int e() {
        return this.b;
    }

    public final void f(@Nullable Path r1) {
        this.d = r1;
    }
}
