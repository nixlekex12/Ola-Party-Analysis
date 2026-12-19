package com.inmobi.media;

import com.inmobi.commons.utils.json.Constructor;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class v7<K, V> extends jc<Map<K, ? extends V>> {

    @NotNull
    public final Class<V> b;

    public v7(@NotNull Constructor<Map<K, V>> r2, @NotNull Class<V> r3) {
        Intrinsics.checkNotNullParameter(r2, "constructor");
        Intrinsics.checkNotNullParameter(r3, "valueClass");
        super(r2);
        this.b = r3;
    }
}
