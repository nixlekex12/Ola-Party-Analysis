package com.snapchat.kit.sdk.core.networking;

import com.snapchat.kit.sdk.core.dagger.scope.SnapConnectScope;
import javax.inject.Inject;
import okhttp3.Cache;
import okhttp3.OkHttpClient;
import retrofit2.q;

/* JADX INFO: loaded from: classes4.dex */
@SnapConnectScope
public class ClientFactory {
    private final Cache a;
    private final com.google.gson.e b;
    private final e c;
    private final c d;

    @Inject
    ClientFactory(Cache r1, com.google.gson.e r2, e r3, c r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    private <T> T a(e r3, String r4, Class<T> r5, retrofit2.e.a r6) {
        OkHttpClient.Builder r7 = new OkHttpClient.Builder().cache(this.a).addInterceptor(r3);
        if (r4.startsWith("https://api.snapkit.com") == false) goto L6;
        r7.certificatePinner(g.a());
    L6:
        return (T) new q.b().b(r4).f(r7.build()).a(r6).d().d(r5);
    }

    public <T> T generateClient(Class<T> r2) {
        return (T) generateClient("https://api.snapkit.com", r2);
    }

    public <T> T generateClient(String r3, Class<T> r4) {
        return (T) a(this.c, r3, r4, retrofit2.converter.gson.a.d(this.b));
    }

    public <T> T generateFingerprintedClient(String r3, Class<T> r4) {
        return (T) a(this.d, r3, r4, retrofit2.converter.wire.a.d());
    }
}
