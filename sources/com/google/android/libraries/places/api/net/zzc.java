package com.google.android.libraries.places.api.net;

import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.libraries.places.api.model.PhotoMetadata;

/* JADX INFO: loaded from: classes3.dex */
final class zzc extends FetchPhotoRequest {
    private final Integer zza;
    private final Integer zzb;
    private final PhotoMetadata zzc;
    private final CancellationToken zzd;

    /* synthetic */ zzc(Integer r1, Integer r2, PhotoMetadata r3, CancellationToken r4, zzb r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FetchPhotoRequest) == false) goto L31;
        FetchPhotoRequest r6 = (FetchPhotoRequest) r5;
        Integer r1 = this.zza;
        if (r1 != null) goto L13;
        if (r6.getMaxWidth() != null) goto L31;
    L14:
        Integer r2 = this.zzb;
        if (r2 != null) goto L20;
        if (r6.getMaxHeight() != null) goto L31;
    L22:
        if (this.zzc.equals(r6.getPhotoMetadata()) == false) goto L31;
        CancellationToken r3 = this.zzd;
        CancellationToken r7 = r6.getCancellationToken();
        if (r3 != null) goto L28;
        if (r7 != null) goto L31;
    L30:
        return true;
    L28:
        if (r3.equals(r7) == true) goto L30;
    L20:
        if (r2.equals(r6.getMaxHeight()) == false) goto L31;
    L13:
        if (r1.equals(r6.getMaxWidth()) == true) goto L14;
    L31:
        return false;
    }

    @Override // com.google.android.libraries.places.api.net.FetchPhotoRequest, com.google.android.libraries.places.internal.zzgl
    @Nullable
    public final CancellationToken getCancellationToken() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.api.net.FetchPhotoRequest
    @IntRange
    @Nullable
    public final Integer getMaxHeight() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.net.FetchPhotoRequest
    @IntRange
    @Nullable
    public final Integer getMaxWidth() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.net.FetchPhotoRequest
    public final PhotoMetadata getPhotoMetadata() {
        return this.zzc;
    }

    public final int hashCode() {
        Integer r0 = this.zza;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        Integer r3 = this.zzb;
        if (r3 != null) goto L9;
        int r4 = 0;
    L10:
        int r5 = ((((r2 ^ 1000003) * 1000003) ^ r4) * 1000003) ^ this.zzc.hashCode();
        CancellationToken r6 = this.zzd;
        if (r6 == null) goto L15;
        r1 = r6.hashCode();
    L15:
        return (r5 * 1000003) ^ r1;
    L9:
        r4 = r3.hashCode();
        goto L10
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    public final String toString() {
        return "FetchPhotoRequest{maxWidth=" + this.zza + ", maxHeight=" + this.zzb + ", photoMetadata=" + this.zzc.toString() + ", cancellationToken=" + String.valueOf(this.zzd) + "}";
    }
}
