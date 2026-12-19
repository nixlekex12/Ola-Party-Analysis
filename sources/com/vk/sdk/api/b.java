package com.vk.sdk.api;

import com.vk.sdk.api.model.VKApiModel;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class b extends d {
    private final Class<? extends VKApiModel> a;

    public b(Class<? extends VKApiModel> r1) {
        this.a = r1;
    }

    @Override // com.vk.sdk.api.d
    public Object a(JSONObject r2) {
        VKApiModel r0 = this.a.newInstance();     // Catch: Exception -> L4
        r0.parse(r2);     // Catch: Exception -> L4
        return r0;
    L4:
        return null;
    }
}
