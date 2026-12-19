package com.yy.appbase.degrade;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d<T> implements c<T> {
    public d() {
    }

    @Override // com.yy.appbase.degrade.c
    public void a() {
        c.a.d(this);
    }

    @Override // com.yy.appbase.degrade.c
    public void b() {
        c.a.e(this);
    }

    @Override // com.yy.appbase.degrade.c
    @NotNull
    public DiscardResult c(T r1, float r2, int r3, int r4) {
        return c.a.c(this, r1, r2, r3, r4);
    }

    @Override // com.yy.appbase.degrade.c
    @Nullable
    public List<T> d(@NotNull List<? extends T> r1, float r2, int r3, int r4) {
        return c.a.b(this, r1, r2, r3, r4);
    }

    @Override // com.yy.appbase.degrade.c
    public boolean e() {
        return c.a.a(this);
    }

    @Override // com.yy.appbase.degrade.c
    public boolean f(T r1) {
        return false;
    }
}
