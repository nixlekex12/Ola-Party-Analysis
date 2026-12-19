package com.google.android.libraries.places.internal;

import android.location.Location;
import android.text.TextUtils;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.libraries.places.api.model.PlaceLikelihood;
import com.google.android.libraries.places.api.net.FetchPhotoRequest;
import com.google.android.libraries.places.api.net.FetchPhotoResponse;
import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import com.google.android.libraries.places.api.net.FetchPlaceResponse;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse;
import com.google.android.libraries.places.api.net.FindCurrentPlaceRequest;
import com.google.android.libraries.places.api.net.FindCurrentPlaceResponse;
import com.google.android.libraries.places.api.net.PlacesStatusCodes;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfm implements zzdi {
    private final zzgx zza;
    private final zzdn zzb;
    private final zzdt zzc;
    private final zzgj zzd;
    private final zzcn zze;
    private final zzen zzf;
    private final zzer zzg;
    private final zzev zzh;
    private final zzez zzi;
    private final zzgk zzj;

    zzfm(zzgk r1, zzgx r2, zzdn r3, zzdt r4, zzgj r5, zzcn r6, zzen r7, zzer r8, zzev r9, zzez r10) {
        this.zzj = r1;
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r6;
        this.zzf = r7;
        this.zzg = r8;
        this.zzh = r9;
        this.zzi = r10;
    }

    static final /* synthetic */ FetchPlaceResponse zzi(Task r4) throws Exception {
        zzeq r5 = (zzeq) r4.getResult();
        int r0 = zzft.zza(r5.status);
        if (PlacesStatusCodes.isError(r0) == true) goto L11;
        zzfs r1 = r5.result;
        String[] r6 = r5.htmlAttributions;
        if (r6 == null) goto L7;
        zzjq r7 = zzjq.zzk(r6);
    L9:
        return FetchPlaceResponse.newInstance(zzfp.zzf(r1, r7));
    L7:
        r7 = null;
        goto L9
    L11:
        throw new ApiException(new Status(r0, zzft.zzb(r5.status, r5.errorMessage)));
    }

    static final /* synthetic */ FindCurrentPlaceResponse zzj(Task r6) throws Exception {
        zzey r7 = (zzey) r6.getResult();
        int r0 = zzft.zza(r7.status);
        if (PlacesStatusCodes.isError(r0) == true) goto L25;
        ArrayList r1 = new ArrayList();
        zzfr[] r2 = r7.predictions;
        if (r2 == null) goto L23;
        int r3 = 0;
    L8:
        if (r3 >= r2.length) goto L23;
        zzfr r4 = r2[r3];
        if (r4.zza() == null) goto L21;
        Double r5 = r4.zzb();
        if (r5 == null) goto L19;
        zzfs r8 = r4.zza();
        String[] r9 = r7.htmlAttributions;
        if (r9 == null) goto L16;
        zzjq r10 = zzjq.zzk(r9);
    L17:
        r1.add(PlaceLikelihood.newInstance(zzfp.zzf(r8, r10), r5.doubleValue()));
        r3 = r3 + 1;
        goto L8
    L16:
        r10 = null;
        goto L17
    L19:
        throw new ApiException(new Status(8, "Unexpected server error: PlaceLikelihood returned without a likelihood value"));
    L21:
        throw new ApiException(new Status(8, "Unexpected server error: PlaceLikelihood returned without a Place value"));
    L23:
        return FindCurrentPlaceResponse.newInstance(r1);
    L25:
        throw new ApiException(new Status(r0, zzft.zzb(r7.status, r7.errorMessage)));
    }

    @Override // com.google.android.libraries.places.internal.zzdi
    public final Task zza(FetchPhotoRequest r7) {
        Integer r0 = r7.getMaxWidth();
        Integer r1 = r7.getMaxHeight();
        if (r0 != null) goto L9;
        if (r1 != null) goto L9;
        return Tasks.forException(new ApiException(new Status(9012, "Must include max width or max height in request.")));
    L9:
        if (r0 != null) goto L11;
    L15:
        if (r1 != null) goto L17;
    L20:
        String r2 = this.zzj.zza();
        this.zzj.zze();
        zzej r3 = new zzej(r7, r2, false, this.zza);
        final long r4 = this.zze.zza();
        return this.zzc.zzb(r3, new zzek()).continueWith(new zzfk(this)).continueWith(new zzfl(this, r4));
    L17:
        if (r1.intValue() > 0) goto L20;
        return Tasks.forException(new ApiException(new Status(9012, String.format("Max Height must not be < 1, but was: %d.", new Object[]{r1}))));
    L11:
        if (r0.intValue() > 0) goto L15;
        return Tasks.forException(new ApiException(new Status(9012, String.format("Max Width must not be < 1, but was: %d.", new Object[]{r0}))));
    }

    @Override // com.google.android.libraries.places.internal.zzdi
    public final Task zzb(FetchPlaceRequest r8) {
        if (TextUtils.isEmpty(r8.getPlaceId()) == false) goto L7;
        return Tasks.forException(new ApiException(new Status(9012, "Place ID must not be empty.")));
    L7:
        if (r8.getPlaceFields().isEmpty() == true) goto L9;
        Locale r2 = this.zzj.zzb();
        String r3 = this.zzj.zza();
        this.zzj.zze();
        zzep r6 = new zzep(r8, r2, r3, false, this.zza);
        final long r0 = this.zze.zza();
        return this.zzb.zza(r6, zzeq.class).continueWith(new zzfg(this)).continueWith(new zzfh(this, r0));
    L9:
        return Tasks.forException(new ApiException(new Status(9012, "Place Fields must not be empty.")));
    }

    @Override // com.google.android.libraries.places.internal.zzdi
    public final Task zzc(FindAutocompletePredictionsRequest r8) {
        String r0 = r8.getQuery();
        if (r0 == null) goto L10;
        if (TextUtils.isEmpty(r0.trim()) == true) goto L10;
        Locale r3 = this.zzj.zzb();
        String r4 = this.zzj.zza();
        this.zzj.zze();
        zzet r1 = new zzet(r8, r3, r4, false, this.zza);
        final long r2 = this.zze.zza();
        return this.zzb.zza(r1, zzeu.class).continueWith(new zzfe(this)).continueWith(new zzff(this, r2));
    L10:
        return Tasks.forResult(FindAutocompletePredictionsResponse.newInstance(zzjq.zzl()));
    }

    @Override // com.google.android.libraries.places.internal.zzdi
    public final Task zzd(FindCurrentPlaceRequest r10, Location r11, zzjq r12) {
        if (r10.getPlaceFields().isEmpty() == true) goto L5;
        Locale r4 = this.zzj.zzb();
        String r5 = this.zzj.zza();
        this.zzj.zze();
        zzex r8 = new zzex(r10, r11, r12, r4, r5, false, this.zza);
        final long r13 = this.zze.zza();
        return this.zzb.zza(r8, zzey.class).continueWith(new zzfi(this)).continueWith(new zzfj(this, r13));
    L5:
        return Tasks.forException(new ApiException(new Status(9012, "Place Fields must not be empty.")));
    }

    final /* synthetic */ FetchPhotoResponse zze(long r8, Task r10) throws Exception {
        long r5 = this.zze.zza();
        this.zzd.zzb(r10, r8, r5);
        return (FetchPhotoResponse) r10.getResult();
    }

    final /* synthetic */ FetchPlaceResponse zzf(long r8, Task r10) throws Exception {
        long r5 = this.zze.zza();
        this.zzd.zzd(r10, r8, r5);
        return (FetchPlaceResponse) r10.getResult();
    }

    final /* synthetic */ FindAutocompletePredictionsResponse zzg(long r8, Task r10) throws Exception {
        long r5 = this.zze.zza();
        this.zzd.zzf(r10, r8, r5);
        return (FindAutocompletePredictionsResponse) r10.getResult();
    }

    final /* synthetic */ FindCurrentPlaceResponse zzh(long r8, Task r10) throws Exception {
        long r5 = this.zze.zza();
        this.zzd.zzh(r10, r8, r5);
        return (FindCurrentPlaceResponse) r10.getResult();
    }
}
