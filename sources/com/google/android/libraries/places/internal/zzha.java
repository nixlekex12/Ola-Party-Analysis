package com.google.android.libraries.places.internal;

import androidx.annotation.Nullable;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.TypeFilter;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzha extends zzhj {
    private final AutocompleteActivityMode zza;
    private final zzjq zzb;
    private final zzhh zzc;
    private final String zzd;
    private final String zze;
    private final LocationBias zzf;
    private final LocationRestriction zzg;
    private final zzjq zzh;
    private final TypeFilter zzi;
    private final zzjq zzj;
    private final int zzk;
    private final int zzl;

    zzha(AutocompleteActivityMode r1, zzjq r2, zzhh r3, @Nullable String r4, @Nullable String r5, @Nullable LocationBias r6, @Nullable LocationRestriction r7, zzjq r8, @Nullable TypeFilter r9, zzjq r10, int r11, int r12) {
        if (r1 == null) goto L23;
        this.zza = r1;
        if (r2 == null) goto L21;
        this.zzb = r2;
        if (r3 == null) goto L19;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        if (r8 == null) goto L17;
        this.zzh = r8;
        this.zzi = r9;
        if (r10 == null) goto L15;
        this.zzj = r10;
        this.zzk = r11;
        this.zzl = r12;
        return;
    L15:
        throw new NullPointerException("Null typesFilter");
    L17:
        throw new NullPointerException("Null countries");
    L19:
        throw new NullPointerException("Null origin");
    L21:
        throw new NullPointerException("Null placeFields");
    L23:
        throw new NullPointerException("Null mode");
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzhj) == false) goto L58;
        zzhj r6 = (zzhj) r5;
        if (this.zza.equals(r6.zzh()) == false) goto L58;
        if (this.zzb.equals(r6.zzj()) == false) goto L58;
        if (this.zzc.equals(r6.zzf()) == false) goto L58;
        String r1 = this.zzd;
        if (r1 != null) goto L19;
        if (r6.zzm() != null) goto L58;
    L20:
        String r2 = this.zze;
        if (r2 != null) goto L26;
        if (r6.zzl() != null) goto L58;
    L27:
        LocationBias r3 = this.zzf;
        if (r3 != null) goto L33;
        if (r6.zzc() != null) goto L58;
    L34:
        LocationRestriction r4 = this.zzg;
        if (r4 != null) goto L40;
        if (r6.zzd() != null) goto L58;
    L42:
        if (this.zzh.equals(r6.zzi()) == false) goto L58;
        TypeFilter r7 = this.zzi;
        if (r7 != null) goto L49;
        if (r6.zze() != null) goto L58;
    L52:
        if (this.zzj.equals(r6.zzk()) == false) goto L58;
        if (this.zzk != r6.zza()) goto L58;
        if (this.zzl != r6.zzb()) goto L58;
        return true;
    L49:
        if (r7.equals(r6.zze()) == true) goto L52;
    L40:
        if (r4.equals(r6.zzd()) == false) goto L58;
    L33:
        if (r3.equals(r6.zzc()) == false) goto L58;
    L26:
        if (r2.equals(r6.zzl()) == false) goto L58;
    L19:
        if (r1.equals(r6.zzm()) == true) goto L20;
    L58:
        return false;
    }

    public final int hashCode() {
        int r0 = this.zza.hashCode() ^ 1000003;
        int r1 = r0 * 1000003;
        int r2 = r1 ^ this.zzb.hashCode();
        int r3 = r2 * 1000003;
        int r4 = r3 ^ this.zzc.hashCode();
        String r5 = this.zzd;
        int r6 = 0;
        if (r5 != null) goto L5;
        int r7 = 0;
    L6:
        int r8 = ((r4 * 1000003) ^ r7) * 1000003;
        String r9 = this.zze;
        if (r9 != null) goto L9;
        int r10 = 0;
    L10:
        int r11 = (r8 ^ r10) * 1000003;
        LocationBias r12 = this.zzf;
        if (r12 != null) goto L13;
        int r13 = 0;
    L14:
        int r14 = (r11 ^ r13) * 1000003;
        LocationRestriction r15 = this.zzg;
        if (r15 != null) goto L17;
        int r16 = 0;
    L18:
        int r17 = (((r14 ^ r16) * 1000003) ^ this.zzh.hashCode()) * 1000003;
        TypeFilter r18 = this.zzi;
        if (r18 == null) goto L23;
        r6 = r18.hashCode();
    L23:
        return ((((((r17 ^ r6) * 1000003) ^ this.zzj.hashCode()) * 1000003) ^ this.zzk) * 1000003) ^ this.zzl;
    L17:
        r16 = r15.hashCode();
        goto L18
    L13:
        r13 = r12.hashCode();
        goto L14
    L9:
        r10 = r9.hashCode();
        goto L10
    L5:
        r7 = r5.hashCode();
        goto L6
    }

    public final String toString() {
        return "AutocompleteOptions{mode=" + this.zza.toString() + ", placeFields=" + this.zzb.toString() + ", origin=" + this.zzc.toString() + ", initialQuery=" + this.zzd + ", hint=" + this.zze + ", locationBias=" + String.valueOf(this.zzf) + ", locationRestriction=" + String.valueOf(this.zzg) + ", countries=" + this.zzh.toString() + ", typeFilter=" + String.valueOf(this.zzi) + ", typesFilter=" + this.zzj.toString() + ", primaryColor=" + this.zzk + ", primaryColorDark=" + this.zzl + "}";
    }

    @Override // com.google.android.libraries.places.internal.zzhj
    public final int zza() {
        return this.zzk;
    }

    @Override // com.google.android.libraries.places.internal.zzhj
    public final int zzb() {
        return this.zzl;
    }

    @Override // com.google.android.libraries.places.internal.zzhj
    @Nullable
    public final LocationBias zzc() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.places.internal.zzhj
    @Nullable
    public final LocationRestriction zzd() {
        return this.zzg;
    }

    @Override // com.google.android.libraries.places.internal.zzhj
    @Nullable
    @Deprecated
    public final TypeFilter zze() {
        return this.zzi;
    }

    @Override // com.google.android.libraries.places.internal.zzhj
    public final zzhh zzf() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzhj
    public final zzhi zzg() {
        return new zzgz(this, null);
    }

    @Override // com.google.android.libraries.places.internal.zzhj
    public final AutocompleteActivityMode zzh() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzhj
    public final zzjq zzi() {
        return this.zzh;
    }

    @Override // com.google.android.libraries.places.internal.zzhj
    public final zzjq zzj() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzhj
    public final zzjq zzk() {
        return this.zzj;
    }

    @Override // com.google.android.libraries.places.internal.zzhj
    @Nullable
    public final String zzl() {
        return this.zze;
    }

    @Override // com.google.android.libraries.places.internal.zzhj
    @Nullable
    public final String zzm() {
        return this.zzd;
    }
}
