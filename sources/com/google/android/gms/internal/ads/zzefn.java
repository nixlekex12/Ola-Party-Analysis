package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzefn extends zzefr {
    private final String zza;
    private final String zzb;

    @Nullable
    private final Drawable zzc;

    zzefn(String r1, String r2, @Nullable Drawable r3) {
        if (r1 == null) goto L11;
        this.zza = r1;
        if (r2 == null) goto L9;
        this.zzb = r2;
        this.zzc = r3;
        return;
    L9:
        throw new NullPointerException("Null imageUrl");
    L11:
        throw new NullPointerException("Null advertiserName");
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzefr) == false) goto L19;
        zzefr r6 = (zzefr) r5;
        if (this.zza.equals(r6.zzb()) == false) goto L19;
        if (this.zzb.equals(r6.zzc()) == false) goto L19;
        Drawable r1 = this.zzc;
        Drawable r7 = r6.zza();
        if (r1 != null) goto L16;
        if (r7 != null) goto L19;
    L18:
        return true;
    L16:
        if (r1.equals(r7) == true) goto L18;
    L19:
        return false;
    }

    public final int hashCode() {
        int r0 = this.zza.hashCode() ^ 1000003;
        int r1 = (r0 * 1000003) ^ this.zzb.hashCode();
        Drawable r2 = this.zzc;
        if (r2 != null) goto L5;
        int r3 = 0;
    L7:
        return (r1 * 1000003) ^ r3;
    L5:
        r3 = r2.hashCode();
        goto L7
    }

    public final String toString() {
        return "OfflineAdAssets{advertiserName=" + this.zza + ", imageUrl=" + this.zzb + ", icon=" + String.valueOf(this.zzc) + "}";
    }

    @Override // com.google.android.gms.internal.ads.zzefr
    @Nullable
    final Drawable zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzefr
    final String zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzefr
    final String zzc() {
        return this.zzb;
    }
}
