package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.ActivityRecognitionApi;

/* JADX INFO: loaded from: classes3.dex */
public final class zzg implements ActivityRecognitionApi {
    public zzg() {
    }

    @Override // com.google.android.gms.location.ActivityRecognitionApi
    public final PendingResult<Status> removeActivityUpdates(GoogleApiClient r2, PendingIntent r3) {
        return r2.execute(new zze(this, r2, r3));
    }

    @Override // com.google.android.gms.location.ActivityRecognitionApi
    public final PendingResult<Status> requestActivityUpdates(GoogleApiClient r8, long r9, PendingIntent r11) {
        return r8.execute(new zzd(this, r8, r9, r11));
    }
}
