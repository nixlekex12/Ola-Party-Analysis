package com.bumptech.glide.load.engine.cache;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class d implements com.bumptech.glide.load.engine.cache.a.InterfaceC0158a {
    private final long a;
    private final a b;

    public interface a {
        File a();
    }

    public d(a r1, long r2) {
        this.a = r2;
        this.b = r1;
    }

    @Override // com.bumptech.glide.load.engine.cache.a.InterfaceC0158a
    public com.bumptech.glide.load.engine.cache.a build() {
        File r0 = this.b.a();
        if (r0 != null) goto L6;
        return null;
    L6:
        if (r0.isDirectory() == true) goto L12;
        if (r0.mkdirs() == true) goto L12;
        return null;
    L12:
        return e.c(r0, this.a);
    }
}
