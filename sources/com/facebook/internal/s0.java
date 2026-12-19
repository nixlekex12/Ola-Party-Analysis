package com.facebook.internal;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class s0 {

    @NotNull
    public static final s0 a = null;

    @NotNull
    private static final ConcurrentHashMap<String, JSONObject> b = null;

    static {
        a = new s0();
        b = new ConcurrentHashMap();
    }

    private s0() {
    }

    @JvmStatic
    @Nullable
    public static final JSONObject a(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "accessToken");
        return b.get(r1);
    }

    @JvmStatic
    public static final void b(@NotNull String r1, @NotNull JSONObject r2) {
        Intrinsics.checkNotNullParameter(r1, "key");
        Intrinsics.checkNotNullParameter(r2, "value");
        b.put(r1, r2);
    }
}
