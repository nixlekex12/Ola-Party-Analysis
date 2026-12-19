package com.google.android.libraries.places.api.model;

/* JADX INFO: loaded from: classes3.dex */
final class zzq extends PhotoMetadata.Builder {
    private String zza;
    private int zzb;
    private int zzc;
    private String zzd;
    private byte zze;

    zzq() {
    }

    @Override // com.google.android.libraries.places.api.model.PhotoMetadata.Builder
    public final String getAttributions() {
        String r0 = this.zza;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Property \"attributions\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.PhotoMetadata.Builder
    public final int getHeight() {
        if ((this.zze & 1) == 0) goto L7;
        return this.zzb;
    L7:
        throw new IllegalStateException("Property \"height\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.PhotoMetadata.Builder
    public final int getWidth() {
        if ((this.zze & 2) == 0) goto L7;
        return this.zzc;
    L7:
        throw new IllegalStateException("Property \"width\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.PhotoMetadata.Builder
    public final PhotoMetadata.Builder setAttributions(String r2) {
        if (r2 == null) goto L6;
        this.zza = r2;
        return this;
    L6:
        throw new NullPointerException("Null attributions");
    }

    @Override // com.google.android.libraries.places.api.model.PhotoMetadata.Builder
    public final PhotoMetadata.Builder setHeight(int r1) {
        this.zzb = r1;
        this.zze = (byte) (this.zze | 1);
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.PhotoMetadata.Builder
    public final PhotoMetadata.Builder setWidth(int r1) {
        this.zzc = r1;
        this.zze = (byte) (this.zze | 2);
        return this;
    }

    final PhotoMetadata.Builder zza(String r2) {
        if (r2 == null) goto L6;
        this.zzd = r2;
        return this;
    L6:
        throw new NullPointerException("Null photoReference");
    }

    @Override // com.google.android.libraries.places.api.model.PhotoMetadata.Builder
    final PhotoMetadata zzb() {
        if (this.zze != 3) goto L11;
        String r0 = this.zza;
        if (r0 == null) goto L11;
        String r1 = this.zzd;
        if (r1 == null) goto L11;
        return new zzaw(r0, this.zzb, this.zzc, r1);
    L11:
        StringBuilder r2 = new StringBuilder();
        if (this.zza != null) goto L15;
        r2.append(" attributions");
    L15:
        if ((this.zze & 1) != 0) goto L18;
        r2.append(" height");
    L18:
        if ((this.zze & 2) != 0) goto L21;
        r2.append(" width");
    L21:
        if (this.zzd != null) goto L24;
        r2.append(" photoReference");
    L24:
        throw new IllegalStateException("Missing required properties:".concat(r2.toString()));
    }
}
