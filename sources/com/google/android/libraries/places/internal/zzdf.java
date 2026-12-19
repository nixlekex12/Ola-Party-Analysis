package com.google.android.libraries.places.internal;

import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.TypeFilter;
import com.google.android.libraries.places.api.net.FetchPhotoRequest;
import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse;
import com.google.android.libraries.places.api.net.FindCurrentPlaceRequest;
import com.google.android.libraries.places.api.net.FindCurrentPlaceResponse;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdf implements zzgj {
    private final zzgr zza;
    private final zzgv zzb;
    private final zzgk zzc;

    zzdf(zzgv r1, zzgr r2, zzgk r3) {
        this.zzb = r1;
        this.zza = r2;
        this.zzc = r3;
    }

    @VisibleForTesting
    static final int zzi(Task r3) {
        if (r3.isSuccessful() == false) goto L6;
        return 2;
    L6:
        Exception r4 = r3.getException();
        r4.getClass();
        if ((r4 instanceof ApiException) == false) goto L9;
        ApiException r5 = (ApiException) r4;
    L10:
        int r6 = r5.getStatusCode();
        if (r6 != 7) goto L13;
        return 4;
    L13:
        if (r6 == 15) goto L16;
        return 1;
    L16:
        return 3;
    L9:
        r5 = new ApiException(new Status(13, r4.getMessage()));
        goto L10
    }

    private final zzabw zzj() {
        Locale r0 = this.zzc.zzb();
        Locale r1 = Locale.getDefault();
        zzabw r2 = zzaby.zza();
        r2.zzd(r0.toString());
        if (r0.equals(r1) == true) goto L5;
        r2.zzb(r1.toString());
    L5:
        return r2;
    }

    private final void zzk(zzzf r3) {
        zzaah r0 = zzgw.zzb(this.zza);
        r0.zzl(16);
        r0.zze(r3);
        r0.zza(this.zzc.zza());
        zzl((zzaam) r0.zzq());
    }

    private final void zzl(zzaam r2) {
        zznf r3 = zzgw.zza(r2);
        this.zzb.zza(r3);
    }

    @Override // com.google.android.libraries.places.internal.zzgj
    public final void zza(FetchPhotoRequest r3) {
        zzabo r4 = zzabq.zza();
        r4.zza(2);
        zzabq r5 = (zzabq) r4.zzq();
        zzaah r0 = zzgw.zzb(this.zza);
        r0.zzl(5);
        r0.zzg(r5);
        r0.zza(this.zzc.zza());
        zzl((zzaam) r0.zzq());
    }

    @Override // com.google.android.libraries.places.internal.zzgj
    public final void zzb(Task r3, long r4, long r6) {
        zzza r0 = zzzf.zza();
        r0.zzf(15);
        r0.zze(zzi(r3));
        r0.zzd((int) (r6 - r4));
        zzk((zzzf) r0.zzq());
    }

    @Override // com.google.android.libraries.places.internal.zzgj
    public final void zzc(FetchPlaceRequest r5) {
        zzaas r0 = zzaat.zza();
        r0.zza(1);
        zzabr r2 = zzabs.zza();
        r2.zza(zzfv.zzb(r5.getPlaceFields()));
        r0.zzb((zzabs) r2.zzq());
        zzaat r1 = (zzaat) r0.zzq();
        zzabw r3 = zzj();
        r3.zze(5);
        r3.zzc(r1);
        zzaby r4 = (zzaby) r3.zzq();
        zzaah r6 = zzgw.zzb(this.zza);
        r6.zzl(1);
        r6.zzh(r4);
        r6.zza(this.zzc.zza());
        AutocompleteSessionToken r7 = r5.getSessionToken();
        if (r7 == null) goto L5;
        r6.zzj(r7.toString());
    L5:
        zzl((zzaam) r6.zzq());
    }

    @Override // com.google.android.libraries.places.internal.zzgj
    public final void zzd(Task r4, long r5, long r7) {
        boolean r0 = r4.isSuccessful();
        zzys r1 = zzyt.zza();
        r1.zza(1);
        r1.zzb(r0 ? 1 : 0);
        zzyt r2 = (zzyt) r1.zzq();
        zzza r3 = zzzf.zza();
        r3.zzf(8);
        r3.zzc(r2);
        r3.zze(zzi(r4));
        r3.zzd((int) (r7 - r5));
        zzk((zzzf) r3.zzq());
    }

    @Override // com.google.android.libraries.places.internal.zzgj
    public final void zze(FindAutocompletePredictionsRequest r4) {
        zzzj r0 = zzzk.zza();
        TypeFilter r1 = r4.getTypeFilter();
        if (r1 == null) goto L5;
        r0.zza(zzfw.zza(r1));
    L5:
        zzzk r2 = (zzzk) r0.zzq();
        zzzv r3 = zzzw.zza();
        if (r2 == null) goto L8;
        r3.zza(r2);
    L8:
        zzzw r5 = (zzzw) r3.zzq();
        zzabw r6 = zzj();
        r6.zze(6);
        r6.zza(r5);
        zzaby r7 = (zzaby) r6.zzq();
        zzaah r8 = zzgw.zzb(this.zza);
        r8.zzl(1);
        r8.zzh(r7);
        r8.zza(this.zzc.zza());
        AutocompleteSessionToken r9 = r4.getSessionToken();
        if (r9 == null) goto L11;
        r8.zzj(r9.toString());
    L11:
        zzl((zzaam) r8.zzq());
    }

    @Override // com.google.android.libraries.places.internal.zzgj
    public final void zzf(Task r4, long r5, long r7) {
        if (r4.isSuccessful() == false) goto L5;
        int r0 = ((FindAutocompletePredictionsResponse) r4.getResult()).getAutocompletePredictions().size();
    L6:
        zzyn r1 = zzyo.zza();
        r1.zza(r0);
        zzyo r2 = (zzyo) r1.zzq();
        zzza r3 = zzzf.zza();
        r3.zzf(6);
        r3.zzb(r2);
        r3.zze(zzi(r4));
        r3.zzd((int) (r7 - r5));
        zzk((zzzf) r3.zzq());
        return;
    L5:
        r0 = 0;
        goto L6
    }

    @Override // com.google.android.libraries.places.internal.zzgj
    public final void zzg(FindCurrentPlaceRequest r3, Task r4, long r5, long r7) {
        boolean r6 = r4.isSuccessful();
        zzaay r0 = zzaba.zza();
        zzabr r1 = zzabs.zza();
        r1.zza(zzfv.zzb(r3.getPlaceFields()));
        r0.zzb((zzabs) r1.zzq());
        r0.zza((int) (r7 - r5));
        int r8 = 1;
        if (true != r6) goto L6;
        r8 = 2;
    L6:
        r0.zzc(r8);
        zzaba r9 = (zzaba) r0.zzq();
        zzaah r10 = zzgw.zzb(this.zza);
        r10.zzl(6);
        r10.zzd(r9);
        r10.zza(this.zzc.zza());
        zzl((zzaam) r10.zzq());
    }

    @Override // com.google.android.libraries.places.internal.zzgj
    public final void zzh(Task r4, long r5, long r7) {
        if (r4.isSuccessful() == false) goto L5;
        int r0 = ((FindCurrentPlaceResponse) r4.getResult()).getPlaceLikelihoods().size();
    L6:
        zzyg r1 = zzyh.zza();
        r1.zza(r0);
        zzyh r2 = (zzyh) r1.zzq();
        zzza r3 = zzzf.zza();
        r3.zzf(4);
        r3.zza(r2);
        r3.zze(zzi(r4));
        r3.zzd((int) (r7 - r5));
        zzk((zzzf) r3.zzq());
        return;
    L5:
        r0 = 0;
        goto L6
    }
}
