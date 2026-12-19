package com.google.android.libraries.places.internal;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zzdz implements Continuation {
    public static final /* synthetic */ zzdz zza = null;

    static {
        zza = new zzdz();
    }

    private /* synthetic */ zzdz() {
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task r4) {
        Exception r0 = r4.getException();
        if (r0 != null) goto L5;
        return r4;
    L5:
        if ((r0 instanceof ApiException) == false) goto L7;
        ApiException r1 = (ApiException) r0;
    L9:
        return Tasks.forException(r1);
    L7:
        r1 = new ApiException(new Status(13, r0.toString()));
        goto L9
    }
}
