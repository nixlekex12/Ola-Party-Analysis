package com.bykv.vk.openvk.preload.geckox.d.a.a;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.bykv.vk.openvk.preload.b.d;
import com.bykv.vk.openvk.preload.geckox.buffer.stream.BufferOutputStream;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class b extends d<Pair<Uri, UpdatePackage>, Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> {
    private com.bykv.vk.openvk.preload.geckox.b g;
    private File h;

    public b() {
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    private Object a2(com.bykv.vk.openvk.preload.b.b<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> r12, Pair<Uri, UpdatePackage> r13) throws Throwable {
        GeckoLogger.d("gecko-debug-tag", new Object[]{"start download full single file channel:", ((UpdatePackage) r13.second).getChannel()});
        UpdatePackage r1 = (UpdatePackage) r13.second;
        String r14 = ((Uri) r13.first).toString();
        long r3 = r1.getFullPackage().getLength();
        File r6 = this.h;
        StringBuilder r7 = new StringBuilder();
        r7.append(r1.getAccessKey());
        String r8 = File.separator;
        r7.append(r8);
        r7.append(r1.getChannel());
        r7.append(r8);
        r7.append(r1.getVersion());
        r7.append("--updating");
        File r5 = new File(r6, r7.toString());
        r5.mkdirs();
        com.bykv.vk.openvk.preload.geckox.buffer.a r9 = com.bykv.vk.openvk.preload.geckox.buffer.a.a.a(new File(r5, "res" + r8 + a(r1, r14)), r3);
        this.g.d.downloadFile(r14, r3, new BufferOutputStream(r9));     // Catch: Throwable -> L19
        Object r15 = r12.a(new Pair(r9, r1));     // Catch: Throwable -> L10 Exception -> L12
        r9.e();     // Catch: Exception -> L7
    L9:
        return r15;
    L7:
        e = move-exception;
        GeckoLogger.w("gecko-debug-tag", "DownloadFullSingleFile-release:", e);
        goto L9
    L12:
        e = move-exception;
        throw e;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        r9.e();     // Catch: Exception -> L16
    L18:
        throw th;
    L16:
        e = move-exception;
        GeckoLogger.w("gecko-debug-tag", "DownloadFullSingleFile-release:", e);
    L19:
        th = move-exception;
        r9.e();
        throw new com.bykv.vk.openvk.preload.geckox.b.a("download full single file failed! url:" + r14 + ", channel:" + r1.getChannel() + ", pkg id:" + r1.getFullPackage().getId() + ", caused by:" + th.getMessage(), th);
    }

    public static String a(UpdatePackage r2, String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L14;
        int r4 = r3.lastIndexOf("/");
        if (r4 == (-1)) goto L12;
        String r5 = r3.substring(r4 + 1);
        if (TextUtils.isEmpty(r5) == true) goto L10;
        return r5;
    L10:
        throw new RuntimeException("url path illegal, url:".concat(r3));
    L12:
        throw new RuntimeException("url path illegal, url:".concat(r3));
    L14:
        throw new RuntimeException("url empty, channel:" + r2.getChannel());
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
