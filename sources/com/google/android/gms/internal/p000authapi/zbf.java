package com.google.android.gms.internal.p000authapi;

import com.google.android.gms.auth.api.credentials.Credential;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
final class zbf extends zbd {
    final /* synthetic */ zbg zba;

    zbf(zbg r1) {
        this.zba = r1;
    }

    @Override // com.google.android.gms.internal.p000authapi.zbd, com.google.android.gms.internal.p000authapi.zbs
    public final void zbb(Status r3, Credential r4) {
        this.zba.setResult(new zbe(r3, r4));
    }

    @Override // com.google.android.gms.internal.p000authapi.zbd, com.google.android.gms.internal.p000authapi.zbs
    public final void zbc(Status r4) {
        this.zba.setResult(new zbe(r4, null));
    }
}
