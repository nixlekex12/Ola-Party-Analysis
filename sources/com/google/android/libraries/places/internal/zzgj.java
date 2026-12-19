package com.google.android.libraries.places.internal;

import com.google.android.gms.tasks.Task;
import com.google.android.libraries.places.api.net.FetchPhotoRequest;
import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest;
import com.google.android.libraries.places.api.net.FindCurrentPlaceRequest;

/* JADX INFO: loaded from: classes3.dex */
public interface zzgj {
    void zza(FetchPhotoRequest r1);

    void zzb(Task r1, long r2, long r4);

    void zzc(FetchPlaceRequest r1);

    void zzd(Task r1, long r2, long r4);

    void zze(FindAutocompletePredictionsRequest r1);

    void zzf(Task r1, long r2, long r4);

    void zzg(FindCurrentPlaceRequest r1, Task r2, long r3, long r5);

    void zzh(Task r1, long r2, long r4);
}
