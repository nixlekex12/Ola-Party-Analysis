package com.google.android.libraries.places.internal;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import com.google.android.libraries.places.api.net.FetchPlaceResponse;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest;
import com.google.android.libraries.places.api.net.PlacesClient;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhx implements zzhq {
    public static final /* synthetic */ int zza = 0;
    private static final zzjq zzb = null;
    private final PlacesClient zzc;
    private final zzhj zzd;
    private final AutocompleteSessionToken zze;

    @Nullable
    private zzht zzf;

    @Nullable
    private zzhu zzg;

    static {
        zzb = zzjq.zzn(Place.Field.ID, Place.Field.TYPES);
    }

    public zzhx(PlacesClient r1, zzhj r2, AutocompleteSessionToken r3) {
        this.zzc = r1;
        this.zzd = r2;
        this.zze = r3;
    }

    @Override // com.google.android.libraries.places.internal.zzhq
    public final Task zza(AutocompletePrediction r4) {
        if (zzb.containsAll(this.zzd.zzj()) == false) goto L10;
        Place.Builder r0 = Place.builder();
        r0.setId(r4.getPlaceId());
        if (r4.getPlaceTypes().isEmpty() == false) goto L7;
        List<Place.Type> r5 = null;
    L8:
        r0.setTypes(r5);
        return Tasks.forResult(FetchPlaceResponse.newInstance(r0.build()));
    L7:
        r5 = r4.getPlaceTypes();
        goto L8
    L10:
        zzhu r1 = this.zzg;
        if (r1 != null) goto L13;
    L17:
        String r2 = r4.getPlaceId();
        final zzhp r3 = new zzhp(new CancellationTokenSource(), r2);
        this.zzg = r3;
        PlacesClient r6 = this.zzc;
        FetchPlaceRequest.Builder r7 = FetchPlaceRequest.builder(r4.getPlaceId(), this.zzd.zzj());
        r7.setSessionToken(this.zze);
        r7.setCancellationToken(r3.zza().getToken());
        Task r8 = r6.fetchPlace(r7.build()).continueWithTask(new zzhr(r3));
        r3.zzd(r8);
        return r8;
    L13:
        if (r1.zzb().equals(r4.getPlaceId()) == false) goto L16;
        Task r9 = r1.zzc();
        r9.getClass();
        return r9;
    L16:
        r1.zza().cancel();
        goto L17
    }

    @Override // com.google.android.libraries.places.internal.zzhq
    public final Task zzb(String r4) {
        zziy.zzd(!TextUtils.isEmpty(r4));
        zzht r0 = this.zzf;
        if (r0 != null) goto L5;
    L9:
        final zzho r1 = new zzho(new CancellationTokenSource(), r4);
        this.zzf = r1;
        PlacesClient r2 = this.zzc;
        FindAutocompletePredictionsRequest.Builder r3 = FindAutocompletePredictionsRequest.builder();
        r3.setQuery(r4);
        r3.setLocationBias(this.zzd.zzc());
        r3.setLocationRestriction(this.zzd.zzd());
        r3.setCountries(this.zzd.zzi());
        r3.setTypeFilter(this.zzd.zze());
        r3.setTypesFilter(this.zzd.zzk());
        r3.setSessionToken(this.zze);
        r3.setCancellationToken(r1.zza().getToken());
        Task r5 = r2.findAutocompletePredictions(r3.build()).continueWithTask(new zzhs(r1));
        r1.zzd(r5);
        return r5;
    L5:
        if (r0.zzb().equals(r4) == false) goto L8;
        Task r6 = r0.zzc();
        r6.getClass();
        return r6;
    L8:
        r0.zza().cancel();
        goto L9
    }

    @Override // com.google.android.libraries.places.internal.zzhq
    public final void zzc() {
        zzht r0 = this.zzf;
        if (r0 == null) goto L5;
        r0.zza().cancel();
    L5:
        zzhu r1 = this.zzg;
        if (r1 == null) goto L8;
        r1.zza().cancel();
    L8:
        this.zzf = null;
        this.zzg = null;
    }
}
