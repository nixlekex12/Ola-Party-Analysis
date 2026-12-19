package com.google.android.gms.fido;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.fido.fido2.Fido2ApiClient;
import com.google.android.gms.fido.fido2.Fido2PrivilegedApiClient;
import com.google.android.gms.fido.u2f.U2fApiClient;
import com.google.android.gms.internal.fido.zzaa;
import com.google.android.gms.internal.fido.zzab;

/* JADX INFO: loaded from: classes2.dex */
public class Fido {

    @NonNull
    @Deprecated
    public static final String FIDO2_KEY_ERROR_EXTRA = "FIDO2_ERROR_EXTRA";

    @NonNull
    @Deprecated
    public static final String FIDO2_KEY_RESPONSE_EXTRA = "FIDO2_RESPONSE_EXTRA";

    @NonNull
    public static final Api.ClientKey zza = null;

    @NonNull
    public static final Api zzb = null;
    public static final zzaa zzc = null;

    static {
        Api.ClientKey r0 = new Api.ClientKey();
        zza = r0;
        zzb = new Api("Fido.U2F_ZERO_PARTY_API", new zzab(), r0);
        zzc = new zzaa();
    }

    private Fido() {
    }

    @NonNull
    public static Fido2ApiClient getFido2ApiClient(@NonNull Activity r1) {
        return new Fido2ApiClient(r1);
    }

    @NonNull
    public static Fido2ApiClient getFido2ApiClient(@NonNull Context r1) {
        return new Fido2ApiClient(r1);
    }

    @NonNull
    public static Fido2PrivilegedApiClient getFido2PrivilegedApiClient(@NonNull Activity r1) {
        return new Fido2PrivilegedApiClient(r1);
    }

    @NonNull
    public static Fido2PrivilegedApiClient getFido2PrivilegedApiClient(@NonNull Context r1) {
        return new Fido2PrivilegedApiClient(r1);
    }

    @NonNull
    public static U2fApiClient getU2fApiClient(@NonNull Activity r1) {
        return new U2fApiClient(r1);
    }

    @NonNull
    public static U2fApiClient getU2fApiClient(@NonNull Context r1) {
        return new U2fApiClient(r1);
    }
}
