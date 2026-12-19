package com.google.android.gms.common.api;

import android.app.Activity;
import android.content.IntentSender;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ResolvingResultCallbacks<R extends Result> extends ResultCallbacks<R> {
    private final Activity zza;
    private final int zzb;

    protected ResolvingResultCallbacks(@NonNull Activity r2, int r3) {
        Preconditions.checkNotNull(r2, "Activity must not be null");
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // com.google.android.gms.common.api.ResultCallbacks
    @KeepForSdk
    public final void onFailure(@NonNull Status r3) {
        if (r3.hasResolution() == true) goto L11;
        onUnresolvableFailure(r3);
        return;
    L11:
        r3.startResolutionForResult(this.zza, this.zzb);     // Catch: IntentSender.SendIntentException -> L6
        return;
    L6:
        e = move-exception;
        Log.e("ResolvingResultCallback", "Failed to start resolution", e);
        onUnresolvableFailure(new Status(8));
    }

    @Override // com.google.android.gms.common.api.ResultCallbacks
    public abstract void onSuccess(@NonNull R r1);

    public abstract void onUnresolvableFailure(@NonNull Status r1);
}
