package com.snapchat.kit.sdk.core.networking;

import android.util.Log;
import com.snapchat.kit.sdk.core.security.Fingerprint;
import javax.inject.Inject;
import javax.inject.Named;
import okhttp3.Interceptor;
import okhttp3.Request;

/* JADX INFO: loaded from: classes4.dex */
public class c extends e {
    private final Fingerprint a;

    @Inject
    c(com.snapchat.kit.sdk.d r1, com.snapchat.kit.sdk.core.controller.a r2, @Named String r3, Fingerprint r4) {
        super(r1, r2, r3);
        this.a = r4;
    }

    @Override // com.snapchat.kit.sdk.core.networking.e
    protected Request.Builder a(Interceptor.Chain r3) {
        Request.Builder r4 = super.a(r3);
        String r0 = this.a.a();
        if (r0 != null) goto L5;
        Log.e("FingerprintInterceptor", "Could not generate fingerprint");
    L6:
        return r4;
    L5:
        r4.header("X-Snap-SDK-Client-Auth-Token", r0);
        goto L6
    }
}
