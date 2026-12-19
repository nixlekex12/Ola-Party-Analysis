package com.vk.sdk.api.photo;

import com.vk.sdk.api.f;
import com.vk.sdk.api.httpClient.VKHttpClient;
import com.vk.sdk.api.httpClient.c;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends f {
    protected long u;
    protected long v;
    protected File[] w;

    public a() {
    }

    @Override // com.vk.sdk.api.f
    protected c F(String r3) {
        return new c(VKHttpClient.e(r3, this.w));
    }
}
