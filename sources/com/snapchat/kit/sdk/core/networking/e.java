package com.snapchat.kit.sdk.core.networking;

import android.text.TextUtils;
import com.google.gson.JsonParseException;
import com.snapchat.kit.sdk.core.dagger.scope.SnapConnectScope;
import com.snapchat.kit.sdk.core.models.TokenErrorResponse;
import java.io.IOException;
import java.util.UUID;
import javax.inject.Inject;
import javax.inject.Named;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes4.dex */
@SnapConnectScope
public class e implements Interceptor {
    private final com.snapchat.kit.sdk.d a;
    private final com.snapchat.kit.sdk.core.controller.a b;
    private final String c;

    /* JADX INFO: renamed from: com.snapchat.kit.sdk.core.networking.e$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[com.snapchat.kit.sdk.d.c.values().length];
            a = r0;
            r0[com.snapchat.kit.sdk.d.c.e.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L14:
            a[com.snapchat.kit.sdk.d.c.a.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L18:
            a[com.snapchat.kit.sdk.d.c.b.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L22:
            a[com.snapchat.kit.sdk.d.c.c.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L16:
            a[com.snapchat.kit.sdk.d.c.d.ordinal()] = 5;     // Catch: NoSuchFieldError -> L13
            return;
        }
    }

    @Inject
    e(com.snapchat.kit.sdk.d r1, com.snapchat.kit.sdk.core.controller.a r2, @Named String r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    private synchronized String a() {
        monitor-enter(this);
        String r0 = UUID.randomUUID().toString().replaceAll("-", "");     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    private boolean a(TokenErrorResponse r2) {
        if (r2 != null) goto L4;
    L8:
        return false;
    L4:
        if (TextUtils.isEmpty(r2.getError()) == true) goto L8;
        if (TextUtils.equals(r2.getError().toLowerCase(), "invalid_token") == false) goto L8;
        return true;
    }

    private boolean b(TokenErrorResponse r2) {
        if (r2 != null) goto L4;
    L8:
        return false;
    L4:
        if (TextUtils.isEmpty(r2.getError()) == true) goto L8;
        if (TextUtils.equals(r2.getError().toLowerCase(), "force_logout") == false) goto L8;
        return true;
    }

    protected Request.Builder a(Interceptor.Chain r4) {
        return r4.request().newBuilder().header("User-Agent", b.a).header("authorization", "Bearer " + this.a.a()).header("X-Snap-SDK-OAuth-Client-Id", this.c).header("X-Cloud-Trace-Context", String.format("%s/0;o=1", new Object[]{a()})).header("X-SnapKit-Core-Version", "1.6.1");
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain r5) throws IOException {
        this.a.b();
        Response r6 = r5.proceed(a(r5).build());
        if (r6 != null) goto L5;
    L23:
        return r6;
    L5:
        if (r6.body() == null) goto L23;
        if (r6.code() != 401) goto L23;
        TokenErrorResponse r0 = null;
        r0 = (TokenErrorResponse) new com.google.gson.e().j(r6.body().charStream(), TokenErrorResponse.class);     // Catch: JsonParseException -> L12
    L14:
        if (a(r0) == false) goto L21;
        com.snapchat.kit.sdk.d.c r1 = this.a.c();
        int r2 = AnonymousClass1.a[r1.ordinal()];
        if (r2 != 2) goto L18;
    L22:
        this.a.clearToken();
        this.b.a();
        goto L23
    L18:
        if (r2 == 3) goto L22;
    L21:
        if (b(r0) == false) goto L23;
        goto L22
    }
}
