package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import android.os.DeadObjectException;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zaaj implements zabf {
    private final zabi zaa;
    private boolean zab;

    public zaaj(zabi r1) {
        this.zaa = r1;
    }

    static /* bridge */ /* synthetic */ zabi zac(zaaj r0) {
        return r0.zaa;
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final BaseImplementation.ApiMethodImpl zaa(BaseImplementation.ApiMethodImpl r1) {
        zab(r1);
        return r1;
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final BaseImplementation.ApiMethodImpl zab(BaseImplementation.ApiMethodImpl r4) {
        this.zaa.zag.zai.zaa(r4);     // Catch: DeadObjectException -> L9
        zabe r0 = this.zaa.zag;     // Catch: DeadObjectException -> L9
        Api.AnyClientKey r1 = r4.getClientKey();     // Catch: DeadObjectException -> L9
        Api.Client r2 = (Api.Client) r0.zac.get(r1);     // Catch: DeadObjectException -> L9
        Preconditions.checkNotNull(r2, "Appropriate Api was not requested.");     // Catch: DeadObjectException -> L9
        if (r2.isConnected() == false) goto L5;
    L7:
        r4.run(r2);     // Catch: DeadObjectException -> L9
    L11:
    L10:
        return r4;
    L5:
        if (this.zaa.zab.containsKey(r4.getClientKey()) == false) goto L7;
        r4.setFailedResult(new Status(17));     // Catch: DeadObjectException -> L9
    L9:
        this.zaa.zal(new zaah(this, this));
        goto L10
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final void zad() {
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final void zae() {
        if (this.zab == false) goto L6;
        this.zab = false;
        this.zaa.zal(new zaai(this, this));
        return;
    }

    final void zaf() {
        if (this.zab == false) goto L6;
        this.zab = false;
        this.zaa.zag.zai.zab();
        zaj();
        return;
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final void zag(@Nullable Bundle r1) {
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final void zah(ConnectionResult r1, Api r2, boolean r3) {
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final void zai(int r3) {
        this.zaa.zak(null);
        this.zaa.zah.zac(r3, this.zab);
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final boolean zaj() {
        if (this.zab == false) goto L5;
        return false;
    L5:
        Set r0 = this.zaa.zag.zah;
        if (r0 != null) goto L8;
    L14:
        this.zaa.zak(null);
        return true;
    L8:
        if (r0.isEmpty() == true) goto L14;
        this.zab = true;
        Iterator r1 = r0.iterator();
    L11:
        if (r1.hasNext() == false) goto L13;
        ((zada) r1.next()).zah();
        goto L11
    L13:
        return false;
    }
}
