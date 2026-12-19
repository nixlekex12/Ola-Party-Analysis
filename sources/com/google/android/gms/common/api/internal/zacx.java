package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes2.dex */
final class zacx implements Continuation {
    zacx() {
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final /* bridge */ /* synthetic */ Object then(@NonNull Task r4) throws Exception {
        if (((Boolean) r4.getResult()).booleanValue() == false) goto L7;
        return null;
    L7:
        throw new ApiException(new Status(13, "listener already unregistered"));
    }
}
