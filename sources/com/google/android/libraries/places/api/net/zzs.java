package com.google.android.libraries.places.api.net;

import androidx.annotation.Nullable;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.libraries.places.api.model.Place;

/* JADX INFO: loaded from: classes3.dex */
final class zzs extends IsOpenRequest {
    private final Place zza;
    private final String zzb;
    private final long zzc;
    private final CancellationToken zzd;

    /* synthetic */ zzs(Place r1, String r2, long r3, CancellationToken r5, zzr r6) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r5;
    }

    public final boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof IsOpenRequest) == false) goto L31;
        IsOpenRequest r9 = (IsOpenRequest) r8;
        Place r1 = this.zza;
        if (r1 != null) goto L13;
        if (r9.getPlace() != null) goto L31;
    L14:
        String r2 = this.zzb;
        if (r2 != null) goto L20;
        if (r9.getPlaceId() != null) goto L31;
    L22:
        if (this.zzc != r9.getUtcTimeMillis()) goto L31;
        CancellationToken r3 = this.zzd;
        CancellationToken r10 = r9.getCancellationToken();
        if (r3 != null) goto L28;
        if (r10 != null) goto L31;
    L30:
        return true;
    L28:
        if (r3.equals(r10) == true) goto L30;
    L20:
        if (r2.equals(r9.getPlaceId()) == false) goto L31;
    L13:
        if (r1.equals(r9.getPlace()) == true) goto L14;
    L31:
        return false;
    }

    @Override // com.google.android.libraries.places.api.net.IsOpenRequest, com.google.android.libraries.places.internal.zzgl
    @Nullable
    public final CancellationToken getCancellationToken() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.api.net.IsOpenRequest
    @Nullable
    public final Place getPlace() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.net.IsOpenRequest
    @Nullable
    public final String getPlaceId() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.net.IsOpenRequest
    public final long getUtcTimeMillis() {
        return this.zzc;
    }

    public final int hashCode() {
        Place r0 = this.zza;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        String r3 = this.zzb;
        if (r3 != null) goto L9;
        int r4 = 0;
    L10:
        int r5 = r2 ^ 1000003;
        long r6 = this.zzc;
        long r7 = r6 ^ (r6 >>> 32);
        CancellationToken r8 = this.zzd;
        if (r8 == null) goto L14;
        r1 = r8.hashCode();
    L14:
        int r9 = (r5 * 1000003) ^ r4;
        int r10 = r9 * 1000003;
        return ((r10 ^ ((int) r7)) * 1000003) ^ r1;
    L9:
        r4 = r3.hashCode();
        goto L10
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    public final String toString() {
        return "IsOpenRequest{place=" + String.valueOf(this.zza) + ", placeId=" + this.zzb + ", utcTimeMillis=" + this.zzc + ", cancellationToken=" + String.valueOf(this.zzd) + "}";
    }
}
