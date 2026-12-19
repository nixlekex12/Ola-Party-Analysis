package com.hiyo.hgimage.gif.decoder;

import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.t;
import com.bumptech.glide.load.g;
import com.bumptech.glide.load.resource.gif.i;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class d implements g<InputStream, pl.droidsonroids.gif.c> {

    @NotNull
    private final List<ImageHeaderParser> a;

    @NotNull
    private final g<ByteBuffer, pl.droidsonroids.gif.c> b;

    @NotNull
    private final com.bumptech.glide.load.engine.bitmap_recycle.b c;

    /* JADX WARN: Multi-variable type inference failed */
    public d(@NotNull List<? extends ImageHeaderParser> r2, @NotNull g<ByteBuffer, pl.droidsonroids.gif.c> r3, @NotNull com.bumptech.glide.load.engine.bitmap_recycle.b r4) {
        Intrinsics.checkNotNullParameter(r2, "parsers");
        Intrinsics.checkNotNullParameter(r3, "byteBufferDecoder");
        Intrinsics.checkNotNullParameter(r4, "byteArrayPool");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @Override // com.bumptech.glide.load.g
    public /* bridge */ /* synthetic */ boolean a(InputStream r1, com.bumptech.glide.load.f r2) {
        return d(r1, r2);
    }

    @Override // com.bumptech.glide.load.g
    public /* bridge */ /* synthetic */ t<pl.droidsonroids.gif.c> b(InputStream r1, int r2, int r3, com.bumptech.glide.load.f r4, com.bumptech.glide.load.engine.g.b r5) {
        return c(r1, r2, r3, r4, r5);
    }

    @Nullable
    public t<pl.droidsonroids.gif.c> c(@NotNull InputStream r7, int r8, int r9, @NotNull com.bumptech.glide.load.f r10, @Nullable com.bumptech.glide.load.engine.g.b r11) {
        Intrinsics.checkNotNullParameter(r7, "source");
        Intrinsics.checkNotNullParameter(r10, "options");
        ByteBuffer r1 = ByteBuffer.wrap(kotlin.io.a.c(r7));
        return this.b.b(r1, r8, r9, r10, r11);
    }

    public boolean d(@NotNull InputStream r4, @NotNull com.bumptech.glide.load.f r5) throws IOException {
        Intrinsics.checkNotNullParameter(r4, "source");
        Intrinsics.checkNotNullParameter(r5, "options");
        Object r6 = r5.c(i.b);
        Intrinsics.e(r6);
        boolean r7 = !((Boolean) r6).booleanValue();
        if (com.bumptech.glide.load.b.f(this.a, r4, this.c) != ImageHeaderParser.ImageType.GIF) goto L5;
        boolean r8 = true;
    L6:
        if (r7 == false) goto L9;
        if (r8 == false) goto L9;
        return true;
    L9:
        return false;
    L5:
        r8 = false;
        goto L6
    }
}
