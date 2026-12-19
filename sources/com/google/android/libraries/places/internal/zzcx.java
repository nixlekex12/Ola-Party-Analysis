package com.google.android.libraries.places.internal;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
final class zzcx implements Continuation {
    final /* synthetic */ zzcy zza;

    zzcx(zzcy r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final /* synthetic */ Object then(Task r6) throws Exception {
        TaskCompletionSource r0 = new TaskCompletionSource();
        if (r6.isCanceled() == false) goto L7;
        ApiException r1 = new ApiException(new Status(16, "Location request was cancelled. Please try again."));
    L5:
        r0.trySetException(r1);
    L12:
        if (r0.getTask().getException() != null) goto L14;
        return r6;
    L14:
        return r0.getTask();
    L7:
        if (r6.getException() != null) goto L12;
        if (r6.getResult() != null) goto L12;
        r1 = new ApiException(new Status(8, "Location unavailable."));
        goto L5
    }
}
