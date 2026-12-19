package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes2.dex */
public final class zaf extends zad {
    public final zaci zab;

    public zaf(zaci r2, TaskCompletionSource r3) {
        super(3, r3);
        this.zab = r2;
    }

    @Override // com.google.android.gms.common.api.internal.zac
    public final boolean zaa(zabq r1) {
        return this.zab.zaa.zab();
    }

    @Override // com.google.android.gms.common.api.internal.zac
    @Nullable
    public final Feature[] zab(zabq r1) {
        return this.zab.zaa.getRequiredFeatures();
    }

    @Override // com.google.android.gms.common.api.internal.zad
    public final void zac(zabq r4) throws RemoteException {
        this.zab.zaa.registerListener(r4.zaf(), this.zaa);
        ListenerHolder.ListenerKey r0 = this.zab.zaa.getListenerKey();
        if (r0 == null) goto L6;
        r4.zah().put(r0, this.zab);
        return;
    }

    @Override // com.google.android.gms.common.api.internal.zad, com.google.android.gms.common.api.internal.zai
    public final /* bridge */ /* synthetic */ void zag(@NonNull zaad r1, boolean r2) {
    }
}
