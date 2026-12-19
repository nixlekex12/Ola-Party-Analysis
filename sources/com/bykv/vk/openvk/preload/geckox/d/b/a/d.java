package com.bykv.vk.openvk.preload.geckox.d.b.a;

import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.vk.openvk.preload.geckox.utils.k;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class d extends com.bykv.vk.openvk.preload.b.d<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>, Pair<File, UpdatePackage>> {
    public d() {
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    private static Object a2(com.bykv.vk.openvk.preload.b.b<Pair<File, UpdatePackage>> r5, Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage> r6) throws Throwable {
        GeckoLogger.d("gecko-debug-tag", new Object[]{"start unzip full zip file, channel:", ((UpdatePackage) r6.second).getChannel()});
        com.bykv.vk.openvk.preload.geckox.buffer.a r0 = (com.bykv.vk.openvk.preload.geckox.buffer.a) r6.first;
        r0.b(0);
        UpdatePackage r7 = (UpdatePackage) r6.second;
        File r1 = r0.f().getParentFile();
        k.a(new com.bykv.vk.openvk.preload.geckox.buffer.stream.a(r0), r1.getAbsolutePath(), r7.getChannel());     // Catch: Exception -> L10
        r0.a();     // Catch: Exception -> L10
        File r2 = new File(r1, "res");
        com.bykv.vk.openvk.preload.geckox.utils.c.a(r2);
        if (new File(r1, r7.getChannel()).renameTo(r2) == false) goto L9;
        return r5.a(new Pair(r0.f(), r7));
    L9:
        throw new RuntimeException("rename unziped full zip file failed:" + r1.getAbsolutePath() + ", dest:" + r2.getAbsolutePath() + ", exist?" + r2.exists());
    L10:
        e = move-exception;
        throw new RuntimeException("unzip full zip file failed, channel:" + r7.getChannel() + ", pkg id:" + r7.getFullPackage().getId() + ", dir:" + r1.getAbsolutePath() + ", caused by:" + e.getMessage(), e);
    }

    @Override // com.bykv.vk.openvk.preload.b.d
    public final /* bridge */ /* synthetic */ Object a(com.bykv.vk.openvk.preload.b.b<Pair<File, UpdatePackage>> r1, Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage> r2) throws Throwable {
        return a2(r1, r2);
    }
}
