package com.yy.hiyo.share.hagoshare.data;

import com.yy.hiyo.share.base.g;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @NotNull
    private final CardData a;

    @NotNull
    private final Map<String, Object> b;

    @Nullable
    private final g c;

    public a(@NotNull CardData r2, @NotNull Map<String, ? extends Object> r3, @Nullable g r4) {
        Intrinsics.checkNotNullParameter(r2, "cardData");
        Intrinsics.checkNotNullParameter(r3, "ext");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public final CardData a() {
        return this.a;
    }

    @NotNull
    public final Map<String, Object> b() {
        return this.b;
    }

    @Nullable
    public final g c() {
        return this.c;
    }
}
