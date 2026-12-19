package com.bykv.vk.openvk.preload.geckox.d.a.a;

import android.util.Pair;
import com.bykv.vk.openvk.preload.b.d;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class c extends d<Pair<File, UpdatePackage>, Pair<String, Long>> {
    public c() {
    }

    @Override // com.bykv.vk.openvk.preload.b.d
    public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.b.b<Pair<String, Long>> r7, Pair<File, UpdatePackage> r8) throws Throwable {
        Pair<File, UpdatePackage> r9 = r8;
        GeckoLogger.d("gecko-debug-tag", new Object[]{"start active full single file, channel:", ((UpdatePackage) r9.second).getChannel()});
        File r0 = ((File) r9.first).getParentFile().getParentFile();
        long r1 = ((UpdatePackage) r9.second).getVersion();
        File r3 = new File(r0.getParentFile(), String.valueOf(r1));
        com.bykv.vk.openvk.preload.geckox.utils.c.a(r3);
        if (r0.renameTo(r3) == false) goto L7;
        return r7.a(new Pair(((UpdatePackage) r9.second).getChannel(), Long.valueOf(r1)));
    L7:
        throw new RuntimeException("active full single file failed: " + r0.getAbsolutePath());
    }
}
