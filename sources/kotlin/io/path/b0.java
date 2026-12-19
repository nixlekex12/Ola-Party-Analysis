package kotlin.io.path;

import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
public final class b0 {
    public static final /* synthetic */ boolean a(o r0) {
        return c(r0);
    }

    public static final /* synthetic */ Object b(Path r0, LinkOption[] r1) {
        return d(r0, r1);
    }

    private static final boolean c(o r4) {
        o r0 = r4.c();
    L3:
        if (r0 == null) goto L15;
        if (r0.b() != null) goto L7;
    L18:
        if (z.a(r0.d(), r4.d()) == false) goto L14;
        return true;
    L14:
        r0 = r0.c();
        goto L3
    L7:
        if (r4.b() == null) goto L18;
        if (Intrinsics.c(r0.b(), r4.b()) == false) goto L14;
        return true;
    L15:
        return false;
    }

    private static final Object d(Path r2, LinkOption[] r3) {
        LinkOption[] r4 = (LinkOption[]) Arrays.copyOf(r3, r3.length);     // Catch: Throwable -> L4
        BasicFileAttributes r5 = a0.a(r2, BasicFileAttributes.class, (LinkOption[]) Arrays.copyOf(r4, r4.length));     // Catch: Throwable -> L4
        Intrinsics.checkNotNullExpressionValue(r5, "readAttributes(this, A::class.java, *options)");     // Catch: Throwable -> L4
        return e.a(r5);
    L4:
        return null;
    }
}
