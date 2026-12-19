package tv.athena.core.axis;

import android.util.Log;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class b {
    private static final ConcurrentHashMap<Class<?>, Object> a = null;
    public static final a b = null;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final <T> T a(@NotNull Class<T> r6) {
            Intrinsics.g(r6, "clazz");
            T r0 = (T) b.a().get(r6);
            if (r0 != null) goto L35;
            monitor-enter(r6);
            Object r1 = b.a().get(r6);     // Catch: Throwable -> L27 Exception -> L29
            if (r1 != null) goto L23;
            Object r2 = Class.forName(r6.getCanonicalName() + "$$AxisBinder").newInstance();     // Catch: Throwable -> L27 Exception -> L29
            if ((r2 instanceof d) == true) goto L11;
            r2 = null;
        L11:
            d r3 = (d) r2;     // Catch: Throwable -> L27 Exception -> L29
            if (r3 == null) goto L14;
            r1 = r3.buildAxisPoint(r6);     // Catch: Throwable -> L27 Exception -> L29
        L16:
            if ((r1 instanceof c) == true) goto L18;
            Object r4 = null;
        L19:
            c r5 = (c) r4;     // Catch: Throwable -> L27 Exception -> L29
            if (r5 == null) goto L22;
            r5.init();     // Catch: Throwable -> L27 Exception -> L29
        L22:
            b.a().put(r6, r1);     // Catch: Throwable -> L27 Exception -> L29
        L18:
            r4 = r1;
            goto L19
        L14:
            r1 = null;
        L23:
            r0 = (T) r1;
            Unit r7 = Unit.a;     // Catch: Throwable -> L27
            monitor-exit(r6);
        L27:
            th = move-exception;
            throw th;
        L29:
            e = move-exception;
            Log.e("AxisCenter", "newInstance Axis Service fail, " + e);     // Catch: Throwable -> L27
            return null;
        L35:
            return r0;
        }
    }

    static {
        b = new a(null);
        a = new ConcurrentHashMap();
    }

    public static final /* synthetic */ ConcurrentHashMap a() {
        return a;
    }
}
