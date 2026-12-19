package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: classes3.dex */
final class zzdy extends zzeb {
    private final int zzc;

    zzdy(byte[] r1, int r2, int r3) {
        super(r1);
        zzee.zzi(0, r3, r1.length);
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.auth.zzeb, com.google.android.gms.internal.auth.zzee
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

    @Override // com.google.android.gms.internal.auth.zzeb, com.google.android.gms.internal.auth.zzee
    final byte zzb(int r2) {
        return this.zza[r2];
    }

    @Override // com.google.android.gms.internal.auth.zzeb
    protected final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.auth.zzeb, com.google.android.gms.internal.auth.zzee
    public final int zzd() {
        return this.zzc;
    }
}
