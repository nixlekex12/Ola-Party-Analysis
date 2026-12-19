package com.yy.hiyo.gamelist.home.data.parse;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a implements k0 {

    @NotNull
    private final j0 a;

    public a(@NotNull j0 r2) {
        Intrinsics.checkNotNullParameter(r2, "mainParser");
        this.a = r2;
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    public void a(boolean r1, boolean r2) {
        k0.a.a(this, r1, r2);
    }

    @NotNull
    public final j0 d() {
        return this.a;
    }
}
