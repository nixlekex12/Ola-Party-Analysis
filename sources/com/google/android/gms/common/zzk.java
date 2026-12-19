package com.google.android.gms.common;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class zzk extends zzj {
    private final byte[] zza;

    zzk(byte[] r3) {
        super(Arrays.copyOfRange(r3, 0, 25));
        this.zza = r3;
    }

    @Override // com.google.android.gms.common.zzj
    final byte[] zzf() {
        return this.zza;
    }
}
