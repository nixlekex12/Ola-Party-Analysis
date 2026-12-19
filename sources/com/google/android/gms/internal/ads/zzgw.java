package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgw extends zzgv {
    private final byte[] zza;

    @Nullable
    private Uri zzb;
    private int zzc;
    private int zzd;
    private boolean zze;

    public zzgw(byte[] r3) {
        boolean r0 = false;
        super(false);
        if (r3.length <= 0) goto L5;
        r0 = true;
    L5:
        zzeq.zzd(r0);
        this.zza = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzu
    public final int zza(byte[] r3, int r4, int r5) {
        if (r5 != 0) goto L5;
        return 0;
    L5:
        int r0 = this.zzd;
        if (r0 != 0) goto L9;
        return -1;
    L9:
        int r6 = Math.min(r5, r0);
        System.arraycopy(this.zza, this.zzc, r3, r4, r6);
        this.zzc += r6;
        this.zzd -= r6;
        zzg(r6);
        return r6;
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final long zzb(zzhh r8) throws IOException {
        this.zzb = r8.zza;
        zzi(r8);
        long r0 = r8.zze;
        int r2 = this.zza.length;
        if (r0 > r2) goto L13;
        int r1 = (int) r0;
        this.zzc = r1;
        int r3 = r2 - r1;
        this.zzd = r3;
        long r4 = r8.zzf;
        if (r4 == (-1)) goto L7;
        this.zzd = (int) Math.min(r3, r4);
    L7:
        this.zze = true;
        zzj(r8);
        long r5 = r8.zzf;
        if (r5 == (-1)) goto L11;
        return r5;
    L11:
        return this.zzd;
    L13:
        throw new zzhc(AdError.REMOTE_ADS_SERVICE_ERROR);
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    @Nullable
    public final Uri zzc() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final void zzd() {
        if (this.zze == false) goto L5;
        this.zze = false;
        zzh();
    L5:
        this.zzb = null;
    }
}
