package com.vk.sdk.api.methods;

import com.vk.sdk.api.VKParameters;
import com.vk.sdk.api.VKRequest;
import com.vk.sdk.api.model.VKPhotoArray;

/* JADX INFO: loaded from: classes4.dex */
public class c extends a {
    public c() {
    }

    @Override // com.vk.sdk.api.methods.a
    protected String a() {
        return "photos";
    }

    public VKRequest e() {
        return b("getWallUploadServer", null);
    }

    public VKRequest f(long r4) {
        return b("getWallUploadServer", com.vk.sdk.util.c.i(new Object[]{"group_id", Long.valueOf(r4)}));
    }

    public VKRequest g(VKParameters r3) {
        return d("saveWallPhoto", r3, VKPhotoArray.class);
    }
}
