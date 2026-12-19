package com.hiyo.hgimage.grace;

import android.content.Context;
import com.bumptech.glide.Registry;
import com.bumptech.glide.annotation.GlideModule;
import com.bumptech.glide.load.model.g;
import com.hiyo.hgimage.HGImageModuleDef;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@GlideModule
public final class a extends com.bumptech.glide.module.c {
    public a() {
    }

    @Override // com.bumptech.glide.module.c
    public void registerComponents(@NotNull Context r2, @NotNull com.bumptech.glide.c r3, @NotNull Registry r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "glide");
        Intrinsics.checkNotNullParameter(r4, "registry");
        r4.u(g.class, InputStream.class, new b());
        com.hiyo.hgimage.d.a.b(HGImageModuleDef.GRACE);
    }
}
