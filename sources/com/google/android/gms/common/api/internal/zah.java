package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes2.dex */
public final class zah extends zad {
    public final ListenerHolder.ListenerKey zab;

    public zah(ListenerHolder.ListenerKey r2, TaskCompletionSource r3) {
        super(4, r3);
        this.zab = r2;
    }

    @Override // com.google.android.gms.common.api.internal.zac
    public final boolean zaa(zabq r2) {
        zaci r3 = (zaci) r2.zah().get(this.zab);
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.zaa.zab() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.google.android.gms.common.api.internal.zac
    @Nullable
    public final Feature[] zab(zabq r2) {
        zaci r3 = (zaci) r2.zah().get(this.zab);
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.zaa.getRequiredFeatures();
    }

    @Override // com.google.android.gms.common.api.internal.zad
    public final void zac(zabq r4) throws RemoteException {
        zaci r0 = (zaci) r4.zah().remove(this.zab);
        if (r0 == null) goto L6;
        r0.zab.unregisterListener(r4.zaf(), this.zaa);
        r0.zaa.clearListener();
        return;
    L6:
        this.zaa.trySetResult(Boolean.FALSE);
    }

    @Override // com.google.android.gms.common.api.internal.zad, com.google.android.gms.common.api.internal.zai
    public final /* bridge */ /* synthetic */ void zag(@NonNull zaad r1, boolean r2) {
    }
}
