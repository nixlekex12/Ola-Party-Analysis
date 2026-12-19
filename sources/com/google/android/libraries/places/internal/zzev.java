package com.google.android.libraries.places.internal;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse;
import com.google.android.libraries.places.api.net.PlacesStatusCodes;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzev {
    zzev() {
    }

    public static final FindAutocompletePredictionsResponse zza(zzeu r5) throws ApiException {
        int r0 = zzft.zza(r5.status);
        if (PlacesStatusCodes.isError(r0) == true) goto L22;
        ArrayList r1 = new ArrayList();
        zzei[] r6 = r5.predictions;
        if (r6 == null) goto L20;
        int r2 = 0;
    L8:
        if (r2 >= r6.length) goto L20;
        zzei r3 = r6[r2];
        if (r3 == null) goto L18;
        if (TextUtils.isEmpty(r3.zzf()) == true) goto L18;
        AutocompletePrediction.Builder r4 = AutocompletePrediction.builder(r3.zzf());
        r4.setDistanceMeters(r3.zzd());
        r4.setPlaceTypes(zzfp.zzd(zzfp.zze(r3.zzc())));
        r4.setFullText(zzjd.zzb(r3.zze()));
        r4.zza(zzb(r3.zzb()));
        zzei.zza r7 = r3.zza();
        if (r7 == null) goto L16;
        r4.setPrimaryText(zzjd.zzb(r7.zzc()));
        r4.zzc(zzb(r7.zza()));
        r4.setSecondaryText(zzjd.zzb(r7.zzd()));
        r4.zzd(zzb(r7.zzb()));
    L16:
        r1.add(r4.build());
        r2 = r2 + 1;
    L18:
        throw new ApiException(new Status(8, "Unexpected server error: Place ID not provided for an autocomplete prediction result"));
    L20:
        return FindAutocompletePredictionsResponse.newInstance(r1);
    L22:
        throw new ApiException(new Status(r0, zzft.zzb(r5.status, r5.errorMessage)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    private static List zzb(@Nullable List r5) throws ApiException {
        if (r5 != null) goto L5;
        return null;
    L5:
        ArrayList r0 = new ArrayList();
        zzko r6 = ((zzjq) r5).zzp(0);
    L7:
        if (r6.hasNext() == false) goto L18;
        zzei.zzb r1 = (zzei.zzb) r6.next();
        Status r2 = new Status(8, "Unexpected server error: Place ID not provided for an autocomplete prediction result");
        if (r1 == null) goto L17;
        Integer r3 = r1.offset;
        Integer r4 = r1.length;
        if (r3 == null) goto L15;
        if (r4 == null) goto L15;
        com.google.android.libraries.places.api.model.zzbj r7 = com.google.android.libraries.places.api.model.zzbk.zzc();
        r7.zzb(r3.intValue());
        r7.zza(r4.intValue());
        r0.add(r7.zzc());
    L15:
        throw new ApiException(r2);
    L17:
        throw new ApiException(r2);
    L18:
        return r0;
    }
}
