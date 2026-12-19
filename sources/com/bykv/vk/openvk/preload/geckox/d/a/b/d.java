package com.bykv.vk.openvk.preload.geckox.d.a.b;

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
    private static Object a2(com.bykv.vk.openvk.preload.b.b<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> r8, Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage> r9) throws Throwable {
        GeckoLogger.d("gecko-debug-tag", new Object[]{"start merge patch single file, channel:", ((UpdatePackage) r9.second).getChannel()});
        com.bykv.vk.openvk.preload.geckox.buffer.a r0 = (com.bykv.vk.openvk.preload.geckox.buffer.a) r9.first;
        File r1 = r0.f();
        r0.a();
        r0.e();
        File r2 = r1.getParentFile().getParentFile();
        UpdatePackage r10 = (UpdatePackage) r9.second;
        StringBuilder r4 = new StringBuilder();
        r4.append(r10.getLocalVersion());
        String r5 = File.separator;
        r4.append(r5);
        r4.append("res");
        File r3 = new File(r2, r4.toString());
        File[] r6 = r3.listFiles();
        if (r6 == null) goto L23;
        if (r6.length == 0) goto L23;
        File r7 = r6[0];
        File r11 = new File(r1.getParentFile(), "res" + r5 + com.bykv.vk.openvk.preload.geckox.d.a.a.b.a(r10, r10.getFullPackage().getUrlList().get(0)));
        com.bykv.vk.openvk.preload.geckox.utils.c.a(r11);
        BsPatch.a(r7, r1, r11.getParentFile(), r11.getName());     // Catch: Throwable -> L15 Exception -> L17
        com.bykv.vk.openvk.preload.geckox.utils.c.a(r1);
        com.bykv.vk.openvk.preload.geckox.buffer.a r12 = com.bykv.vk.openvk.preload.geckox.buffer.a.a.a(r11, r11.length());
        Object r13 = r8.a(new Pair(r12, r10));     // Catch: Throwable -> L12
        r12.e();
        return r13;
    L12:
        th = move-exception;
        r12.e();
        throw th;
    L15:
        th = move-exception;
        com.bykv.vk.openvk.preload.geckox.utils.c.a(r1);
        throw th;
    L17:
        e = move-exception;
        throw new RuntimeException("merge patch single file failed, channel：" + r10.getChannel() + ", pkg id:" + r10.getPatch().getId() + ", caused by:" + e.getMessage(), e);     // Catch: Throwable -> L15
    L23:
        throw new RuntimeException("can not found old full single file,:" + r3.getAbsolutePath());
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
