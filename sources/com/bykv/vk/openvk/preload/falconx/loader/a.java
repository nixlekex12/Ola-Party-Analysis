package com.bykv.vk.openvk.preload.falconx.loader;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.geckox.f.b;
import com.bykv.vk.openvk.preload.geckox.g.c;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import java.io.File;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ILoader {
    public b a;
    public AtomicBoolean b;

    public a(Context r3, String r4, File r5) {
        this.b = new AtomicBoolean(false);
        if (r3 == null) goto L14;
        if (TextUtils.isEmpty(r4) == true) goto L12;
        if (r5 == null) goto L10;
        this.a = new b(r3, r4, r5);
        return;
    L10:
        throw new RuntimeException("resRootDir == null");
    L12:
        throw new RuntimeException("access key empty");
    L14:
        throw new RuntimeException("context == null");
    }

    @Override // com.bykv.vk.openvk.preload.falconx.loader.ILoader
    public final boolean exist(String r3) throws Exception {
        if (this.b.get() == true) goto L15;
        b r0 = this.a;
        if (r0.b.get() == true) goto L13;
        if (TextUtils.isEmpty(r3) == true) goto L11;
        com.bykv.vk.openvk.preload.geckox.f.a r1 = r0.a(r3.trim());
        return r1.a(r1.b).b(com.bykv.vk.openvk.preload.geckox.f.a.a(r1.b, r3));
    L11:
        throw new RuntimeException("relativePath empty");
    L13:
        throw new RuntimeException("released");
    L15:
        throw new RuntimeException("released!");
    }

    @Override // com.bykv.vk.openvk.preload.falconx.loader.ILoader
    public final Map<String, Long> getChannelVersion() {
        return this.a.a();
    }

    @Override // com.bykv.vk.openvk.preload.falconx.loader.ILoader
    public final InputStream getInputStream(String r4) throws Exception {
        if (this.b.get() == true) goto L15;
        GeckoLogger.d("WebOffline-falcon", new Object[]{"GeckoResLoader ready to load, file:", r4});
        b r0 = this.a;
        if (r0.b.get() == true) goto L13;
        if (TextUtils.isEmpty(r4) == true) goto L11;
        com.bykv.vk.openvk.preload.geckox.f.a r1 = r0.a(r4.trim());
        return r1.a(r1.b).a(com.bykv.vk.openvk.preload.geckox.f.a.a(r1.b, r4));
    L11:
        throw new RuntimeException("relativePath empty");
    L13:
        throw new RuntimeException("released");
    L15:
        throw new RuntimeException("released!");
    }

    @Override // com.bykv.vk.openvk.preload.falconx.loader.ILoader
    public final String getResRootDir() {
        return this.a.c;
    }

    @Override // com.bykv.vk.openvk.preload.falconx.loader.ILoader
    public final void release() throws Exception {
        if (this.b.getAndSet(true) == false) goto L5;
        return;
    L5:
        b r0 = this.a;
        if (r0.b.getAndSet(true) == true) goto L30;
        GeckoLogger.d("Loader", new Object[]{"release version res loader"});
        Map<String, com.bykv.vk.openvk.preload.geckox.f.a> r2 = r0.a;
        monitor-enter(r2);
        Iterator<com.bykv.vk.openvk.preload.geckox.f.a> r3 = r0.a.values().iterator();     // Catch: Throwable -> L27
    L11:
        if (r3.hasNext() == false) goto L24;
        com.bykv.vk.openvk.preload.geckox.f.a r4 = r3.next();     // Catch: Throwable -> L27
        if (r4.e.getAndSet(true) == true) goto L11;
        StringBuilder r6 = new StringBuilder();     // Catch: Throwable -> L27
        r6.append(r4.a);     // Catch: Throwable -> L27
        String r7 = File.separator;     // Catch: Throwable -> L27
        r6.append(r7);     // Catch: Throwable -> L27
        r6.append(r4.b);     // Catch: Throwable -> L27
        r6.append(r7);     // Catch: Throwable -> L27
        r6.append("select.lock");     // Catch: Throwable -> L27
        com.bykv.vk.openvk.preload.geckox.g.b r8 = com.bykv.vk.openvk.preload.geckox.g.b.a(r6.toString());     // Catch: Throwable -> L27
        GeckoLogger.d("gecko-file-lock", new Object[]{"channel version loader clean"});     // Catch: Throwable -> L27
    L21:
        th = move-exception;
        r8.a();     // Catch: Throwable -> L27
        throw th;     // Catch: Throwable -> L27
    L16:
        if (r4.c == null) goto L17;
        c.b(r4.c.getAbsolutePath() + r7 + "using.lock");     // Catch: Throwable -> L21
        r8.a();     // Catch: Throwable -> L27
        com.bykv.vk.openvk.preload.geckox.a.c.a(r4.a + r7 + r4.b);     // Catch: Throwable -> L27
        goto L11
    L17:
        r8.a();     // Catch: Throwable -> L27
        goto L11
    L24:
        r0.a.clear();     // Catch: Throwable -> L27
        monitor-exit(r2);     // Catch: Throwable -> L27
        return;
    L27:
        th = move-exception;
        throw th;
    }
}
