package com.hiyo.hgimage.gif.decoder;

import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.t;
import com.bumptech.glide.load.h;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class f implements h<pl.droidsonroids.gif.c> {
    public f() {
    }

    @Override // com.bumptech.glide.load.a
    public /* bridge */ /* synthetic */ boolean a(Object r1, File r2, com.bumptech.glide.load.f r3) {
        return c((t) r1, r2, r3);
    }

    @Override // com.bumptech.glide.load.h
    @NotNull
    public EncodeStrategy b(@NotNull com.bumptech.glide.load.f r2) {
        Intrinsics.checkNotNullParameter(r2, "options");
        return EncodeStrategy.SOURCE;
    }

    public boolean c(@NotNull t<pl.droidsonroids.gif.c> r2, @NotNull File r3, @NotNull com.bumptech.glide.load.f r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r3, "file");
        Intrinsics.checkNotNullParameter(r4, "options");
        if ((r2 instanceof e) == true) goto L11;
    L9:
        return false;
    L11:
        com.bumptech.glide.util.a.e(((e) r2).d(), r3);     // Catch: IOException -> L7
        return true;
    L7:
        e = move-exception;
        e.printStackTrace();
        goto L9
    }
}
