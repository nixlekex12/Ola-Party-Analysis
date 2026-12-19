package com.google.android.libraries.places.internal;

import android.location.Location;
import com.google.android.gms.tasks.Task;
import com.google.android.libraries.places.api.net.FetchPhotoRequest;
import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest;
import com.google.android.libraries.places.api.net.FindCurrentPlaceRequest;

/* JADX INFO: loaded from: classes3.dex */
public interface zzdi {
    Task zza(FetchPhotoRequest r1);

    Task zzb(FetchPlaceRequest r1);

    Task zzc(FindAutocompletePredictionsRequest r1);

    Task zzd(FindCurrentPlaceRequest r1, Location r2, zzjq r3);
}
