package com.google.android.gms.security;

import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;

/* JADX INFO: loaded from: classes3.dex */
final class zza extends AsyncTask {
    final /* synthetic */ Context zza;
    final /* synthetic */ ProviderInstaller.ProviderInstallListener zzb;

    zza(Context r1, ProviderInstaller.ProviderInstallListener r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // android.os.AsyncTask
    protected final /* bridge */ /* synthetic */ Object doInBackground(Object[] r1) {
        Void[] r2 = (Void[]) r1;
        ProviderInstaller.installIfNeeded(this.zza);     // Catch: GooglePlayServicesNotAvailableException -> L5 GooglePlayServicesRepairableException -> L7
        int r3 = 0;
    L10:
        return Integer.valueOf(r3);
    L5:
        e = move-exception;
        r3 = e.errorCode;
    L7:
        e = move-exception;
        r3 = e.getConnectionStatusCode();
        goto L10
    }

    @Override // android.os.AsyncTask
    protected final /* bridge */ /* synthetic */ void onPostExecute(Object r5) {
        Integer r6 = (Integer) r5;
        if (r6.intValue() != 0) goto L6;
        this.zzb.onProviderInstalled();
        return;
    L6:
        Context r0 = this.zza;
        Intent r1 = ProviderInstaller.zza().getErrorResolutionIntent(r0, r6.intValue(), "pi");
        this.zzb.onProviderInstallFailed(r6.intValue(), r1);
    }
}
