package com.google.android.libraries.places.internal;

import androidx.annotation.Nullable;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.TypeFilter;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzgz extends zzhi {
    private AutocompleteActivityMode zza;
    private zzjq zzb;
    private zzhh zzc;
    private String zzd;
    private String zze;
    private LocationBias zzf;
    private LocationRestriction zzg;
    private zzjq zzh;
    private TypeFilter zzi;
    private zzjq zzj;
    private int zzk;
    private int zzl;
    private byte zzm;

    zzgz() {
    }

    /* synthetic */ zzgz(zzhj r1, zzgy r2) {
        this.zza = r1.zzh();
        this.zzb = r1.zzj();
        this.zzc = r1.zzf();
        this.zzd = r1.zzm();
        this.zze = r1.zzl();
        this.zzf = r1.zzc();
        this.zzg = r1.zzd();
        this.zzh = r1.zzi();
        this.zzi = r1.zze();
        this.zzj = r1.zzk();
        this.zzk = r1.zza();
        this.zzl = r1.zzb();
        this.zzm = 3;
    }

    @Override // com.google.android.libraries.places.internal.zzhi
    public final zzhi zza(List r1) {
        this.zzh = zzjq.zzj(r1);
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzhi
    public final zzhi zzb(@Nullable String r1) {
        this.zze = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzhi
    public final zzhi zzc(@Nullable String r1) {
        this.zzd = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzhi
    public final zzhi zzd(@Nullable LocationBias r1) {
        this.zzf = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzhi
    public final zzhi zze(@Nullable LocationRestriction r1) {
        this.zzg = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzhi
    public final zzhi zzf(AutocompleteActivityMode r2) {
        if (r2 == null) goto L6;
        this.zza = r2;
        return this;
    L6:
        throw new NullPointerException("Null mode");
    }

    @Override // com.google.android.libraries.places.internal.zzhi
    public final zzhi zzg(zzhh r2) {
        if (r2 == null) goto L6;
        this.zzc = r2;
        return this;
    L6:
        throw new NullPointerException("Null origin");
    }

    @Override // com.google.android.libraries.places.internal.zzhi
    public final zzhi zzh(List r1) {
        this.zzb = zzjq.zzj(r1);
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzhi
    public final zzhi zzi(int r1) {
        this.zzk = r1;
        this.zzm = (byte) (this.zzm | 1);
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzhi
    public final zzhi zzj(int r1) {
        this.zzl = r1;
        this.zzm = (byte) (this.zzm | 2);
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzhi
    public final zzhi zzk(@Nullable TypeFilter r1) {
        this.zzi = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzhi
    public final zzhi zzl(List r1) {
        this.zzj = zzjq.zzj(r1);
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzhi
    public final zzhj zzm() {
        if (this.zzm != 3) goto L17;
        AutocompleteActivityMode r3 = this.zza;
        if (r3 == null) goto L17;
        zzjq r4 = this.zzb;
        if (r4 == null) goto L17;
        zzhh r5 = this.zzc;
        if (r5 == null) goto L17;
        zzjq r10 = this.zzh;
        if (r10 == null) goto L17;
        zzjq r12 = this.zzj;
        if (r12 == null) goto L17;
        return new zzhc(r3, r4, r5, this.zzd, this.zze, this.zzf, this.zzg, r10, this.zzi, r12, this.zzk, this.zzl);
    L17:
        StringBuilder r0 = new StringBuilder();
        if (this.zza != null) goto L21;
        r0.append(" mode");
    L21:
        if (this.zzb != null) goto L24;
        r0.append(" placeFields");
    L24:
        if (this.zzc != null) goto L27;
        r0.append(" origin");
    L27:
        if (this.zzh != null) goto L30;
        r0.append(" countries");
    L30:
        if (this.zzj != null) goto L33;
        r0.append(" typesFilter");
    L33:
        if ((this.zzm & 1) != 0) goto L36;
        r0.append(" primaryColor");
    L36:
        if ((this.zzm & 2) != 0) goto L39;
        r0.append(" primaryColorDark");
    L39:
        throw new IllegalStateException("Missing required properties:".concat(r0.toString()));
    }
}
