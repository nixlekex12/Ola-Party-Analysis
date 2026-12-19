package com.hgrouter.stat;

import android.os.SystemClock;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    @NotNull
    public static final a a = null;

    @Nullable
    private static InterfaceC0479a b;

    @NotNull
    private static Map<String, Long> c;

    /* JADX INFO: renamed from: com.hgrouter.stat.a$a, reason: collision with other inner class name */
    public interface InterfaceC0479a {
        void a(@NotNull String r1, boolean r2);
    }

    static {
        a = new a();
        c = new LinkedHashMap();
    }

    private a() {
    }

    @JvmStatic
    public static final void a(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "spanName");
        InterfaceC0479a r0 = b;
        if (r0 == null) goto L6;
        r0.a(r6, false);
    L6:
        if (com.yy.base.a.b == false) goto L13;
        Long r1 = c.get(r6);
        if (r1 == null) goto L14;
        long r2 = SystemClock.uptimeMillis() - r1.longValue();
        if (r2 <= 100) goto L15;
        com.yy.base.a.c("TimeStat", "spanName:" + r6 + " cost:" + r2, new Object[0]);
        return;
    L15:
        return;
    L14:
        return;
    }

    @JvmStatic
    public static final void b(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "spanName");
        InterfaceC0479a r0 = b;
        if (r0 == null) goto L6;
        r0.a(r3, true);
    L6:
        if (com.yy.base.a.b == false) goto L9;
        c.put(r3, Long.valueOf(SystemClock.uptimeMillis()));
        return;
    }
}
