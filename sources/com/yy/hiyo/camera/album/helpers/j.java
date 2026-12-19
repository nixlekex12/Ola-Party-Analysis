package com.yy.hiyo.camera.album.helpers;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.bumptech.glide.load.DecodeFormat;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements com.yy.hiyo.camera.album.subscaleview.c {
    private final int a;

    public j(int r1) {
        this.a = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.camera.album.subscaleview.c
    @NotNull
    public Bitmap a(@NotNull Context r3, @NotNull Uri r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "uri");
        com.bumptech.glide.request.i r0 = new com.bumptech.glide.request.i().m(DecodeFormat.PREFER_ARGB_8888).h(com.bumptech.glide.load.engine.h.b).l();
        Intrinsics.checkNotNullExpressionValue(r0, "RequestOptions()\n       …\n            .fitCenter()");
        com.bumptech.glide.h<Bitmap> r5 = com.bumptech.glide.c.x(r3).f().G0(r4);
        R r6 = r5.s0(r0).l0(new m(-this.a)).z0(Integer.MIN_VALUE, Integer.MIN_VALUE).get();
        Intrinsics.checkNotNullExpressionValue(r6, "builder.get()");
        return (Bitmap) r6;
    }
}
