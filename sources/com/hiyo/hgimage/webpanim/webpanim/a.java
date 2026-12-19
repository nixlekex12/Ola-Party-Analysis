package com.hiyo.hgimage.webpanim.webpanim;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.Registry;
import com.bumptech.glide.annotation.GlideModule;
import com.bumptech.glide.load.engine.bitmap_recycle.b;
import com.bumptech.glide.load.engine.bitmap_recycle.d;
import com.bumptech.glide.module.c;
import com.hiyo.hgimage.HGImageModuleDef;
import com.hiyo.hgimage.webpanim.webpanim.decoder.e;
import com.hiyo.hgimage.webpanim.webpanim.decoder.f;
import com.hiyo.hgimage.webpanim.webpanim.decoder.g;
import com.hiyo.hgimage.webpanim.webpanim.decoder.j;
import com.hiyo.hgimage.webpanim.webpanim.decoder.k;
import com.hiyo.hgimage.webpanim.webpanim.decoder.l;
import java.io.InputStream;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@GlideModule
public final class a extends c {
    public a() {
    }

    @Override // com.bumptech.glide.module.c
    public void registerComponents(@NotNull Context r8, @NotNull com.bumptech.glide.c r9, @NotNull Registry r10) {
        Intrinsics.checkNotNullParameter(r8, "context");
        Intrinsics.checkNotNullParameter(r9, "glide");
        Intrinsics.checkNotNullParameter(r10, "registry");
        d r0 = r9.g();
        Intrinsics.checkNotNullExpressionValue(r0, "glide.bitmapPool");
        b r11 = r9.f();
        Intrinsics.checkNotNullExpressionValue(r11, "glide.arrayPool");
        Resources r1 = r8.getResources();
        j r2 = new j(r10.g(), r1.getDisplayMetrics(), r0, r11);
        com.hiyo.hgimage.webpanim.webpanim.decoder.a r3 = new com.hiyo.hgimage.webpanim.webpanim.decoder.a(r11, r0);
        com.hiyo.hgimage.webpanim.webpanim.decoder.c r4 = new com.hiyo.hgimage.webpanim.webpanim.decoder.c(r2);
        f r5 = new f(r2, r11);
        com.hiyo.hgimage.webpanim.webpanim.decoder.d r6 = new com.hiyo.hgimage.webpanim.webpanim.decoder.d(r8, r11, r0);
        r10.q("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(r1, r4)).q("BitmapDrawable", InputStream.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(r1, r5)).q("Bitmap", ByteBuffer.class, Bitmap.class, new com.hiyo.hgimage.webpanim.webpanim.decoder.b(r3)).q("Bitmap", InputStream.class, Bitmap.class, new e(r3)).p(ByteBuffer.class, k.class, r6).p(InputStream.class, k.class, new g(r6, r11)).o(k.class, new l());
        com.hiyo.hgimage.d.a.b(HGImageModuleDef.WEBP_ANIM);
    }
}
