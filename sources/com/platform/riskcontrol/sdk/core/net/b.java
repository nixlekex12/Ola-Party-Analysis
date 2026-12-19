package com.platform.riskcontrol.sdk.core.net;

import com.platform.riskcontrol.sdk.core.e;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class b {

    @NotNull
    public static final b a = null;
    private static a b;

    static {
        a = new b();
    }

    private b() {
    }

    @JvmStatic
    public static final void a(@NotNull e r1) {
        Intrinsics.checkNotNullParameter(r1, "config");
        r1.o();
        b = new c();
    }

    @JvmStatic
    @NotNull
    public static final a.b b(@NotNull a.C0603a r1) throws Exception {
        Intrinsics.checkNotNullParameter(r1, "request");
        a r0 = b;
        if (r0 != null) goto L5;
        Intrinsics.x("client");
        throw null;
    L5:
        return r0.a(r1);
    }
}
