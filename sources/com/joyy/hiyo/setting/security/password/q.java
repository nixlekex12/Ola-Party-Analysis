package com.joyy.hiyo.setting.security.password;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class q {

    @NotNull
    private String a;

    @NotNull
    private String b;

    @NotNull
    private String c;

    public q(@NotNull String r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "session");
        Intrinsics.checkNotNullParameter(r3, "countryCode");
        Intrinsics.checkNotNullParameter(r4, "phoneNum");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }
}
