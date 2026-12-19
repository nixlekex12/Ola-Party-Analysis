package com.google.android.gms.auth.api;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.credentials.CredentialsApi;
import com.google.android.gms.auth.api.proxy.ProxyApi;
import com.google.android.gms.auth.api.signin.GoogleSignInApi;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.zbd;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.internal.p000authapi.zbl;

/* JADX INFO: loaded from: classes2.dex */
public final class Auth {

    @NonNull
    public static final Api<AuthCredentialsOptions> CREDENTIALS_API = null;

    @NonNull
    public static final CredentialsApi CredentialsApi = null;

    @NonNull
    public static final Api<GoogleSignInOptions> GOOGLE_SIGN_IN_API = null;

    @NonNull
    public static final GoogleSignInApi GoogleSignInApi = null;

    @NonNull
    @Deprecated
    @ShowFirstParty
    @KeepForSdk
    public static final Api<AuthProxyOptions> PROXY_API = null;

    @NonNull
    @Deprecated
    @ShowFirstParty
    @KeepForSdk
    public static final ProxyApi ProxyApi = null;

    @NonNull
    public static final Api.ClientKey zba = null;

    @NonNull
    public static final Api.ClientKey zbb = null;
    private static final Api.AbstractClientBuilder zbc = null;
    private static final Api.AbstractClientBuilder zbd = null;

    @Deprecated
    public static class AuthCredentialsOptions implements Api.ApiOptions.Optional {

        @NonNull
        public static final AuthCredentialsOptions zba = null;
        private final String zbb;
        private final boolean zbc;

        @Nullable
        private final String zbd;

        @Deprecated
        public static class Builder {

            @NonNull
            protected Boolean zba;

            @Nullable
            protected String zbb;

            public Builder() {
                this.zba = Boolean.FALSE;
            }

            @ShowFirstParty
            public Builder(@NonNull AuthCredentialsOptions r2) {
                this.zba = Boolean.FALSE;
                AuthCredentialsOptions.zbb(r2);
                this.zba = Boolean.valueOf(AuthCredentialsOptions.zbe(r2));
                this.zbb = AuthCredentialsOptions.zbc(r2);
            }

            @NonNull
            public Builder forceEnableSaveDialog() {
                this.zba = Boolean.TRUE;
                return this;
            }

            @NonNull
            @ShowFirstParty
            public final Builder zba(@NonNull String r1) {
                this.zbb = r1;
                return this;
            }
        }

        static {
            zba = new AuthCredentialsOptions(new Builder());
        }

        public AuthCredentialsOptions(@NonNull Builder r2) {
            this.zbc = r2.zba.booleanValue();
            this.zbd = r2.zbb;
        }

        static /* bridge */ /* synthetic */ String zbb(AuthCredentialsOptions r0) {
            String r1 = r0.zbb;
            return null;
        }

        static /* bridge */ /* synthetic */ String zbc(AuthCredentialsOptions r0) {
            return r0.zbd;
        }

        static /* bridge */ /* synthetic */ boolean zbe(AuthCredentialsOptions r0) {
            return r0.zbc;
        }

        public boolean equals(@Nullable Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof AuthCredentialsOptions) == true) goto L8;
            return false;
        L8:
            AuthCredentialsOptions r6 = (AuthCredentialsOptions) r5;
            String r1 = r6.zbb;
            if (Objects.equal(null, null) == true) goto L11;
        L15:
            return false;
        L11:
            if (this.zbc != r6.zbc) goto L15;
            if (Objects.equal(this.zbd, r6.zbd) == false) goto L15;
            return true;
        }

        public int hashCode() {
            return Objects.hashCode(new Object[]{null, Boolean.valueOf(this.zbc), this.zbd});
        }

        @NonNull
        public final Bundle zba() {
            Bundle r0 = new Bundle();
            r0.putString("consumer_package", null);
            r0.putBoolean("force_save_dialog", this.zbc);
            r0.putString("log_session_id", this.zbd);
            return r0;
        }

        @Nullable
        public final String zbd() {
            return this.zbd;
        }
    }

    static {
        Api.ClientKey r0 = new Api.ClientKey();
        zba = r0;
        Api.ClientKey r1 = new Api.ClientKey();
        zbb = r1;
        zba r2 = new zba();
        zbc = r2;
        zbb r3 = new zbb();
        zbd = r3;
        PROXY_API = AuthProxy.API;
        CREDENTIALS_API = new Api("Auth.CREDENTIALS_API", r2, r0);
        GOOGLE_SIGN_IN_API = new Api("Auth.GOOGLE_SIGN_IN_API", r3, r1);
        ProxyApi = AuthProxy.ProxyApi;
        CredentialsApi = new zbl();
        GoogleSignInApi = new zbd();
    }

    private Auth() {
    }
}
