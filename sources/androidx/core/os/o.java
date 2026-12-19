package androidx.core.os;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class o {
    private static long a;
    private static Method b;
    private static Method c;
    private static Method d;
    private static Method e;

    @RequiresApi
    static class a {
        @DoNotInline
        static void a(String r0) {
            Trace.beginSection(r0);
        }

        @DoNotInline
        static void b() {
            Trace.endSection();
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 29) goto L11;
        a = Trace.class.getField("TRACE_TAG_APP").getLong(null);     // Catch: Exception -> L6
        Class r5 = Long.TYPE;     // Catch: Exception -> L6
        b = Trace.class.getMethod("isTagEnabled", new Class[]{r5});     // Catch: Exception -> L6
        Class r8 = Integer.TYPE;     // Catch: Exception -> L6
        c = Trace.class.getMethod("asyncTraceBegin", new Class[]{r5, String.class, r8});     // Catch: Exception -> L6
        d = Trace.class.getMethod("asyncTraceEnd", new Class[]{r5, String.class, r8});     // Catch: Exception -> L6
        e = Trace.class.getMethod("traceCounter", new Class[]{r5, String.class, r8});     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        Log.i("TraceCompat", "Unable to initialize via reflection.", e);
        return;
    }

    public static void a(@NonNull String r0) {
        a.a(r0);
    }

    public static void b() {
        a.b();
    }
}
