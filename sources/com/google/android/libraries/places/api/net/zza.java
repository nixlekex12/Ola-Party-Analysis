package com.google.android.libraries.places.api.net;

import androidx.annotation.Nullable;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.libraries.places.api.model.PhotoMetadata;

/* JADX INFO: loaded from: classes3.dex */
final class zza extends FetchPhotoRequest.Builder {
    private Integer zza;
    private Integer zzb;
    private PhotoMetadata zzc;
    private CancellationToken zzd;

    zza() {
    }

    @Override // com.google.android.libraries.places.api.net.FetchPhotoRequest.Builder
    @Nullable
    public final CancellationToken getCancellationToken() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.api.net.FetchPhotoRequest.Builder
    @Nullable
    public final Integer getMaxHeight() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.net.FetchPhotoRequest.Builder
    @Nullable
    public final Integer getMaxWidth() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.net.FetchPhotoRequest.Builder
    public final FetchPhotoRequest.Builder setCancellationToken(@Nullable CancellationToken r1) {
        this.zzd = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.api.net.FetchPhotoRequest.Builder
    public final FetchPhotoRequest.Builder setMaxHeight(@Nullable Integer r1) {
        this.zzb = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.api.net.FetchPhotoRequest.Builder
    public final FetchPhotoRequest.Builder setMaxWidth(@Nullable Integer r1) {
        this.zza = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.api.net.FetchPhotoRequest.Builder
    final PhotoMetadata zza() {
        PhotoMetadata r0 = this.zzc;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Property \"photoMetadata\" has not been set");
    }

    final FetchPhotoRequest.Builder zzb(PhotoMetadata r2) {
        if (r2 == null) goto L6;
        this.zzc = r2;
        return this;
    L6:
        throw new NullPointerException("Null photoMetadata");
    }

    @Override // com.google.android.libraries.places.api.net.FetchPhotoRequest.Builder
    final FetchPhotoRequest zzc() {
        PhotoMetadata r3 = this.zzc;
        if (r3 == null) goto L7;
        return new zzc(this.zza, this.zzb, r3, this.zzd, null);
    L7:
        throw new IllegalStateException("Missing required properties: photoMetadata");
    }
}
