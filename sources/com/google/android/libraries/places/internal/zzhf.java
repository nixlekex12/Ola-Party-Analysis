package com.google.android.libraries.places.internal;

import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.Place;

/* JADX INFO: loaded from: classes3.dex */
final class zzhf extends zzhl {
    private final String zza;
    private final zzjq zzb;
    private final Place zzc;
    private final AutocompletePrediction zzd;
    private final Status zze;
    private final int zzf;

    /* synthetic */ zzhf(int r1, String r2, zzjq r3, Place r4, AutocompletePrediction r5, Status r6, zzhe r7) {
        this.zzf = r1;
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r6;
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzhl) == false) goto L45;
        zzhl r6 = (zzhl) r5;
        if (this.zzf != r6.zzf()) goto L45;
        String r1 = this.zza;
        if (r1 != null) goto L15;
        if (r6.zze() != null) goto L45;
    L16:
        zzjq r2 = this.zzb;
        if (r2 != null) goto L22;
        if (r6.zzd() != null) goto L45;
    L23:
        Place r3 = this.zzc;
        if (r3 != null) goto L29;
        if (r6.zzc() != null) goto L45;
    L30:
        AutocompletePrediction r4 = this.zzd;
        if (r4 != null) goto L36;
        if (r6.zzb() != null) goto L45;
    L37:
        Status r7 = this.zze;
        Status r8 = r6.zza();
        if (r7 != null) goto L42;
        if (r8 != null) goto L45;
    L44:
        return true;
    L42:
        if (r7.equals(r8) == true) goto L44;
    L36:
        if (r4.equals(r6.zzb()) == false) goto L45;
    L29:
        if (r3.equals(r6.zzc()) == false) goto L45;
    L22:
        if (r2.equals(r6.zzd()) == false) goto L45;
    L15:
        if (r1.equals(r6.zze()) == true) goto L16;
    L45:
        return false;
    }

    public final int hashCode() {
        int r0 = this.zzf ^ 1000003;
        String r2 = this.zza;
        int r3 = 0;
        if (r2 != null) goto L5;
        int r4 = 0;
    L6:
        int r1 = ((r0 * 1000003) ^ r4) * 1000003;
        zzjq r5 = this.zzb;
        if (r5 != null) goto L9;
        int r6 = 0;
    L10:
        int r7 = (r1 ^ r6) * 1000003;
        Place r8 = this.zzc;
        if (r8 != null) goto L13;
        int r9 = 0;
    L14:
        int r10 = (r7 ^ r9) * 1000003;
        AutocompletePrediction r11 = this.zzd;
        if (r11 != null) goto L17;
        int r12 = 0;
    L18:
        int r13 = (r10 ^ r12) * 1000003;
        Status r14 = this.zze;
        if (r14 == null) goto L23;
        r3 = r14.hashCode();
    L23:
        return r13 ^ r3;
    L17:
        r12 = r11.hashCode();
        goto L18
    L13:
        r9 = r8.hashCode();
        goto L14
    L9:
        r6 = r5.hashCode();
        goto L10
    L5:
        r4 = r2.hashCode();
        goto L6
    }

    public final String toString() {
        switch(this.zzf) {
            case 1: goto L13;
            case 2: goto L12;
            case 3: goto L11;
            case 4: goto L10;
            case 5: goto L9;
            case 6: goto L8;
            case 7: goto L7;
            case 8: goto L6;
            case 9: goto L5;
            default: goto L4;
        };
    L4:
        String r0 = "FAILURE_UNRESOLVABLE";
    L15:
        return "AutocompleteState{type=" + r0 + ", query=" + this.zza + ", predictions=" + String.valueOf(this.zzb) + ", place=" + String.valueOf(this.zzc) + ", prediction=" + String.valueOf(this.zzd) + ", status=" + String.valueOf(this.zze) + "}";
    L5:
        r0 = "FAILURE_SELECTION";
        goto L15
    L6:
        r0 = "SUCCESS_SELECTION";
        goto L15
    L7:
        r0 = "FAILURE_PREDICTIONS";
        goto L15
    L8:
        r0 = "FAILURE_NO_PREDICTIONS";
        goto L15
    L9:
        r0 = "SUCCESS_PREDICTIONS";
        goto L15
    L10:
        r0 = "TRY_AGAIN_PROGRESS_LOADING";
        goto L15
    L11:
        r0 = "LOADING";
        goto L15
    L12:
        r0 = "RESET";
        goto L15
    L13:
        r0 = "START";
        goto L15
    }

    @Override // com.google.android.libraries.places.internal.zzhl
    @Nullable
    public final Status zza() {
        return this.zze;
    }

    @Override // com.google.android.libraries.places.internal.zzhl
    @Nullable
    public final AutocompletePrediction zzb() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.internal.zzhl
    @Nullable
    public final Place zzc() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzhl
    @Nullable
    public final zzjq zzd() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzhl
    @Nullable
    public final String zze() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzhl
    public final int zzf() {
        return this.zzf;
    }
}
