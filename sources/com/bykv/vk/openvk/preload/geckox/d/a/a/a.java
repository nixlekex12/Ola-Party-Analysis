package com.bykv.vk.openvk.preload.geckox.d.a.a;

import android.util.Pair;
import com.bykv.vk.openvk.preload.b.d;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.vk.openvk.preload.geckox.utils.g;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class a extends d<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>, Pair<File, UpdatePackage>> {
    public a() {
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    private static Object a2(com.bykv.vk.openvk.preload.b.b<Pair<File, UpdatePackage>> r4, Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage> r5) throws Throwable {
        GeckoLogger.d("gecko-debug-tag", new Object[]{"start check full single file channel:", ((UpdatePackage) r5.second).getChannel()});
        com.bykv.vk.openvk.preload.geckox.buffer.a r0 = (com.bykv.vk.openvk.preload.geckox.buffer.a) r5.first;
        UpdatePackage r6 = (UpdatePackage) r5.second;
        r0.b(0);
        g.a(new com.bykv.vk.openvk.preload.geckox.buffer.stream.a(r0), r6.getFullPackage().getMd5());     // Catch: Throwable -> L6
        r0.a();     // Catch: Throwable -> L6
        return r4.a(new Pair(r0.f(), r6));
    L6:
        th = move-exception;
        throw new com.bykv.vk.openvk.preload.geckox.b.b("check full single file failed, channel:" + r6.getChannel() + ", pkg id:" + r6.getFullPackage().getId() + ", caused by:" + th.getMessage(), th);
    }

    @Override // com.bykv.vk.openvk.preload.b.d
    public final /* bridge */ /* synthetic */ Object a(com.bykv.vk.openvk.preload.b.b<Pair<File, UpdatePackage>> r1, Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage> r2) throws Throwable {
        return a2(r1, r2);
    }
}
