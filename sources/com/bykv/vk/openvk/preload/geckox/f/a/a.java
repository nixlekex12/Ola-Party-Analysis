package com.bykv.vk.openvk.preload.geckox.f.a;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    private File a;

    public a(File r1) {
        this.a = r1;
    }

    protected abstract InputStream a(File r1, String r2) throws IOException;

    public final InputStream a(String r2) throws IOException {
        return a(this.a, r2);
    }

    protected abstract boolean b(File r1, String r2) throws IOException;

    public final boolean b(String r2) throws IOException {
        return b(this.a, r2);
    }
}
