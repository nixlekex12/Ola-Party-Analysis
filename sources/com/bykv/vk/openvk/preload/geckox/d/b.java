package com.bykv.vk.openvk.preload.geckox.d;

import com.bykv.vk.openvk.preload.b.j;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class b extends j<UpdatePackage, UpdatePackage> {
    public b() {
    }

    @Override // com.bykv.vk.openvk.preload.b.j
    public final /* synthetic */ String a(UpdatePackage r8) {
        UpdatePackage r9 = r8;
        UpdatePackage.Package r0 = r9.getPatch();
        if (r0 != null) goto L6;
        GeckoLogger.d("gecko-debug-tag", new Object[]{"start full update, channel:", r9.getChannel()});
        return "full";
    L6:
        List<String> r1 = r0.getUrlList();
        if (r1 != null) goto L9;
    L13:
        GeckoLogger.d("gecko-debug-tag", new Object[]{"start full update, channel:", r9.getChannel()});
        return "full";
    L9:
        if (r1.isEmpty() == true) goto L13;
        GeckoLogger.d("gecko-debug-tag", new Object[]{"start full update, channel:", r9.getChannel()});
        return "patch";
    }

    @Override // com.bykv.vk.openvk.preload.b.j
    public final /* synthetic */ String a(UpdatePackage r2, Throwable r3, String r4) {
        UpdatePackage r5 = r2;
        if ("patch".equals(r4) == false) goto L7;
        GeckoLogger.d("gecko-debug-tag", new Object[]{"start full update, channel:", r5.getChannel()});
        return "full";
    L7:
        throw new RuntimeException("full update failed, caused by:" + r3.getMessage(), r3);
    }
}
