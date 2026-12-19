package com.hiyo.hgimage.gif;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.annotation.Keep;
import com.bumptech.glide.Registry;
import com.bumptech.glide.annotation.GlideModule;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.module.c;
import com.hiyo.hgimage.HGImageModuleDef;
import com.hiyo.hgimage.gif.decoder.a;
import com.hiyo.hgimage.gif.decoder.b;
import com.hiyo.hgimage.gif.decoder.d;
import com.hiyo.hgimage.gif.decoder.f;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Keep
@GlideModule
public final class GifModuleRegistry extends c {
    public GifModuleRegistry() {
    }

    @Override // com.bumptech.glide.module.c
    public void registerComponents(@NotNull Context r9, @NotNull com.bumptech.glide.c r10, @NotNull Registry r11) {
        Intrinsics.checkNotNullParameter(r9, "context");
        Intrinsics.checkNotNullParameter(r10, "glide");
        Intrinsics.checkNotNullParameter(r11, "registry");
        List<ImageHeaderParser> r1 = r11.g();
        Intrinsics.checkNotNullExpressionValue(r1, "registry.imageHeaderParsers");
        b r12 = new b(r1);
        com.hiyo.hgimage.gif.decoder.c r2 = new com.hiyo.hgimage.gif.decoder.c();
        List<ImageHeaderParser> r6 = r11.g();
        Intrinsics.checkNotNullExpressionValue(r6, "registry.imageHeaderParsers");
        com.bumptech.glide.load.engine.bitmap_recycle.b r3 = r10.f();
        Intrinsics.checkNotNullExpressionValue(r3, "glide.arrayPool");
        Registry r13 = r11.q("Animation", InputStream.class, pl.droidsonroids.gif.c.class, new d(r6, r12, r3)).q("Animation", ByteBuffer.class, pl.droidsonroids.gif.c.class, r12).o(pl.droidsonroids.gif.c.class, new f());
        com.bumptech.glide.load.engine.bitmap_recycle.d r14 = r10.g();
        Intrinsics.checkNotNullExpressionValue(r14, "glide.bitmapPool");
        r13.t(Drawable.class, byte[].class, new a(r14, new com.bumptech.glide.load.resource.transcode.a(), new com.bumptech.glide.load.resource.transcode.d(), r2)).t(pl.droidsonroids.gif.c.class, byte[].class, r2);
        com.hiyo.hgimage.d.a.b(HGImageModuleDef.GIF);
    }
}
