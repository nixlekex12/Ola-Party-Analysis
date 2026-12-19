package com.bykv.vk.openvk.preload.geckox.d;

import android.net.Uri;
import android.util.Pair;
import com.bykv.vk.openvk.preload.b.k;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class g extends k<UpdatePackage, Pair<Uri, UpdatePackage>> {
    private int h;

    public g() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bykv.vk.openvk.preload.b.k
    public final /* synthetic */ Pair<Uri, UpdatePackage> a() {
        UpdatePackage r0 = (UpdatePackage) this.g;
        List<String> r2 = r0.getFullPackage().getUrlList();
        int r3 = this.h;
        this.h = r3 + 1;
        return new Pair(Uri.parse(r2.get(r3)), r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bykv.vk.openvk.preload.b.k
    public final boolean a(Throwable r4) {
        GeckoLogger.w("gecko-debug-tag", "full update failed and retry", r4);
        List<String> r0 = ((UpdatePackage) this.g).getFullPackage().getUrlList();
        if (this.h < r0.size()) goto L6;
        return false;
    L6:
        if ((r4 instanceof com.bykv.vk.openvk.preload.geckox.b.a) == false) goto L8;
        return true;
    L8:
        if ((r4 instanceof com.bykv.vk.openvk.preload.geckox.b.b) == true) goto L13;
        return false;
    L13:
        return true;
    }
}
