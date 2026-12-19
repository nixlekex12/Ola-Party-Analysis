package com.snapchat.kit.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.snapchat.kit.sdk.core.metrics.MetricQueue;
import com.snapchat.kit.sdk.core.metrics.model.OpMetric;
import com.snapchat.kit.sdk.core.metrics.model.ServerEvent;
import com.snapchat.kit.sdk.core.models.AuthToken;
import com.snapchat.kit.sdk.core.models.AuthorizationRequest;
import com.snapchat.kit.sdk.core.models.TokenErrorResponse;
import com.snapchat.kit.sdk.core.networking.AuthTokenManager;
import com.snapchat.kit.sdk.core.networking.RefreshAccessTokenResult;
import com.snapchat.kit.sdk.core.networking.RefreshAccessTokenResultError;
import com.snapchat.kit.sdk.util.SnapUtils;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: loaded from: classes4.dex */
public class d implements AuthTokenManager {
    static final Set<String> a = null;
    private final String b;
    private final String c;
    private final List<String> d;
    private final Context e;
    private final com.snapchat.kit.sdk.core.controller.a f;
    private final OkHttpClient g;
    private final com.google.gson.e h;
    private final dagger.a<MetricQueue<ServerEvent>> i;
    private final com.snapchat.kit.sdk.core.metrics.business.e j;
    private final com.snapchat.kit.sdk.a.a k;
    private AuthorizationRequest l;
    private com.snapchat.kit.sdk.a m;
    private final AtomicBoolean n;
    private int o;

    /* JADX INFO: renamed from: com.snapchat.kit.sdk.d$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[c.values().length];
            a = r0;
            r0[c.b.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            a[c.a.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            a[c.d.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            a[c.c.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    private static class a extends AsyncTask<Void, Void, Void> {
        private final WeakReference<d> a;

        private a(d r2) {
            this.a = new WeakReference(r2);
        }

        /* synthetic */ a(d r1, AnonymousClass1 r2) {
            this(r1);
        }

        protected Void a(Void... r2) {
            d r3 = this.a.get();
            if (r3 != null) goto L5;
            return null;
        L5:
            r3.c();
            return null;
        }

