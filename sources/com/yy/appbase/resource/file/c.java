package com.yy.appbase.resource.file;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends e {

    @NotNull
    private final ResPersistUtils.Dir g;

    @NotNull
    private final e h;

    public c(@NotNull ResPersistUtils.Dir r11, @NotNull e r12) {
        Intrinsics.checkNotNullParameter(r11, "dir");
        Intrinsics.checkNotNullParameter(r12, "info");
        super(r12.h(), r12.d(), r12.f(), 0, null, 24, null);
        this.g = r11;
        this.h = r12;
        i(r12.e());
    }

    @NotNull
    public final ResPersistUtils.Dir j() {
        return this.g;
    }

    @NotNull
    public final e k() {
        return this.h;
    }
}
