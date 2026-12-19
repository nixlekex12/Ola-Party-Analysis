package androidx.tracing;

import android.annotation.SuppressLint;
import android.os.Trace;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    private static long a;
    private static Method b;

    public static void a(@NonNull String r0) {
        c.a(r0);
    }

    public static void b() {
        c.b();
    }

    private static void c(@NonNull String r0, @NonNull Exception r1) {
        if ((r1 instanceof InvocationTargetException) == false) goto L10;
        Throwable r2 = r1.getCause();
        if ((r2 instanceof RuntimeException) == false) goto L9;
        throw ((RuntimeException) r2);
    L9:
        throw new RuntimeException(r2);
    }

    @SuppressLint({"NewApi"})
    public static boolean d() {
        if (b != null) goto L7;
        return a.a();
    L7:
        return e();
    }

    private static boolean e() {
    L8:
        e = move-exception;
        c("isTagEnabled", e);
        return false;
    L4:
        if (b != null) goto L6;
        a = Trace.class.getField("TRACE_TAG_APP").getLong(null);     // Catch: Exception -> L8
        b = Trace.class.getMethod("isTagEnabled", new Class[]{Long.TYPE});     // Catch: Exception -> L8
    L6:
        return ((Boolean) b.invoke(null, new Object[]{Long.valueOf(a)})).booleanValue();
    }
}
