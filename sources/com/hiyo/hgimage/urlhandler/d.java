package com.hiyo.hgimage.urlhandler;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    @NotNull
    private final LinkedHashMap<String, com.hiyo.hgimage.oss.a> a;

    public d() {
        this.a = new LinkedHashMap();
    }

    public static /* synthetic */ void c(d r0, com.hiyo.hgimage.oss.a r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = true;
    L5:
        r0.a(r1, r2);
    }

    public final void a(@Nullable com.hiyo.hgimage.oss.a r3, boolean r4) {
        if (r3 == null) goto L5;
        String r0 = r3.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(r0, "ossParamsProcessor.javaClass.name");
        b(r0, r3, r4);
        return;
    }

    public final void b(@NotNull String r2, @Nullable com.hiyo.hgimage.oss.a r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "key");
        if (r3 == null) goto L10;
        if (r4 == false) goto L6;
    L8:
        this.a.put(r2, r3);
        return;
    L6:
        if (this.a.containsKey(r2) == false) goto L8;
        return;
    }

    @NotNull
    public final LinkedHashMap<String, com.hiyo.hgimage.oss.a> d() {
        return this.a;
    }

    @Nullable
    public final com.hiyo.hgimage.oss.a e(@NotNull Class<?> r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        return this.a.get(r2.getName());
    }
}
