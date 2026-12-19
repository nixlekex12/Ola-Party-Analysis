package com.bykv.vk.openvk.preload.geckox.d;

import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;

/* JADX INFO: loaded from: classes.dex */
public class a extends com.bykv.vk.openvk.preload.b.a<UpdatePackage, UpdatePackage> {
    public a() {
    }

    @Override // com.bykv.vk.openvk.preload.b.a
    public final /* synthetic */ String a(UpdatePackage r3) {
        int r4 = r3.getPackageType();
        if (r4 != 0) goto L5;
        return "branch_zip";
    L5:
        if (r4 != 1) goto L9;
        return "branch_single_file";
    L9:
        throw new RuntimeException("unknow file type: ".concat(String.valueOf(r4)));
    }
}
