package com.hiyo.hgimage;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements com.hiyo.hgimage.glide.k {

    @Nullable
    private c a;

    public a() {
    }

    @Override // com.hiyo.hgimage.glide.k
    public abstract boolean a();

    @Override // com.hiyo.hgimage.glide.k
    public boolean e() {
        return com.hiyo.hgimage.glide.k.a.a(this);
    }

    @Nullable
    public final c g() {
        return this.a;
    }

    @Nullable
    public abstract com.hiyo.hgimage.glide.monitor.a h();

    @Nullable
    public com.hiyo.hgimage.urlhandler.b i() {
        return null;
    }

    @Nullable
    public com.hiyo.hgimage.urlhandler.c j() {
        return null;
    }

    public abstract int k();

    @Nullable
    public abstract q l();

    @Override // com.hiyo.hgimage.glide.k
    @Nullable
    public abstract com.hiyo.hgimage.glide.j logger();

    public abstract boolean m(@NotNull String r1);

    public final void n(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "customCache");
        this.a = r2;
    }
}
