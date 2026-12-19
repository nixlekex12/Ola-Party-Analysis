package com.inmobi.media;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class yd {
    public byte a;

    @JvmField
    @NotNull
    public Map<String, Object> b;

    public yd(byte r1) {
        this.a = r1;
        this.b = new LinkedHashMap();
    }

    @Nullable
    public final <T> T a(@NotNull String r2, @NotNull Class<T> r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r3, "classType");
        Object r4 = this.b.get(r2);
        if (r3.isInstance(r4) == true) goto L7;
        return null;
    L7:
        return r3.cast(r4);
    }
}
