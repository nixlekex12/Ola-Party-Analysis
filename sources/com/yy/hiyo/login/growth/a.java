package com.yy.hiyo.login.growth;

import com.yy.hiyo.login.phone.windows.PhoneLoginWindow;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a {
    private final long a;

    @NotNull
    private final PhoneLoginWindow b;

    public a(long r2, @NotNull PhoneLoginWindow r4) {
        Intrinsics.checkNotNullParameter(r4, "window");
        this.a = r2;
        this.b = r4;
    }

    public final long a() {
        return this.a;
    }

    @NotNull
    public final PhoneLoginWindow b() {
        return this.b;
    }
}
