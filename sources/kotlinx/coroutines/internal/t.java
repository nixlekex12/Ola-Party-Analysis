package kotlinx.coroutines.internal;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.v1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class t {

    @NotNull
    public static final t a = null;
    private static final boolean b = false;

    @JvmField
    @NotNull
    public static final v1 c = null;

    static {
        t r0 = new t();
        a = r0;
        b = e0.f("kotlinx.coroutines.fast.service.loader", true);
        c = r0.a();
    }

    private t() {
    }

    private final v1 a() {
    L25:
        th = move-exception;
        return u.b(th, null, 2, null);
    L4:
        if (b == false) goto L6;
        List<s> r0 = j.a.c();     // Catch: Throwable -> L25
    L7:
        Iterator<T> r2 = r0.iterator();     // Catch: Throwable -> L25
        if (r2.hasNext() == true) goto L10;
        Object r3 = null;
    L19:
        s r4 = (s) r3;     // Catch: Throwable -> L25
        if (r4 == null) goto L23;
        v1 r1 = u.e(r4, r0);     // Catch: Throwable -> L25
        if (r1 == null) goto L23;
        return r1;
    L23:
        return u.b(null, null, 3, null);
    L10:
        r3 = r2.next();     // Catch: Throwable -> L25
        if (r2.hasNext() == false) goto L19;
        int r5 = ((s) r3).a();     // Catch: Throwable -> L25
    L14:
        Object r6 = r2.next();     // Catch: Throwable -> L25
        int r7 = ((s) r6).a();     // Catch: Throwable -> L25
        if (r5 >= r7) goto L18;
        r3 = r6;
        r5 = r7;
    L18:
        if (r2.hasNext() == true) goto L14;
    L6:
        r0 = kotlin.sequences.k.C(kotlin.sequences.k.c(ServiceLoader.load(s.class, s.class.getClassLoader()).iterator()));     // Catch: Throwable -> L25
        goto L7
    }
}
