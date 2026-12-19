package com.bykv.vk.openvk.preload.geckox.d.b.b;

import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.vk.openvk.preload.geckox.utils.BsPatch;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class d extends com.bykv.vk.openvk.preload.b.d<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>, Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> {
    private com.bykv.vk.openvk.preload.geckox.b g;

    public d() {
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    private static Object a2(com.bykv.vk.openvk.preload.b.b<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> r6, Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage> r7) throws Throwable {
        GeckoLogger.d("gecko-debug-tag", new Object[]{"start merge patch zip file, channel:", ((UpdatePackage) r7.second).getChannel()});
        com.bykv.vk.openvk.preload.geckox.buffer.a r0 = (com.bykv.vk.openvk.preload.geckox.buffer.a) r7.first;
        File r1 = r0.f();
        r0.a();
        r0.e();
        File r2 = r1.getParentFile().getParentFile();
        UpdatePackage r8 = (UpdatePackage) r7.second;
        File r3 = new File(r2, r8.getLocalVersion() + File.separator + "res.zip");
        File r4 = new File(r1.getParentFile(), "res.zip");
        com.bykv.vk.openvk.preload.geckox.utils.c.a(r4);
        BsPatch.a(r3, r1, r4.getParentFile(), r4.getName());     // Catch: Throwable -> L11 Exception -> L13
        com.bykv.vk.openvk.preload.geckox.utils.c.a(r1);
        com.bykv.vk.openvk.preload.geckox.buffer.a r5 = com.bykv.vk.openvk.preload.geckox.buffer.a.a.a(r4, r4.length());
        Object r9 = r6.a(new Pair(r5, r8));     // Catch: Throwable -> L8
        r5.e();
        return r9;
    L8:
        th = move-exception;
        r5.e();
        throw th;
    L11:
        th = move-exception;
        com.bykv.vk.openvk.preload.geckox.utils.c.a(r1);
        throw th;
    L13:
        e = move-exception;
        throw new RuntimeException("merged patch zip file failed, channel：" + r8.getChannel() + ", pkg id:" + r8.getPatch().getId() + ", caused by:" + e.getMessage(), e);     // Catch: Throwable -> L11
    }

    @Override // com.bykv.vk.openvk.preload.b.d
    public final /* bridge */ /* synthetic */ Object a(com.bykv.vk.openvk.preload.b.b<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> r1, Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage> r2) throws Throwable {
        return a2(r1, r2);
    }

    @Override // com.bykv.vk.openvk.preload.b.d
    public final void a(Object... r2) {
        super.a(r2);
        this.g = (com.bykv.vk.openvk.preload.geckox.b) r2[0];
    }
}
