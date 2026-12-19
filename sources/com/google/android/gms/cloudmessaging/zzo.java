package com.google.android.gms.cloudmessaging;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
final class zzo extends zzp<Void> {
    zzo(int r1, int r2, Bundle r3) {
        super(r1, 2, r3);
    }

    @Override // com.google.android.gms.cloudmessaging.zzp
    final void zza(Bundle r4) {
        if (r4.getBoolean("ack", false) == false) goto L6;
        zzd(null);
        return;
    L6:
        zzc(new zzq(4, "Invalid response to one way request", null));
    }

    @Override // com.google.android.gms.cloudmessaging.zzp
    final boolean zzb() {
        return true;
    }
}
