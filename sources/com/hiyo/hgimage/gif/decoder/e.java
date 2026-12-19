package com.hiyo.hgimage.gif.decoder;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class e extends com.bumptech.glide.load.resource.drawable.b<pl.droidsonroids.gif.c> {

    @NotNull
    private final ByteBuffer b;

    public e(@Nullable pl.droidsonroids.gif.c r2, @NotNull ByteBuffer r3) {
        Intrinsics.checkNotNullParameter(r3, "buffer");
        super(r2);
        this.b = r3;
    }

    @Override // com.bumptech.glide.load.engine.t
    public void a() {
        ((pl.droidsonroids.gif.c) this.a).stop();
        ((pl.droidsonroids.gif.c) this.a).i();
    }

    @Override // com.bumptech.glide.load.engine.t
    @NotNull
    public Class<pl.droidsonroids.gif.c> b() {
        return pl.droidsonroids.gif.c.class;
    }

    @NotNull
    public final ByteBuffer d() {
        return this.b;
    }

    @Override // com.bumptech.glide.load.engine.t
    public int getSize() {
        return (int) ((pl.droidsonroids.gif.c) this.a).b();
    }

    @Override // com.bumptech.glide.load.resource.drawable.b, com.bumptech.glide.load.engine.o
    public void initialize() {
        ((pl.droidsonroids.gif.c) this.a).l(0).prepareToDraw();
    }
}
