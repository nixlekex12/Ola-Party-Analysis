package com.facebook.share.internal;

import android.os.Bundle;
import com.facebook.FacebookException;
import com.facebook.l;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public abstract class d {

    @Nullable
    private final l<?> a;

    public d(@Nullable l<?> r1) {
        this.a = r1;
    }

    public abstract void a(@NotNull com.facebook.internal.a r1);

    public abstract void b(@NotNull com.facebook.internal.a r1, @NotNull FacebookException r2);

    public abstract void c(@NotNull com.facebook.internal.a r1, @Nullable Bundle r2);
}
