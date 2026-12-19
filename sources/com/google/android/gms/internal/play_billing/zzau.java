package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
final class zzau extends zzax {
    private final int zzc;

    zzau(byte[] r1, int r2, int r3) {
        super(r1);
        zzba.zzj(0, r3, r1.length);
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.play_billing.zzax, com.google.android.gms.internal.play_billing.zzba
    public final byte zza(int r5) {
        int r0 = this.zzc;
        if (((r0 - (r5 + 1)) | r5) >= 0) goto L10;
        if (r5 >= 0) goto L8;
        throw new ArrayIndexOutOfBoundsException("Index < 0: " + r5);
    L8:
        throw new ArrayIndexOutOfBoundsException("Index > length: " + r5 + ", " + r0);
    L10:
        return this.zza[r5];
    }

    @Override // com.google.android.gms.internal.play_billing.zzax, com.google.android.gms.internal.play_billing.zzba
    final byte zzb(int r2) {
        return this.zza[r2];
    }

    @Override // com.google.android.gms.internal.play_billing.zzax
    protected final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.play_billing.zzax, com.google.android.gms.internal.play_billing.zzba
    public final int zzd() {
        return this.zzc;
    }
}
