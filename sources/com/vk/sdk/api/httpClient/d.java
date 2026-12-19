package com.vk.sdk.api.httpClient;

import com.vk.sdk.api.model.VKApiModel;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class d extends c {
    protected final com.vk.sdk.api.d j;
    public Object k;

    public d(VKHttpClient.c r1, com.vk.sdk.api.d r2) {
        super(r1);
        this.j = r2;
    }

    public d(VKHttpClient.c r1, Class<? extends VKApiModel> r2) {
        super(r1);
        this.j = new com.vk.sdk.api.b(r2);
    }

    @Override // com.vk.sdk.api.httpClient.c, com.vk.sdk.api.httpClient.a
    protected boolean n() {
        if (super.n() == true) goto L6;
        return false;
    L6:
        if (this.j != null) goto L12;
    L10:
        return false;
    L12:
        JSONObject r0 = p();     // Catch: Exception -> L11
        this.k = this.j.a(r0);     // Catch: Exception -> L11
        return true;
    }
}
