package com.google.android.gms.internal.appset;

import android.content.Context;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* JADX INFO: loaded from: classes3.dex */
public final class zzr implements AppSetIdClient {
    private final AppSetIdClient zza;
    private final AppSetIdClient zzb;

    public zzr(Context r3) {
        this.zza = new zzp(r3, GoogleApiAvailabilityLight.getInstance());
        this.zzb = zzl.zzc(r3);
    }

    public static /* synthetic */ Task zza(zzr r2, Task r3) {
        if (r3.isSuccessful() == false) goto L5;
        return r3;
    L5:
        if (r3.isCanceled() == true) goto L31;
        Exception r0 = r3.getException();
        if ((r0 instanceof ApiException) == false) goto L29;
        int r1 = ((ApiException) r0).getStatusCode();
        if (r1 == 43001) goto L27;
        if (r1 == 43002) goto L27;
        if (r1 == 43003) goto L27;
        if (r1 == 17) goto L27;
        if (r1 != 43000) goto L22;
        return Tasks.forException(new Exception("Failed to get app set ID due to an internal error. Please try again later."));
    L22:
        if (r1 == 15) goto L25;
        return r3;
    L25:
        return Tasks.forException(new Exception("The operation to get app set ID timed out. Please try again later."));
    L27:
        return r2.zzb.getAppSetIdInfo();
    L29:
        return r3;
    L31:
        return r3;
    }

    @Override // com.google.android.gms.appset.AppSetIdClient
    public final Task<AppSetIdInfo> getAppSetIdInfo() {
        return this.zza.getAppSetIdInfo().continueWithTask(new zzq(this));
    }
}
