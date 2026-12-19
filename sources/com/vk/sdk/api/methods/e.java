package com.vk.sdk.api.methods;

import com.vk.sdk.api.VKParameters;
import com.vk.sdk.api.VKRequest;
import com.vk.sdk.api.model.VKWallPostResult;

/* JADX INFO: loaded from: classes4.dex */
public class e extends a {
    public e() {
    }

    @Override // com.vk.sdk.api.methods.a
    protected String a() {
        return "wall";
    }

    public VKRequest e(VKParameters r3) {
        return d("post", r3, VKWallPostResult.class);
    }
}
