package com.snapchat.kit.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.gson.JsonParseException;
import com.snapchat.kit.sdk.core.controller.LoginStateController;
import com.snapchat.kit.sdk.core.dagger.scope.SnapConnectScope;
import com.snapchat.kit.sdk.core.metrics.MetricQueue;
import com.snapchat.kit.sdk.core.metrics.model.OpMetric;
import com.snapchat.kit.sdk.core.metrics.model.ServerEvent;
import com.snapchat.kit.sdk.core.networking.AuthTokenManager;
import com.snapchat.kit.sdk.core.security.EncryptDecryptAlgorithm;
import dagger.Module;
import dagger.Provides;
import java.security.KeyStore;
import java.util.List;
import javax.inject.Named;
import okhttp3.Cache;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes4.dex */
@Module
class g {
    private final Context a;
    private final String b;
    private final String c;
    private final List<String> d;

    g(Context r1, @NonNull String r2, @NonNull String r3, @NonNull List<String> r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @Provides
    @SnapConnectScope
    Context a() {
        return this.a;
    }

    @Provides
    LoginStateController a(com.snapchat.kit.sdk.core.controller.a r1) {
        return r1;
    }

    @Provides
    AuthTokenManager a(d r1) {
        return r1;
    }

    @Provides
    @SnapConnectScope
    com.snapchat.kit.sdk.core.security.g a(com.google.gson.e r7, SharedPreferences r8) {
        SharedPreferences r0 = this.a.getSharedPreferences("com.snapchat.connect.sdk.secureSharedPreferences", 0);
        KeyStore r1 = KeyStore.getInstance("AndroidKeyStore");     // Catch: Exception -> L22 Throwable -> L23
        com.snapchat.kit.sdk.core.security.d.a r2 = null;
        r1.load(null);     // Catch: Exception -> L22 Throwable -> L23
        if (Build.VERSION.SDK_INT >= 23) goto L7;
    L29:
        r2 = (com.snapchat.kit.sdk.core.security.d.a) r7.l(r8.getString("rsa_public", null), com.snapchat.kit.sdk.core.security.d.a.class);     // Catch: JsonParseException -> L26 Exception -> L22 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23
    L13:
        com.snapchat.kit.sdk.core.security.d r3 = new com.snapchat.kit.sdk.core.security.d(r1, this.a, r2);     // Catch: Exception -> L22 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23
        boolean r4 = !r3.a().equals(r2);     // Catch: Exception -> L22 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23
        if (r4 == false) goto L16;
        r8.edit().putString("rsa_public", r7.u(r3.a())).apply();     // Catch: Exception -> L22 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23
    L16:
        com.snapchat.kit.sdk.core.security.e r9 = com.snapchat.kit.sdk.core.security.f.a(r8, r3, r4);     // Catch: Exception -> L22 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23
    L18:
        if (r9.b() == false) goto L20;
        r0.edit().clear().apply();     // Catch: Exception -> L22 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23
    L20:
        EncryptDecryptAlgorithm r5 = new com.snapchat.kit.sdk.core.security.a(r9.a(), r7);     // Catch: Exception -> L22 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23
    L25:
        return new com.snapchat.kit.sdk.core.security.g(r0, r5, r7);
    L7:
        if (r8.contains("rsa_public") == true) goto L29;
        r9 = com.snapchat.kit.sdk.core.security.f.a(r1);     // Catch: Exception -> L22 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23 Throwable -> L23
    L23:
        r5 = new com.snapchat.kit.sdk.core.security.c();
    L22:
        r5 = new com.snapchat.kit.sdk.core.security.c();
        goto L25
    }

    @Provides
    @SnapConnectScope
    d a(com.snapchat.kit.sdk.core.security.g r15, com.snapchat.kit.sdk.core.controller.a r16, OkHttpClient r17, com.google.gson.e r18, dagger.a<MetricQueue<ServerEvent>> r19, com.snapchat.kit.sdk.core.metrics.business.e r20, dagger.a<MetricQueue<OpMetric>> r21) {
        return new d(this.b, this.c, this.d, this.a, r15, r16, r17, r18, r19, r20, r21);
    }

    @Provides
    @Named
    String b() {
        return this.b;
    }

    @Provides
    @Named
    String c() {
        return this.c;
    }

    @Provides
    @SnapConnectScope
    com.google.gson.e d() {
        return new com.google.gson.e();
    }

    @Provides
    @SnapConnectScope
    SharedPreferences e() {
        return this.a.getSharedPreferences("com.snapchat.connect.sdk.sharedPreferences", 0);
    }

    @Provides
    @SnapConnectScope
    Cache f() {
        return new Cache(this.a.getCacheDir(), 1048576);
    }

    @Provides
    @SnapConnectScope
    OkHttpClient g() {
        return new OkHttpClient();
    }

    @Provides
    Handler h() {
        return new Handler(Looper.getMainLooper());
    }
}
