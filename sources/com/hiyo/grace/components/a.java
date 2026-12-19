package com.hiyo.grace.components;

import com.hiyo.grace.components.config.f;
import com.hiyo.grace.r0;
import com.hiyo.grace.s0;
import com.hiyo.grace.u;
import com.hiyo.netlibbase.NetLibProvider;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class a implements s0.a {

    @Nullable
    private final f a;

    public a(@Nullable f r1) {
        this.a = r1;
    }

    @Override // com.hiyo.grace.s0.a
    @Nullable
    public <T> s0<T, ? extends r0<?>> a(@NotNull u r2, @NotNull r0<?> r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "network");
        return NetLibProvider.a.a(r2, r3);
    }

    @Override // com.hiyo.grace.s0.a
    @NotNull
    public List<r0<?>> b(@NotNull u r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        NetLibProvider r0 = NetLibProvider.a;
        f r1 = this.a;
        if (r1 == null) goto L5;
        String r2 = r1.getConfig();
    L7:
        return r0.c(r3, r2);
    L5:
        r2 = null;
        goto L7
    }

    @Override // com.hiyo.grace.s0.a
    @NotNull
    public r0<?> c(@NotNull u r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "name");
        NetLibProvider r0 = NetLibProvider.a;
        f r1 = this.a;
        if (r1 == null) goto L5;
        String r2 = r1.getConfig();
    L6:
        r0<?> r5 = r0.e(r4, r3, r2);
        Intrinsics.e(r5);
        return r5;
    L5:
        r2 = null;
        goto L6
    }
}
