package com.inmobi.media;

import androidx.annotation.VisibleForTesting;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class q0 {
    public final String a;

    @Nullable
    public String b;

    @Nullable
    public Boolean c;

    public q0() {
        String r0 = q0.class.getSimpleName();
        this.a = r0;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
    }

    @Nullable
    public final String a() {
        return this.b;
    }

    public final void a(@Nullable String r1) {
        this.b = r1;
    }

    @VisibleForTesting
    public final void a(boolean r3) {
        Intrinsics.checkNotNullExpressionValue(this.a, "TAG");
        this.c = Boolean.valueOf(r3);
    }

    public final String b() {
        return this.a;
    }

    @Nullable
    public final Boolean c() {
        return this.c;
    }
}
