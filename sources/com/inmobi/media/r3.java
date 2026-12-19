package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class r3 {

    @NotNull
    public static final r3 a = null;

    @NotNull
    public static final HashMap<String, Config> b = null;

    static {
        a = new r3();
        b = new HashMap();
    }

    public r3() {
    }

    @NotNull
    public final Config a(@Nullable String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "type");
        String r0 = b(r4, r5);
        HashMap<String, Config> r1 = b;
        Config r2 = r1.get(r0);
        if (r2 != null) goto L6;
        r2 = Config.Companion.a(r5, r4);
        r1.put(r0, r2);
    L6:
        return r2;
    }

    @NotNull
    public final String b(@Nullable String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "type");
        return r2 + '-' + r3;
    }
}
