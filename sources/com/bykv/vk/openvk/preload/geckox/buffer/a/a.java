package com.bykv.vk.openvk.preload.geckox.buffer.a;

import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static com.bykv.vk.openvk.preload.geckox.buffer.a a(File r1, long r2) throws IOException {
        com.bykv.vk.openvk.preload.geckox.buffer.a r3 = b(r1, r2);
        GeckoLogger.d("gecko-debug-tag", new Object[]{"buffer type:" + r3.getClass()});
        return r3;
    }

    private static com.bykv.vk.openvk.preload.geckox.buffer.a b(File r4, long r5) throws IOException {
        if (r5 > 0) goto L16;
        return new b(r4);
    L6:
        e = move-exception;
        throw new IOException("create FileBuffer failed! file:" + r4.getAbsolutePath() + " caused by:" + e.getMessage(), e);
    L16:
        return new c(r5, r4);
    L11:
        e = move-exception;
        throw new RuntimeException("create random access file failed! file:" + r4.getAbsolutePath() + " caused by:" + e.getMessage(), e);
    }
}
