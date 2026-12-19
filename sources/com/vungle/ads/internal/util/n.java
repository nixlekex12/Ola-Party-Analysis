package com.vungle.ads.internal.util;

import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class n {

    @NotNull
    public static final n INSTANCE = null;

    static {
        INSTANCE = new n();
    }

    private n() {
    }

    @Nullable
    public final String getContentStringValue(@NotNull JsonObject r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "json");
        Intrinsics.checkNotNullParameter(r3, "key");
        return kotlinx.serialization.json.i.l((kotlinx.serialization.json.g) j0.i(r2, r3)).a();
    L5:
        return null;
    }
}
