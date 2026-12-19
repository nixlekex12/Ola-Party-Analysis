package com.yy.hiyo.im.session.base.data;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    @NotNull
    private final List<String> a;
    private final int b;

    public d(@NotNull List<String> r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "avatarList");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final List<String> a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }
}
