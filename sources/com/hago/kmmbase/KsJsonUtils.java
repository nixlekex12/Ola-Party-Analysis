package com.hago.kmmbase;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class KsJsonUtils {

    @NotNull
    public static final KsJsonUtils a = null;

    @NotNull
    private static final kotlin.j b = null;

    static {
        a = new KsJsonUtils();
        b = kotlin.k.b(KsJsonUtils$json$2.INSTANCE);
    }

    private KsJsonUtils() {
    }

    @NotNull
    public final kotlinx.serialization.json.a a() {
        return (kotlinx.serialization.json.a) b.getValue();
    }
}
