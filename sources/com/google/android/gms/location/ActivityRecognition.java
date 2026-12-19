package com.google.android.gms.location;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Api;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityRecognition {

    @NonNull
    public static final Api<Api.ApiOptions.NoOptions> API = null;

    @NonNull
    @Deprecated
    public static final ActivityRecognitionApi ActivityRecognitionApi = null;
    private static final Api.ClientKey zza = null;
    private static final Api.AbstractClientBuilder zzb = null;

    static {
        Api.ClientKey r0 = new Api.ClientKey();
        zza = r0;
        zza r1 = new zza();
        zzb = r1;
        API = new Api("ActivityRecognition.API", r1, r0);
        ActivityRecognitionApi = new com.google.android.gms.internal.location.zzg();
    }

    private ActivityRecognition() {
    }

    @NonNull
    public static ActivityRecognitionClient getClient(@NonNull Activity r1) {
        return new ActivityRecognitionClient(r1);
    }

    @NonNull
    public static ActivityRecognitionClient getClient(@NonNull Context r1) {
        return new ActivityRecognitionClient(r1);
    }
}
