package io.objectbox.internal;

import io.objectbox.annotation.apihint.Internal;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes10.dex */
@Internal
public class e {
    private static final e b = null;
    private final Map<Class<?>, Map<String, Field>> a;

    static {
        b = new e();
    }

    public e() {
        this.a = new HashMap();
    }

    public static e b() {
        return b;
    }

    @Nonnull
    public synchronized Field a(Class<?> r3, String r4) {
        monitor-enter(this);
        Map<String, Field> r0 = this.a.get(r3);     // Catch: Throwable -> L15
        if (r0 != null) goto L6;
        r0 = new HashMap();     // Catch: Throwable -> L15
        this.a.put(r3, r0);     // Catch: Throwable -> L15
    L6:
        Field r1 = r0.get(r4);     // Catch: Throwable -> L15
        if (r1 == null) goto L18;
    L13:
        monitor-exit(this);
        return r1;
    L18:
        r1 = r3.getDeclaredField(r4);     // Catch: NoSuchFieldException -> L10 Throwable -> L15
        r1.setAccessible(true);     // Catch: NoSuchFieldException -> L10 Throwable -> L15
        r0.put(r4, r1);     // Catch: Throwable -> L15
        goto L13
    L10:
        e = move-exception;
        throw new IllegalStateException(e);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }
}
