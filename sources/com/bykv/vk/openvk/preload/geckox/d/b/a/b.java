package com.bykv.vk.openvk.preload.geckox.d.b.a;

import android.net.Uri;
import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.buffer.stream.BufferOutputStream;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class b extends com.bykv.vk.openvk.preload.b.d<Pair<Uri, UpdatePackage>, Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> {
    private com.bykv.vk.openvk.preload.geckox.b g;
    private File h;

    public b() {
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    private Object a2(com.bykv.vk.openvk.preload.b.b<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> r9, Pair<Uri, UpdatePackage> r10) throws Throwable {
        GeckoLogger.d("gecko-debug-tag", new Object[]{"start download full zip file, channel:", ((UpdatePackage) r10.second).getChannel()});
        UpdatePackage r0 = (UpdatePackage) r10.second;
        String r11 = ((Uri) r10.first).toString();
        long r1 = r0.getFullPackage().getLength();
        File r4 = this.h;
        StringBuilder r5 = new StringBuilder();
        r5.append(r0.getAccessKey());
        String r6 = File.separator;
        r5.append(r6);
        r5.append(r0.getChannel());
        r5.append(r6);
        r5.append(r0.getVersion());
        r5.append("--updating");
        File r3 = new File(r4, r5.toString());
        r3.mkdirs();
        com.bykv.vk.openvk.preload.geckox.buffer.a r7 = com.bykv.vk.openvk.preload.geckox.buffer.a.a.a(new File(r3, "res.zip"), r1);
        this.g.d.downloadFile(r11, r1, new BufferOutputStream(r7));     // Catch: Throwable -> L10
        Object r12 = r9.a(new Pair(r7, r0));     // Catch: Throwable -> L7
        r7.e();
        return r12;
    L7:
        th = move-exception;
        r7.e();
        throw th;
    L10:
        th = move-exception;
        r7.e();
        throw new com.bykv.vk.openvk.preload.geckox.b.a("download full zip file failed, url:" + r11 + ", channel:" + r0.getChannel() + ", pkg id:" + r0.getFullPackage().getId() + ", caused by:" + th.getMessage(), th);
    }

    @Override // com.bykv.vk.openvk.preload.b.d
    public final /* bridge */ /* synthetic */ Object a(com.bykv.vk.openvk.preload.b.b<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> r1, Pair<Uri, UpdatePackage> r2) throws Throwable {
        return a2(r1, r2);
    }

    @Override // com.bykv.vk.openvk.preload.b.d
    public final void a(Object... r2) {
        super.a(r2);
        this.g = (com.bykv.vk.openvk.preload.geckox.b) r2[0];
        this.h = (File) r2[1];
    }
}
