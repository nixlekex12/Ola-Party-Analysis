package com.google.android.gms.cloudmessaging;

import android.os.Bundle;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: loaded from: classes2.dex */
final class zzr extends zzp<Bundle> {
    zzr(int r1, int r2, Bundle r3) {
        super(r1, 1, r3);
    }

    @Override // com.google.android.gms.cloudmessaging.zzp
    final void zza(Bundle r2) {
        Bundle r3 = r2.getBundle(RemoteMessageConst.DATA);
        if (r3 != null) goto L5;
        r3 = Bundle.EMPTY;
    L5:
        zzd(r3);
    }

    @Override // com.google.android.gms.cloudmessaging.zzp
    final boolean zzb() {
        return false;
    }
}
