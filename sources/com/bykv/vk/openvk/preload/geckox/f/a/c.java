package com.bykv.vk.openvk.preload.geckox.f.a;

import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a {
    public c(File r1) {
        super(r1);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.f.a.a
    protected final InputStream a(File r4, String r5) throws IOException {
        File r0 = new File(r4, "res" + File.separator + r5);
        if (r0.getCanonicalPath().startsWith(r4.getCanonicalPath()) == false) goto L7;
        GeckoLogger.d("gecko-debug-tag", new Object[]{"NormalFileLoader, file:", r0.getAbsolutePath()});
        return new FileInputStream(r0.getCanonicalFile());
    L7:
        throw new IOException("file not found");
    }

    @Override // com.bykv.vk.openvk.preload.geckox.f.a.a
    protected final boolean b(File r4, String r5) throws IOException {
        return new File(r4, "res" + File.separator + r5).exists();
    }
}
