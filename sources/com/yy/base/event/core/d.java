package com.yy.base.event.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.utils.b0;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    private final a a;
    private final i b;
    private final AtomicInteger c;
    private final boolean d;
    private b e;

    public d(@Nullable i r2, @NonNull a r3, boolean r4) {
        this.e = new b();
        this.b = r2;
        this.a = r3;
        this.c = new AtomicInteger(0);
        this.d = r4;
    }

    public void a(@NonNull Object... r2) {
        this.e.b(r2);
    }

    @Nullable
    public <T> T b() {
        return (T) f(0);
    }

    @NonNull
    public a c() {
        return this.a;
    }

    @NonNull
    public b d() {
        return this.e;
    }

    @Nullable
    public i e() {
        return this.b;
    }

    @Nullable
    public <T> T f(int r2) {
        return (T) this.e.c(r2);
    }

    public <T> T g(@NonNull String r2) {
        return (T) this.e.d(r2);
    }

    public boolean h() {
        return b0.a(this.c.get(), 1);
    }

    public boolean i() {
        return this.d;
    }

    public void j(@NonNull String r2, @Nullable Object r3) {
        this.e.f(r2, r3);
    }

    public void k(@NonNull b r2) {
        this.e.e(r2);
    }
}
