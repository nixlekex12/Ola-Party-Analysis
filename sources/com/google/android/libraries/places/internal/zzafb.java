package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
class zzafb extends zzafa {
    protected final byte[] zza;

    zzafb(byte[] r1) {
        r1.getClass();
        this.zza = r1;
    }

    @Override // com.google.android.libraries.places.internal.zzafe
    public final boolean equals(Object r9) {
        if (r9 != this) goto L6;
        return true;
    L6:
        if ((r9 instanceof zzafe) == true) goto L9;
        return false;
    L9:
        if (zzd() == ((zzafe) r9).zzd()) goto L12;
        return false;
    L12:
        if (zzd() != 0) goto L15;
        return true;
    L15:
        if ((r9 instanceof zzafb) == false) goto L38;
        zzafb r10 = (zzafb) r9;
        int r1 = zzk();
        int r3 = r10.zzk();
        if (r1 == 0) goto L22;
        if (r3 == 0) goto L22;
        if (r1 == r3) goto L22;
        return false;
    L22:
        int r2 = zzd();
        if (r2 > r10.zzd()) goto L36;
        if (r2 > r10.zzd()) goto L34;
        byte[] r4 = this.zza;
        byte[] r5 = r10.zza;
        r10.zzc();
        int r11 = 0;
        int r6 = 0;
    L27:
        if (r11 >= r2) goto L41;
        if (r4[r11] != r5[r6]) goto L30;
        r11 = r11 + 1;
        r6 = r6 + 1;
        goto L27
    L30:
        return false;
    L41:
        return true;
    L34:
        throw new IllegalArgumentException("Ran off end of other: 0, " + r2 + ", " + r10.zzd());
    L36:
        throw new IllegalArgumentException("Length too large: " + r2 + zzd());
    L38:
        return r9.equals(this);
    }

    @Override // com.google.android.libraries.places.internal.zzafe
    public byte zza(int r2) {
        return this.zza[r2];
    }

    @Override // com.google.android.libraries.places.internal.zzafe
    byte zzb(int r2) {
        return this.zza[r2];
    }

    protected int zzc() {
        return 0;
    }

    @Override // com.google.android.libraries.places.internal.zzafe
    public int zzd() {
        return this.zza.length;
    }

    @Override // com.google.android.libraries.places.internal.zzafe
    protected final int zze(int r2, int r3, int r4) {
        return zzagi.zzb(r2, this.zza, 0, r4);
    }

    @Override // com.google.android.libraries.places.internal.zzafe
    public final zzafe zzf(int r3, int r4) {
        zzafe.zzj(0, r4, zzd());
        if (r4 != 0) goto L7;
        return zzafe.zzb;
    L7:
        return new zzaey(this.zza, 0, r4);
    }

    @Override // com.google.android.libraries.places.internal.zzafe
    protected final String zzg(Charset r5) {
        return new String(this.zza, 0, zzd(), r5);
    }

    @Override // com.google.android.libraries.places.internal.zzafe
    final void zzh(zzaeu r4) throws IOException {
        zzafj r5 = (zzafj) r4;
        r5.zzc(this.zza, 0, zzd());
    }

    @Override // com.google.android.libraries.places.internal.zzafe
    public final boolean zzi() {
        return zzaix.zze(this.zza, 0, zzd());
    }
}
