package com.google.android.gms.internal.ads;

import android.app.Activity;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzefq extends zzegm {
    private final Activity zza;

    @Nullable
    private final com.google.android.gms.ads.internal.overlay.zzm zzb;

    @Nullable
    private final String zzc;

    @Nullable
    private final String zzd;

    /* synthetic */ zzefq(Activity r1, com.google.android.gms.ads.internal.overlay.zzm r2, String r3, String r4, zzefp r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzegm) == false) goto L31;
        zzegm r6 = (zzegm) r5;
        if (this.zza.equals(r6.zza()) == false) goto L31;
        com.google.android.gms.ads.internal.overlay.zzm r1 = this.zzb;
        if (r1 != null) goto L15;
        if (r6.zzb() != null) goto L31;
    L16:
        String r2 = this.zzc;
        if (r2 != null) goto L22;
        if (r6.zzc() != null) goto L31;
    L23:
        String r3 = this.zzd;
        String r7 = r6.zzd();
        if (r3 != null) goto L28;
        if (r7 != null) goto L31;
    L30:
        return true;
    L28:
        if (r3.equals(r7) == true) goto L30;
    L22:
        if (r2.equals(r6.zzc()) == false) goto L31;
    L15:
        if (r1.equals(r6.zzb()) == true) goto L16;
    L31:
        return false;
    }

    public final int hashCode() {
        int r0 = this.zza.hashCode() ^ 1000003;
        com.google.android.gms.ads.internal.overlay.zzm r2 = this.zzb;
        int r3 = 0;
        if (r2 != null) goto L5;
        int r4 = 0;
    L6:
        int r1 = ((r0 * 1000003) ^ r4) * 1000003;
        String r5 = this.zzc;
        if (r5 != null) goto L9;
        int r6 = 0;
    L10:
        int r7 = (r1 ^ r6) * 1000003;
        String r8 = this.zzd;
        if (r8 == null) goto L15;
        r3 = r8.hashCode();
    L15:
        return r7 ^ r3;
    L9:
        r6 = r5.hashCode();
        goto L10
    L5:
        r4 = r2.hashCode();
        goto L6
    }

    public final String toString() {
        com.google.android.gms.ads.internal.overlay.zzm r0 = this.zzb;
        return "OfflineUtilsParams{activity=" + this.zza.toString() + ", adOverlay=" + String.valueOf(r0) + ", gwsQueryId=" + this.zzc + ", uri=" + this.zzd + "}";
    }

    @Override // com.google.android.gms.internal.ads.zzegm
    public final Activity zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzegm
    @Nullable
    public final com.google.android.gms.ads.internal.overlay.zzm zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzegm
    @Nullable
    public final String zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzegm
    @Nullable
    public final String zzd() {
        return this.zzd;
    }
}
