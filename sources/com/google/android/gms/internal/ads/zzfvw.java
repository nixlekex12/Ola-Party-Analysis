package com.google.android.gms.internal.ads;

import android.os.IBinder;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzfvw extends zzfwp {
    private final IBinder zza;

    @Nullable
    private final String zzb;
    private final int zzc;
    private final float zzd;
    private final int zze;

    @Nullable
    private final String zzf;

    /* synthetic */ zzfvw(IBinder r1, String r2, int r3, float r4, int r5, int r6, String r7, int r8, String r9, String r10, String r11, zzfvv r12) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r8;
        this.zzf = r10;
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzfwp) == false) goto L32;
        zzfwp r6 = (zzfwp) r5;
        if (this.zza.equals(r6.zzf()) == false) goto L32;
        String r1 = this.zzb;
        if (r1 != null) goto L15;
        if (r6.zzh() != null) goto L32;
    L17:
        if (this.zzc != r6.zzc()) goto L32;
        if (Float.floatToIntBits(this.zzd) != Float.floatToIntBits(r6.zza())) goto L32;
        r6.zzb();
        r6.zzd();
        r6.zzj();
        if (this.zze != r6.zze()) goto L32;
        r6.zzi();
        String r2 = this.zzf;
        if (r2 != null) goto L28;
        if (r6.zzg() != null) goto L32;
    L30:
        r6.zzk();
        return true;
    L28:
        if (r2.equals(r6.zzg()) == true) goto L30;
    L15:
        if (r1.equals(r6.zzh()) == true) goto L17;
    L32:
        return false;
    }

    public final int hashCode() {
        int r0 = this.zza.hashCode() ^ 1000003;
        String r2 = this.zzb;
        int r3 = 0;
        if (r2 != null) goto L5;
        int r4 = 0;
    L6:
        int r1 = (((((r0 * 1000003) ^ r4) * 1000003) ^ this.zzc) * 1000003) ^ Float.floatToIntBits(this.zzd);
        int r5 = this.zze;
        String r6 = this.zzf;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        return ((((r1 * 1525764945) ^ r5) * (-721379959)) ^ r3) * 1000003;
    L5:
        r4 = r2.hashCode();
        goto L6
    }

    public final String toString() {
        return "OverlayDisplayShowRequest{windowToken=" + this.zza.toString() + ", appId=" + this.zzb + ", layoutGravity=" + this.zzc + ", layoutVerticalMargin=" + this.zzd + ", displayMode=0, triggerMode=0, sessionToken=null, windowWidthPx=" + this.zze + ", deeplinkUrl=null, adFieldEnifd=" + this.zzf + ", thirdPartyAuthCallerId=null}";
    }

    @Override // com.google.android.gms.internal.ads.zzfwp
    public final float zza() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzfwp
    public final int zzb() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzfwp
    public final int zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzfwp
    public final int zzd() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzfwp
    public final int zze() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzfwp
    public final IBinder zzf() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzfwp
    @Nullable
    public final String zzg() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzfwp
    @Nullable
    public final String zzh() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzfwp
    @Nullable
    public final String zzi() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzfwp
    @Nullable
    public final String zzj() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzfwp
    @Nullable
    public final String zzk() {
        return null;
    }
}