        @Override // android.os.AsyncTask
        protected /* synthetic */ Void doInBackground(Void[] r1) {
            return a(r1);
        }
    }

    private static class b extends AsyncTask<Void, Void, Void> {
        private final WeakReference<d> a;

        @Nullable
        private final RefreshAccessTokenResult b;

        private b(d r2, @Nullable RefreshAccessTokenResult r3) {
            this.a = new WeakReference(r2);
            this.b = r3;
        }

        /* synthetic */ b(d r1, RefreshAccessTokenResult r2, AnonymousClass1 r3) {
            this(r1, r2);
        }

        private RefreshAccessTokenResultError a(c r2) {
            int r3 = AnonymousClass4.a[r2.ordinal()];
            if (r3 == 1) goto L19;
            if (r3 == 2) goto L17;
            if (r3 == 3) goto L15;
            if (r3 == 4) goto L13;
            return RefreshAccessTokenResultError.UNKNOWN;
        L13:
            return RefreshAccessTokenResultError.BUSY;
        L15:
            return RefreshAccessTokenResultError.NETWORK_ERROR;
        L17:
            return RefreshAccessTokenResultError.NO_REFRESH_TOKEN;
        L19:
            return RefreshAccessTokenResultError.REVOKED_SESSION;
        }

        protected Void a(Void... r5) {
            d r6 = this.a.get();
            if (r6 != null) goto L5;
            return null;
        L5:
            c r1 = r6.c();
            String r2 = r6.getAccessToken();
            if (r1 != c.e) goto L10;
            if (r2 == null) goto L10;
            d.a(r6, this.b, true, r2, null);
            return null;
        L10:
            RefreshAccessTokenResultError r3 = a(r1);
            d.a(r6, this.b, false, null, r3);
            return null;
        }

        @Override // android.os.AsyncTask
        protected /* synthetic */ Void doInBackground(Void[] r1) {
            return a(r1);
        }
    }

    public static final enum c extends Enum<c> {
        public static final c a = null;
        public static final c b = null;
        public static final c c = null;
        public static final c d = null;
        public static final c e = null;
        public static final c f = null;
        private static final /* synthetic */ c[] g = null;

        static {
            c r0 = new c("NO_REFRESH_TOKEN", 0);
            a = r0;
            c r1 = new c("REVOKED_SESSION", 1);
            b = r1;
            c r3 = new c("BUSY", 2);
            c = r3;
            c r5 = new c("NETWORK_ERROR", 3);
            d = r5;
            c r7 = new c("REFRESH_SUCCESS", 4);
            e = r7;
            c r9 = new c("REFRESH_NOT_NEEDED", 5);
            f = r9;
            g = new c[]{r0, r1, r3, r5, r7, r9};
        }

        private c(String r1, int r2) {
            super(r1, r2);
        }

        public static c valueOf(String r1) {
            return (c) Enum.valueOf(c.class, r1);
        }

        public static c[] values() {
            return (c[]) g.clone();
        }
    }

    static {
        a = new AnonymousClass1();
    }

    d(String r3, String r4, List<String> r5, Context r6, com.snapchat.kit.sdk.core.security.g r7, com.snapchat.kit.sdk.core.controller.a r8, OkHttpClient r9, com.google.gson.e r10, dagger.a<MetricQueue<ServerEvent>> r11, com.snapchat.kit.sdk.core.metrics.business.e r12, dagger.a<MetricQueue<OpMetric>> r13) {
        this.n = new AtomicBoolean(false);
        this.o = 0;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r8;
        this.g = r9;
        this.h = r10;
        this.i = r11;
        this.j = r12;
        this.k = new com.snapchat.kit.sdk.a.a(r13);
        com.snapchat.kit.sdk.a r14 = new com.snapchat.kit.sdk.a(r7);
        this.m = r14;
        if (r14.a() == false) goto L6;
        new a(this, null).execute(new Void[0]);
        return;
    }

    static /* synthetic */ com.snapchat.kit.sdk.core.metrics.business.e a(d r0) {
        return r0.j;
    }

    static /* synthetic */ AuthorizationRequest a(d r0, AuthorizationRequest r1) {
        r0.l = r1;
        return r1;
    }

    private Request a(@NonNull String r4) {
        FormBody.Builder r0 = new FormBody.Builder();
        r0.add("grant_type", "refresh_token");
        r0.add("refresh_token", r4);
        r0.add("client_id", this.b);
        return a(r0.build(), "/accounts/oauth2/token");
    }

    @Nullable
    private Request a(@NonNull RequestBody r5, @NonNull String r6) {
        return new Request.Builder().header("Content-Type", "application/x-www-form-urlencoded").url(String.format("%s%s", new Object[]{"https://accounts.snapchat.com", r6})).post(r5).build();
    }

    private void a(Uri r3, Context r4) {
        Intent r0 = new Intent("android.intent.action.VIEW", r3);     // Catch: Exception -> L4
        r0.setFlags(268435456);     // Catch: Exception -> L4
        r4.startActivity(r0);     // Catch: Exception -> L4
        return;
    }

    private void a(@NonNull AuthorizationRequest r4, @NonNull String r5, @NonNull String r6) {
        if (r4 != null) goto L5;
    L17:
        this.i.get().push(this.j.a(false));
        this.f.c();
        return;
    L5:
        if (TextUtils.equals(r6, r4.getState()) == false) goto L17;
        if (TextUtils.isEmpty(r4.getRedirectUri()) == true) goto L17;
        if (TextUtils.isEmpty(r4.getCodeVerifier()) == true) goto L17;
        FormBody.Builder r7 = new FormBody.Builder();
        r7.add("grant_type", "authorization_code");
        r7.add("code", r5);
        r7.add("redirect_uri", r4.getRedirectUri());
        r7.add("client_id", this.b);
        r7.add("code_verifier", r4.getCodeVerifier());
        Request r8 = a(r7.build(), "/accounts/oauth2/token");
        if (r8 != null) goto L15;
        this.i.get().push(this.j.a(false));
        this.f.c();
        return;
    L15:
        this.f.d();
        this.k.a(com.snapchat.kit.sdk.a.a.EnumC0609a.c);
        this.g.newCall(r8).enqueue(new AnonymousClass2(this));
    }

    private void a(final RefreshAccessTokenResult r8, final boolean r9, @Nullable final String r10, @Nullable final RefreshAccessTokenResultError r11) {
        a(new AnonymousClass3(this, r9, r8, r10, r11));
    }

    static /* synthetic */ void a(d r0, RefreshAccessTokenResult r1, boolean r2, String r3, RefreshAccessTokenResultError r4) {
        r0.a(r1, r2, r3, r4);
    }

    static /* synthetic */ void a(d r0, Runnable r1) {
        r0.a(r1);
    }

    private void a(Runnable r3) {
        new Handler(Looper.getMainLooper()).post(r3);
    }

    private boolean a(@NonNull Context r3, @NonNull PackageManager r4, @NonNull String r5, @NonNull Uri r6) {
        Intent r0 = new Intent("android.intent.action.VIEW", r6);
        r0.setPackage(r5);
        r0.setFlags(268435456);
        if (r0.resolveActivity(r4) == null) goto L6;
        r3.startActivity(r0);
        return true;
    L6:
        return false;
    }

    static /* synthetic */ dagger.a b(d r0) {
        return r0.i;
    }

    static /* synthetic */ com.snapchat.kit.sdk.a.a c(d r0) {
        return r0.k;
    }

    private boolean c(@Nullable Response r4) throws IOException {
        AuthToken r0 = a(r4);
        if (r0 != null) goto L5;
    L11:
        TokenErrorResponse r5 = b(r4);
        if (r5 != null) goto L14;
    L18:
        this.k.a(com.snapchat.kit.sdk.a.a.EnumC0609a.b, false);
        return false;
    L14:
        if (TextUtils.isEmpty(r5.getError()) == true) goto L18;
        if (a.contains(r5.getError().toLowerCase()) == false) goto L18;
        d();
        goto L18
    L5:
        if (TextUtils.isEmpty(r0.getRefreshToken()) == false) goto L7;
        r0.setRefreshToken(this.m.e());
    L7:
        r0.setLastUpdated(System.currentTimeMillis());
        if (r0.isComplete() == false) goto L11;
        this.m.a(r0);
        this.k.a(com.snapchat.kit.sdk.a.a.EnumC0609a.b, true);
        return true;
    }

    static /* synthetic */ com.snapchat.kit.sdk.core.controller.a d(d r0) {
        return r0.f;
    }

    private void d() {
        this.m.g();
    }

    static /* synthetic */ com.google.gson.e e(d r0) {
        return r0.h;
    }

    private AuthorizationRequest e() {
        return this.l;
    }

    static /* synthetic */ com.snapchat.kit.sdk.a f(d r0) {
        return r0.m;
    }

    @Nullable
    @VisibleForTesting
    AuthToken a(@Nullable Response r3) throws IOException {
        if (r3 != null) goto L4;
        return null;
    L4:
        if (r3.isSuccessful() == true) goto L6;
        return null;
    L6:
        if (r3.body() != null) goto L8;
        return null;
    L8:
        if (r3.body().charStream() != null) goto L10;
        return null;
    L10:
        return (AuthToken) this.h.j(r3.body().charStream(), AuthToken.class);
    }

    @Nullable
    public String a() {
        return this.m.d();
    }

    void a(@Nullable Uri r6) {
        AuthorizationRequest r0 = e();
        if (r0 == null) goto L12;
        if (r6 == null) goto L12;
        if (TextUtils.isEmpty(r6.getQueryParameter("code")) == true) goto L12;
        if (TextUtils.isEmpty(r6.getQueryParameter("state")) == true) goto L12;
        this.o = 0;
        a(r0, r6.getQueryParameter("code"), r6.getQueryParameter("state"));
        return;
    L12:
        this.i.get().push(this.j.a(false));
        this.f.c();
    }

    void a(@NonNull Uri r5, @NonNull String r6) {
        String r1 = r5.getQueryParameter("code");
        String r3 = r5.getQueryParameter("state");
        if (TextUtils.isEmpty("code") == false) goto L5;
    L9:
        this.i.get().push(this.j.a(false));
        this.f.c();
        return;
    L5:
        if (TextUtils.isEmpty("state") == true) goto L9;
        String r7 = r5.buildUpon().query(null).build().toString();
        a(com.snapchat.kit.sdk.b.a(this.b, r7, this.d, r3, r6), r1, r3);
    }

    boolean a(Intent r2) {
        if (r2 != null) goto L5;
        return false;
    L5:
        Uri r3 = r2.getData();
        if (r3 != null) goto L9;
        return false;
    L9:
        return r3.toString().startsWith(this.c);
    }

    @Nullable
    @VisibleForTesting
    TokenErrorResponse b(@Nullable Response r3) throws IOException {
        if (r3 != null) goto L4;
        return null;
    L4:
        if (r3.isSuccessful() == false) goto L6;
        return null;
    L6:
        if (r3.code() == 400) goto L8;
        return null;
    L8:
        return (TokenErrorResponse) this.h.j(r3.body().charStream(), TokenErrorResponse.class);
    }

    @NonNull
    @WorkerThread
    public c b() {
        if (this.m.b() == true) goto L7;
        return c.f;
    L7:
        return c();
    }

    @NonNull
    @WorkerThread
    public c c() {
        String r0 = this.m.e();
        if (r0 == null) goto L5;
        Request r1 = a(r0);
        if (this.n.compareAndSet(false, true) == false) goto L9;
        this.k.a(com.snapchat.kit.sdk.a.a.EnumC0609a.b);
        c r2 = c.e;
    L17:
        r2 = c.d;     // Catch: Throwable -> L15
    L18:
        this.n.set(false);
        return r2;
    L15:
        th = move-exception;
        this.n.set(false);
        throw th;
    L12:
        if (c(this.g.newCall(r1).execute()) == true) goto L18;
        r2 = c.b;     // Catch: Throwable -> L15 IOException -> L17
    L9:
        return c.c;
    L5:
        return c.a;
    }

    @Override // com.snapchat.kit.sdk.core.networking.AuthTokenManager
    public void clearToken() {
        boolean r0 = this.m.f();
        d();
        if (r0 == false) goto L6;
        this.f.a();
        return;
    }

    @Override // com.snapchat.kit.sdk.core.networking.AuthTokenManager
    @Nullable
    public String getAccessToken() {
        return this.m.c();
    }

    @Override // com.snapchat.kit.sdk.core.networking.AuthTokenManager
    public boolean hasAccessToScope(@NonNull String r2) {
        return this.m.a(r2);
    }

    @Override // com.snapchat.kit.sdk.core.networking.AuthTokenManager
    public boolean isUserLoggedIn() {
        return this.m.f();
    }

    @Override // com.snapchat.kit.sdk.core.networking.AuthTokenManager
    public void refreshAccessToken(RefreshAccessTokenResult r3) {
        new b(this, r3, null).execute(new Void[0]);
    }

    @Override // com.snapchat.kit.sdk.core.networking.AuthTokenManager
    public void startTokenGrant() {
        if (TextUtils.isEmpty(this.c) == true) goto L21;
        List<String> r0 = this.d;
        if (r0 == null) goto L19;
        if (r0.isEmpty() == true) goto L19;
        AuthorizationRequest r1 = com.snapchat.kit.sdk.b.a(this.b, this.c, this.d);
        this.l = r1;
        PackageManager r2 = this.e.getPackageManager();
        if (this.o < 3) goto L11;
    L16:
        Uri r3 = r1.toUri("https://accounts.snapchat.com/accounts", "/oauth2/auth", null, "snapkit_web");
        this.k.a("authWeb");
        a(r3, this.e);
        this.i.get().push(this.j.a());
        return;
    L11:
        if (SnapUtils.isSnapchatInstalled(r2, "com.snapchat.android") == false) goto L16;
        Context r4 = this.e;
        if (a(r4, r2, "com.snapchat.android", r1.toUri("snapchat://", "oauth2", r4.getPackageName(), null)) == false) goto L16;
        this.k.a("authSnapchat");
        this.i.get().push(this.j.a());
        this.o++;
        return;
    L19:
        throw new IllegalStateException("Valid scopes must be set");
    L21:
        throw new IllegalStateException("Redirect URL must be set!");
    }
}
