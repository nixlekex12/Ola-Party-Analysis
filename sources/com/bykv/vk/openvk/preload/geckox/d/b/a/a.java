package com.bykv.vk.openvk.preload.geckox.d.b.a;

import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.vk.openvk.preload.geckox.utils.g;

/* JADX INFO: loaded from: classes.dex */
public class a extends com.bykv.vk.openvk.preload.b.d<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>, Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> {
    public a() {
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    private static Object a2(com.bykv.vk.openvk.preload.b.b<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> r4, Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage> r5) throws Throwable {
        GeckoLogger.d("gecko-debug-tag", new Object[]{"start check full zip file, channel:", ((UpdatePackage) r5.second).getChannel()});
        com.bykv.vk.openvk.preload.geckox.buffer.a r0 = (com.bykv.vk.openvk.preload.geckox.buffer.a) r5.first;
        UpdatePackage r1 = (UpdatePackage) r5.second;
        r0.b(0);
        g.a(new com.bykv.vk.openvk.preload.geckox.buffer.stream.a(r0), r1.getFullPackage().getMd5());     // Catch: Throwable -> L6
        return r4.a(r5);
    L6:
        th = move-exception;
        throw new com.bykv.vk.openvk.preload.geckox.b.b("check full zip file failed, channel:" + r1.getChannel() + ", pkg id:" + r1.getFullPackage().getId() + ", caused by:" + th.getMessage(), th);
    }

    @Override // com.bykv.vk.openvk.preload.b.d
    public final /* bridge */ /* synthetic */ Object a(com.bykv.vk.openvk.preload.b.b<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> r1, Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage> r2) throws Throwable {
        return a2(r1, r2);
    }
}
