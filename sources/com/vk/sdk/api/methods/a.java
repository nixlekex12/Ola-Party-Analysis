package com.vk.sdk.api.methods;

import com.vk.sdk.api.VKParameters;
import com.vk.sdk.api.VKRequest;
import com.vk.sdk.api.model.VKApiModel;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    public a() {
    }

    protected abstract String a();

    protected VKRequest b(String r6, VKParameters r7) {
        return new VKRequest(String.format(Locale.US, "%s.%s", new Object[]{a(), r6}), r7, null);
    }

    protected VKRequest c(String r6, VKParameters r7, com.vk.sdk.api.d r8) {
        VKRequest r0 = new VKRequest(String.format(Locale.US, "%s.%s", new Object[]{a(), r6}), r7);
        r0.B(r8);
        return r0;
    }

    protected VKRequest d(String r6, VKParameters r7, Class<? extends VKApiModel> r8) {
        return new VKRequest(String.format(Locale.US, "%s.%s", new Object[]{a(), r6}), r7, r8);
    }
}
