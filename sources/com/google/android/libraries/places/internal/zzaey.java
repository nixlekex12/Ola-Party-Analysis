package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzaey extends zzafb {
    private final int zzc;

    zzaey(byte[] r1, int r2, int r3) {
        super(r1);
        zzafe.zzj(0, r3, r1.length);
        this.zzc = r3;
    }

    @Override // com.google.android.libraries.places.internal.zzafb, com.google.android.libraries.places.internal.zzafe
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

    @Override // com.google.android.libraries.places.internal.zzafb, com.google.android.libraries.places.internal.zzafe
    final byte zzb(int r2) {
        return this.zza[r2];
    }

    @Override // com.google.android.libraries.places.internal.zzafb
    protected final int zzc() {
        return 0;
    }

    @Override // com.google.android.libraries.places.internal.zzafb, com.google.android.libraries.places.internal.zzafe
    public final int zzd() {
        return this.zzc;
    }
}
