package com.yy.hiyo.component.publicscreen.theme;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements c {
    private final int a;

    @NotNull
    private final c b;

    public a(int r2, @NotNull c r3) {
        Intrinsics.checkNotNullParameter(r3, "delegate");
        this.a = r2;
        this.b = r3;
    }

    @Override // com.yy.hiyo.component.publicscreen.theme.c
    public int C2() {
        return this.a;
    }

    @Override // com.yy.hiyo.component.publicscreen.theme.c
    public void a(boolean r2) {
        this.b.a(r2);
    }

    @Override // com.yy.hiyo.component.publicscreen.theme.c
    public boolean c() {
        return this.b.c();
    }

    @Override // com.yy.hiyo.component.publicscreen.theme.c
    @Nullable
    public h d(@Nullable String r2) {
        return this.b.d(r2);
    }
}
