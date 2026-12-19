package com.joyy.hagorpc.internal;

import com.hago.kmmbase.LocalStorage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class a0 {

    @NotNull
    public static final a0 a = null;

    @Nullable
    private static LocalStorage b;

    static {
        a = new a0();
    }

    private a0() {
    }

    public static /* synthetic */ long b(a0 r0, String r1, long r2, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = 0;
    L6:
        return r0.a(r1, r2);
    }

    public final long a(@Nullable String r4, long r5) {
        LocalStorage r0 = b;
        if (r0 == null) goto L9;
        StringBuilder r1 = new StringBuilder();
        r1.append("reliable_broadcast_");
        if (r4 != null) goto L7;
        r4 = "";
    L7:
        r1.append(r4);
        return ((Number) r0.a(r1.toString(), Long.valueOf(r5))).longValue();
    L9:
        return r5;
    }

    @NotNull
    public final String c(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "sname");
        LocalStorage r0 = b;
        if (r0 == null) goto L9;
        String r6 = (String) r0.a("X_Routing_Key_" + r5, "");
        if (r6 != null) goto L8;
        return "";
    L8:
        return r6;
    L9:
        return "";
    }

    public final void d(@Nullable Object r3) {
        b = new LocalStorage("rpc_local_persistence", r3);
    }

    public final void e(@Nullable String r4, long r5) {
        LocalStorage r0 = b;
        if (r0 == null) goto L9;
        StringBuilder r1 = new StringBuilder();
        r1.append("reliable_broadcast_");
        if (r4 != null) goto L7;
        r4 = "";
    L7:
        r1.append(r4);
        r0.c(r1.toString(), Long.valueOf(r5));
        return;
    }

    public final void f(@NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r5, "sname");
        Intrinsics.checkNotNullParameter(r6, "key");
        LocalStorage r0 = b;
        String r2 = "";
        if (r0 == null) goto L9;
        String r1 = (String) r0.a("X_Routing_Key_" + r5, "");
        if (r1 == null) goto L9;
        r2 = r1;
    L9:
        if (Intrinsics.c(r2, r6) == true) goto L14;
        LocalStorage r3 = b;
        if (r3 == null) goto L15;
        r3.c("X_Routing_Key_" + r5, r6);
        return;
    L15:
        return;
    }
}
