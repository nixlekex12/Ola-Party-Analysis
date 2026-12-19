package com.hiyo.hgimage.webpanim.webpanim.decoder;

import android.util.Log;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.t;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class l implements com.bumptech.glide.load.h<k> {
    public l() {
    }

    @Override // com.bumptech.glide.load.a
    public /* bridge */ /* synthetic */ boolean a(Object r1, File r2, com.bumptech.glide.load.f r3) {
        return c((t) r1, r2, r3);
    }

    @Override // com.bumptech.glide.load.h
    public EncodeStrategy b(com.bumptech.glide.load.f r1) {
        return EncodeStrategy.SOURCE;
    }

    public boolean c(t<k> r1, File r2, com.bumptech.glide.load.f r3) {
        com.bumptech.glide.util.a.e(r1.get().c(), r2);     // Catch: IOException -> L5
        return true;
    L5:
        e = move-exception;
        if (com.bumptech.glide.util.m.u("WebpEncoder", 5) == false) goto L9;
        Log.w("WebpEncoder", "Failed to encode WebP drawable data", e);
    L9:
        return false;
    }
}
